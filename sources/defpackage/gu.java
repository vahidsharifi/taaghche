package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class gu implements tn1, Serializable {
    public transient tn1 a;
    public final Object b;
    public final Class c;
    public final String d;
    public final String e;
    public final boolean f;

    public static class a implements Serializable {
        public static final a a = new a();

        private Object readResolve() {
            return a;
        }
    }

    public gu(Object obj, Class cls, String str, String str2, boolean z) {
        this.b = obj;
        this.c = cls;
        this.d = str;
        this.e = str2;
        this.f = z;
    }

    public final tn1 a() {
        tn1 tn1Var = this.a;
        if (tn1Var != null) {
            return tn1Var;
        }
        tn1 tn1VarB = b();
        this.a = tn1VarB;
        return tn1VarB;
    }

    public abstract tn1 b();

    public final vn1 c() {
        Class cls = this.c;
        if (cls == null) {
            return null;
        }
        if (!this.f) {
            return at2.a(cls);
        }
        at2.a.getClass();
        return new vd2(cls);
    }
}
