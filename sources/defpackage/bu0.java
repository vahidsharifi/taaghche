package defpackage;

import androidx.lifecycle.Observer;

/* JADX INFO: loaded from: classes3.dex */
public final class bu0<T> implements Observer<ht0<? extends T>> {
    public final y31<T, jq3> a;

    /* JADX WARN: Multi-variable type inference failed */
    public bu0(y31<? super T, jq3> y31Var) {
        this.a = y31Var;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        T t;
        ht0 ht0Var = (ht0) obj;
        if (ht0Var != null) {
            if (ht0Var.b) {
                t = null;
            } else {
                ht0Var.b = true;
                t = ht0Var.a;
            }
            if (t != null) {
                this.a.invoke(t);
            }
        }
    }
}
