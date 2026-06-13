package defpackage;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class wo3<T> extends hp3<T> {
    public final nn1<T> a;
    public final gn1<T> b;
    public final y71 c;
    public final rp3<T> d;
    public final ip3 e;
    public final wo3<T>.a f = new a();
    public hp3<T> g;

    public final class a implements mn1 {
        public a() {
        }

        public final hn1 a(Object obj) {
            y71 y71Var = wo3.this.c;
            y71Var.getClass();
            if (obj == null) {
                return in1.a;
            }
            Class<?> cls = obj.getClass();
            pn1 pn1Var = new pn1();
            y71Var.k(obj, cls, pn1Var);
            return pn1Var.h0();
        }
    }

    public static final class b implements ip3 {
        public final rp3<?> a;
        public final boolean b;
        public final Class<?> c;
        public final nn1<?> d;
        public final gn1<?> e;

        public b(Object obj, rp3 rp3Var, boolean z) {
            nn1<?> nn1Var = obj instanceof nn1 ? (nn1) obj : null;
            this.d = nn1Var;
            gn1<?> gn1Var = obj instanceof gn1 ? (gn1) obj : null;
            this.e = gn1Var;
            ky0.b((nn1Var == null && gn1Var == null) ? false : true);
            this.a = rp3Var;
            this.b = z;
            this.c = null;
        }

        @Override // defpackage.ip3
        public final <T> hp3<T> b(y71 y71Var, rp3<T> rp3Var) {
            rp3<?> rp3Var2 = this.a;
            if (rp3Var2 != null ? rp3Var2.equals(rp3Var) || (this.b && this.a.b == rp3Var.a) : this.c.isAssignableFrom(rp3Var.a)) {
                return new wo3(this.d, this.e, y71Var, rp3Var, this);
            }
            return null;
        }
    }

    public wo3(nn1<T> nn1Var, gn1<T> gn1Var, y71 y71Var, rp3<T> rp3Var, ip3 ip3Var) {
        this.a = nn1Var;
        this.b = gn1Var;
        this.c = y71Var;
        this.d = rp3Var;
        this.e = ip3Var;
    }

    @Override // defpackage.hp3
    public final T a(ln1 ln1Var) {
        boolean z;
        hn1 hn1VarA;
        if (this.b == null) {
            hp3<T> hp3VarF = this.g;
            if (hp3VarF == null) {
                hp3VarF = this.c.f(this.e, this.d);
                this.g = hp3VarF;
            }
            return hp3VarF.a(ln1Var);
        }
        try {
            try {
                ln1Var.i0();
                z = false;
            } catch (EOFException e) {
                e = e;
                z = true;
            }
            try {
                hn1VarA = kp3.X.a(ln1Var);
            } catch (EOFException e2) {
                e = e2;
                if (!z) {
                    throw new JsonSyntaxException(e);
                }
                hn1VarA = in1.a;
            }
            if (hn1VarA instanceof in1) {
                return null;
            }
            gn1<T> gn1Var = this.b;
            Type type = this.d.b;
            return (T) gn1Var.a(hn1VarA);
        } catch (MalformedJsonException e3) {
            throw new JsonSyntaxException(e3);
        } catch (IOException e4) {
            throw new JsonIOException(e4);
        } catch (NumberFormatException e5) {
            throw new JsonSyntaxException(e5);
        }
    }

    @Override // defpackage.hp3
    public final void b(rn1 rn1Var, T t) throws IOException {
        nn1<T> nn1Var = this.a;
        if (nn1Var != null) {
            if (t == null) {
                rn1Var.R();
                return;
            } else {
                ug1.l(nn1Var.serialize(t, this.d.b, this.f), rn1Var);
                return;
            }
        }
        hp3<T> hp3VarF = this.g;
        if (hp3VarF == null) {
            hp3VarF = this.c.f(this.e, this.d);
            this.g = hp3VarF;
        }
        hp3VarF.b(rn1Var, t);
    }
}
