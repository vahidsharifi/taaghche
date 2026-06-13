package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0787w;

/* JADX INFO: loaded from: classes2.dex */
class Dd implements InterfaceC0652qd {

    @NonNull
    private final Context a;

    @NonNull
    private Ti b;

    @Nullable
    private volatile Xc c;

    @NonNull
    private final C8 d;

    @NonNull
    private final B8 e;

    @NonNull
    private final Rm f;

    @NonNull
    private final Rd g;

    @NonNull
    private final C0787w h;

    @NonNull
    private final C0787w.c i;

    @NonNull
    private final InterfaceExecutorC0786vn j;
    private boolean k;

    public class a implements C0787w.c {
        public a() {
        }

        @Override // com.yandex.metrica.impl.ob.C0787w.c
        @AnyThread
        public void a() {
            Dd.this.k = true;
            Dd.this.b();
        }
    }

    public Dd(@NonNull Context context, @NonNull Ti ti, @Nullable Xc xc, @NonNull C8 c8, @NonNull B8 b8, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this(context, ti, xc, c8, b8, interfaceExecutorC0786vn, new Qm(), new Rd(), P0.i().a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AnyThread
    public void b() {
        R1 r1L = P0.i().l();
        Xc xc = this.c;
        if (xc == null || r1L == null) {
            return;
        }
        r1L.b(this.g.a(this.a, this.b, xc, this));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0652qd
    @AnyThread
    public void a() {
        if (a(this.d) || a(this.e)) {
            if (!this.k) {
                this.h.a(C0787w.c, this.j, this.i);
            } else {
                b();
            }
        }
    }

    @VisibleForTesting
    public Dd(@NonNull Context context, @NonNull Ti ti, @Nullable Xc xc, @NonNull C8 c8, @NonNull B8 b8, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull Rm rm, @NonNull Rd rd, @NonNull C0787w c0787w) {
        this.k = false;
        this.a = context;
        this.c = xc;
        this.b = ti;
        this.d = c8;
        this.e = b8;
        this.j = interfaceExecutorC0786vn;
        this.f = rm;
        this.g = rd;
        this.h = c0787w;
        this.i = new a();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003b  */
    @androidx.annotation.AnyThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(com.yandex.metrica.impl.ob.AbstractC0671r8 r10) {
        /*
            r9 = this;
            com.yandex.metrica.impl.ob.Xc r0 = r9.c
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L3f
            com.yandex.metrica.impl.ob.Xc r0 = r9.c
            if (r0 == 0) goto L1c
            int r0 = r0.c
            long r3 = (long) r0
            long r5 = r10.c()
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 < 0) goto L17
            r0 = 1
            goto L18
        L17:
            r0 = 0
        L18:
            if (r0 == 0) goto L1c
            r0 = 1
            goto L1d
        L1c:
            r0 = 0
        L1d:
            if (r0 != 0) goto L40
            com.yandex.metrica.impl.ob.Xc r0 = r9.c
            if (r0 == 0) goto L3b
            long r3 = r0.e
            com.yandex.metrica.impl.ob.Rm r0 = r9.f
            long r5 = r0.a()
            long r7 = r10.b()
            long r5 = r5 - r7
            int r10 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r10 <= 0) goto L36
            r10 = 1
            goto L37
        L36:
            r10 = 0
        L37:
            if (r10 == 0) goto L3b
            r10 = 1
            goto L3c
        L3b:
            r10 = 0
        L3c:
            if (r10 == 0) goto L3f
            goto L40
        L3f:
            r1 = 0
        L40:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.Dd.a(com.yandex.metrica.impl.ob.r8):boolean");
    }

    public void a(@NonNull Ti ti) {
        this.b = ti;
    }

    public void a(@Nullable Xc xc) {
        this.c = xc;
    }
}
