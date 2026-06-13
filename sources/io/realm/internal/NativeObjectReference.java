package io.realm.internal;

import defpackage.j72;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes2.dex */
final class NativeObjectReference extends PhantomReference<j72> {
    public static a f = new a();
    public final long a;
    public final long b;
    public final b c;
    public NativeObjectReference d;
    public NativeObjectReference e;

    public static class a {
        public NativeObjectReference a;
    }

    public NativeObjectReference(b bVar, j72 j72Var, ReferenceQueue<? super j72> referenceQueue) {
        super(j72Var, referenceQueue);
        this.a = j72Var.getNativePtr();
        this.b = j72Var.getNativeFinalizerPtr();
        this.c = bVar;
        a aVar = f;
        synchronized (aVar) {
            this.d = null;
            NativeObjectReference nativeObjectReference = aVar.a;
            this.e = nativeObjectReference;
            if (nativeObjectReference != null) {
                nativeObjectReference.d = this;
            }
            aVar.a = this;
        }
    }

    private static native void nativeCleanUp(long j, long j2);

    public final void a() {
        synchronized (this.c) {
            nativeCleanUp(this.b, this.a);
        }
        a aVar = f;
        synchronized (aVar) {
            NativeObjectReference nativeObjectReference = this.e;
            NativeObjectReference nativeObjectReference2 = this.d;
            this.e = null;
            this.d = null;
            if (nativeObjectReference2 != null) {
                nativeObjectReference2.e = nativeObjectReference;
            } else {
                aVar.a = nativeObjectReference;
            }
            if (nativeObjectReference != null) {
                nativeObjectReference.d = nativeObjectReference2;
            }
        }
    }
}
