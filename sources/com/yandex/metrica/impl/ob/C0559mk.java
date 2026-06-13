package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0580ng;
import java.util.Collection;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0559mk extends Uj {

    @Nullable
    private final TelephonyManager a;
    private PhoneStateListener b;
    private boolean c;
    private Ti d;

    @Nullable
    private Xc e;
    private final O<Dk> f;
    private final O<Collection<Yj>> g;

    @NonNull
    private final InterfaceExecutorC0786vn h;
    private final Context i;
    private final C0257ak j;
    private final C0863yk k;
    private final Vj l;

    @NonNull
    private final C0603oe m;

    @NonNull
    private C0454ie n;

    @NonNull
    private InterfaceC0634pk o;

    @NonNull
    private final InterfaceC0478je p;

    @NonNull
    private final F3 q;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mk$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0559mk.this.b = new d(C0559mk.this, null);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mk$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C0559mk.this.c) {
                return;
            }
            C0559mk.this.c = true;
            if (C0559mk.this.b == null || C0559mk.this.a == null) {
                return;
            }
            try {
                C0559mk.this.a.listen(C0559mk.this.b, 256);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mk$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C0559mk.this.c) {
                C0559mk.this.c = false;
                C0559mk.this.q.a(C0559mk.this);
                if (C0559mk.this.b == null || C0559mk.this.a == null) {
                    return;
                }
                try {
                    C0559mk.this.a.listen(C0559mk.this.b, 0);
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mk$d */
    public class d extends PhoneStateListener {
        private d() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            super.onSignalStrengthsChanged(signalStrength);
            C0559mk.a(C0559mk.this, signalStrength);
        }

        public /* synthetic */ d(C0559mk c0559mk, a aVar) {
            this();
        }
    }

    public C0559mk(@NonNull Context context, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this(context, new C0603oe(), interfaceExecutorC0786vn);
    }

    public Context e() {
        return this.i;
    }

    @Nullable
    public TelephonyManager f() {
        return this.a;
    }

    @VisibleForTesting
    public synchronized Dk g() {
        Yj yjB;
        if (this.f.b() || this.f.d()) {
            Dk dk = new Dk(this.j, this.k, this.l);
            Yj yjB2 = dk.b();
            if (yjB2 != null && yjB2.p() == null && !this.f.b() && (yjB = this.f.a().b()) != null) {
                dk.b().a(yjB.p());
            }
            this.f.a(dk);
        }
        return this.f.a();
    }

    public C0559mk(@NonNull Context context, @NonNull C0603oe c0603oe, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this(context, c0603oe, new C0454ie(c0603oe.a()), interfaceExecutorC0786vn, U2.a(17) ? new Wj() : new Xj(), new C0239a2(), F3.a());
    }

    @Override // com.yandex.metrica.impl.ob.Uj
    public synchronized void b() {
        ((C0761un) this.h).execute(new c());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean c() {
        /*
            r1 = this;
            monitor-enter(r1)
            com.yandex.metrica.impl.ob.Xc r0 = r1.e     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto Lb
            boolean r0 = r0.l     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            monitor-exit(r1)
            return r0
        Le:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0559mk.c():boolean");
    }

    public synchronized boolean d() {
        Ti ti;
        synchronized (this) {
            ti = this.d;
        }
        return (ti != null) && ti.f().t;
        return (ti != null) && ti.f().t;
    }

    @Override // com.yandex.metrica.impl.ob.Uj
    public synchronized void a() {
        ((C0761un) this.h).execute(new b());
    }

    @Override // com.yandex.metrica.impl.ob.Uj
    public synchronized void a(Ek ek) {
        if (ek != null) {
            ek.a(g());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f A[Catch: all -> 0x009b, LOOP:0: B:29:0x004f->B:34:0x0066, LOOP_START, PHI: r5
      0x004f: PHI (r5v2 int) = (r5v1 int), (r5v3 int) binds: [B:28:0x004d, B:34:0x0066] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {, blocks: (B:5:0x0004, B:7:0x000c, B:47:0x008e, B:9:0x0014, B:11:0x0025, B:13:0x002f, B:20:0x003c, B:22:0x003f, B:27:0x0049, B:29:0x004f, B:31:0x0055, B:33:0x0063, B:34:0x0066, B:36:0x006a, B:37:0x006b, B:38:0x006c, B:40:0x0072, B:46:0x008b, B:43:0x007d, B:44:0x0086, B:14:0x0030, B:16:0x0035), top: B:63:0x0004, outer: #3, inners: #1 }] */
    @Override // com.yandex.metrica.impl.ob.Uj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(com.yandex.metrica.impl.ob.Zj r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            if (r9 == 0) goto La1
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L9e
            com.yandex.metrica.impl.ob.O<java.util.Collection<com.yandex.metrica.impl.ob.Yj>> r0 = r8.g     // Catch: java.lang.Throwable -> L9b
            boolean r0 = r0.b()     // Catch: java.lang.Throwable -> L9b
            if (r0 != 0) goto L14
            com.yandex.metrica.impl.ob.O<java.util.Collection<com.yandex.metrica.impl.ob.Yj>> r0 = r8.g     // Catch: java.lang.Throwable -> L9b
            boolean r0 = r0.d()     // Catch: java.lang.Throwable -> L9b
            if (r0 == 0) goto L8e
        L14:
            com.yandex.metrica.impl.ob.O<java.util.Collection<com.yandex.metrica.impl.ob.Yj>> r0 = r8.g     // Catch: java.lang.Throwable -> L9b
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L9b
            r1.<init>()     // Catch: java.lang.Throwable -> L9b
            r2 = 17
            boolean r2 = com.yandex.metrica.impl.ob.U2.a(r2)     // Catch: java.lang.Throwable -> L9b
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L6c
            com.yandex.metrica.impl.ob.je r2 = r8.p     // Catch: java.lang.Throwable -> L9b
            android.content.Context r5 = r8.i     // Catch: java.lang.Throwable -> L9b
            boolean r2 = r2.a(r5)     // Catch: java.lang.Throwable -> L9b
            if (r2 == 0) goto L6c
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L9b
            com.yandex.metrica.impl.ob.Xc r2 = r8.e     // Catch: java.lang.Throwable -> L69
            r5 = 0
            if (r2 == 0) goto L3b
            boolean r2 = r2.k     // Catch: java.lang.Throwable -> L69
            if (r2 == 0) goto L3b
            r2 = 1
            goto L3c
        L3b:
            r2 = 0
        L3c:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L9b
            if (r2 == 0) goto L6c
            android.telephony.TelephonyManager r2 = r8.a     // Catch: java.lang.Throwable -> L9b
            if (r2 == 0) goto L48
            java.util.List r2 = r2.getAllCellInfo()     // Catch: java.lang.Throwable -> L48
            goto L49
        L48:
            r2 = r3
        L49:
            boolean r6 = com.yandex.metrica.impl.ob.U2.b(r2)     // Catch: java.lang.Throwable -> L9b
            if (r6 != 0) goto L6c
        L4f:
            int r6 = r2.size()     // Catch: java.lang.Throwable -> L9b
            if (r5 >= r6) goto L6c
            java.lang.Object r6 = r2.get(r5)     // Catch: java.lang.Throwable -> L9b
            android.telephony.CellInfo r6 = (android.telephony.CellInfo) r6     // Catch: java.lang.Throwable -> L9b
            com.yandex.metrica.impl.ob.pk r7 = r8.o     // Catch: java.lang.Throwable -> L9b
            com.yandex.metrica.impl.ob.Yj r6 = r7.a(r6)     // Catch: java.lang.Throwable -> L9b
            if (r6 == 0) goto L66
            r1.add(r6)     // Catch: java.lang.Throwable -> L9b
        L66:
            int r5 = r5 + 1
            goto L4f
        L69:
            r9 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L9b
            throw r9     // Catch: java.lang.Throwable -> L9b
        L6c:
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L9b
            if (r2 >= r4) goto L86
            com.yandex.metrica.impl.ob.Dk r1 = r8.g()     // Catch: java.lang.Throwable -> L9b
            com.yandex.metrica.impl.ob.Yj r1 = r1.b()     // Catch: java.lang.Throwable -> L9b
            if (r1 != 0) goto L7d
            goto L8b
        L7d:
            java.util.List r1 = java.util.Collections.singletonList(r1)     // Catch: java.lang.Throwable -> L9b
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)     // Catch: java.lang.Throwable -> L9b
            goto L8a
        L86:
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)     // Catch: java.lang.Throwable -> L9b
        L8a:
            r3 = r1
        L8b:
            r0.a(r3)     // Catch: java.lang.Throwable -> L9b
        L8e:
            com.yandex.metrica.impl.ob.O<java.util.Collection<com.yandex.metrica.impl.ob.Yj>> r0 = r8.g     // Catch: java.lang.Throwable -> L9b
            java.lang.Object r0 = r0.a()     // Catch: java.lang.Throwable -> L9b
            java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Throwable -> L9b
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L9e
            r9.a(r0)     // Catch: java.lang.Throwable -> L9e
            goto La1
        L9b:
            r9 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L9e
            throw r9     // Catch: java.lang.Throwable -> L9e
        L9e:
            r9 = move-exception
            monitor-exit(r8)
            throw r9
        La1:
            monitor-exit(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0559mk.a(com.yandex.metrica.impl.ob.Zj):void");
    }

    public C0559mk(@NonNull Context context, @NonNull C0603oe c0603oe, @NonNull C0454ie c0454ie, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull InterfaceC0634pk interfaceC0634pk, @NonNull C0239a2 c0239a2, @NonNull F3 f3) {
        TelephonyManager telephonyManager;
        this.c = false;
        C0580ng.c cVar = O.e;
        long j = cVar.b;
        this.f = new O<>(j, j * 2);
        long j2 = cVar.b;
        this.g = new O<>(j2, 2 * j2);
        this.i = context;
        try {
            telephonyManager = (TelephonyManager) context.getSystemService("phone");
        } catch (Throwable unused) {
            telephonyManager = null;
        }
        this.a = telephonyManager;
        this.p = a(c0454ie, c0239a2);
        this.h = interfaceExecutorC0786vn;
        ((C0761un) interfaceExecutorC0786vn).execute(new a());
        this.j = new C0257ak(this, c0454ie);
        this.k = new C0863yk(this, c0454ie);
        this.l = new Vj(this);
        this.m = c0603oe;
        this.n = c0454ie;
        this.o = interfaceC0634pk;
        this.q = f3;
    }

    public static void a(C0559mk c0559mk, SignalStrength signalStrength) {
        Yj yjB;
        int evdoDbm;
        synchronized (c0559mk) {
            if (!c0559mk.f.b() && !c0559mk.f.d() && (yjB = c0559mk.f.a().b()) != null) {
                if (signalStrength.isGsm()) {
                    evdoDbm = 99 == signalStrength.getGsmSignalStrength() ? -1 : (r4 * 2) - 113;
                } else {
                    int cdmaDbm = signalStrength.getCdmaDbm();
                    evdoDbm = signalStrength.getEvdoDbm();
                    if (-120 == evdoDbm) {
                        evdoDbm = cdmaDbm;
                    } else if (-120 != cdmaDbm) {
                        evdoDbm = Math.min(cdmaDbm, evdoDbm);
                    }
                }
                yjB.a(Integer.valueOf(evdoDbm));
            }
        }
    }

    @Override // com.yandex.metrica.impl.ob.Uj
    public void a(@NonNull Ti ti) {
        this.d = ti;
        this.m.a(ti);
        this.n.a(this.m.a());
        this.o.a(ti.f());
        if (ti.d() != null) {
            this.f.a(ti.d().a, ti.d().a * 2);
            this.g.a(ti.d().a, ti.d().a * 2);
        }
    }

    @Override // com.yandex.metrica.impl.ob.Yc
    public synchronized void a(@Nullable Xc xc) {
        this.e = xc;
    }

    @Override // com.yandex.metrica.impl.ob.Uj
    public void a(boolean z) {
        this.m.a(z);
        this.n.a(this.m.a());
    }

    @NonNull
    private static InterfaceC0478je a(@NonNull C0454ie c0454ie, @NonNull C0239a2 c0239a2) {
        if (U2.a(29)) {
            return c0239a2.c(c0454ie);
        }
        return c0239a2.b(c0454ie);
    }
}
