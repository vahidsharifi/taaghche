package io.realm.internal;

import defpackage.gr2;
import defpackage.j72;
import defpackage.mr2;
import defpackage.sa2;
import defpackage.z6;
import io.realm.RealmFieldType;
import io.realm.exceptions.RealmException;
import io.realm.internal.c;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class OsObject implements j72 {
    private static final String OBJECT_ID_COLUMN_NAME = nativeGetObjectIdColumName();
    private static final long nativeFinalizerPtr = nativeGetFinalizerPtr();
    private final long nativePtr;
    private io.realm.internal.c<b> observerPairs = new io.realm.internal.c<>();

    public static class a implements c.a<b> {
        public final String[] a;

        public a(String[] strArr) {
            this.a = strArr;
        }

        @Override // io.realm.internal.c.a
        public final void a(c.b bVar, Object obj) {
            c cVar = new c();
            ((mr2) ((b) bVar).b).a((gr2) obj, cVar);
        }
    }

    public static class b<T extends gr2> extends c.b<T, mr2<T>> {
        public b(T t, mr2<T> mr2Var) {
            super(t, mr2Var);
        }
    }

    public static class c implements sa2 {
    }

    public OsObject(SharedRealm sharedRealm, UncheckedRow uncheckedRow) {
        this.nativePtr = nativeCreate(sharedRealm.getNativePtr(), uncheckedRow.b);
        sharedRealm.context.a(this);
    }

    public static UncheckedRow create(Table table) {
        SharedRealm sharedRealm = table.c;
        return new UncheckedRow(sharedRealm.context, table, nativeCreateNewObject(sharedRealm.getNativePtr(), table.a));
    }

    public static long createRow(Table table) {
        return nativeCreateRow(table.c.getNativePtr(), table.a);
    }

    public static long createRowWithPrimaryKey(Table table, long j, Object obj) {
        RealmFieldType realmFieldTypeK = table.k(j);
        SharedRealm sharedRealm = table.c;
        if (realmFieldTypeK == RealmFieldType.STRING) {
            if (obj == null || (obj instanceof String)) {
                return nativeCreateRowWithStringPrimaryKey(sharedRealm.getNativePtr(), table.a, j, (String) obj);
            }
            throw new IllegalArgumentException(z6.a("Primary key value is not a String: ", obj));
        }
        if (realmFieldTypeK == RealmFieldType.INTEGER) {
            return nativeCreateRowWithLongPrimaryKey(sharedRealm.getNativePtr(), table.a, j, obj == null ? 0L : Long.parseLong(obj.toString()), obj == null);
        }
        throw new RealmException("Cannot check for duplicate rows for unsupported primary key type: " + realmFieldTypeK);
    }

    public static UncheckedRow createWithPrimaryKey(Table table, Object obj) {
        long andVerifyPrimaryKeyColumnIndex = getAndVerifyPrimaryKeyColumnIndex(table);
        RealmFieldType realmFieldTypeK = table.k(andVerifyPrimaryKeyColumnIndex);
        SharedRealm sharedRealm = table.c;
        if (realmFieldTypeK == RealmFieldType.STRING) {
            if (obj == null || (obj instanceof String)) {
                return new UncheckedRow(sharedRealm.context, table, nativeCreateNewObjectWithStringPrimaryKey(sharedRealm.getNativePtr(), table.a, andVerifyPrimaryKeyColumnIndex, (String) obj));
            }
            throw new IllegalArgumentException(z6.a("Primary key value is not a String: ", obj));
        }
        if (realmFieldTypeK == RealmFieldType.INTEGER) {
            return new UncheckedRow(sharedRealm.context, table, nativeCreateNewObjectWithLongPrimaryKey(sharedRealm.getNativePtr(), table.a, andVerifyPrimaryKeyColumnIndex, obj == null ? 0L : Long.parseLong(obj.toString()), obj == null));
        }
        throw new RealmException("Cannot check for duplicate rows for unsupported primary key type: " + realmFieldTypeK);
    }

    private static long getAndVerifyPrimaryKeyColumnIndex(Table table) {
        String strC = OsObjectStore.c(table.c, table.g());
        if (strC != null) {
            return table.i(strC);
        }
        throw new IllegalStateException(table.m() + " has no primary key defined.");
    }

    public static boolean isObjectIdColumn(String str) {
        return OBJECT_ID_COLUMN_NAME.equals(str);
    }

    private static native long nativeCreate(long j, long j2);

    private static native long nativeCreateNewObject(long j, long j2);

    private static native long nativeCreateNewObjectWithLongPrimaryKey(long j, long j2, long j3, long j4, boolean z);

    private static native long nativeCreateNewObjectWithStringPrimaryKey(long j, long j2, long j3, String str);

    private static native long nativeCreateRow(long j, long j2);

    private static native long nativeCreateRowWithLongPrimaryKey(long j, long j2, long j3, long j4, boolean z);

    private static native long nativeCreateRowWithStringPrimaryKey(long j, long j2, long j3, String str);

    private static native long nativeGetFinalizerPtr();

    private static native String nativeGetObjectIdColumName();

    private native void nativeStartListening(long j);

    private native void nativeStopListening(long j);

    private void notifyChangeListeners(String[] strArr) {
        this.observerPairs.b(new a(strArr));
    }

    public <T extends gr2> void addListener(T t, mr2<T> mr2Var) {
        if (this.observerPairs.c()) {
            nativeStartListening(this.nativePtr);
        }
        this.observerPairs.a(new b(t, mr2Var));
    }

    @Override // defpackage.j72
    public long getNativeFinalizerPtr() {
        return nativeFinalizerPtr;
    }

    @Override // defpackage.j72
    public long getNativePtr() {
        return this.nativePtr;
    }

    public <T extends gr2> void removeListener(T t) {
        this.observerPairs.e(t);
        if (this.observerPairs.c()) {
            nativeStopListening(this.nativePtr);
        }
    }

    public void setObserverPairs(io.realm.internal.c<b> cVar) {
        if (!this.observerPairs.c()) {
            throw new IllegalStateException("'observerPairs' is not empty. Listeners have been added before.");
        }
        this.observerPairs = cVar;
        if (cVar.c()) {
            return;
        }
        nativeStartListening(this.nativePtr);
    }

    public <T extends gr2> void removeListener(T t, mr2<T> mr2Var) {
        this.observerPairs.d(t, mr2Var);
        if (this.observerPairs.c()) {
            nativeStopListening(this.nativePtr);
        }
    }
}
