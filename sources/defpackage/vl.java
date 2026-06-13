package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class vl implements ix2<Bitmap, BitmapDrawable> {
    public final Resources a;

    public vl(@NonNull Resources resources) {
        this.a = resources;
    }

    @Override // defpackage.ix2
    @Nullable
    public final xw2<BitmapDrawable> a(@NonNull xw2<Bitmap> xw2Var, @NonNull sc2 sc2Var) {
        return dq1.b(this.a, xw2Var);
    }
}
