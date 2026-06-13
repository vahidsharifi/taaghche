package defpackage;

import android.os.Message;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ProgressBar;
import ir.taaghche.register.databinding.FragmentRegisterWebviewBinding;
import ir.taaghche.register.webView.RegisterWebViewFragment;

/* JADX INFO: loaded from: classes3.dex */
public final class rt2 extends WebChromeClient {
    public final /* synthetic */ RegisterWebViewFragment a;

    public rt2(RegisterWebViewFragment registerWebViewFragment) {
        this.a = registerWebViewFragment;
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
        FragmentRegisterWebviewBinding fragmentRegisterWebviewBinding = this.a.r;
        if (fragmentRegisterWebviewBinding == null) {
            kb.m("binding");
            throw null;
        }
        fragmentRegisterWebviewBinding.progressBar.setProgress(i);
        FragmentRegisterWebviewBinding fragmentRegisterWebviewBinding2 = this.a.r;
        if (fragmentRegisterWebviewBinding2 == null) {
            kb.m("binding");
            throw null;
        }
        ProgressBar progressBar = fragmentRegisterWebviewBinding2.progressBar;
        kb.e(progressBar, "binding.progressBar");
        FragmentRegisterWebviewBinding fragmentRegisterWebviewBinding3 = this.a.r;
        if (fragmentRegisterWebviewBinding3 != null) {
            progressBar.setVisibility(fragmentRegisterWebviewBinding3.progressBar.getProgress() != 100 ? 0 : 8);
        } else {
            kb.m("binding");
            throw null;
        }
    }
}
