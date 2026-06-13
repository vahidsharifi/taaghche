package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class P2<T> extends Q0<T> {
    public P2(long j, long j2) {
        super(j, j2);
    }

    @Override // com.yandex.metrica.impl.ob.Q0
    @Nullable
    public synchronized T a() {
        return (T) super.a();
    }

    @Override // com.yandex.metrica.impl.ob.Q0
    public synchronized void b(@NonNull T t) {
        super.b(t);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    @Override // com.yandex.metrica.impl.ob.Q0
    @androidx.annotation.AnyThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean b() {
        /*
            r1 = this;
            monitor-enter(r1)
            com.yandex.metrica.impl.ob.O<T> r0 = r1.a     // Catch: java.lang.Throwable -> L17
            boolean r0 = r0.b()     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L14
            com.yandex.metrica.impl.ob.O<T> r0 = r1.a     // Catch: java.lang.Throwable -> L17
            boolean r0 = r0.d()     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L12
            goto L14
        L12:
            r0 = 0
            goto L15
        L14:
            r0 = 1
        L15:
            monitor-exit(r1)
            return r0
        L17:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.P2.b():boolean");
    }
}
