package defpackage;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public abstract class tj4 {
    public final /* synthetic */ int a;
    public final Unsafe b;

    public /* synthetic */ tj4(Unsafe unsafe, int i) {
        this.a = i;
        this.b = unsafe;
    }

    private final int m(Class cls) {
        return this.b.arrayIndexScale(cls);
    }

    private final int n(Class cls) {
        return this.b.arrayBaseOffset(cls);
    }

    public final void A(Object obj, long j, long j2) {
        this.b.putLong(obj, j, j2);
    }

    public final void B(Object obj, long j, Object obj2) {
        this.b.putObject(obj, j, obj2);
    }

    public final void C(Object obj, long j, Object obj2) {
        this.b.putObject(obj, j, obj2);
    }

    public abstract double a(Object obj, long j);

    public abstract float b(Object obj, long j);

    public abstract void c(Object obj, long j, boolean z);

    public abstract void d(Object obj, long j, byte b);

    public abstract void e(Object obj, long j, double d);

    public abstract void f(Object obj, long j, double d);

    public abstract void g(Object obj, long j, float f);

    public abstract void h(Object obj, long j, float f);

    public abstract boolean i(Object obj, long j);

    public final int j(Class cls) {
        return this.b.arrayBaseOffset(cls);
    }

    public abstract boolean k(Object obj, long j);

    public final int l(Class cls) {
        switch (this.a) {
            case 0:
                return m(cls);
            default:
                return n(cls);
        }
    }

    public final int o(Class cls) {
        return this.b.arrayIndexScale(cls);
    }

    public final int p(Object obj, long j) {
        return this.b.getInt(obj, j);
    }

    public final int q(Object obj, long j) {
        return this.b.getInt(obj, j);
    }

    public final long r(Object obj, long j) {
        return this.b.getLong(obj, j);
    }

    public final long s(Object obj, long j) {
        return this.b.getLong(obj, j);
    }

    public final long t(Field field) {
        return this.b.objectFieldOffset(field);
    }

    public final long u(Field field) {
        return this.b.objectFieldOffset(field);
    }

    public final Object v(Object obj, long j) {
        return this.b.getObject(obj, j);
    }

    public final Object w(Object obj, long j) {
        return this.b.getObject(obj, j);
    }

    public final void x(Object obj, long j, int i) {
        this.b.putInt(obj, j, i);
    }

    public final void y(Object obj, long j, int i) {
        this.b.putInt(obj, j, i);
    }

    public final void z(Object obj, long j, long j2) {
        this.b.putLong(obj, j, j2);
    }
}
