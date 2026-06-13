package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.YandexMetrica;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class T3 {

    @Nullable
    private final U3 a;

    @NonNull
    private final CounterConfiguration b;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048 A[Catch: all -> 0x00b0, TryCatch #1 {, blocks: (B:11:0x0021, B:13:0x0029, B:14:0x002f, B:16:0x003b, B:19:0x003e, B:20:0x003f, B:21:0x0040, B:23:0x0048, B:24:0x004e, B:26:0x005a, B:29:0x005d, B:30:0x005e, B:31:0x005f, B:33:0x0067, B:34:0x006d, B:40:0x007e, B:43:0x0081, B:44:0x0082, B:45:0x0083, B:47:0x008b, B:49:0x0099, B:50:0x009f, B:52:0x00a7, B:55:0x00aa, B:56:0x00ab, B:35:0x006e, B:39:0x0077, B:51:0x00a0, B:25:0x004f, B:15:0x0030), top: B:66:0x0021, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005f A[Catch: all -> 0x00b0, TryCatch #1 {, blocks: (B:11:0x0021, B:13:0x0029, B:14:0x002f, B:16:0x003b, B:19:0x003e, B:20:0x003f, B:21:0x0040, B:23:0x0048, B:24:0x004e, B:26:0x005a, B:29:0x005d, B:30:0x005e, B:31:0x005f, B:33:0x0067, B:34:0x006d, B:40:0x007e, B:43:0x0081, B:44:0x0082, B:45:0x0083, B:47:0x008b, B:49:0x0099, B:50:0x009f, B:52:0x00a7, B:55:0x00aa, B:56:0x00ab, B:35:0x006e, B:39:0x0077, B:51:0x00a0, B:25:0x004f, B:15:0x0030), top: B:66:0x0021, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0067 A[Catch: all -> 0x00b0, TryCatch #1 {, blocks: (B:11:0x0021, B:13:0x0029, B:14:0x002f, B:16:0x003b, B:19:0x003e, B:20:0x003f, B:21:0x0040, B:23:0x0048, B:24:0x004e, B:26:0x005a, B:29:0x005d, B:30:0x005e, B:31:0x005f, B:33:0x0067, B:34:0x006d, B:40:0x007e, B:43:0x0081, B:44:0x0082, B:45:0x0083, B:47:0x008b, B:49:0x0099, B:50:0x009f, B:52:0x00a7, B:55:0x00aa, B:56:0x00ab, B:35:0x006e, B:39:0x0077, B:51:0x00a0, B:25:0x004f, B:15:0x0030), top: B:66:0x0021, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083 A[Catch: all -> 0x00b0, TryCatch #1 {, blocks: (B:11:0x0021, B:13:0x0029, B:14:0x002f, B:16:0x003b, B:19:0x003e, B:20:0x003f, B:21:0x0040, B:23:0x0048, B:24:0x004e, B:26:0x005a, B:29:0x005d, B:30:0x005e, B:31:0x005f, B:33:0x0067, B:34:0x006d, B:40:0x007e, B:43:0x0081, B:44:0x0082, B:45:0x0083, B:47:0x008b, B:49:0x0099, B:50:0x009f, B:52:0x00a7, B:55:0x00aa, B:56:0x00ab, B:35:0x006e, B:39:0x0077, B:51:0x00a0, B:25:0x004f, B:15:0x0030), top: B:66:0x0021, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public T3(@androidx.annotation.NonNull android.os.Bundle r5) {
        /*
            r4 = this;
            r4.<init>()
            com.yandex.metrica.impl.ob.U3 r0 = com.yandex.metrica.impl.ob.U3.a(r5)
            r4.a = r0
            r0 = 0
            if (r5 == 0) goto L15
            java.lang.String r1 = "COUNTER_CFG_OBJ"
            android.os.Parcelable r1 = r5.getParcelable(r1)     // Catch: java.lang.Throwable -> Lad
            com.yandex.metrica.CounterConfiguration r1 = (com.yandex.metrica.CounterConfiguration) r1     // Catch: java.lang.Throwable -> Lad
            r0 = r1
        L15:
            if (r0 != 0) goto L1c
            com.yandex.metrica.CounterConfiguration r0 = new com.yandex.metrica.CounterConfiguration
            r0.<init>()
        L1c:
            monitor-enter(r0)
            if (r5 != 0) goto L21
            goto Lac
        L21:
            java.lang.String r1 = "CFG_DISPATCH_PERIOD"
            int r1 = r5.getInt(r1)     // Catch: java.lang.Throwable -> Lb0
            if (r1 == 0) goto L40
            java.lang.String r1 = "CFG_DISPATCH_PERIOD"
            int r1 = r5.getInt(r1)     // Catch: java.lang.Throwable -> Lb0
            monitor-enter(r0)     // Catch: java.lang.Throwable -> Lb0
            android.content.ContentValues r2 = r0.a     // Catch: java.lang.Throwable -> L3d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L3d
            java.lang.String r3 = "CFG_DISPATCH_PERIOD"
            r2.put(r3, r1)     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb0
            goto L40
        L3d:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb0
            throw r5     // Catch: java.lang.Throwable -> Lb0
        L40:
            java.lang.String r1 = "CFG_SESSION_TIMEOUT"
            int r1 = r5.getInt(r1)     // Catch: java.lang.Throwable -> Lb0
            if (r1 == 0) goto L5f
            java.lang.String r1 = "CFG_SESSION_TIMEOUT"
            int r1 = r5.getInt(r1)     // Catch: java.lang.Throwable -> Lb0
            monitor-enter(r0)     // Catch: java.lang.Throwable -> Lb0
            android.content.ContentValues r2 = r0.a     // Catch: java.lang.Throwable -> L5c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r3 = "CFG_SESSION_TIMEOUT"
            r2.put(r3, r1)     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb0
            goto L5f
        L5c:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb0
            throw r5     // Catch: java.lang.Throwable -> Lb0
        L5f:
            java.lang.String r1 = "CFG_MAX_REPORTS_COUNT"
            int r1 = r5.getInt(r1)     // Catch: java.lang.Throwable -> Lb0
            if (r1 == 0) goto L83
            java.lang.String r1 = "CFG_MAX_REPORTS_COUNT"
            int r1 = r5.getInt(r1)     // Catch: java.lang.Throwable -> Lb0
            monitor-enter(r0)     // Catch: java.lang.Throwable -> Lb0
            android.content.ContentValues r2 = r0.a     // Catch: java.lang.Throwable -> L80
            java.lang.String r3 = "CFG_MAX_REPORTS_COUNT"
            if (r1 > 0) goto L77
            r1 = 2147483647(0x7fffffff, float:NaN)
        L77:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L80
            r2.put(r3, r1)     // Catch: java.lang.Throwable -> L80
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb0
            goto L83
        L80:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb0
            throw r5     // Catch: java.lang.Throwable -> Lb0
        L83:
            java.lang.String r1 = "CFG_API_KEY"
            java.lang.String r1 = r5.getString(r1)     // Catch: java.lang.Throwable -> Lb0
            if (r1 == 0) goto Lac
            java.lang.String r1 = "CFG_API_KEY"
            java.lang.String r1 = r5.getString(r1)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r2 = "-1"
            boolean r1 = r2.equals(r1)     // Catch: java.lang.Throwable -> Lb0
            if (r1 != 0) goto Lac
            java.lang.String r1 = "CFG_API_KEY"
            java.lang.String r5 = r5.getString(r1)     // Catch: java.lang.Throwable -> Lb0
            monitor-enter(r0)     // Catch: java.lang.Throwable -> Lb0
            android.content.ContentValues r1 = r0.a     // Catch: java.lang.Throwable -> La9
            java.lang.String r2 = "CFG_API_KEY"
            r1.put(r2, r5)     // Catch: java.lang.Throwable -> La9
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb0
            goto Lac
        La9:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb0
            throw r5     // Catch: java.lang.Throwable -> Lb0
        Lac:
            monitor-exit(r0)
        Lad:
            r4.b = r0
            return
        Lb0:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.T3.<init>(android.os.Bundle):void");
    }

    @NonNull
    public U3 a() {
        return this.a;
    }

    @NonNull
    public CounterConfiguration b() {
        return this.b;
    }

    public String toString() {
        StringBuilder sbA = p12.a("ClientConfiguration{mProcessConfiguration=");
        sbA.append(this.a);
        sbA.append(", mCounterConfiguration=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }

    public static boolean a(@Nullable T3 t3, @NonNull Context context) {
        return (t3.a != null && context.getPackageName().equals(t3.a.f()) && t3.a.i() == YandexMetrica.getLibraryApiLevel()) ? false : true;
    }

    public T3(@NonNull U3 u3, @NonNull CounterConfiguration counterConfiguration) {
        this.a = u3;
        this.b = counterConfiguration;
    }
}
