package androidx.core.provider;

import android.graphics.Typeface;
import androidx.core.provider.FontsContractCompat;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {
    public final /* synthetic */ FontsContractCompat.FontRequestCallback a;
    public final /* synthetic */ Typeface b;

    public a(FontsContractCompat.FontRequestCallback fontRequestCallback, Typeface typeface) {
        this.a = fontRequestCallback;
        this.b = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.onTypefaceRetrieved(this.b);
    }
}
