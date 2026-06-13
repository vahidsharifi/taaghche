package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableKt;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public final class cj2 extends pc0<Bitmap> {
    public final /* synthetic */ dj2 d;

    public cj2(dj2 dj2Var) {
        this.d = dj2Var;
    }

    @Override // defpackage.mj3
    public final void e(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (this.d.a.m().e instanceof uj2) {
            return;
        }
        dj2.a(this.d, bitmap);
        this.d.c();
        this.d.a.m().e().a();
    }

    @Override // defpackage.pc0, defpackage.mj3
    public final void g(Drawable drawable) {
        if (this.d.a.m().e instanceof uj2) {
            return;
        }
        Drawable drawable2 = ContextCompat.getDrawable(this.d.a.getBaseContext(), R.drawable.ic_audiobook_placeholder);
        dj2.a(this.d, drawable2 != null ? DrawableKt.toBitmap$default(drawable2, 0, 0, null, 7, null) : null);
        this.d.c();
        this.d.a.m().e().a();
    }

    @Override // defpackage.mj3
    public final void j(Drawable drawable) {
    }
}
