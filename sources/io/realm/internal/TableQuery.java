package io.realm.internal;

import defpackage.j72;
import defpackage.lx;

/* JADX INFO: loaded from: classes2.dex */
public class TableQuery implements j72 {
    public static final long d = nativeGetFinalizerPtr();
    public final Table a;
    public final long b;
    public boolean c = true;

    public TableQuery(b bVar, Table table, long j) {
        this.a = table;
        this.b = j;
        bVar.a(this);
    }

    private native double nativeAverageDouble(long j, long j2, long j3, long j4, long j5);

    private native double nativeAverageFloat(long j, long j2, long j3, long j4, long j5);

    private native double nativeAverageInt(long j, long j2, long j3, long j4, long j5);

    private native void nativeBeginsWith(long j, long[] jArr, long[] jArr2, String str, boolean z);

    private native void nativeBetween(long j, long[] jArr, double d2, double d3);

    private native void nativeBetween(long j, long[] jArr, float f, float f2);

    private native void nativeBetween(long j, long[] jArr, long j2, long j3);

    private native void nativeBetweenTimestamp(long j, long[] jArr, long j2, long j3);

    private native void nativeContains(long j, long[] jArr, long[] jArr2, String str, boolean z);

    private native long nativeCount(long j, long j2, long j3, long j4);

    private native void nativeEndGroup(long j);

    private native void nativeEndsWith(long j, long[] jArr, long[] jArr2, String str, boolean z);

    private native void nativeEqual(long j, long[] jArr, long[] jArr2, double d2);

    private native void nativeEqual(long j, long[] jArr, long[] jArr2, float f);

    private native void nativeEqual(long j, long[] jArr, long[] jArr2, long j2);

    private native void nativeEqual(long j, long[] jArr, long[] jArr2, String str, boolean z);

    private native void nativeEqual(long j, long[] jArr, long[] jArr2, boolean z);

    private native void nativeEqual(long j, long[] jArr, long[] jArr2, byte[] bArr);

    private native void nativeEqualTimestamp(long j, long[] jArr, long[] jArr2, long j2);

    private native long nativeFind(long j, long j2);

    private native long nativeFindAll(long j, long j2, long j3, long j4);

    private static native long nativeGetFinalizerPtr();

    private native void nativeGreater(long j, long[] jArr, long[] jArr2, double d2);

    private native void nativeGreater(long j, long[] jArr, long[] jArr2, float f);

    private native void nativeGreater(long j, long[] jArr, long[] jArr2, long j2);

    private native void nativeGreaterEqual(long j, long[] jArr, long[] jArr2, double d2);

    private native void nativeGreaterEqual(long j, long[] jArr, long[] jArr2, float f);

    private native void nativeGreaterEqual(long j, long[] jArr, long[] jArr2, long j2);

    private native void nativeGreaterEqualTimestamp(long j, long[] jArr, long[] jArr2, long j2);

    private native void nativeGreaterTimestamp(long j, long[] jArr, long[] jArr2, long j2);

    private native void nativeGroup(long j);

    private native void nativeIsEmpty(long j, long[] jArr, long[] jArr2);

    private native void nativeIsNotEmpty(long j, long[] jArr, long[] jArr2);

    private native void nativeIsNotNull(long j, long[] jArr, long[] jArr2);

    private native void nativeIsNull(long j, long[] jArr, long[] jArr2);

    private native void nativeLess(long j, long[] jArr, long[] jArr2, double d2);

    private native void nativeLess(long j, long[] jArr, long[] jArr2, float f);

    private native void nativeLess(long j, long[] jArr, long[] jArr2, long j2);

    private native void nativeLessEqual(long j, long[] jArr, long[] jArr2, double d2);

    private native void nativeLessEqual(long j, long[] jArr, long[] jArr2, float f);

    private native void nativeLessEqual(long j, long[] jArr, long[] jArr2, long j2);

    private native void nativeLessEqualTimestamp(long j, long[] jArr, long[] jArr2, long j2);

    private native void nativeLessTimestamp(long j, long[] jArr, long[] jArr2, long j2);

    private native void nativeLike(long j, long[] jArr, long[] jArr2, String str, boolean z);

    private native Double nativeMaximumDouble(long j, long j2, long j3, long j4, long j5);

    private native Float nativeMaximumFloat(long j, long j2, long j3, long j4, long j5);

    private native Long nativeMaximumInt(long j, long j2, long j3, long j4, long j5);

    private native Long nativeMaximumTimestamp(long j, long j2, long j3, long j4, long j5);

    private native Double nativeMinimumDouble(long j, long j2, long j3, long j4, long j5);

    private native Float nativeMinimumFloat(long j, long j2, long j3, long j4, long j5);

    private native Long nativeMinimumInt(long j, long j2, long j3, long j4, long j5);

    private native Long nativeMinimumTimestamp(long j, long j2, long j3, long j4, long j5);

