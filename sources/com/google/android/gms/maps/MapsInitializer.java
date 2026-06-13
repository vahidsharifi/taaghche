package com.google.android.gms.maps;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class MapsInitializer {
    public static boolean a = false;
    public static Renderer b = Renderer.LEGACY;

    public enum Renderer {
        LEGACY,
        LATEST
    }

    public static synchronized int initialize(@NonNull Context context) {
        return initialize(context, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized int initialize(@androidx.annotation.NonNull android.content.Context r5, @androidx.annotation.Nullable com.google.android.gms.maps.MapsInitializer.Renderer r6, @androidx.annotation.Nullable com.google.android.gms.maps.OnMapsSdkInitializedCallback r7) {
        /*
            java.lang.Class<com.google.android.gms.maps.MapsInitializer> r0 = com.google.android.gms.maps.MapsInitializer.class
            monitor-enter(r0)
            java.lang.String r1 = "Context is null"
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r5, r1)     // Catch: java.lang.Throwable -> L74
            java.lang.String r1 = java.lang.String.valueOf(r6)     // Catch: java.lang.Throwable -> L74
            java.lang.String r2 = "preferredRenderer: "
            r2.concat(r1)     // Catch: java.lang.Throwable -> L74
            boolean r1 = com.google.android.gms.maps.MapsInitializer.a     // Catch: java.lang.Throwable -> L74
            r2 = 0
            if (r1 == 0) goto L1f
            if (r7 == 0) goto L1d
            com.google.android.gms.maps.MapsInitializer$Renderer r5 = com.google.android.gms.maps.MapsInitializer.b     // Catch: java.lang.Throwable -> L74
            r7.onMapsSdkInitialized(r5)     // Catch: java.lang.Throwable -> L74
        L1d:
            monitor-exit(r0)
            return r2
        L1f:
            com.google.android.gms.maps.internal.zzf r1 = com.google.android.gms.maps.internal.zzca.zza(r5, r6)     // Catch: com.google.android.gms.common.GooglePlayServicesNotAvailableException -> L6f java.lang.Throwable -> L74
            com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate r3 = r1.zze()     // Catch: android.os.RemoteException -> L68 java.lang.Throwable -> L74
            com.google.android.gms.maps.CameraUpdateFactory.zza(r3)     // Catch: android.os.RemoteException -> L68 java.lang.Throwable -> L74
            com.google.android.gms.internal.maps.zzi r3 = r1.zzj()     // Catch: android.os.RemoteException -> L68 java.lang.Throwable -> L74
            com.google.android.gms.maps.model.BitmapDescriptorFactory.zza(r3)     // Catch: android.os.RemoteException -> L68 java.lang.Throwable -> L74
            r3 = 1
            com.google.android.gms.maps.MapsInitializer.a = r3     // Catch: java.lang.Throwable -> L74
            r4 = 2
            if (r6 == 0) goto L42
            int r6 = r6.ordinal()     // Catch: java.lang.Throwable -> L74
            if (r6 == 0) goto L43
            if (r6 == r3) goto L40
            goto L42
        L40:
            r3 = 2
            goto L43
        L42:
            r3 = 0
        L43:
            int r6 = r1.zzd()     // Catch: android.os.RemoteException -> L54 java.lang.Throwable -> L74
            if (r6 != r4) goto L4d
            com.google.android.gms.maps.MapsInitializer$Renderer r6 = com.google.android.gms.maps.MapsInitializer.Renderer.LATEST     // Catch: android.os.RemoteException -> L54 java.lang.Throwable -> L74
            com.google.android.gms.maps.MapsInitializer.b = r6     // Catch: android.os.RemoteException -> L54 java.lang.Throwable -> L74
        L4d:
            com.google.android.gms.dynamic.IObjectWrapper r5 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r5)     // Catch: android.os.RemoteException -> L54 java.lang.Throwable -> L74
            r1.zzl(r5, r3)     // Catch: android.os.RemoteException -> L54 java.lang.Throwable -> L74
        L54:
            com.google.android.gms.maps.MapsInitializer$Renderer r5 = com.google.android.gms.maps.MapsInitializer.b     // Catch: java.lang.Throwable -> L74
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: java.lang.Throwable -> L74
            java.lang.String r6 = "loadedRenderer: "
            r6.concat(r5)     // Catch: java.lang.Throwable -> L74
            if (r7 == 0) goto L66
            com.google.android.gms.maps.MapsInitializer$Renderer r5 = com.google.android.gms.maps.MapsInitializer.b     // Catch: java.lang.Throwable -> L74
            r7.onMapsSdkInitialized(r5)     // Catch: java.lang.Throwable -> L74
        L66:
            monitor-exit(r0)
            return r2
        L68:
            r5 = move-exception
            com.google.android.gms.maps.model.RuntimeRemoteException r6 = new com.google.android.gms.maps.model.RuntimeRemoteException     // Catch: java.lang.Throwable -> L74
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L74
            throw r6     // Catch: java.lang.Throwable -> L74
        L6f:
            r5 = move-exception
            int r5 = r5.errorCode     // Catch: java.lang.Throwable -> L74
            monitor-exit(r0)
            return r5
        L74:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.maps.MapsInitializer.initialize(android.content.Context, com.google.android.gms.maps.MapsInitializer$Renderer, com.google.android.gms.maps.OnMapsSdkInitializedCallback):int");
    }
}
