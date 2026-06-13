package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class pj4 extends tj4 {
    public pj4(Unsafe unsafe) {
        super(unsafe, 0);
    }

    @Override // defpackage.tj4
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(r(obj, j));
    }

    @Override // defpackage.tj4
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(p(obj, j));
    }

    @Override // defpackage.tj4
    public final void c(Object obj, long j, boolean z) {
        if (wj4.f) {
            wj4.i(obj, j, z);
        } else {
            wj4.j(obj, j, z);
        }
    }

    @Override // defpackage.tj4
    public final void e(Object obj, long j, double d) {
        z(obj, j, Double.doubleToLongBits(d));
    }

    @Override // defpackage.tj4
    public final void g(Object obj, long j, float f) {
        x(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.tj4
    public final boolean i(Object obj, long j) {
        return wj4.f ? wj4.q(obj, j) : wj4.r(obj, j);
    }
}
