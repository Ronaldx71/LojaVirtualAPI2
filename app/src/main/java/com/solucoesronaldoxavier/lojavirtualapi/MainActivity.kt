package com.exemplo.lojavirtualapi2

import android.os.Bundle
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Cria o componente WebView (o navegador interno do App)
        val myWebView = WebView(this)
        setContentView(myWebView)

        // 2. IMPORTANTE: Ativa o JavaScript, pois nossas telas usam funções JS para buscar a API
        myWebView.settings.javaScriptEnabled = true
        myWebView.settings.domStorageEnabled = true // Permite armazenamento local se necessário

        // 3. Garante que os links clicados abram dentro do próprio app, e não no Chrome do celular
        myWebView.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
                return false // Deixa o WebView carregar a URL internamente
            }
        }

        // 4. Carrega o arquivo HTML de listagem que criamos na pasta assets
        myWebView.loadUrl("file:///android_asset/index.html")
    }
}
