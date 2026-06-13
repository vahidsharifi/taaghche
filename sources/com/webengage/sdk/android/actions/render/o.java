package com.webengage.sdk.android.actions.render;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.webkit.ConsoleMessage;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import com.google.android.exoplayer2.util.MimeTypes;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.utils.m.f;
import defpackage.p12;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class o {
    public WebView a;
    public String b;
    public String c;
    public String d;
    public g e;
    public WeakReference<Activity> f;
    private String g = "<!DOCTYPE html>\n<html>\n  <head>\n    <meta charset='UTF-8'>\n    <title>Full Page Modal In-App</title>\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n  </head>\n  <body style = \"background-color: transparent\">\n      <script type='text/javascript'>\n        \n        var webengage = {};\n\n        webengage.notification = {\n\t       \n         'x' : 1\n        \n        };\n\n        var instance = {\n\n          layoutId : WebEngage.getLayoutId(),\n\n previewJson : true ,          baseURL: \"";
    private String h = "\",\n\n\t        data : JSON.parse(WebEngage.getData()),\n\n\t        click : function (actionId,actionLink,isPrime) {\n\t           WebEngage.onClick(actionId,actionLink,isPrime);\n\t        },\n\n          close : function (){\n             WebEngage.onClose();\n          },\n\n          open : function(){\n             WebEngage.onOpen();\n          },\n\n          error : function(stackTrace){\n             WebEngage.onError(stackTrace);\n          }\n\n        };\n      </script>\n      <script type='text/javascript' src='";
    private String i = "js/notification-prepare.js'></script>\n      <script type='text/javascript'>\n       var notificationInstance = webengage.notification.prepare(instance);\n       notificationInstance.show();\n      </script>\n  </body>\n</html>\n";
    private String j;

    public class b extends WebChromeClient {
        private b() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            return super.onConsoleMessage(consoleMessage);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
        }
    }

    @TargetApi(11)
    public class c extends WebViewClient {
        private Context a;

        public c(Context context) {
            this.a = context.getApplicationContext();
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            StringBuilder sbA = p12.a("process gone: ");
            sbA.append(renderProcessGoneDetail.toString());
            Logger.e("Webview", sbA.toString());
            return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            return o.a(str, this.a);
        }
    }

    @TargetApi(21)
    public class d extends WebViewClient {
        private Context a;

        public d(Context context) {
            this.a = context.getApplicationContext();
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            StringBuilder sbA = p12.a("process gone: ");
            sbA.append(renderProcessGoneDetail.toString());
            Logger.e("Webview", sbA.toString());
            if (Build.VERSION.SDK_INT < 26) {
                return true;
            }
            g gVar = o.this.e;
            StringBuilder sbA2 = p12.a("WebView render process gone, crash: ");
            sbA2.append(renderProcessGoneDetail.didCrash());
            gVar.onError(sbA2.toString());
            return true;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return o.a(webResourceRequest.getUrl().toString(), this.a);
        }
    }

    public o(String str, String str2, String str3, g gVar, Activity activity, JSONObject jSONObject) {
        this.j = null;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = gVar;
        this.f = new WeakReference<>(activity);
        this.a = new WebView(activity);
        this.a.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.j = this.g + str + this.h + str + this.i;
    }

    public static WebResourceResponse a(String str, Context context) {
        String str2 = null;
        if (str.startsWith("data")) {
            return null;
        }
        if (str.endsWith("/favicon.ico")) {
            try {
                return new WebResourceResponse(MimeTypes.IMAGE_JPEG, null, null);
            } catch (Exception unused) {
                return null;
            }
        }
        com.webengage.sdk.android.utils.m.g gVarA = new f.b(str, com.webengage.sdk.android.utils.m.e.GET, context).a(6).a().a();
        if (!gVarA.n()) {
            gVarA.a();
            return null;
        }
        if (gVarA.j() != null && gVarA.j().get("content-type") != null) {
            str2 = gVarA.j().get("content-type").get(0);
        }
        return new WebResourceResponse(str2, "UTF-8", gVarA.h());
    }

    public WebView a() {
        WebView webView;
        WebViewClient dVar;
        this.a.getSettings().setJavaScriptEnabled(true);
        this.a.addJavascriptInterface(this.e, "WebEngage");
        if (Build.VERSION.SDK_INT < 21) {
            webView = this.a;
            dVar = new c(this.f.get().getApplicationContext());
        } else {
            webView = this.a;
            dVar = new d(this.f.get().getApplicationContext());
        }
        webView.setWebViewClient(dVar);
        this.a.setLayerType(1, null);
        this.a.setWebChromeClient(new b());
        this.a.loadDataWithBaseURL(this.b, this.j, this.c, this.d, null);
        this.a.setBackgroundColor(0);
        this.a.getSettings().setTextZoom(100);
        return this.a;
    }
}
