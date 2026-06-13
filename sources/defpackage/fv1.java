package defpackage;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import defpackage.ax0;
import defpackage.ye3;

/* JADX INFO: loaded from: classes.dex */
public final class fv1<Z> implements xw2<Z>, ax0.d {
    public static final Pools.Pool<fv1<?>> e = (ax0.c) ax0.a(20, new a());
    public final ye3.a a = new ye3.a();
    public xw2<Z> b;
    public boolean c;
    public boolean d;

    public class a implements ax0.b<fv1<?>> {
        @Override // ax0.b
        public final fv1<?> a() {
            return new fv1<>();
        }
    }

    @NonNull
    public static <Z> fv1<Z> a(xw2<Z> xw2Var) {
        fv1<Z> fv1Var = (fv1) e.acquire();
        jk2.f(fv1Var);
        fv1Var.d = false;
        fv1Var.c = true;
        fv1Var.b = xw2Var;
        return fv1Var;
    }

    @Override // ax0.d
    @NonNull
    public final ye3 b() {
        return this.a;
    }

    @Override // defpackage.xw2
    @NonNull
    public final Class<Z> c() {
        return this.b.c();
    }

    public final synchronized void d() {
        this.a.a();
        if (!this.c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.c = false;
        if (this.d) {
            recycle();
        }
    }

    @Override // defpackage.xw2
    @NonNull
    public final Z get() {
        return this.b.get();
    }

    @Override // defpackage.xw2
    public final int getSize() {
        return this.b.getSize();
    }

    @Override // defpackage.xw2
    public final synchronized void recycle() {
        this.a.a();
        this.d = true;
        if (!this.c) {
            this.b.recycle();
            this.b = null;
            e.release(this);
        }
    }
}
