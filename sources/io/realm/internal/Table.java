package io.realm.internal;

import defpackage.h0;
import defpackage.j72;
import defpackage.v1;
import defpackage.z6;
import io.realm.RealmFieldType;
import io.realm.exceptions.RealmPrimaryKeyConstraintException;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public class Table implements j72 {
    public static final String d;
    public static final int e;
    public static final long f;
    public final long a;
    public final b b;
    public final SharedRealm c;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RealmFieldType.values().length];
            a = iArr;
            try {
                iArr[RealmFieldType.INTEGER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RealmFieldType.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RealmFieldType.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RealmFieldType.BINARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RealmFieldType.DATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RealmFieldType.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[RealmFieldType.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[RealmFieldType.INTEGER_LIST.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[RealmFieldType.BOOLEAN_LIST.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[RealmFieldType.STRING_LIST.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[RealmFieldType.BINARY_LIST.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[RealmFieldType.DATE_LIST.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[RealmFieldType.FLOAT_LIST.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[RealmFieldType.DOUBLE_LIST.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    static {
        String strNativeGetTablePrefix = Util.nativeGetTablePrefix();
        d = strNativeGetTablePrefix;
        e = 63 - strNativeGetTablePrefix.length();
        f = nativeGetFinalizerPtr();
    }

    public Table(SharedRealm sharedRealm, long j) {
        b bVar = sharedRealm.context;
        this.b = bVar;
        this.c = sharedRealm;
        this.a = j;
        bVar.a(this);
    }

    public static void D(Object obj) {
        throw new RealmPrimaryKeyConstraintException(z6.a("Value already exists: ", obj));
    }

    public static String h(String str) {
        if (str == null) {
            return null;
        }
        String str2 = d;
        return !str.startsWith(str2) ? str : str.substring(str2.length());
    }

    public static String n(String str) {
        if (str == null) {
            return null;
        }
        return h0.a(new StringBuilder(), d, str);
    }

    private native long nativeAddColumn(long j, int i, String str, boolean z);

    private native long nativeAddColumnLink(long j, int i, String str, long j2);

    private native long nativeAddPrimitiveListColumn(long j, int i, String str, boolean z);

    private native void nativeAddSearchIndex(long j, long j2);

    private native void nativeClear(long j);

    private native void nativeConvertColumnToNotNullable(long j, long j2, boolean z);

    private native void nativeConvertColumnToNullable(long j, long j2, boolean z);

    private native long nativeCountDouble(long j, long j2, double d2);

    private native long nativeCountFloat(long j, long j2, float f2);

    private native long nativeCountLong(long j, long j2, long j3);

    private native long nativeCountString(long j, long j2, String str);

    private native long nativeFindFirstBool(long j, long j2, boolean z);

    private native long nativeFindFirstDouble(long j, long j2, double d2);

    private native long nativeFindFirstFloat(long j, long j2, float f2);

    public static native long nativeFindFirstInt(long j, long j2, long j3);

    public static native long nativeFindFirstNull(long j, long j2);

    public static native long nativeFindFirstString(long j, long j2, String str);

    private native long nativeFindFirstTimestamp(long j, long j2, long j3);

    private native boolean nativeGetBoolean(long j, long j2, long j3);

    private native byte[] nativeGetByteArray(long j, long j2, long j3);

    private native long nativeGetColumnCount(long j);

    private native long nativeGetColumnIndex(long j, String str);

    private native String nativeGetColumnName(long j, long j2);

    private native int nativeGetColumnType(long j, long j2);

    private native double nativeGetDouble(long j, long j2, long j3);

    private static native long nativeGetFinalizerPtr();

    private native float nativeGetFloat(long j, long j2, long j3);

    private native long nativeGetLink(long j, long j2, long j3);

    private native long nativeGetLinkTarget(long j, long j2);

    private native long nativeGetLong(long j, long j2, long j3);

    private native String nativeGetName(long j);

    private native String nativeGetString(long j, long j2, long j3);

    private native long nativeGetTimestamp(long j, long j2, long j3);

    private native boolean nativeHasSameSchema(long j, long j2);

    private native boolean nativeHasSearchIndex(long j, long j2);

    public static native void nativeIncrementLong(long j, long j2, long j3, long j4);

    private static native void nativeInsertColumn(long j, long j2, int i, String str);

    private native boolean nativeIsColumnNullable(long j, long j2);

    private native boolean nativeIsNull(long j, long j2, long j3);

    private native boolean nativeIsNullLink(long j, long j2, long j3);

    private native boolean nativeIsValid(long j);

    private static native void nativeMigratePrimaryKeyTableIfNeeded(long j);

    private native void nativeMoveLastOver(long j, long j2);

    public static native void nativeNullifyLink(long j, long j2, long j3);

    private native void nativeRemoveColumn(long j, long j2);

    private native void nativeRemoveSearchIndex(long j, long j2);

    private native void nativeRenameColumn(long j, long j2, String str);

    public static native void nativeSetBoolean(long j, long j2, long j3, boolean z, boolean z2);

    public static native void nativeSetByteArray(long j, long j2, long j3, byte[] bArr, boolean z);

    public static native void nativeSetDouble(long j, long j2, long j3, double d2, boolean z);

    public static native void nativeSetFloat(long j, long j2, long j3, float f2, boolean z);

    public static native void nativeSetLink(long j, long j2, long j3, long j4, boolean z);

    public static native void nativeSetLong(long j, long j2, long j3, long j4, boolean z);

    public static native void nativeSetNull(long j, long j2, long j3, boolean z);

    public static native void nativeSetString(long j, long j2, long j3, String str, boolean z);

    public static native void nativeSetTimestamp(long j, long j2, long j3, long j4, boolean z);

    private native long nativeSize(long j);

    private native long nativeWhere(long j);

    public static void s(SharedRealm sharedRealm) {
        nativeMigratePrimaryKeyTableIfNeeded(sharedRealm.getNativePtr());
    }

    public final void A(long j, long j2) {
        d();
        nativeSetNull(this.a, j, j2, true);
    }

    public final void B(long j, long j2, String str) {
        d();
        if (str == null) {
            nativeSetNull(this.a, j, j2, true);
        } else {
            nativeSetString(this.a, j, j2, str, true);
        }
    }

    public final long C() {
        return nativeSize(this.a);
    }

    public final TableQuery E() {
        return new TableQuery(this.b, this, nativeWhere(this.a));
    }

    public final long a(RealmFieldType realmFieldType, String str, boolean z) {
        if (str.length() > 63) {
            throw new IllegalArgumentException("Column names are currently limited to max 63 characters.");
        }
        switch (a.a[realmFieldType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return nativeAddColumn(this.a, realmFieldType.getNativeValue(), str, z);
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                return nativeAddPrimitiveListColumn(this.a, realmFieldType.getNativeValue() - 128, str, z);
            default:
                throw new IllegalArgumentException("Unsupported type: " + realmFieldType);
        }
    }

    public final long b(RealmFieldType realmFieldType, String str, Table table) {
        if (str.length() <= 63) {
            return nativeAddColumnLink(this.a, realmFieldType.getNativeValue(), str, table.a);
        }
        throw new IllegalArgumentException("Column names are currently limited to max 63 characters.");
    }

    public final void c(long j) {
        d();
        nativeAddSearchIndex(this.a, j);
    }

    public final void d() {
        SharedRealm sharedRealm = this.c;
        if ((sharedRealm == null || sharedRealm.isInTransaction()) ? false : true) {
            throw new IllegalStateException("Cannot modify managed objects outside of a write transaction.");
        }
    }

    public final long e(long j, long j2) {
        return nativeFindFirstInt(this.a, j, j2);
    }

    public final CheckedRow f(long j) {
        b bVar = this.b;
        int i = CheckedRow.e;
        return new CheckedRow(bVar, this, nativeGetRowPtr(this.a, j));
    }

    public final String g() {
        return h(m());
    }

    @Override // defpackage.j72
    public final long getNativeFinalizerPtr() {
        return f;
    }

    @Override // defpackage.j72
    public final long getNativePtr() {
        return this.a;
    }

    public final long i(String str) {
        return nativeGetColumnIndex(this.a, str);
    }

    public final String j(long j) {
        return nativeGetColumnName(this.a, j);
    }

    public final RealmFieldType k(long j) {
        return RealmFieldType.fromNativeValue(nativeGetColumnType(this.a, j));
    }

    public final Table l(long j) {
        return new Table(this.c, nativeGetLinkTarget(this.a, j));
    }

    public final String m() {
        return nativeGetName(this.a);
    }

    public native long nativeGetRowPtr(long j, long j2);

    public final UncheckedRow o(long j) {
        b bVar = this.b;
        int i = UncheckedRow.d;
        return new UncheckedRow(bVar, this, nativeGetRowPtr(this.a, j));
    }

    public final UncheckedRow p(long j) {
        return new UncheckedRow(this.b, this, j);
    }

    public final boolean q(long j) {
        return nativeHasSearchIndex(this.a, j);
    }

    public final boolean r() {
        long j = this.a;
        return j != 0 && nativeIsValid(j);
    }

    public final void t(long j) {
        d();
        nativeMoveLastOver(this.a, j);
    }

    public final String toString() {
        long jNativeGetColumnCount = nativeGetColumnCount(this.a);
        String strM = m();
        StringBuilder sb = new StringBuilder("The Table ");
        if (strM != null && !strM.isEmpty()) {
            sb.append(m());
            sb.append(" ");
        }
        sb.append("contains ");
        sb.append(jNativeGetColumnCount);
        sb.append(" columns: ");
        int i = 0;
        while (true) {
            long j = i;
            if (j >= jNativeGetColumnCount) {
                sb.append(".");
                sb.append(" And ");
                return v1.d(sb, nativeSize(this.a), " rows.");
            }
            if (i != 0) {
                sb.append(", ");
            }
            sb.append(j(j));
            i++;
        }
    }

    public final void u(long j) {
        String strG = g();
        String strJ = j(j);
        String strC = OsObjectStore.c(this.c, g());
        nativeRemoveColumn(this.a, j);
        if (strJ.equals(strC)) {
            OsObjectStore.e(this.c, strG, null);
        }
    }

    public final void v(long j) {
        d();
        nativeRemoveSearchIndex(this.a, j);
    }

    public final void w(long j, long j2, boolean z) {
        d();
        nativeSetBoolean(this.a, j, j2, z, true);
    }

    public final void x(long j, long j2, Date date) {
        if (date == null) {
            throw new IllegalArgumentException("Null Date is not allowed.");
        }
        d();
        nativeSetTimestamp(this.a, j, j2, date.getTime(), true);
    }

    public final void y(long j, long j2, long j3) {
        d();
        nativeSetLink(this.a, j, j2, j3, true);
    }

    public final void z(long j, long j2, long j3) {
        d();
        nativeSetLong(this.a, j, j2, j3, true);
    }
}
