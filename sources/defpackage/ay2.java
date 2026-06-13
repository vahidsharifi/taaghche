package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class ay2<T> implements Serializable {

    public static final class a implements Serializable {
        public final Throwable a;

        public a(Throwable th) {
            kb.f(th, "exception");
            this.a = th;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof a) && kb.a(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            StringBuilder sbA = p12.a("Failure(");
            sbA.append(this.a);
            sbA.append(')');
            return sbA.toString();
        }
    }

    public static final Throwable a(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).a;
        }
        return null;
    }
}
