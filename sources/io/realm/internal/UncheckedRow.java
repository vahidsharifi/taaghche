package io.realm.internal;

import defpackage.j72;
import defpackage.qz2;
import io.realm.RealmFieldType;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public class UncheckedRow implements j72, qz2 {
    public static final long c = nativeGetFinalizerPtr();
    public static final /* synthetic */ int d = 0;
    public final Table a;
    public final long b;

    public UncheckedRow(b bVar, Table table, long j) {
        this.a = table;
        this.b = j;
        bVar.a(this);
    }

    private static native long nativeGetFinalizerPtr();

    @Override // defpackage.qz2
    public final long E0(long j) {
        return nativeGetLink(this.b, j);
    }

    @Override // defpackage.qz2
    public final float G0(long j) {
        return nativeGetFloat(this.b, j);
    }

    @Override // defpackage.qz2
    public final String H0(long j) {
        return nativeGetString(this.b, j);
    }

    @Override // defpackage.qz2
    public final boolean I() {
        long j = this.b;
        return j != 0 && nativeIsAttached(j);
    }

    public OsList J0(long j, RealmFieldType realmFieldType) {
        return new OsList(this, j);
    }

    @Override // defpackage.qz2
    public final void L0(long j, Date date) {
        this.a.d();
        if (date == null) {
            throw new IllegalArgumentException("Null Date is not allowed.");
        }
        nativeSetTimestamp(this.b, j, date.getTime());
    }

    @Override // defpackage.qz2
    public final Date R(long j) {
        return new Date(nativeGetTimestamp(this.b, j));
    }

    @Override // defpackage.qz2
    public final RealmFieldType R0(long j) {
        return RealmFieldType.fromNativeValue(nativeGetColumnType(this.b, j));
    }

    @Override // defpackage.qz2
    public final void S0(long j, double d2) {
        this.a.d();
        nativeSetDouble(this.b, j, d2);
    }

    public boolean V(long j) {
        return nativeIsNull(this.b, j);
    }

    @Override // defpackage.qz2
    public final String X(long j) {
        return nativeGetColumnName(this.b, j);
    }

    @Override // defpackage.qz2
    public final long a() {
        return nativeGetIndex(this.b);
    }

    @Override // defpackage.qz2
    public final void a0(long j) {
        this.a.d();
        nativeNullifyLink(this.b, j);
    }

    @Override // defpackage.qz2
    public final void b(long j, String str) {
        this.a.d();
        if (str == null) {
            nativeSetNull(this.b, j);
        } else {
            nativeSetString(this.b, j, str);
        }
    }

    @Override // defpackage.qz2
    public final void c(long j, float f) {
        this.a.d();
        nativeSetFloat(this.b, j, f);
    }

    @Override // defpackage.qz2
    public final Table d() {
        return this.a;
    }

    @Override // defpackage.qz2
    public final long getColumnCount() {
        return nativeGetColumnCount(this.b);
    }

    @Override // defpackage.qz2
    public final long getColumnIndex(String str) {
        if (str != null) {
            return nativeGetColumnIndex(this.b, str);
        }
        throw new IllegalArgumentException("Column name can not be null.");
    }

    @Override // defpackage.j72
    public final long getNativeFinalizerPtr() {
        return c;
    }

    @Override // defpackage.j72
    public final long getNativePtr() {
        return this.b;
    }

    @Override // defpackage.qz2
    public final void h(long j, boolean z) {
        this.a.d();
        nativeSetBoolean(this.b, j, z);
    }

    @Override // defpackage.qz2
    public final boolean i(long j) {
        return nativeGetBoolean(this.b, j);
    }

    @Override // defpackage.qz2
    public final long j(long j) {
        return nativeGetLong(this.b, j);
    }

    @Override // defpackage.qz2
    public final void l(long j, long j2) {
        this.a.d();
        nativeSetLink(this.b, j, j2);
    }

    public boolean n0(long j) {
        return nativeIsNullLink(this.b, j);
    }

    public native boolean nativeGetBoolean(long j, long j2);

    public native byte[] nativeGetByteArray(long j, long j2);

    public native long nativeGetColumnCount(long j);

    public native long nativeGetColumnIndex(long j, String str);

    public native String nativeGetColumnName(long j, long j2);

    public native int nativeGetColumnType(long j, long j2);

    public native double nativeGetDouble(long j, long j2);

    public native float nativeGetFloat(long j, long j2);

    public native long nativeGetIndex(long j);

    public native long nativeGetLink(long j, long j2);

    public native long nativeGetLong(long j, long j2);

    public native String nativeGetString(long j, long j2);

    public native long nativeGetTimestamp(long j, long j2);

    public native boolean nativeHasColumn(long j, String str);

    public native boolean nativeIsAttached(long j);

    public native boolean nativeIsNull(long j, long j2);

    public native boolean nativeIsNullLink(long j, long j2);

    public native void nativeNullifyLink(long j, long j2);

    public native void nativeSetBoolean(long j, long j2, boolean z);

    public native void nativeSetByteArray(long j, long j2, byte[] bArr);

    public native void nativeSetDouble(long j, long j2, double d2);

    public native void nativeSetFloat(long j, long j2, float f);

    public native void nativeSetLink(long j, long j2, long j3);

    public native void nativeSetLong(long j, long j2, long j3);

    public native void nativeSetNull(long j, long j2);

    public native void nativeSetString(long j, long j2, String str);

    public native void nativeSetTimestamp(long j, long j2, long j3);

    public void o0(long j) {
        this.a.d();
        nativeSetNull(this.b, j);
    }

    @Override // defpackage.qz2
    public final byte[] p0(long j) {
        return nativeGetByteArray(this.b, j);
    }

    @Override // defpackage.qz2
    public final void q0() {
        if (!I()) {
            throw new IllegalStateException("Object is no longer managed by Realm. Has it been deleted?");
        }
    }

    @Override // defpackage.qz2
    public final double w0(long j) {
        return nativeGetDouble(this.b, j);
    }

    public OsList x(long j) {
        return new OsList(this, j);
    }

    @Override // defpackage.qz2
    public final void y(long j, long j2) {
        this.a.d();
        nativeSetLong(this.b, j, j2);
    }

    public UncheckedRow(UncheckedRow uncheckedRow) {
        uncheckedRow.getClass();
        this.a = uncheckedRow.a;
        this.b = uncheckedRow.b;
    }
}
