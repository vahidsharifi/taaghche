package defpackage;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public final class ux1<T> {
    public final lx1<T> a = new lx1<>();

    @Nullable
    public T b;

    public ux1(@Nullable T t) {
        this.b = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final Object a(Object obj, Object obj2) {
        lx1<T> lx1Var = this.a;
        lx1Var.a = obj;
        lx1Var.b = obj2;
        return this.b;
    }
}
