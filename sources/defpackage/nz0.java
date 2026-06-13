package defpackage;

import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.d;

/* JADX INFO: loaded from: classes2.dex */
public final class nz0 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ d a;

    public nz0(d dVar) {
        this.a = dVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        d dVar = this.a;
        float rotation = dVar.w.getRotation();
        if (dVar.p == rotation) {
            return true;
        }
        dVar.p = rotation;
        dVar.u();
        return true;
    }
}
