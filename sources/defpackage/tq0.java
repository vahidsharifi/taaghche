package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.animation.AlphaAnimation;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class tq0<Item> extends rq0 {
    public Context e;
    public LayoutInflater f;
    public uq0<Item> g;
    public oc<Item> h;
    public boolean i;
    public List<Item> j;
    public boolean k;

    public tq0(Context context, oc<Item> ocVar, uq0<Item> uq0Var, boolean z) {
        super(ocVar);
        this.k = false;
        this.e = context;
        this.h = ocVar;
        this.g = uq0Var;
        this.i = z;
        this.f = (LayoutInflater) context.getSystemService("layout_inflater");
        this.d = z;
    }

    @Override // defpackage.rq0
    public final boolean c() {
        if (!this.i) {
            this.g.a();
            return true;
        }
        List<Item> listB = this.g.b();
        this.j = listB;
        return (listB == null || listB.size() == 0) ? false : true;
    }

    public final void f() {
        if (this.k) {
            return;
        }
        zq0 zq0Var = (zq0) this;
        if (zq0Var.l.z) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(820L);
            zq0Var.l.k.startAnimation(alphaAnimation);
        }
        this.k = true;
    }
}
