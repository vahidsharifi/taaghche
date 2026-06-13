package defpackage;

import android.view.animation.Animation;
import defpackage.zd2;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class ic3 implements Animation.AnimationListener {
    public final /* synthetic */ yd2 a = null;
    public final /* synthetic */ kc3 b;

    public ic3(kc3 kc3Var) {
        this.b = kc3Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        kc3 kc3Var = this.b;
        yd2 yd2Var = this.a;
        kc3Var.a = 0.0f;
        kc3Var.e = false;
        kc3Var.i = false;
        kc3Var.c();
        if (kc3Var.f) {
            be2 be2Var = kc3Var.d;
            if (be2Var != null) {
                if (yd2Var != null) {
                    ((zd2.d) be2Var).c();
                    return;
                }
                zd2.d dVar = (zd2.d) be2Var;
                dVar.d(true);
                l8 l8Var = zd2.this.c;
                if (l8Var != null) {
                    ((EpubReaderActivity.l) l8Var).a();
                    ((EpubReaderActivity.l) zd2.this.c).b();
                    return;
                }
                return;
            }
            return;
        }
        be2 be2Var2 = kc3Var.d;
        if (be2Var2 != null) {
            if (yd2Var != null) {
                ((zd2.d) be2Var2).c();
                return;
            }
            zd2.d dVar2 = (zd2.d) be2Var2;
            dVar2.d(false);
            l8 l8Var2 = zd2.this.c;
            if (l8Var2 != null) {
                ((EpubReaderActivity.l) l8Var2).a();
                ((EpubReaderActivity.l) zd2.this.c).b();
            }
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
