package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lm0<T> implements ul2<T> {
    public static final Object c = new Object();
    public volatile ul2<T> a;
    public volatile Object b = c;

    public lm0(ul2<T> ul2Var) {
        this.a = ul2Var;
    }

    public static <P extends ul2<T>, T> ul2<T> a(P p) {
        return p instanceof lm0 ? p : new lm0(p);
    }

    public static Object b(Object obj, Object obj2) {
        if (!(obj != c) || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // defpackage.ul2
    public final T get() {
        T t = (T) this.b;
        Object obj = c;
        if (t == obj) {
            synchronized (this) {
                t = (T) this.b;
                if (t == obj) {
                    t = this.a.get();
                    b(this.b, t);
                    this.b = t;
                    this.a = null;
                }
            }
        }
        return t;
    }
}
