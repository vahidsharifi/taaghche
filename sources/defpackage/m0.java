package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements Serializable {
    public final String a;
    public final String b;

    public static class a implements Serializable {
        public final String a;
        public final String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        private Object readResolve() {
            return new m0(this.a, this.b);
        }
    }

    public m0(String str, String str2) {
        this.a = us3.q(str) ? null : str;
        this.b = str2;
    }

    private Object writeReplace() {
        return new a(this.a, this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return us3.b(m0Var.a, this.a) && us3.b(m0Var.b, this.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.b;
        return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
    }
}