    private native void nativeNot(long j);

    private native void nativeNotEqual(long j, long[] jArr, long[] jArr2, double d2);

    private native void nativeNotEqual(long j, long[] jArr, long[] jArr2, float f);

    private native void nativeNotEqual(long j, long[] jArr, long[] jArr2, long j2);

    private native void nativeNotEqual(long j, long[] jArr, long[] jArr2, String str, boolean z);

    private native void nativeNotEqual(long j, long[] jArr, long[] jArr2, byte[] bArr);

    private native void nativeNotEqualTimestamp(long j, long[] jArr, long[] jArr2, long j2);

    private native void nativeOr(long j);

    private native long nativeRemove(long j);

    private native double nativeSumDouble(long j, long j2, long j3, long j4, long j5);

    private native double nativeSumFloat(long j, long j2, long j3, long j4, long j5);

    private native long nativeSumInt(long j, long j2, long j3, long j4, long j5);

    private native String nativeValidateQuery(long j);

    public final TableQuery a(long[] jArr, long j, long j2) {
        nativeBetween(this.b, jArr, j, j2);
        this.c = false;
        return this;
    }

    public final TableQuery b(long[] jArr, long[] jArr2, String str, int i) {
        nativeContains(this.b, jArr, jArr2, str, lx.a(i));
        this.c = false;
        return this;
    }

    public final long c() {
        x();
        return nativeCount(this.b, 0L, -1L, -1L);
    }

    public final TableQuery d() {
        nativeEndGroup(this.b);
        this.c = false;
        return this;
    }

    public final TableQuery e(long[] jArr, long[] jArr2, long j) {
        nativeEqual(this.b, jArr, jArr2, j);
        this.c = false;
        return this;
    }

    public final TableQuery f(long[] jArr, long[] jArr2, String str) {
        nativeEqual(this.b, jArr, jArr2, str, lx.a(1));
        this.c = false;
        return this;
    }

    public final TableQuery g(long[] jArr, long[] jArr2, boolean z) {
        nativeEqual(this.b, jArr, jArr2, z);
        this.c = false;
        return this;
    }

    @Override // defpackage.j72
    public final long getNativeFinalizerPtr() {
        return d;
    }

    @Override // defpackage.j72
    public final long getNativePtr() {
        return this.b;
    }

    public final long h() {
        x();
        return nativeFind(this.b, 0L);
    }

    public final TableQuery i(long[] jArr, long[] jArr2, long j) {
        nativeGreater(this.b, jArr, jArr2, j);
        this.c = false;
        return this;
    }

    public final TableQuery j(long[] jArr, long[] jArr2, long j) {
        nativeGreaterEqual(this.b, jArr, jArr2, j);
        this.c = false;
        return this;
    }

    public final TableQuery k() {
        nativeGroup(this.b);
        this.c = false;
        return this;
    }

    public final TableQuery l(long[] jArr, long[] jArr2) {
        nativeIsNotNull(this.b, jArr, jArr2);
        this.c = false;
        return this;
    }

    public final TableQuery m(long[] jArr, long[] jArr2) {
        nativeIsNull(this.b, jArr, jArr2);
        this.c = false;
        return this;
    }

    public final TableQuery n(long[] jArr, long[] jArr2, String str) {
        nativeLike(this.b, jArr, jArr2, str, lx.a(1));
        this.c = false;
        return this;
    }

    public final Double o(long j) {
        x();
        return nativeMaximumDouble(this.b, j, 0L, -1L, -1L);
    }

    public final Float p(long j) {
        x();
        return nativeMaximumFloat(this.b, j, 0L, -1L, -1L);
    }

    public final Long q(long j) {
        x();
        return nativeMaximumInt(this.b, j, 0L, -1L, -1L);
    }

    public final Double r(long j) {
        x();
        return nativeMinimumDouble(this.b, j, 0L, -1L, -1L);
    }

    public final Float s(long j) {
        x();
        return nativeMinimumFloat(this.b, j, 0L, -1L, -1L);
    }

    public final Long t(long j) {
        x();
        return nativeMinimumInt(this.b, j, 0L, -1L, -1L);
    }

    public final TableQuery u() {
        nativeNot(this.b);
        this.c = false;
        return this;
    }

    public final TableQuery v(long[] jArr, long[] jArr2, long j) {
        nativeNotEqual(this.b, jArr, jArr2, j);
        this.c = false;
        return this;
    }

    public final TableQuery w() {
        nativeOr(this.b);
        this.c = false;
        return this;
    }

    public final void x() {
        if (this.c) {
            return;
        }
        String strNativeValidateQuery = nativeValidateQuery(this.b);
        if (!strNativeValidateQuery.equals("")) {
            throw new UnsupportedOperationException(strNativeValidateQuery);
        }
        this.c = true;
    }
}
