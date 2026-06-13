package defpackage;

import io.realm.a;
import io.realm.internal.OsList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class pz1<T> {
    public final a a;
    public final OsList b;
    public final Class<T> c;

    public pz1(a aVar, OsList osList, Class<T> cls) {
        this.a = aVar;
        this.c = cls;
        this.b = osList;
    }

    public abstract void a(Object obj);

    public abstract void b(Object obj);

    public abstract T c(int i);

    public void d(int i) {
        this.b.t(i);
    }

    public abstract void e(int i, Object obj);

    public void f(int i) {
        this.b.H(i);
    }

    public abstract void g(int i, Object obj);
}
