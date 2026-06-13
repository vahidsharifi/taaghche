package io.realm.internal;

import defpackage.ad0;
import defpackage.j72;
import defpackage.va2;
import io.realm.CompactOnLaunchCallback;
import io.realm.internal.SharedRealm;
import io.realm.log.RealmLog;
import io.realm.m;
import java.net.URI;
import java.net.URISyntaxException;

/* JADX INFO: loaded from: classes2.dex */
public class OsRealmConfig implements j72 {
    public static final long g = nativeGetFinalizerPtr();
    public final m a;
    public final long b;
    public final b c = new b();
    public final CompactOnLaunchCallback d;
    public final SharedRealm.MigrationCallback e;
    public final SharedRealm.InitializationCallback f;

    public static class a {
        public m a;
        public OsSchemaInfo b = null;
        public SharedRealm.MigrationCallback c = null;
        public SharedRealm.InitializationCallback d = null;
        public boolean e = false;

        public a(m mVar) {
            this.a = mVar;
        }
    }

    public OsRealmConfig(m mVar, boolean z, OsSchemaInfo osSchemaInfo, SharedRealm.MigrationCallback migrationCallback, SharedRealm.InitializationCallback initializationCallback) {
        this.a = mVar;
        long jNativeCreate = nativeCreate(mVar.c, false, true);
        this.b = jNativeCreate;
        b.b.a(this);
        va2.a().getClass();
        Object[] objArr = new Object[8];
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        String str3 = (String) objArr[2];
        int i = 3;
        String str4 = (String) objArr[3];
        Boolean bool = Boolean.TRUE;
        boolean zEquals = bool.equals(objArr[4]);
        String str5 = (String) objArr[5];
        Byte b = (Byte) objArr[6];
        boolean zEquals2 = bool.equals(objArr[7]);
        byte[] bArrA = mVar.a();
        if (bArrA != null) {
            nativeSetEncryptionKey(jNativeCreate, bArrA);
        }
        nativeSetInMemory(jNativeCreate, mVar.i == 2);
        nativeEnableChangeNotification(jNativeCreate, z);
        if (mVar.o) {
            i = 2;
        } else if (!mVar.m) {
            i = str2 != null ? 5 : mVar.h ? 4 : 6;
        }
        long j = mVar.f;
        long j2 = osSchemaInfo == null ? 0L : osSchemaInfo.a;
        this.e = migrationCallback;
        nativeSetSchemaConfig(jNativeCreate, ad0.a(i), j, j2, migrationCallback);
        CompactOnLaunchCallback compactOnLaunchCallback = mVar.n;
        this.d = compactOnLaunchCallback;
        if (compactOnLaunchCallback != null) {
            nativeSetCompactOnLaunchCallback(jNativeCreate, compactOnLaunchCallback);
        }
        this.f = initializationCallback;
        if (initializationCallback != null) {
            nativeSetInitializationCallback(jNativeCreate, initializationCallback);
        }
        if (str2 != null) {
            try {
                new URI(nativeCreateAndSetSyncConfig(jNativeCreate, str2, str3, str, str4, zEquals2, b.byteValue()));
            } catch (URISyntaxException e) {
                RealmLog.a(6, e, "Cannot create a URI from the Realm URL address", new Object[0]);
            }
            nativeSetSyncConfigSslSettings(this.b, zEquals, str5);
        }
    }

    private static native long nativeCreate(String str, boolean z, boolean z2);

    private static native String nativeCreateAndSetSyncConfig(long j, String str, String str2, String str3, String str4, boolean z, byte b);

    private static native void nativeEnableChangeNotification(long j, boolean z);

    private static native long nativeGetFinalizerPtr();

    private static native void nativeSetCompactOnLaunchCallback(long j, CompactOnLaunchCallback compactOnLaunchCallback);

    private static native void nativeSetEncryptionKey(long j, byte[] bArr);

    private static native void nativeSetInMemory(long j, boolean z);

    private native void nativeSetInitializationCallback(long j, SharedRealm.InitializationCallback initializationCallback);

    private native void nativeSetSchemaConfig(long j, byte b, long j2, long j3, SharedRealm.MigrationCallback migrationCallback);

    private static native void nativeSetSyncConfigSslSettings(long j, boolean z, String str);

    @Override // defpackage.j72
    public final long getNativeFinalizerPtr() {
        return g;
    }

    @Override // defpackage.j72
    public final long getNativePtr() {
        return this.b;
    }
}
