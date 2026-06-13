package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class ul implements ex2<BitmapDrawable> {
    public final yl a;
    public final ex2<Bitmap> b;

    public ul(yl ylVar, ex2<Bitmap> ex2Var) {
        this.a = ylVar;
        this.b = ex2Var;
    }

    @Override // defpackage.lq0
    public final boolean b(@NonNull Object obj, @NonNull File file, @NonNull sc2 sc2Var) {
        return this.b.b((Bitmap) new am(((BitmapDrawable) ((xw2) obj).get()).getBitmap(), this.a), file, sc2Var);
    }

    @Override // defpackage.ex2
    @NonNull
    public final iq0 d(@NonNull sc2 sc2Var) {
        return this.b.d(sc2Var);
    }
}
