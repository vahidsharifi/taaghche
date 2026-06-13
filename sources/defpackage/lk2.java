package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class lk2 {

    public static class b<T> implements kk2<T>, Serializable {
        public final List<? extends kk2<? super T>> a;

        public b(List list, a aVar) {
            this.a = list;
        }

        @Override // defpackage.kk2
        public final boolean apply(T t) {
            for (int i = 0; i < this.a.size(); i++) {
                if (!this.a.get(i).apply(t)) {
                    return false;
                }
            }
            return true;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.a.equals(((b) obj).a);
            }
            return false;
        }

        public final int hashCode() {
            return this.a.hashCode() + 306654252;
        }

        public final String toString() {
            List<? extends kk2<? super T>> list = this.a;
            StringBuilder sb = new StringBuilder("Predicates.");
            sb.append("and");
            sb.append('(');
            boolean z = true;
            for (T t : list) {
                if (!z) {
                    sb.append(',');
                }
                sb.append(t);
                z = false;
            }
            sb.append(')');
            return sb.toString();
        }
    }

    public static <T> kk2<T> a(kk2<? super T> kk2Var, kk2<? super T> kk2Var2) {
        kk2Var.getClass();
        return new b(Arrays.asList(kk2Var, kk2Var2), null);
    }
}
