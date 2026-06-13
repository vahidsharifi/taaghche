package defpackage;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class lq3 implements bx2<Drawable, Drawable> {
    @Override // defpackage.bx2
    public final /* bridge */ /* synthetic */ boolean a(@NonNull Drawable drawable, @NonNull sc2 sc2Var) {
        return true;
    }

    @Override // defpackage.bx2
    @Nullable
    public final xw2<Drawable> b(@NonNull Drawable drawable, int i, int i2, @NonNull sc2 sc2Var) {
        Drawable drawable2 = drawable;
        if (drawable2 != null) {
            return new u92(drawable2);
        }
        return null;
    }
}
