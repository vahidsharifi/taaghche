package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class m61 implements bx2<e61, Bitmap> {
    public final yl a;

    public m61(yl ylVar) {
        this.a = ylVar;
    }

    @Override // defpackage.bx2
    public final /* bridge */ /* synthetic */ boolean a(@NonNull e61 e61Var, @NonNull sc2 sc2Var) {
        return true;
    }

    @Override // defpackage.bx2
    public final xw2<Bitmap> b(@NonNull e61 e61Var, int i, int i2, @NonNull sc2 sc2Var) {
        return am.b(e61Var.a(), this.a);
    }
}
