package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class zg1 extends gj {

    @Nullable
    public ej<ColorFilter, ColorFilter> A;
    public final ap1 x;
    public final Rect y;
    public final Rect z;

    public zg1(kx1 kx1Var, hp1 hp1Var) {
        super(kx1Var, hp1Var);
        this.x = new ap1(3);
        this.y = new Rect();
        this.z = new Rect();
    }

    @Override // defpackage.gj, defpackage.ao0
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        super.c(rectF, matrix, z);
        if (r() != null) {
            rectF.set(0.0f, 0.0f, ys3.c() * r3.getWidth(), ys3.c() * r3.getHeight());
            this.m.mapRect(rectF);
        }
    }

    @Override // defpackage.gj, defpackage.io1
    public final <T> void e(T t, @Nullable ux1<T> ux1Var) {
        super.e(t, ux1Var);
        if (t == px1.C) {
            if (ux1Var == null) {
                this.A = null;
            } else {
                this.A = new bt3(ux1Var, null);
            }
        }
    }

    @Override // defpackage.gj
    public final void j(@NonNull Canvas canvas, Matrix matrix, int i) {
        Bitmap bitmapR = r();
        if (bitmapR == null || bitmapR.isRecycled()) {
            return;
        }
        float fC = ys3.c();
        this.x.setAlpha(i);
        ej<ColorFilter, ColorFilter> ejVar = this.A;
        if (ejVar != null) {
            this.x.setColorFilter(ejVar.f());
        }
        canvas.save();
        canvas.concat(matrix);
        this.y.set(0, 0, bitmapR.getWidth(), bitmapR.getHeight());
        this.z.set(0, 0, (int) (bitmapR.getWidth() * fC), (int) (bitmapR.getHeight() * fC));
        canvas.drawBitmap(bitmapR, this.y, this.z, this.x);
        canvas.restore();
    }

    @Nullable
    public final Bitmap r() {
        wg1 wg1Var;
        mx1 mx1Var;
        String str = this.o.g;
        kx1 kx1Var = this.n;
        if (kx1Var.getCallback() == null) {
            wg1Var = null;
        } else {
            wg1 wg1Var2 = kx1Var.j;
            if (wg1Var2 != null) {
                Drawable.Callback callback = kx1Var.getCallback();
                Context context = (callback != null && (callback instanceof View)) ? ((View) callback).getContext() : null;
                if (!((context == null && wg1Var2.a == null) || wg1Var2.a.equals(context))) {
                    kx1Var.j = null;
                }
            }
            if (kx1Var.j == null) {
                kx1Var.j = new wg1(kx1Var.getCallback(), kx1Var.k, kx1Var.l, kx1Var.b.d);
            }
            wg1Var = kx1Var.j;
        }
        if (wg1Var == null || (mx1Var = wg1Var.d.get(str)) == null) {
            return null;
        }
        Bitmap bitmap = mx1Var.d;
        if (bitmap != null) {
            return bitmap;
        }
        vg1 vg1Var = wg1Var.c;
        if (vg1Var != null) {
            Bitmap bitmapA = vg1Var.a();
            if (bitmapA == null) {
                return bitmapA;
            }
            wg1Var.a(str, bitmapA);
            return bitmapA;
        }
        String str2 = mx1Var.c;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (str2.startsWith("data:") && str2.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(str2.substring(str2.indexOf(44) + 1), 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                wg1Var.a(str, bitmapDecodeByteArray);
                return bitmapDecodeByteArray;
            } catch (IllegalArgumentException unused) {
                tv1.c("data URL did not have correct base64 format.");
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(wg1Var.b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            Bitmap bitmapF = ys3.f(BitmapFactory.decodeStream(wg1Var.a.getAssets().open(wg1Var.b + str2), null, options), mx1Var.a, mx1Var.b);
            wg1Var.a(str, bitmapF);
            return bitmapF;
        } catch (IOException unused2) {
            tv1.c("Unable to open asset.");
            return null;
        }
    }
}
