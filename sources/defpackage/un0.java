package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.a;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class un0 implements yn3<Drawable> {
    public final yn3<Bitmap> b;
    public final boolean c;

    public un0(yn3<Bitmap> yn3Var, boolean z) {
        this.b = yn3Var;
        this.c = z;
    }

    @Override // defpackage.yn3
    @NonNull
    public final xw2<Drawable> a(@NonNull Context context, @NonNull xw2<Drawable> xw2Var, int i, int i2) {
        yl ylVar = a.b(context).a;
        Drawable drawable = xw2Var.get();
        xw2<Bitmap> xw2VarA = tn0.a(ylVar, drawable, i, i2);
        if (xw2VarA != null) {
            xw2<Bitmap> xw2VarA2 = this.b.a(context, xw2VarA, i, i2);
            if (!xw2VarA2.equals(xw2VarA)) {
                return dq1.b(context.getResources(), xw2VarA2);
            }
            xw2VarA2.recycle();
            return xw2Var;
        }
        if (!this.c) {
            return xw2Var;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // defpackage.fo1
    public final void b(@NonNull MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    @Override // defpackage.fo1
    public final boolean equals(Object obj) {
        if (obj instanceof un0) {
            return this.b.equals(((un0) obj).b);
        }
        return false;
    }

    @Override // defpackage.fo1
    public final int hashCode() {
        return this.b.hashCode();
    }
}
