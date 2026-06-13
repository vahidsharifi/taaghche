package io.realm.internal;

import io.realm.RealmFieldType;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class CheckedRow extends UncheckedRow {
    public static final /* synthetic */ int e = 0;

    public CheckedRow(b bVar, Table table, long j) {
        super(bVar, table, j);
    }

    @Override // io.realm.internal.UncheckedRow, defpackage.qz2
    public final OsList J0(long j, RealmFieldType realmFieldType) {
        if (realmFieldType == this.a.k(j)) {
            return new OsList(this, j);
        }
        throw new IllegalArgumentException(String.format(Locale.US, "The type of field '%1$s' is not 'RealmFieldType.%2$s'.", this.a.j(j), realmFieldType.name()));
    }

    @Override // io.realm.internal.UncheckedRow, defpackage.qz2
    public final boolean V(long j) {
        return super.V(j);
    }

    @Override // io.realm.internal.UncheckedRow, defpackage.qz2
    public final boolean n0(long j) {
        RealmFieldType realmFieldTypeR0 = R0(j);
        if (realmFieldTypeR0 == RealmFieldType.OBJECT || realmFieldTypeR0 == RealmFieldType.LIST) {
            return super.n0(j);
        }
        return false;
    }

    @Override // io.realm.internal.UncheckedRow
    public native boolean nativeGetBoolean(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    public native byte[] nativeGetByteArray(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    public native long nativeGetColumnCount(long j);

    @Override // io.realm.internal.UncheckedRow
    public native long nativeGetColumnIndex(long j, String str);

    @Override // io.realm.internal.UncheckedRow
    public native String nativeGetColumnName(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    public native int nativeGetColumnType(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    public native double nativeGetDouble(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    public native float nativeGetFloat(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    public native long nativeGetLink(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    public native long nativeGetLong(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    public native String nativeGetString(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    public native long nativeGetTimestamp(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    public native boolean nativeIsNullLink(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    public native void nativeNullifyLink(long j, long j2);

    @Override // io.realm.internal.UncheckedRow
    public native void nativeSetBoolean(long j, long j2, boolean z);

    @Override // io.realm.internal.UncheckedRow
    public native void nativeSetByteArray(long j, long j2, byte[] bArr);

    @Override // io.realm.internal.UncheckedRow
    public native void nativeSetDouble(long j, long j2, double d);

    @Override // io.realm.internal.UncheckedRow
    public native void nativeSetFloat(long j, long j2, float f);

    @Override // io.realm.internal.UncheckedRow
    public native void nativeSetLink(long j, long j2, long j3);

    @Override // io.realm.internal.UncheckedRow
    public native void nativeSetLong(long j, long j2, long j3);

    @Override // io.realm.internal.UncheckedRow
    public native void nativeSetString(long j, long j2, String str);

    @Override // io.realm.internal.UncheckedRow
    public native void nativeSetTimestamp(long j, long j2, long j3);

    @Override // io.realm.internal.UncheckedRow, defpackage.qz2
    public final void o0(long j) {
        if (R0(j) != RealmFieldType.BINARY) {
            super.o0(j);
        } else {
            this.a.d();
            nativeSetByteArray(this.b, j, null);
        }
    }

    @Override // io.realm.internal.UncheckedRow, defpackage.qz2
    public final OsList x(long j) {
        if (this.a.k(j) == RealmFieldType.LIST) {
            return new OsList(this, j);
        }
        throw new IllegalArgumentException(String.format(Locale.US, "Field '%s' is not a 'RealmList'.", this.a.j(j)));
    }

    public CheckedRow(UncheckedRow uncheckedRow) {
        super(uncheckedRow);
    }
}
