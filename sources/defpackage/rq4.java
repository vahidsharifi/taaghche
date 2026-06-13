package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class rq4 extends tj4 {
    public rq4(Unsafe unsafe) {
        super(unsafe, 1);
    }

    @Override // defpackage.tj4
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(s(obj, j));
    }

    @Override // defpackage.tj4
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(q(obj, j));
    }

    @Override // defpackage.tj4
    public final void c(Object obj, long j, boolean z) {
        if (sq4.g) {
            sq4.c(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            sq4.d(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // defpackage.tj4
    public final void d(Object obj, long j, byte b) {
        if (sq4.g) {
            sq4.c(obj, j, b);
        } else {
            sq4.d(obj, j, b);
        }
    }

    @Override // defpackage.tj4
    public final void f(Object obj, long j, double d) {
        A(obj, j, Double.doubleToLongBits(d));
    }

    @Override // defpackage.tj4
    public final void h(Object obj, long j, float f) {
        y(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.tj4
    public final boolean k(Object obj, long j) {
        return sq4.g ? sq4.s(obj, j) : sq4.t(obj, j);
    }
}
