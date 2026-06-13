package defpackage;

import android.os.Message;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ProgressBar;
import ir.mservices.mybook.databinding.FragmentWebviewAnalyticBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class ew3 extends WebChromeClient {
    public final /* synthetic */ cw3 a;

    public ew3(cw3 cw3Var) {
        this.a = cw3Var;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        kb.c(message);
        Object obj = message.obj;
        kb.d(obj, "null cannot be cast to non-null type android.webkit.WebView.WebViewTransport");
        ((WebView.WebViewTransport) obj).setWebView(webView);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding = this.a.y;
        if (fragmentWebviewAnalyticBinding == null) {
            kb.m("binding");
            throw null;
        }
        fragmentWebviewAnalyticBinding.progressBar.setProgress(i);
        FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding2 = this.a.y;
        if (fragmentWebviewAnalyticBinding2 == null) {
            kb.m("binding");
            throw null;
        }
        ProgressBar progressBar = fragmentWebviewAnalyticBinding2.progressBar;
        kb.e(progressBar, "binding.progressBar");
        FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding3 = this.a.y;
        if (fragmentWebviewAnalyticBinding3 != null) {
            progressBar.setVisibility(fragmentWebviewAnalyticBinding3.progressBar.getProgress() != 100 ? 0 : 8);
        } else {
            kb.m("binding");
            throw null;
        }
    }
}
