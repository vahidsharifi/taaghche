package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.a;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class j61 implements yn3<f61> {
    public final yn3<Bitmap> b;

    public j61(yn3<Bitmap> yn3Var) {
        jk2.f(yn3Var);
        this.b = yn3Var;
    }

    @Override // defpackage.yn3
    @NonNull
    public final xw2<f61> a(@NonNull Context context, @NonNull xw2<f61> xw2Var, int i, int i2) {
        f61 f61Var = xw2Var.get();
        xw2<Bitmap> amVar = new am(f61Var.b(), a.b(context).a);
        xw2<Bitmap> xw2VarA = this.b.a(context, amVar, i, i2);
        if (!amVar.equals(xw2VarA)) {
            amVar.recycle();
        }
        Bitmap bitmap = xw2VarA.get();
        f61Var.a.a.c(this.b, bitmap);
        return xw2Var;
    }

    @Override // defpackage.fo1
    public final void b(@NonNull MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    @Override // defpackage.fo1
    public final boolean equals(Object obj) {
        if (obj instanceof j61) {
            return this.b.equals(((j61) obj).b);
        }
        return false;
    }

    @Override // defpackage.fo1
    public final int hashCode() {
        return this.b.hashCode();
    }
}
