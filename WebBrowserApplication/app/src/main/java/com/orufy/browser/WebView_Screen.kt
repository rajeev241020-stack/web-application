package com.orufy.browser

import android.annotation.SuppressLint
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebViewScreen(
    url: String,
    onClose: () -> Unit
) {

    var webView by remember { mutableStateOf<WebView?>(null) }

    BackHandler {
        webView?.let {
            if (it.canGoBack()) {
                it.goBack()
            } else {
                onClose()
            }
        } ?: onClose()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Browser")
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            webView?.let {
                                if (it.canGoBack()) {
                                    it.goBack()
                                } else {
                                    onClose()
                                }
                            } ?: onClose()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            webView?.apply {
                                clearHistory()
                                clearCache(true)
                                destroy()
                            }
                            onClose()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->

        AndroidView(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),

            factory = { context ->
                WebView(context).apply {

                    webView = this

                    webViewClient = WebViewClient()

                    settings.javaScriptEnabled = true
                    settings.domStorageEnabled = true
                    settings.loadsImagesAutomatically = true
                    settings.useWideViewPort = true
                    settings.loadWithOverviewMode = true

                    loadUrl(url)
                }
            },

            update = { view ->
                if (view.url != url) {
                    view.loadUrl(url)
                }
            }
        )
    }
}