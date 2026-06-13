package io.realm.internal;

import defpackage.j72;
import defpackage.wc2;

/* JADX INFO: loaded from: classes2.dex */
public class OsCollectionChangeSet implements wc2, j72 {
    public static long b = nativeGetFinalizerPtr();
    public final long a;

    public OsCollectionChangeSet(long j) {
        this.a = j;
        b.b.a(this);
    }

    private static native long nativeGetFinalizerPtr();

    private static native int[] nativeGetIndices(long j, int i);

    private static native int[] nativeGetRanges(long j, int i);

    @Override // defpackage.j72
    public final long getNativeFinalizerPtr() {
        return b;
    }

    @Override // defpackage.j72
    public final long getNativePtr() {
        return this.a;
    }
}
