package id.cuaca.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

/** Widget layar utama: suhu, kondisi, kota pertama dari aplikasi, diperbarui tiap ±30 menit. */
class WeatherWidget : AppWidgetProvider() {

    data class Wx(val temp: Int, val code: Int, val day: Boolean, val hi: Int, val lo: Int, val city: String)

    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        val pending = goAsync()
        Thread {
            try {
                val data = try { fetch(context) } catch (e: Exception) { loadCache(context) }
                val views = build(context, data)
                for (id in ids) manager.updateAppWidget(id, views)
            } catch (e: Exception) {
                // abaikan, widget tetap menampilkan tampilan sebelumnya
            } finally {
                pending.finish()
            }
        }.start()
    }

    companion object {
        fun refreshAll(ctx: Context) {
            val m = AppWidgetManager.getInstance(ctx)
            val ids = m.getAppWidgetIds(ComponentName(ctx, WeatherWidget::class.java))
            if (ids.isNotEmpty()) {
                val i = Intent(ctx, WeatherWidget::class.java)
                    .setAction(AppWidgetManager.ACTION_APPWIDGET_UPDATE)
                    .putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, ids)
                ctx.sendBroadcast(i)
            }
        }

        private fun fetch(ctx: Context): Wx {
            val sp = ctx.getSharedPreferences("cuaca", Context.MODE_PRIVATE)
            val s = try { JSONObject(sp.getString("settings", null) ?: "{}") } catch (e: Exception) { JSONObject() }
            val cities = s.optJSONArray("cities")
            val c = if (cities != null && cities.length() > 0) cities.getJSONObject(0)
            else JSONObject().put("name", "Jakarta").put("lat", -6.2146).put("lon", 106.8451)
            val unit = s.optString("unit", "C")
            val lat = c.getDouble("lat")
            val lon = c.getDouble("lon")
            val url = URL(
                "https://api.open-meteo.com/v1/forecast?latitude=$lat&longitude=$lon" +
                    "&current=temperature_2m,weather_code,is_day" +
                    "&daily=temperature_2m_max,temperature_2m_min&timezone=auto&forecast_days=1"
            )
            val conn = url.openConnection() as HttpURLConnection
            conn.connectTimeout = 10000
            conn.readTimeout = 10000
            val body = try { conn.inputStream.bufferedReader().use { it.readText() } } finally { conn.disconnect() }
            val j = JSONObject(body)
            val cur = j.getJSONObject("current")
            val d = j.getJSONObject("daily")
            fun conv(v: Double): Int = Math.round(if (unit == "F") v * 9 / 5 + 32 else v).toInt()
            val w = Wx(
                conv(cur.getDouble("temperature_2m")),
                cur.getInt("weather_code"),
                cur.getInt("is_day") == 1,
                conv(d.getJSONArray("temperature_2m_max").getDouble(0)),
                conv(d.getJSONArray("temperature_2m_min").getDouble(0)),
                c.optString("name").substringBefore(',')
            )
            sp.edit().putString(
                "last",
                JSONObject().put("t", w.temp).put("c", w.code).put("d", w.day).put("h", w.hi).put("l", w.lo).put("n", w.city).toString()
            ).apply()
            return w
        }

        private fun loadCache(ctx: Context): Wx? {
            val raw = ctx.getSharedPreferences("cuaca", Context.MODE_PRIVATE).getString("last", null) ?: return null
            return try {
                val o = JSONObject(raw)
                Wx(o.getInt("t"), o.getInt("c"), o.getBoolean("d"), o.getInt("h"), o.getInt("l"), o.getString("n"))
            } catch (e: Exception) { null }
        }

        private fun kind(c: Int, day: Boolean): String = when {
            c == 0 -> if (day) "sun" else "moon"
            c == 1 || c == 2 -> if (day) "part" else "partn"
            c == 3 -> "cloud"
            c == 45 || c == 48 -> "fog"
            c in 51..57 || c in 61..67 || c in 80..82 -> "rain"
            c in 71..77 || c == 85 || c == 86 -> "snow"
            else -> "storm"
        }

        private fun emoji(k: String) = when (k) {
            "sun" -> "☀️"; "moon" -> "🌙"; "part" -> "⛅"; "partn" -> "☁️"; "cloud" -> "☁️"
            "rain" -> "🌧️"; "storm" -> "⛈️"; "snow" -> "🌨️"; else -> "🌫️"
        }

        private fun label(c: Int) = when (c) {
            0 -> "Cerah"; 1 -> "Cerah berawan"; 2 -> "Berawan sebagian"; 3 -> "Mendung"
            45, 48 -> "Berkabut"; in 51..57 -> "Gerimis"
            61, 66 -> "Hujan ringan"; 63, 67 -> "Hujan sedang"; 65 -> "Hujan lebat"
            in 71..77, 85, 86 -> "Salju"; 80, 81 -> "Hujan lokal"; 82 -> "Hujan deras"
            else -> "Badai petir"
        }

        private fun bg(k: String, day: Boolean): Int = when {
            k == "storm" -> R.drawable.sky_storm
            k == "rain" -> R.drawable.sky_rain
            k == "snow" -> R.drawable.sky_snow
            k == "cloud" || k == "fog" -> R.drawable.sky_cloud
            !day -> R.drawable.sky_night
            else -> R.drawable.sky_sun
        }

        private fun build(ctx: Context, w: Wx?): RemoteViews {
            val v = RemoteViews(ctx.packageName, R.layout.widget_weather)
            if (w != null) {
                val k = kind(w.code, w.day)
                v.setTextViewText(R.id.icon, emoji(k))
                v.setTextViewText(R.id.temp, "${w.temp}°")
                v.setTextViewText(R.id.cond, label(w.code))
                v.setTextViewText(R.id.city, w.city)
                v.setTextViewText(R.id.hl, "↑${w.hi}°  ↓${w.lo}°")
                v.setImageViewResource(R.id.bg, bg(k, w.day))
            } else {
                v.setTextViewText(R.id.cond, "Buka aplikasi untuk memuat")
            }
            val pi = PendingIntent.getActivity(
                ctx, 0, Intent(ctx, MainActivity::class.java),
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
            )
            v.setOnClickPendingIntent(R.id.root, pi)
            return v
        }
    }
}
