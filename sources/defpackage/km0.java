package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class km0<T> implements ul2<T>, cq1<T> {
    public static final Object c = new Object();
    public volatile ul2<T> a;
    public volatile Object b = c;

    public km0(ul2<T> ul2Var) {
        this.a = ul2Var;
    }

    public static <P extends ul2<T>, T> cq1<T> a(P p) {
        if (p instanceof cq1) {
            return (cq1) p;
        }
        p.getClass();
        return new km0(p);
    }

    public static <P extends ul2<T>, T> ul2<T> b(P p) {
        return p instanceof km0 ? p : new km0(p);
    }

    public static Object c(Object obj, Object obj2) {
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
                    c(this.b, t);
                    this.b = t;
                    this.a = null;
                }
            }
        }
        return t;
    }
}
