package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hl1 {

    public static final class a extends hl1 {
        public final jl1 a;

        public a(jl1 jl1Var) {
            this.a = jl1Var;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kb.a(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            StringBuilder sbA = p12.a("OnActivatePrize(prize=");
            sbA.append(this.a);
            sbA.append(')');
            return sbA.toString();
        }
    }

    public static final class b extends hl1 {
        public final jl1 a;

        public b(jl1 jl1Var) {
            this.a = jl1Var;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && kb.a(this.a, ((b) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            StringBuilder sbA = p12.a("OnCopyCode(prize=");
            sbA.append(this.a);
            sbA.append(')');
            return sbA.toString();
        }
    }

    public static final class c extends hl1 {
        public static final c a = new c();
    }
}
