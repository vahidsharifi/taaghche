package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import defpackage.hy3;
import defpackage.ly3;
import defpackage.vx3;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0526lc {
    private volatile C0501kc a;
    private CountDownLatch b = new CountDownLatch(1);
    private final long c = 20;
    private final vx3 d = new a();
    private final Context e;
    private final ly3 f;

    @VisibleForTesting
    public C0526lc(Context context, ly3 ly3Var) {
        this.e = context;
        this.f = ly3Var;
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lc$a */
    public static final class a implements vx3 {
        public a() {
        }

        @Override // defpackage.vx3
        @MainThread
        public void a(String str, hy3 hy3Var) {
            C0526lc.this.a = new C0501kc(str, hy3Var);
            C0526lc.this.b.countDown();
        }

        @Override // defpackage.vx3
        @MainThread
        public void a(Throwable th) {
            C0526lc.this.b.countDown();
        }
    }

    @WorkerThread
    public final synchronized C0501kc a() {
        C0501kc c0501kc;
        if (this.a == null) {
            try {
                this.b = new CountDownLatch(1);
                this.f.a(this.e, this.d);
                this.b.await(this.c, TimeUnit.SECONDS);
            } catch (Throwable unused) {
            }
        }
        c0501kc = this.a;
        if (c0501kc == null) {
            c0501kc = new C0501kc(null, hy3.UNKNOWN);
            this.a = c0501kc;
        }
        return c0501kc;
    }
}
