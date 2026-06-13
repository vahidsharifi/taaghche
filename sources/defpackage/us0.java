package defpackage;

import com.google.errorprone.annotations.ForOverride;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class us0<T> {

    public static final class a extends us0<Object> implements Serializable {
        public static final a a = new a();

        private Object readResolve() {
            return a;
        }

        @Override // defpackage.us0
        public final boolean a(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // defpackage.us0
        public final int b(Object obj) {
            return obj.hashCode();
        }
    }

    public static final class b extends us0<Object> implements Serializable {
        public static final b a = new b();

        private Object readResolve() {
            return a;
        }

        @Override // defpackage.us0
        public final boolean a(Object obj, Object obj2) {
            return false;
        }

        @Override // defpackage.us0
        public final int b(Object obj) {
            return System.identityHashCode(obj);
        }
    }

    @ForOverride
    public abstract boolean a(T t, T t2);

    @ForOverride
    public abstract int b(T t);

    public final boolean c(T t, T t2) {
        if (t == t2) {
            return true;
        }
        if (t == null || t2 == null) {
            return false;
        }
        return a(t, t2);
    }
}
