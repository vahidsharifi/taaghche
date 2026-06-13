package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class wg1 {
    public static final Object e = new Object();
    public final Context a;
    public String b;

    @Nullable
    public vg1 c;
    public final Map<String, mx1> d;

    public wg1(Drawable.Callback callback, String str, vg1 vg1Var, Map<String, mx1> map) {
        this.b = str;
        if (!TextUtils.isEmpty(str)) {
            if (this.b.charAt(r4.length() - 1) != '/') {
                this.b = b7.a(new StringBuilder(), this.b, '/');
            }
        }
        if (callback instanceof View) {
            this.a = ((View) callback).getContext();
            this.d = map;
            this.c = vg1Var;
        } else {
            tv1.b("LottieDrawable must be inside of a view for images to work.");
            this.d = new HashMap();
            this.a = null;
        }
    }

    public final Bitmap a(String str, @Nullable Bitmap bitmap) {
        synchronized (e) {
            this.d.get(str).d = bitmap;
        }
        return bitmap;
    }
}
