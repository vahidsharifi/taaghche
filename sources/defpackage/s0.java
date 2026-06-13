package defpackage;

import androidx.core.widget.NestedScrollView;
import defpackage.dg1;
import ir.mservices.presentation.SwitchButton;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s0 implements NestedScrollView.OnScrollChangeListener, SwitchButton.c, dg1.d {
    public final /* synthetic */ Object a;

    public /* synthetic */ s0(Object obj) {
        this.a = obj;
    }

    @Override // ir.mservices.presentation.SwitchButton.c
    public final void a(boolean z) {
        es1 es1Var = (es1) this.a;
        int i = es1Var.Q;
        if (i == 2 || i == 9) {
            es1Var.p0 = z;
            es1Var.v0.a.edit().putInt("PREFS_LIBRARY_DOWNLOAD_FILTER", z ? 1 : 0).apply();
            es1Var.o3();
        }
    }

    @Override // dg1.d
    public final void c(int i) {
        ((om) this.a).c(i);
    }

    @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
    public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        v0 v0Var = (v0) this.a;
        v0Var.A = v0Var.s.nested.getScrollY();
        v0Var.s.imageCapture.setVisibility(4);
        v0Var.D = false;
    }
}
