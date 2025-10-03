package com.example.sduiversion.ServerIntegration

import android.os.AsyncTask
import android.os.Handler
import android.os.Looper
import okhttp3.*
import android.util.Base64
import org.json.JSONArray
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL


class ApiClient {

    private val client = OkHttpClient()

    fun loadData(url: String, onResult: (String) -> Unit, onFailure: (IOException) -> Unit) {
        val credentials = "368768:p3mcCnFS-fQL"
        val authHeader = "Basic " + Base64.encodeToString(credentials.toByteArray(), Base64.NO_WRAP)

        val request = Request.Builder()
            .url(url)
            .addHeader("Authorization", authHeader)
            .build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                onFailure(e)
            }

            override fun onResponse(call: Call, response: Response) {
                if (response.isSuccessful) {
                    val json = response.body?.string() ?: ""
                    onResult(json)
                }
            }
        })
    }
    fun loadDataWithHeaders(
        url: String,
        headers: Map<String, String>,
        onSuccess: (String) -> Unit,
        onError: (Exception) -> Unit
    ) {
        // Выполняем запрос в отдельном потоке
        Thread {
            try {
                val connection = URL(url).openConnection() as HttpURLConnection
                connection.requestMethod = "GET" // Используем GET метод для запроса

                // Добавляем заголовки к запросу
                headers.forEach { (key, value) ->
                    connection.setRequestProperty(key, value)
                }

                // Подключаемся к серверу
                connection.connect()

                // Читаем ответ от сервера
                val response = connection.inputStream.bufferedReader().readText()

                // Закрываем соединение
                connection.disconnect()

                // Вызываем onSuccess в главном потоке (если требуется)
                (Thread.currentThread() != Looper.getMainLooper().thread).let {
                    if (it) {
                        // Если мы не на главном потоке, переключаемся на главный
                        Handler(Looper.getMainLooper()).post {
                            onSuccess(response)
                        }
                    } else {
                        onSuccess(response)
                    }
                }
            } catch (e: Exception) {
                // Если произошла ошибка, передаем ее через onError
                (Thread.currentThread() != Looper.getMainLooper().thread).let {
                    if (it) {
                        // Если мы не на главном потоке, переключаемся на главный
                        Handler(Looper.getMainLooper()).post {
                            onError(e)
                        }
                    } else {
                        onError(e)
                    }
                }
            }
        }.start() // Запускаем поток
    }


}
