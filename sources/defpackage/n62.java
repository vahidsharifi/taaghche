package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n62 extends pc0<Bitmap> {
    public abstract void b();

    public abstract void c(Bitmap bitmap);

    @Override // defpackage.mj3
    public final void e(@NonNull Object obj) {
        c((Bitmap) obj);
    }

    @Override // defpackage.pc0, defpackage.mj3
    public final void g(@Nullable Drawable drawable) {
        b();
    }

    @Override // defpackage.mj3
    public final void j(@Nullable Drawable drawable) {
    }
}
