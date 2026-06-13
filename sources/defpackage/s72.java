package defpackage;

import androidx.navigation.NavDirections;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s72 {

    public static final class a extends s72 {
        public static final a a = new a();
    }

    public static final class b extends s72 {
        public final NavDirections a;

        public b(NavDirections navDirections) {
            this.a = navDirections;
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
            StringBuilder sbA = p12.a("To(direction=");
            sbA.append(this.a);
            sbA.append(')');
            return sbA.toString();
        }
    }

    public static final class c extends s72 {
        public static final c a = new c();
    }
}
