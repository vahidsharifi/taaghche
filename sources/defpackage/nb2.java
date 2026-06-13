package defpackage;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class nb2 extends fp0 {
    public final fp0 b;
    public final float c;

    public nb2(@NonNull fp0 fp0Var, float f) {
        this.b = fp0Var;
        this.c = f;
    }

    @Override // defpackage.fp0
    public final boolean r() {
        return this.b.r();
    }

    @Override // defpackage.fp0
    public final void t(float f, float f2, float f3, @NonNull u93 u93Var) {
        this.b.t(f, f2 - this.c, f3, u93Var);
    }
}
