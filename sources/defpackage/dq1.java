package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class dq1 implements xw2<BitmapDrawable>, ki1 {
    public final Resources a;
    public final xw2<Bitmap> b;

    public dq1(@NonNull Resources resources, @NonNull xw2<Bitmap> xw2Var) {
        jk2.f(resources);
        this.a = resources;
        jk2.f(xw2Var);
        this.b = xw2Var;
    }

    @Nullable
    public static xw2<BitmapDrawable> b(@NonNull Resources resources, @Nullable xw2<Bitmap> xw2Var) {
        if (xw2Var == null) {
            return null;
        }
        return new dq1(resources, xw2Var);
    }

    @Override // defpackage.ki1
    public final void a() {
        xw2<Bitmap> xw2Var = this.b;
        if (xw2Var instanceof ki1) {
            ((ki1) xw2Var).a();
        }
    }

    @Override // defpackage.xw2
    @NonNull
    public final Class<BitmapDrawable> c() {
        return BitmapDrawable.class;
    }

    @Override // defpackage.xw2
    @NonNull
    public final BitmapDrawable get() {
        return new BitmapDrawable(this.a, this.b.get());
    }

    @Override // defpackage.xw2
    public final int getSize() {
        return this.b.getSize();
    }

    @Override // defpackage.xw2
    public final void recycle() {
        this.b.recycle();
    }
}
