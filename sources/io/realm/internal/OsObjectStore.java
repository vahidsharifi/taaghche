package io.realm.internal;

import io.realm.m;

/* JADX INFO: loaded from: classes2.dex */
public class OsObjectStore {
    public static boolean a(m mVar, Runnable runnable) {
        return nativeCallWithLock(mVar.c, runnable);
    }

    public static boolean b(SharedRealm sharedRealm, String str) {
        return nativeDeleteTableForObject(sharedRealm.getNativePtr(), str);
    }

    public static String c(SharedRealm sharedRealm, String str) {
        return nativeGetPrimaryKeyForObject(sharedRealm.getNativePtr(), str);
    }

    public static long d(SharedRealm sharedRealm) {
        return nativeGetSchemaVersion(sharedRealm.getNativePtr());
    }

    public static void e(SharedRealm sharedRealm, String str, String str2) {
        nativeSetPrimaryKeyForObject(sharedRealm.getNativePtr(), str, str2);
    }

    public static void f(SharedRealm sharedRealm) {
        nativeSetSchemaVersion(sharedRealm.getNativePtr(), -1L);
    }

    private static native boolean nativeCallWithLock(String str, Runnable runnable);

    private static native boolean nativeDeleteTableForObject(long j, String str);

    private static native String nativeGetPrimaryKeyForObject(long j, String str);

    private static native long nativeGetSchemaVersion(long j);

    private static native void nativeSetPrimaryKeyForObject(long j, String str, String str2);

    private static native void nativeSetSchemaVersion(long j, long j2);
}
