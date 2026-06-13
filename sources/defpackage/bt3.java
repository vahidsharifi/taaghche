package defpackage;

import androidx.annotation.Nullable;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class bt3<K, A> extends ej<K, A> {
    public final A i;

    public bt3(ux1<A> ux1Var, @Nullable A a) {
        super(Collections.emptyList());
        j(ux1Var);
        this.i = a;
    }

    @Override // defpackage.ej
    public final float c() {
        return 1.0f;
    }

    @Override // defpackage.ej
    public final A f() {
        ux1<A> ux1Var = this.e;
        A a = this.i;
        return (A) ux1Var.a(a, a);
    }

    @Override // defpackage.ej
    public final A g(oo1<K> oo1Var, float f) {
        return f();
    }

    @Override // defpackage.ej
    public final void h() {
        if (this.e != null) {
            super.h();
        }
    }

    @Override // defpackage.ej
    public final void i(float f) {
        this.d = f;
    }
}
