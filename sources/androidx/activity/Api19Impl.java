package androidx.activity;

import android.view.View;
import androidx.annotation.RequiresApi;
import com.google.android.gms.analytics.ecommerce.Promotion;
import defpackage.kb;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(19)
public final class Api19Impl {
    public static final Api19Impl INSTANCE = new Api19Impl();

    private Api19Impl() {
    }

    public final boolean isAttachedToWindow(View view) {
        kb.f(view, Promotion.ACTION_VIEW);
        return view.isAttachedToWindow();
    }
}
