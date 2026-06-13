package defpackage;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class lu0 implements ip3, Cloneable {
    public static final lu0 c = new lu0();
    public List<mu0> a = Collections.emptyList();
    public List<mu0> b = Collections.emptyList();

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> extends hp3<T> {
        public hp3<T> a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ y71 d;
        public final /* synthetic */ rp3 e;

        public a(boolean z, boolean z2, y71 y71Var, rp3 rp3Var) {
            this.b = z;
            this.c = z2;
            this.d = y71Var;
            this.e = rp3Var;
        }

        @Override // defpackage.hp3
        public final T a(ln1 ln1Var) throws IOException {
            if (this.b) {
                ln1Var.n0();
                return null;
            }
            hp3<T> hp3VarF = this.a;
            if (hp3VarF == null) {
                hp3VarF = this.d.f(lu0.this, this.e);
                this.a = hp3VarF;
            }
            return hp3VarF.a(ln1Var);
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, T t) throws IOException {
            if (this.c) {
                rn1Var.R();
                return;
            }
            hp3<T> hp3VarF = this.a;
            if (hp3VarF == null) {
                hp3VarF = this.d.f(lu0.this, this.e);
                this.a = hp3VarF;
            }
            hp3VarF.b(rn1Var, t);
        }
    }

    @Override // defpackage.ip3
    public final <T> hp3<T> b(y71 y71Var, rp3<T> rp3Var) {
        Class<? super T> cls = rp3Var.a;
        boolean zD = d(cls);
        boolean z = zD || c(cls, true);
        boolean z2 = zD || c(cls, false);
        if (z || z2) {
            return new a(z2, z, y71Var, rp3Var);
        }
        return null;
    }

    public final boolean c(Class<?> cls, boolean z) {
        Iterator<mu0> it = (z ? this.a : this.b).iterator();
        while (it.hasNext()) {
            if (it.next().a()) {
                return true;
            }
        }
        return false;
    }

    public final Object clone() {
        try {
            return (lu0) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean d(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }
}
