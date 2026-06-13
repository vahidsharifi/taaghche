package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class ug<T> extends it0<T> {
    public final T a;
    public final uk2 b;

    /* JADX WARN: Multi-variable type inference failed */
    public ug(Object obj, uk2 uk2Var) {
        if (obj == 0) {
            throw new NullPointerException("Null payload");
        }
        this.a = obj;
        if (uk2Var == null) {
            throw new NullPointerException("Null priority");
        }
        this.b = uk2Var;
    }

    @Override // defpackage.it0
    @Nullable
    public final Integer a() {
        return null;
    }

    @Override // defpackage.it0
    public final T b() {
        return this.a;
    }

    @Override // defpackage.it0
    public final uk2 c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof it0)) {
            return false;
        }
        it0 it0Var = (it0) obj;
        return it0Var.a() == null && this.a.equals(it0Var.b()) && this.b.equals(it0Var.c());
    }

    public final int hashCode() {
        return this.b.hashCode() ^ (((-721379959) ^ this.a.hashCode()) * 1000003);
    }

    public final String toString() {
        return "Event{code=" + ((Object) null) + ", payload=" + this.a + ", priority=" + this.b + "}";
    }
}
