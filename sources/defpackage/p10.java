package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class p10 extends pc0<Bitmap> {
    public final /* synthetic */ q10 d;

    public p10(q10 q10Var) {
        this.d = q10Var;
    }

    @Override // defpackage.mj3
    public final void e(@NonNull Object obj) {
        this.d.i.imgCheckInPrize.setImageBitmap((Bitmap) obj);
    }

    @Override // defpackage.pc0, defpackage.mj3
    public final void g(@Nullable Drawable drawable) {
        q10 q10Var = this.d;
        q10Var.i.imgCheckInPrize.setImageDrawable(ContextCompat.getDrawable(q10Var.a, R.drawable.gift));
    }

    @Override // defpackage.mj3
    public final void j(@Nullable Drawable drawable) {
    }
}
