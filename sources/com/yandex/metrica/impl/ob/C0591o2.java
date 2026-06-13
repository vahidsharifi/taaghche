package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.IMetricaService;
import com.yandex.metrica.impl.ob.C0814x1;
import com.yandex.metrica.impl.ob.S;
import defpackage.dz3;
import defpackage.p12;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0591o2 implements C0814x1.c, dz3 {
    private final Z0 a;
    private final C0814x1 b;
    private final Object c;
    private final InterfaceExecutorC0786vn d;

    @NonNull
    private final V6 e;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o2$a */
    public class a extends g {
        public final /* synthetic */ U3 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(U3 u3) {
            super(C0591o2.this, null);
            this.b = u3;
        }

        @Override // com.yandex.metrica.impl.ob.C0591o2.g
        public void a(@NonNull IMetricaService iMetricaService) {
            Z0 z0 = C0591o2.this.a;
            U3 u3 = this.b;
            ((C0566n2) z0).getClass();
            Bundle bundle = new Bundle();
            synchronized (u3) {
                bundle.putParcelable("PROCESS_CFG_OBJ", u3);
            }
            iMetricaService.b(bundle);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o2$b */
    public class b extends g {
        public final /* synthetic */ U3 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(U3 u3) {
            super(C0591o2.this, null);
            this.b = u3;
        }

        @Override // com.yandex.metrica.impl.ob.C0591o2.g
        public void a(@NonNull IMetricaService iMetricaService) {
            Z0 z0 = C0591o2.this.a;
            U3 u3 = this.b;
            ((C0566n2) z0).getClass();
            Bundle bundle = new Bundle();
            synchronized (u3) {
                bundle.putParcelable("PROCESS_CFG_OBJ", u3);
            }
            iMetricaService.a(bundle);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o2$c */
    @VisibleForTesting
    public class c extends d {
        private boolean d;
        private final Gm e;

        @VisibleForTesting
        public c(@NonNull f fVar, @NonNull Gm gm) {
            super(fVar);
            this.d = false;
            this.e = gm;
        }

        @Override // com.yandex.metrica.impl.ob.C0591o2.g
        public boolean b() {
            f fVar = this.b;
            if (fVar.b().h != 0) {
                C0591o2.this.e.a(fVar);
                return false;
            }
            Context contextA = ((C0566n2) C0591o2.this.a).a();
            Intent intentB = H2.b(contextA);
            fVar.b().e = EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT.b();
            intentB.putExtras(fVar.b().b(fVar.a().c()));
            try {
                contextA.startService(intentB);
                return false;
            } catch (Throwable unused) {
                C0591o2.this.e.a(fVar);
                return false;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
        @Override // com.yandex.metrica.impl.ob.C0591o2.g
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public synchronized java.lang.Void call() {
            /*
                r4 = this;
                monitor-enter(r4)
                boolean r0 = r4.d     // Catch: java.lang.Throwable -> L40
                r1 = 0
                if (r0 == 0) goto L8
                monitor-exit(r4)
                return r1
            L8:
                r0 = 1
                r4.d = r0     // Catch: java.lang.Throwable -> L40
                com.yandex.metrica.impl.ob.Gm r2 = r4.e     // Catch: java.lang.Throwable -> L40
                r2.getClass()     // Catch: java.lang.Throwable -> L40
                java.lang.String r3 = r2.b()     // Catch: java.lang.Throwable -> L27
                boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L27
                if (r3 != 0) goto L27
                java.lang.String r2 = r2.b()     // Catch: java.lang.Throwable -> L27
                java.lang.String r3 = ":Metrica"
                boolean r2 = r2.endsWith(r3)     // Catch: java.lang.Throwable -> L27
                if (r2 == 0) goto L27
                goto L28
            L27:
                r0 = 0
            L28:
                if (r0 == 0) goto L31
                com.yandex.metrica.impl.ob.o2$f r0 = r4.b     // Catch: java.lang.Throwable -> L40
                r4.a(r0)     // Catch: java.lang.Throwable -> L40
                monitor-exit(r4)
                return r1
            L31:
                com.yandex.metrica.impl.ob.o2 r0 = com.yandex.metrica.impl.ob.C0591o2.this     // Catch: java.lang.Throwable -> L40
                com.yandex.metrica.impl.ob.x1 r0 = com.yandex.metrica.impl.ob.C0591o2.b(r0)     // Catch: java.lang.Throwable -> L40
                r0.g()     // Catch: java.lang.Throwable -> L40
                java.lang.Void r0 = super.call()     // Catch: java.lang.Throwable -> L40
                monitor-exit(r4)
                return r0
            L40:
                r0 = move-exception
                monitor-exit(r4)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0591o2.c.call():java.lang.Void");
        }

        public void a(@NonNull f fVar) {
            C0591o2.this.e.a(fVar);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o2$d */
    @VisibleForTesting
    public class d extends g {
        public final f b;

        @VisibleForTesting
        public d(f fVar) {
            super(C0591o2.this, null);
            this.b = fVar;
        }

        @Override // com.yandex.metrica.impl.ob.C0591o2.g
        public void a(@NonNull IMetricaService iMetricaService) {
            f fVar = this.b;
            ((C0566n2) C0591o2.this.a).a(iMetricaService, fVar.e(), fVar.b);
        }

        @Override // com.yandex.metrica.impl.ob.C0591o2.g
        public void a(Throwable th) {
        }

        @Override // com.yandex.metrica.impl.ob.C0591o2.g, java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Void call() {
            return call();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o2$e */
    public interface e {
        C0489k0 a(C0489k0 c0489k0);
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o2$f */
    public static class f {
        private C0489k0 a;
        private C0491k2 b;
        private boolean c = false;
        private e d;

        @Nullable
        private HashMap<S.a, Integer> e;

        public f(C0489k0 c0489k0, C0491k2 c0491k2) {
            this.a = c0489k0;
            this.b = new C0491k2(new U3(c0491k2.a()), new CounterConfiguration(c0491k2.b()), c0491k2.e());
        }

        public C0489k0 b() {
            return this.a;
        }

        public HashMap<S.a, Integer> c() {
            return this.e;
        }

        public boolean d() {
            return this.c;
        }

        public C0489k0 e() {
            e eVar = this.d;
            return eVar != null ? eVar.a(this.a) : this.a;
        }

        public String toString() {
            StringBuilder sbA = p12.a("ReportToSend{mReport=");
            sbA.append(this.a);
            sbA.append(", mEnvironment=");
            sbA.append(this.b);
            sbA.append(", mCrash=");
            sbA.append(this.c);
            sbA.append(", mAction=");
            sbA.append(this.d);
            sbA.append(", mTrimmedFields=");
            sbA.append(this.e);
            sbA.append('}');
            return sbA.toString();
        }

        public f a(e eVar) {
            this.d = eVar;
            return this;
        }

        public f a(@NonNull HashMap<S.a, Integer> map) {
            this.e = map;
            return this;
        }

        public f a(boolean z) {
            this.c = z;
            return this;
        }

        public C0491k2 a() {
            return this.b;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o2$g */
    public abstract class g implements Callable<Void> {
        private g() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            int i = 0;
            do {
                try {
                    IMetricaService iMetricaServiceD = C0591o2.this.b.d();
                    if (iMetricaServiceD != null) {
                        try {
                            a(iMetricaServiceD);
                            return null;
                        } catch (RemoteException unused) {
                        }
                    }
                    i++;
                    if (!b() || P1.a()) {
                        break;
                    }
                } catch (Throwable th) {
                    a(th);
                    return null;
                }
            } while (i < 20);
            return null;
        }

        public abstract void a(@NonNull IMetricaService iMetricaService);

        public void a(Throwable th) {
        }

        public boolean b() {
            C0591o2.this.b.b();
            synchronized (C0591o2.this.c) {
                if (!C0591o2.this.b.e()) {
                    try {
                        C0591o2.this.c.wait(500L, 0);
                    } catch (InterruptedException unused) {
                        C0591o2.this.c.notifyAll();
                    }
                }
            }
            return true;
        }

        public /* synthetic */ g(C0591o2 c0591o2, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o2$h */
    @VisibleForTesting
    public class h extends g {
        private final int b;
        private final Bundle c;

        @VisibleForTesting
        public h(C0591o2 c0591o2, @NonNull int i, Bundle bundle) {
            super(c0591o2, null);
            this.b = i;
            this.c = bundle;
        }

        @Override // com.yandex.metrica.impl.ob.C0591o2.g
        public void a(@NonNull IMetricaService iMetricaService) {
            iMetricaService.a(this.b, this.c);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0591o2(Z0 z0) {
        C0566n2 c0566n2 = (C0566n2) z0;
        this(c0566n2, Y.g().d().d(), new V6(c0566n2.a()));
    }

    @Override // com.yandex.metrica.impl.ob.C0814x1.c
    public void onServiceConnected() {
        synchronized (this.c) {
            this.c.notifyAll();
        }
    }

    @Override // com.yandex.metrica.impl.ob.C0814x1.c
    public void onServiceDisconnected() {
    }

    public Future<Void> queuePauseUserSession(@NonNull U3 u3) {
        return ((C0761un) this.d).a(new b(u3));
    }

    public Future<Void> queueReport(f fVar) {
        return ((C0761un) this.d).a(fVar.d() ? new c(fVar, Y.g().h()) : new d(fVar));
    }

    public Future<Void> queueResumeUserSession(@NonNull U3 u3) {
        return ((C0761un) this.d).a(new a(u3));
    }

    public void reportData(int i, @NonNull Bundle bundle) {
        ((C0761un) this.d).a(new h(this, i, bundle));
    }

    public void sendCrash(@NonNull f fVar) {
        c cVar = new c(fVar, Y.g().h());
        if (this.b.e()) {
            try {
                ((FutureTask) ((C0761un) this.d).a(cVar)).get(4L, TimeUnit.SECONDS);
            } catch (Throwable unused) {
            }
        }
        if (cVar.d) {
            return;
        }
        try {
            cVar.call();
        } catch (Throwable unused2) {
        }
    }

    public C0591o2(@NonNull Z0 z0, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull V6 v6) {
        this.c = new Object();
        this.a = z0;
        this.d = interfaceExecutorC0786vn;
        this.e = v6;
        C0814x1 c0814x1C = ((C0566n2) z0).c();
        this.b = c0814x1C;
        c0814x1C.a(this);
    }
}
