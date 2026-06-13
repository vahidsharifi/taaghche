package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.widget.Toast;
import androidx.browser.R;
import androidx.browser.browseractions.BrowserActionsFallbackMenuUi;

/* JADX INFO: loaded from: classes.dex */
public final class cs implements Runnable {
    public final /* synthetic */ BrowserActionsFallbackMenuUi a;

    public cs(BrowserActionsFallbackMenuUi browserActionsFallbackMenuUi) {
        this.a = browserActionsFallbackMenuUi;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((ClipboardManager) this.a.a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("url", this.a.b.toString()));
        Toast.makeText(this.a.a, this.a.a.getString(R.string.copy_toast_msg), 0).show();
    }
}
