package defpackage;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class wx1 implements yl {
    public static final Bitmap.Config f = Bitmap.Config.ARGB_8888;
    public final yx1 a;
    public final Set<Bitmap.Config> b;
    public final a c;
    public long d;
    public long e;

    public static final class a {
    }

    public wx1(long j) {
        int i = Build.VERSION.SDK_INT;
        yx1 ec3Var = i >= 19 ? new ec3() : new ee();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        if (i >= 19) {
            hashSet.add(null);
        }
        if (i >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        Set<Bitmap.Config> setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.d = j;
        this.a = ec3Var;
        this.b = setUnmodifiableSet;
        this.c = new a();
    }

    @Override // defpackage.yl
    public final synchronized void a(Bitmap bitmap) {
        if (bitmap == null) {
            throw new NullPointerException("Bitmap must not be null");
        }
        if (bitmap.isRecycled()) {
            throw new IllegalStateException("Cannot pool recycled bitmap");
        }
        if (bitmap.isMutable() && this.a.e(bitmap) <= this.d && this.b.contains(bitmap.getConfig())) {
            int iE = this.a.e(bitmap);
            this.a.a(bitmap);
            this.c.getClass();
            this.e += (long) iE;
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.a.f(bitmap);
            }
            f();
            h(this.d);
            return;
        }
        if (Log.isLoggable("LruBitmapPool", 2)) {
            this.a.f(bitmap);
            bitmap.isMutable();
            this.b.contains(bitmap.getConfig());
        }
        bitmap.recycle();
    }

    @Override // defpackage.yl
    @NonNull
    public final Bitmap b(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapG = g(i, i2, config);
        if (bitmapG != null) {
            bitmapG.eraseColor(0);
            return bitmapG;
        }
        if (config == null) {
            config = f;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // defpackage.yl
    @SuppressLint({"InlinedApi"})
    public final void c(int i) {
        if (i >= 40 || (Build.VERSION.SDK_INT >= 23 && i >= 20)) {
            h(0L);
        } else if (i >= 20 || i == 15) {
            h(this.d / 2);
        }
    }

    @Override // defpackage.yl
    public final void d() {
        h(0L);
    }

    @Override // defpackage.yl
    @NonNull
    public final Bitmap e(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapG = g(i, i2, config);
        if (bitmapG != null) {
            return bitmapG;
        }
        if (config == null) {
            config = f;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    public final void f() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            l2.c(this.a);
        }
    }

    @Nullable
    public final synchronized Bitmap g(int i, int i2, @Nullable Bitmap.Config config) {
        Bitmap bitmapB;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
        bitmapB = this.a.b(i, i2, config != null ? config : f);
        if (bitmapB != null) {
            this.e -= (long) this.a.e(bitmapB);
            this.c.getClass();
            bitmapB.setHasAlpha(true);
            if (i3 >= 19) {
                bitmapB.setPremultiplied(true);
            }
        } else if (Log.isLoggable("LruBitmapPool", 3)) {
            this.a.d(i, i2, config);
        }
        if (Log.isLoggable("LruBitmapPool", 2)) {
            this.a.d(i, i2, config);
        }
        f();
        return bitmapB;
    }

    public final synchronized void h(long j) {
        while (this.e > j) {
            Bitmap bitmapC = this.a.c();
            if (bitmapC == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    l2.c(this.a);
                }
                this.e = 0L;
                return;
            } else {
                this.c.getClass();
                this.e -= (long) this.a.e(bitmapC);
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    this.a.f(bitmapC);
                }
                f();
                bitmapC.recycle();
            }
        }
    }
}
