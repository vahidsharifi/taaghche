package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zx2<T> {

    public static final class a extends zx2 {
        public final boolean a;

        public a(boolean z) {
            this.a = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.a == ((a) obj).a;
        }

        public final int hashCode() {
            boolean z = this.a;
            if (z) {
                return 1;
            }
            return z ? 1 : 0;
        }

        public final String toString() {
            return p0.b(p12.a("InProgress(state="), this.a, ')');
        }
    }

    public static final class b extends zx2 {
        public final String a;

        public b(String str) {
            this.a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && kb.a(this.a, ((b) obj).a);
        }

        public final int hashCode() {
            String str = this.a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return b7.a(p12.a("OnError(msg="), this.a, ')');
        }
    }

    public static final class c<T> extends zx2<T> {
        public final T a;

        public c(T t) {
            kb.f(t, "data");
            this.a = t;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && kb.a(this.a, ((c) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            StringBuilder sbA = p12.a("OnSuccess(data=");
            sbA.append(this.a);
            sbA.append(')');
            return sbA.toString();
        }
    }
}
