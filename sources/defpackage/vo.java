package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class vo extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ vt1 b;
    public final /* synthetic */ to c;

    public vo(to toVar, int i, vt1 vt1Var) {
        this.c = toVar;
        this.a = i;
        this.b = vt1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        vt1 vt1Var = (vt1) ((ArrayList) ((es) this.c.o.h).i()).get(this.a - 1);
        vt1Var.b = vt1Var.f;
        vt1Var.f = null;
        vt1 vt1Var2 = this.b;
        vt1Var2.c = vt1Var2.e;
        vt1Var2.e = null;
        to toVar = this.c;
        boolean z = to.l0;
        toVar.q3(vt1Var2);
        this.c.q3(vt1Var);
        this.c.g3();
    }
}
