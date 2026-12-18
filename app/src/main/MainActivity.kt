
package in.mimt.facultyportal

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.Toast
import android.graphics.Color
import android.view.Gravity

class MainActivity : Activity() {

    private lateinit var webView: WebView
    private lateinit var rootLayout: FrameLayout
    private var splashView: ImageView? = null
    private var fileCallback: ValueCallback<Array<Uri>>? = null

    private val fileRequestCode = 1001

    companion object {
        private const val PORTAL_URL =
            "https://newlovestatus2018-cpu.github.io/MIMT-FACULTY-PORTAL2026-27/"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            rootLayout = FrameLayout(this)

            webView = WebView(this)

            rootLayout.addView(
                webView,
                FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.MATCH_PARENT
                )
            )

            val splash = ImageView(this).apply {
                setImageResource(R.drawable.mimt_splash_logo)
                scaleType = ImageView.ScaleType.FIT_CENTER
                setBackgroundColor(Color.rgb(12, 28, 62))
                setPadding(32, 64, 32, 64)
            }

            splashView = splash

            rootLayout.addView(
                splash,
                FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    Gravity.CENTER
                )
            )

            setContentView(rootLayout)

            webView.settings.javaScriptEnabled = true
            webView.settings.domStorageEnabled = true
            webView.settings.allowFileAccess = true
            webView.settings.mediaPlaybackRequiresUserGesture = true

            webView.webViewClient = object : WebViewClient() {

                override fun onPageFinished(view: WebView?, url: String?) {
                    super.onPageFinished(view, url)
                    splashView?.let {
                        rootLayout.removeView(it)
                    }
                    splashView = null
                }

                override fun shouldOverrideUrlLoading(
                    view: WebView?,
                    request: WebResourceRequest?
                ): Boolean {
                    val url = request?.url?.toString() ?: return false

                    return !(url.startsWith("https://") ||
                             url.startsWith("http://"))
                }
            }

            webView.webChromeClient = object : WebChromeClient() {

                override fun onShowFileChooser(
                    webView: WebView?,
                    filePathCallback: ValueCallback<Array<Uri>>?,
                    fileChooserParams: FileChooserParams?
                ): Boolean {

                    fileCallback?.onReceiveValue(null)
                    fileCallback = filePathCallback

                    val chooserIntent =
                        fileChooserParams?.createIntent()
                            ?: Intent(Intent.ACTION_GET_CONTENT).apply {
                                addCategory(Intent.CATEGORY_OPENABLE)
                                type = "*/*"
                            }

                    return try {
                        startActivityForResult(
                            chooserIntent,
                            fileRequestCode
                        )
                        true
                    } catch (e: Exception) {
                        fileCallback?.onReceiveValue(null)
                        fileCallback = null

                        Toast.makeText(
                            this@MainActivity,
                            "File picker open nahi hua",
                            Toast.LENGTH_SHORT
                        ).show()

                        false
                    }
                }
            }

            if (savedInstanceState == null) {
                webView.loadUrl(PORTAL_URL)
            } else {
                webView.restoreState(savedInstanceState)
            }

        } catch (e: Exception) {
            Toast.makeText(
                this,
                "App error: ${e.message}",
                Toast.LENGTH_LONG
            ).show()
            finish()
        }
    }

    @Deprecated("Deprecated Android API")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == fileRequestCode) {
            val result =
                if (resultCode == Activity.RESULT_OK) {
                    WebChromeClient.FileChooserParams.parseResult(
                        resultCode,
                        data
                    )
                } else {
                    null
                }

            fileCallback?.onReceiveValue(result)
            fileCallback = null
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        if (::webView.isInitialized) {
            webView.saveState(outState)
        }
        super.onSaveInstanceState(outState)
    }

    @Deprecated("Deprecated Android API")
    override fun onBackPressed() {
        if (::webView.isInitialized && webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }

    override fun onDestroy() {
        if (::webView.isInitialized) {
            webView.destroy()
        }
        super.onDestroy()
    }
}
