package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0739u1 extends J {
    public C0739u1(Context context, U3 u3, @NonNull com.yandex.metrica.a aVar, C0566n2 c0566n2) {
        this(context, u3, aVar, c0566n2, new K0(context));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036 A[Catch: all -> 0x00af, TryCatch #2 {, blocks: (B:4:0x000a, B:6:0x0012, B:8:0x001a, B:11:0x001d, B:12:0x001e, B:13:0x001f, B:15:0x0036, B:16:0x003a, B:18:0x0046, B:21:0x0049, B:22:0x004a, B:23:0x004b, B:25:0x0053, B:26:0x005a, B:28:0x0062, B:29:0x0069, B:30:0x006e, B:17:0x003b, B:7:0x0013), top: B:40:0x000a, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053 A[Catch: all -> 0x00af, TryCatch #2 {, blocks: (B:4:0x000a, B:6:0x0012, B:8:0x001a, B:11:0x001d, B:12:0x001e, B:13:0x001f, B:15:0x0036, B:16:0x003a, B:18:0x0046, B:21:0x0049, B:22:0x004a, B:23:0x004b, B:25:0x0053, B:26:0x005a, B:28:0x0062, B:29:0x0069, B:30:0x006e, B:17:0x003b, B:7:0x0013), top: B:40:0x000a, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0062 A[Catch: all -> 0x00af, TryCatch #2 {, blocks: (B:4:0x000a, B:6:0x0012, B:8:0x001a, B:11:0x001d, B:12:0x001e, B:13:0x001f, B:15:0x0036, B:16:0x003a, B:18:0x0046, B:21:0x0049, B:22:0x004a, B:23:0x004b, B:25:0x0053, B:26:0x005a, B:28:0x0062, B:29:0x0069, B:30:0x006e, B:17:0x003b, B:7:0x0013), top: B:40:0x000a, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private C0739u1(@androidx.annotation.NonNull android.content.Context r16, @androidx.annotation.NonNull com.yandex.metrica.impl.ob.U3 r17, @androidx.annotation.NonNull com.yandex.metrica.a r18, @androidx.annotation.NonNull com.yandex.metrica.impl.ob.C0566n2 r19, @androidx.annotation.NonNull com.yandex.metrica.impl.ob.K0 r20) {
        /*
            r15 = this;
            r0 = r18
            com.yandex.metrica.impl.ob.k2 r5 = new com.yandex.metrica.impl.ob.k2
            com.yandex.metrica.CounterConfiguration r1 = new com.yandex.metrica.CounterConfiguration
            r1.<init>()
            monitor-enter(r1)
            java.lang.String r2 = r0.apiKey     // Catch: java.lang.Throwable -> Laf
            boolean r3 = com.yandex.metrica.impl.ob.U2.a(r2)     // Catch: java.lang.Throwable -> Laf
            if (r3 == 0) goto L1f
            monitor-enter(r1)     // Catch: java.lang.Throwable -> Laf
            android.content.ContentValues r3 = r1.a     // Catch: java.lang.Throwable -> L1c
            java.lang.String r4 = "CFG_API_KEY"
            r3.put(r4, r2)     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Laf
            goto L1f
        L1c:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Laf
            throw r0     // Catch: java.lang.Throwable -> Laf
        L1f:
            java.lang.Integer r2 = r0.sessionTimeout     // Catch: java.lang.Throwable -> Laf
            r1.j(r2)     // Catch: java.lang.Throwable -> Laf
            java.lang.Integer r2 = r0.a     // Catch: java.lang.Throwable -> Laf
            r1.e(r2)     // Catch: java.lang.Throwable -> Laf
            java.lang.Integer r2 = r0.b     // Catch: java.lang.Throwable -> Laf
            r1.f(r2)     // Catch: java.lang.Throwable -> Laf
            java.lang.Boolean r2 = r0.logs     // Catch: java.lang.Throwable -> Laf
            boolean r3 = com.yandex.metrica.impl.ob.U2.a(r2)     // Catch: java.lang.Throwable -> Laf
            if (r3 == 0) goto L4b
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> Laf
            monitor-enter(r1)     // Catch: java.lang.Throwable -> Laf
            android.content.ContentValues r3 = r1.a     // Catch: java.lang.Throwable -> L48
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L48
            java.lang.String r4 = "CFG_IS_LOG_ENABLED"
            r3.put(r4, r2)     // Catch: java.lang.Throwable -> L48
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Laf
            goto L4b
        L48:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Laf
            throw r0     // Catch: java.lang.Throwable -> Laf
        L4b:
            java.lang.Boolean r2 = r0.statisticsSending     // Catch: java.lang.Throwable -> Laf
            boolean r3 = com.yandex.metrica.impl.ob.U2.a(r2)     // Catch: java.lang.Throwable -> Laf
            if (r3 == 0) goto L5a
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> Laf
            r1.i(r2)     // Catch: java.lang.Throwable -> Laf
        L5a:
            java.lang.Integer r2 = r0.maxReportsInDatabaseCount     // Catch: java.lang.Throwable -> Laf
            boolean r3 = com.yandex.metrica.impl.ob.U2.a(r2)     // Catch: java.lang.Throwable -> Laf
            if (r3 == 0) goto L69
            android.content.ContentValues r3 = r1.a     // Catch: java.lang.Throwable -> Laf
            java.lang.String r4 = "MAX_REPORTS_IN_DB_COUNT"
            r3.put(r4, r2)     // Catch: java.lang.Throwable -> Laf
        L69:
            java.lang.String r2 = r0.apiKey     // Catch: java.lang.Throwable -> Laf
            r1.h(r2)     // Catch: java.lang.Throwable -> Laf
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Laf
            java.lang.String r2 = r0.userProfileID
            r3 = r17
            r5.<init>(r3, r1, r2)
            com.yandex.metrica.impl.ob.Y r1 = com.yandex.metrica.impl.ob.Y.g()
            com.yandex.metrica.impl.ob.Km r7 = r1.j()
            com.yandex.metrica.impl.ob.Ah r8 = new com.yandex.metrica.impl.ob.Ah
            r8.<init>()
            com.yandex.metrica.impl.ob.zh r9 = new com.yandex.metrica.impl.ob.zh
            r1 = 0
            r9.<init>(r1, r1)
            com.yandex.metrica.impl.ob.F7 r10 = new com.yandex.metrica.impl.ob.F7
            r10.<init>()
            com.yandex.metrica.impl.ob.A7 r11 = new com.yandex.metrica.impl.ob.A7
            r11.<init>()
            com.yandex.metrica.impl.ob.u7 r12 = new com.yandex.metrica.impl.ob.u7
            r12.<init>()
            com.yandex.metrica.impl.ob.s7 r13 = new com.yandex.metrica.impl.ob.s7
            r13.<init>()
            com.yandex.metrica.impl.ob.a7 r14 = new com.yandex.metrica.impl.ob.a7
            r6 = r20
            r14.<init>(r6)
            r1 = r15
            r2 = r16
            r3 = r19
            r4 = r18
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        Laf:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Laf
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0739u1.<init>(android.content.Context, com.yandex.metrica.impl.ob.U3, com.yandex.metrica.a, com.yandex.metrica.impl.ob.n2, com.yandex.metrica.impl.ob.K0):void");
    }

    @VisibleForTesting
    public C0739u1(Context context, C0566n2 c0566n2, @NonNull com.yandex.metrica.a aVar, C0491k2 c0491k2, @NonNull K0 k0, @NonNull Km km, @NonNull Ah ah, @NonNull C0885zh c0885zh, @NonNull F7 f7, @NonNull A7 a7, @NonNull C0745u7 c0745u7, @NonNull C0695s7 c0695s7, @NonNull C0244a7 c0244a7) {
        super(context, c0566n2, c0491k2, k0, km, ah.a(c0566n2.b(), aVar.apiKey, false), c0885zh, f7, a7, c0745u7, c0695s7, c0244a7);
    }
}
