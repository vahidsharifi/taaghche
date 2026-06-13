package io.realm.internal;

import defpackage.j72;
import io.realm.internal.ObservableCollection;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public class OsList implements j72, ObservableCollection {
    public static final long d = nativeGetFinalizerPtr();
    public final long a;
    public final Table b;
    public final c<ObservableCollection.b> c = new c<>();

    public OsList(UncheckedRow uncheckedRow, long j) {
        SharedRealm sharedRealm = uncheckedRow.a.c;
        long[] jArrNativeCreate = nativeCreate(sharedRealm.getNativePtr(), uncheckedRow.b, j);
        this.a = jArrNativeCreate[0];
        sharedRealm.context.a(this);
        if (jArrNativeCreate[1] != 0) {
            this.b = new Table(sharedRealm, jArrNativeCreate[1]);
        } else {
            this.b = null;
        }
    }

    private static native void nativeAddBinary(long j, byte[] bArr);

    private static native void nativeAddBoolean(long j, boolean z);

    private static native void nativeAddDate(long j, long j2);

    private static native void nativeAddDouble(long j, double d2);

    private static native void nativeAddFloat(long j, float f);

    private static native void nativeAddLong(long j, long j2);

    private static native void nativeAddNull(long j);

    private static native void nativeAddRow(long j, long j2);

    private static native void nativeAddString(long j, String str);

    private static native long[] nativeCreate(long j, long j2, long j3);

    private static native void nativeDelete(long j, long j2);

    private static native void nativeDeleteAll(long j);

    private static native long nativeGetFinalizerPtr();

    private static native long nativeGetQuery(long j);

    private static native long nativeGetRow(long j, long j2);

    private static native Object nativeGetValue(long j, long j2);

    private static native void nativeInsertBinary(long j, long j2, byte[] bArr);

    private static native void nativeInsertBoolean(long j, long j2, boolean z);

    private static native void nativeInsertDate(long j, long j2, long j3);

    private static native void nativeInsertDouble(long j, long j2, double d2);

    private static native void nativeInsertFloat(long j, long j2, float f);

    private static native void nativeInsertLong(long j, long j2, long j3);

    private static native void nativeInsertNull(long j, long j2);

    private static native void nativeInsertRow(long j, long j2, long j3);

    private static native void nativeInsertString(long j, long j2, String str);

    private static native boolean nativeIsValid(long j);

    private static native void nativeMove(long j, long j2, long j3);

    private static native void nativeRemove(long j, long j2);

    private static native void nativeRemoveAll(long j);

    private static native void nativeSetBinary(long j, long j2, byte[] bArr);

    private static native void nativeSetBoolean(long j, long j2, boolean z);

    private static native void nativeSetDate(long j, long j2, long j3);

    private static native void nativeSetDouble(long j, long j2, double d2);

    private static native void nativeSetFloat(long j, long j2, float f);

    private static native void nativeSetLong(long j, long j2, long j3);

    private static native void nativeSetNull(long j, long j2);

    private static native void nativeSetRow(long j, long j2, long j3);

    private static native void nativeSetString(long j, long j2, String str);

    private static native long nativeSize(long j);

    private native void nativeStartListening(long j);

    private native void nativeStopListening(long j);

    public final void A() {
        nativeRemoveAll(this.a);
    }

    public final void B(long j, byte[] bArr) {
        nativeSetBinary(this.a, j, bArr);
    }

    public final void C(long j, boolean z) {
        nativeSetBoolean(this.a, j, z);
    }

    public final void D(long j, Date date) {
        if (date == null) {
            nativeSetNull(this.a, j);
        } else {
            nativeSetDate(this.a, j, date.getTime());
        }
    }

    public final void E(long j, double d2) {
        nativeSetDouble(this.a, j, d2);
    }

    public final void F(long j, float f) {
        nativeSetFloat(this.a, j, f);
    }

    public final void G(long j, long j2) {
        nativeSetLong(this.a, j, j2);
    }

    public final void H(long j) {
        nativeSetNull(this.a, j);
    }

    public final void I(long j, long j2) {
        nativeSetRow(this.a, j, j2);
    }

    public final void J(long j, String str) {
        nativeSetString(this.a, j, str);
    }

    public final long K() {
        return nativeSize(this.a);
    }

    public final void a(byte[] bArr) {
        nativeAddBinary(this.a, bArr);
    }

    public final void b(boolean z) {
        nativeAddBoolean(this.a, z);
    }

    public final void c(Date date) {
        if (date == null) {
            nativeAddNull(this.a);
        } else {
            nativeAddDate(this.a, date.getTime());
        }
    }

    public final void d(double d2) {
        nativeAddDouble(this.a, d2);
    }

    public final void e(float f) {
        nativeAddFloat(this.a, f);
    }

    public final void f(long j) {
        nativeAddLong(this.a, j);
    }

    public final void g() {
        nativeAddNull(this.a);
    }

    @Override // defpackage.j72
    public final long getNativeFinalizerPtr() {
        return d;
    }

    @Override // defpackage.j72
    public final long getNativePtr() {
        return this.a;
    }

    public final void h(long j) {
        nativeAddRow(this.a, j);
    }

    public final void i(String str) {
        nativeAddString(this.a, str);
    }

    public final void j(long j) {
        nativeDelete(this.a, j);
    }

    public final void k() {
        nativeDeleteAll(this.a);
    }

    public final UncheckedRow l(long j) {
        return this.b.p(nativeGetRow(this.a, j));
    }

    public final Object m(long j) {
        return nativeGetValue(this.a, j);
    }

    public final void n(long j, byte[] bArr) {
        nativeInsertBinary(this.a, j, bArr);
    }

    @Override // io.realm.internal.ObservableCollection
    public final void notifyChangeListeners(long j) {
        if (j == 0) {
            return;
        }
        this.c.b(new ObservableCollection.a(new OsCollectionChangeSet(j)));
    }

    public final void o(long j, boolean z) {
        nativeInsertBoolean(this.a, j, z);
    }

    public final void p(long j, Date date) {
        if (date == null) {
            nativeInsertNull(this.a, j);
        } else {
            nativeInsertDate(this.a, j, date.getTime());
        }
    }

    public final void q(long j, double d2) {
        nativeInsertDouble(this.a, j, d2);
    }

    public final void r(long j, float f) {
        nativeInsertFloat(this.a, j, f);
    }

    public final void s(long j, long j2) {
        nativeInsertLong(this.a, j, j2);
    }

    public final void t(long j) {
        nativeInsertNull(this.a, j);
    }

    public final void u(long j, long j2) {
        nativeInsertRow(this.a, j, j2);
    }

    public final void v(long j, String str) {
        nativeInsertString(this.a, j, str);
    }

    public final boolean w() {
        return nativeSize(this.a) <= 0;
    }

    public final boolean x() {
        return nativeIsValid(this.a);
    }

    public final void y(long j, long j2) {
        nativeMove(this.a, j, j2);
    }

    public final void z(long j) {
        nativeRemove(this.a, j);
    }
}
