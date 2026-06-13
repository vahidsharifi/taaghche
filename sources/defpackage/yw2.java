package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class yw2 implements bx2<Uri, Bitmap> {
    public final dx2 a;
    public final yl b;

    public yw2(dx2 dx2Var, yl ylVar) {
        this.a = dx2Var;
        this.b = ylVar;
    }

    @Override // defpackage.bx2
    public final boolean a(@NonNull Uri uri, @NonNull sc2 sc2Var) {
        return "android.resource".equals(uri.getScheme());
    }

    @Override // defpackage.bx2
    @Nullable
    public final xw2<Bitmap> b(@NonNull Uri uri, int i, int i2, @NonNull sc2 sc2Var) {
        xw2<Drawable> xw2VarB = this.a.b(uri, i, i2, sc2Var);
        if (xw2VarB == null) {
            return null;
        }
        return tn0.a(this.b, (Drawable) ((sn0) xw2VarB).get(), i, i2);
    }
}
