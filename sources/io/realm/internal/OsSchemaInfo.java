package io.realm.internal;

import defpackage.j72;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class OsSchemaInfo implements j72 {
    public static final long b = nativeGetFinalizerPtr();
    public long a;

    public OsSchemaInfo(Collection<OsObjectSchemaInfo> collection) {
        long[] jArr = new long[collection.size()];
        Iterator<OsObjectSchemaInfo> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            jArr[i] = it.next().a;
            i++;
        }
        this.a = nativeCreateFromList(jArr);
        b.b.a(this);
    }

    private static native long nativeCreateFromList(long[] jArr);

    private static native long nativeGetFinalizerPtr();

    private static native long nativeGetObjectSchemaInfo(long j, String str);

    public final OsObjectSchemaInfo a(String str) {
        return new OsObjectSchemaInfo(nativeGetObjectSchemaInfo(this.a, str));
    }

    @Override // defpackage.j72
    public final long getNativeFinalizerPtr() {
        return b;
    }

    @Override // defpackage.j72
    public final long getNativePtr() {
        return this.a;
    }

    public OsSchemaInfo(long j) {
        this.a = j;
    }
}
