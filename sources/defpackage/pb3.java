package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pb3<T> implements ul2<T> {
    public static final Object c = new Object();
    public volatile ul2<T> a;
    public volatile Object b = c;

    public pb3(ul2<T> ul2Var) {
        this.a = ul2Var;
    }

    public static <P extends ul2<T>, T> ul2<T> a(P p) {
        return ((p instanceof pb3) || (p instanceof km0)) ? p : new pb3(p);
    }

    @Override // defpackage.ul2
    public final T get() {
        T t = (T) this.b;
        if (t != c) {
            return t;
        }
        ul2<T> ul2Var = this.a;
        if (ul2Var == null) {
            return (T) this.b;
        }
        T t2 = ul2Var.get();
        this.b = t2;
        this.a = null;
        return t2;
    }
}
