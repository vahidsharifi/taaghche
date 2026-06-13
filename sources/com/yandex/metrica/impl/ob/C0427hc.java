package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0427hc implements InterfaceC0601oc {
    private final Object a;

    @Nullable
    private Ti b;
    private volatile FutureTask<Void> c;

    @NonNull
    private final g d;

    @NonNull
    private final g e;

    @NonNull
    private final g f;

    @NonNull
    private final InterfaceC0377fc g;

    @NonNull
    private final InterfaceC0377fc h;

    @NonNull
    private final InterfaceC0377fc i;

    @Nullable
    private Context j;

    @NonNull
    private InterfaceExecutorC0786vn k;

    @NonNull
    private volatile C0476jc l;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hc$a */
    public class a implements Callable<Void> {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        public Void call() {
            C0427hc c0427hc = C0427hc.this;
            C0352ec c0352ecA = C0427hc.a(c0427hc, c0427hc.j);
            C0427hc c0427hc2 = C0427hc.this;
            C0352ec c0352ecB = C0427hc.b(c0427hc2, c0427hc2.j);
            C0427hc c0427hc3 = C0427hc.this;
            c0427hc.l = new C0476jc(c0352ecA, c0352ecB, C0427hc.a(c0427hc3, c0427hc3.j, new C0626pc()));
            return null;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hc$b */
    public class b implements Callable<Void> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ InterfaceC0651qc b;

        public b(Context context, InterfaceC0651qc interfaceC0651qc) {
            this.a = context;
            this.b = interfaceC0651qc;
        }

        @Override // java.util.concurrent.Callable
        public Void call() {
            C0476jc c0476jc = C0427hc.this.l;
            C0427hc c0427hc = C0427hc.this;
            C0352ec c0352ecA = C0427hc.a(c0427hc, C0427hc.a(c0427hc, this.a), c0476jc.a());
            C0427hc c0427hc2 = C0427hc.this;
            C0352ec c0352ecA2 = C0427hc.a(c0427hc2, C0427hc.b(c0427hc2, this.a), c0476jc.b());
            C0427hc c0427hc3 = C0427hc.this;
            c0427hc.l = new C0476jc(c0352ecA, c0352ecA2, C0427hc.a(c0427hc3, C0427hc.a(c0427hc3, this.a, this.b), c0476jc.c()));
            return null;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hc$c */
    public static class c implements g {
        @Override // com.yandex.metrica.impl.ob.C0427hc.g
        public boolean a(@Nullable Ti ti) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hc$d */
    public static class d implements g {
        @Override // com.yandex.metrica.impl.ob.C0427hc.g
        public boolean a(@Nullable Ti ti) {
            return ti != null && (ti.f().w || !ti.r());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hc$e */
    public static class e implements g {
        @Override // com.yandex.metrica.impl.ob.C0427hc.g
        public boolean a(@Nullable Ti ti) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hc$f */
    public static class f implements g {
        @Override // com.yandex.metrica.impl.ob.C0427hc.g
        public boolean a(@Nullable Ti ti) {
            return ti != null && ti.f().w;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hc$g */
    public interface g {
        boolean a(@Nullable Ti ti);
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hc$h */
    public static class h implements g {
        @Override // com.yandex.metrica.impl.ob.C0427hc.g
        public boolean a(@Nullable Ti ti) {
            return ti != null && (ti.f().o || !ti.r());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hc$i */
    public static class i implements g {
        @Override // com.yandex.metrica.impl.ob.C0427hc.g
        public boolean a(@Nullable Ti ti) {
            return ti != null && ti.f().o;
        }
    }

    public C0427hc(@NonNull g gVar, @NonNull g gVar2, @NonNull g gVar3, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, String str) {
        this(gVar, gVar2, gVar3, interfaceExecutorC0786vn, new C0402gc(new C0750uc("google")), new C0402gc(new C0750uc("huawei")), new C0402gc(new C0750uc("yandex")), str);
    }

    public static C0352ec a(C0427hc c0427hc, C0352ec c0352ec, C0352ec c0352ec2) {
        c0427hc.getClass();
        EnumC0341e1 enumC0341e1 = c0352ec.b;
        return enumC0341e1 != EnumC0341e1.OK ? new C0352ec(c0352ec2.a, enumC0341e1, c0352ec.c) : c0352ec;
    }

    public void c(@NonNull Context context) {
        this.j = context.getApplicationContext();
    }

    @VisibleForTesting
    public C0427hc(@NonNull g gVar, @NonNull g gVar2, @NonNull g gVar3, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull InterfaceC0377fc interfaceC0377fc, @NonNull InterfaceC0377fc interfaceC0377fc2, @NonNull InterfaceC0377fc interfaceC0377fc3, String str) {
        this.a = new Object();
        this.d = gVar;
        this.e = gVar2;
        this.f = gVar3;
        this.g = interfaceC0377fc;
        this.h = interfaceC0377fc2;
        this.i = interfaceC0377fc3;
        this.k = interfaceExecutorC0786vn;
        this.l = new C0476jc();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void c() {
        /*
            r2 = this;
            android.content.Context r0 = r2.j
            if (r0 == 0) goto L2a
            monitor-enter(r2)
            com.yandex.metrica.impl.ob.jc r0 = r2.l     // Catch: java.lang.Throwable -> L27
            com.yandex.metrica.impl.ob.ec r0 = r0.a()     // Catch: java.lang.Throwable -> L27
            com.yandex.metrica.impl.ob.e1 r0 = r0.b     // Catch: java.lang.Throwable -> L27
            com.yandex.metrica.impl.ob.e1 r1 = com.yandex.metrica.impl.ob.EnumC0341e1.UNKNOWN     // Catch: java.lang.Throwable -> L27
            if (r0 == r1) goto L1d
            com.yandex.metrica.impl.ob.jc r0 = r2.l     // Catch: java.lang.Throwable -> L27
            com.yandex.metrica.impl.ob.ec r0 = r0.b()     // Catch: java.lang.Throwable -> L27
            com.yandex.metrica.impl.ob.e1 r0 = r0.b     // Catch: java.lang.Throwable -> L27
            if (r0 == r1) goto L1d
            r0 = 1
            goto L1e
        L1d:
            r0 = 0
        L1e:
            monitor-exit(r2)
            if (r0 != 0) goto L2a
            android.content.Context r0 = r2.j
            r2.a(r0)
            goto L2a
        L27:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0427hc.c():void");
    }

    public void b(@NonNull Context context) {
        this.j = context.getApplicationContext();
        if (this.c == null) {
            synchronized (this.a) {
                if (this.c == null) {
                    this.c = new FutureTask<>(new a());
                    ((C0761un) this.k).execute(this.c);
                }
            }
        }
    }

    public void a(@NonNull Context context, @Nullable Ti ti) {
        this.b = ti;
        b(context);
    }

    public void a(@NonNull Ti ti) {
        this.b = ti;
    }

    public static C0352ec b(C0427hc c0427hc, Context context) {
        if (c0427hc.e.a(c0427hc.b)) {
            return c0427hc.h.a(context);
        }
        Ti ti = c0427hc.b;
        if (ti != null && ti.r()) {
            if (!c0427hc.b.f().w) {
                return new C0352ec(null, EnumC0341e1.FEATURE_DISABLED, "startup forbade ads identifiers collecting");
            }
            return new C0352ec(null, EnumC0341e1.UNKNOWN, "identifiers collecting is forbidden for unknown reason");
        }
        return new C0352ec(null, EnumC0341e1.NO_STARTUP, "startup has not been received yet");
    }

    @NonNull
    public C0476jc a(@NonNull Context context) {
        b(context);
        try {
            this.c.get();
        } catch (InterruptedException | ExecutionException unused) {
        }
        return this.l;
    }

    @NonNull
    public C0476jc a(@NonNull Context context, @NonNull InterfaceC0651qc interfaceC0651qc) {
        FutureTask futureTask = new FutureTask(new b(context.getApplicationContext(), interfaceC0651qc));
        ((C0761un) this.k).execute(futureTask);
        try {
            futureTask.get();
        } catch (InterruptedException | ExecutionException unused) {
        }
        return this.l;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0601oc
    @Nullable
    @Deprecated
    public Boolean b() {
        c();
        C0327dc c0327dc = this.l.a().a;
        if (c0327dc == null) {
            return null;
        }
        return c0327dc.c;
    }

    public static C0352ec a(C0427hc c0427hc, Context context) {
        if (c0427hc.d.a(c0427hc.b)) {
            return c0427hc.g.a(context);
        }
        Ti ti = c0427hc.b;
        if (ti != null && ti.r()) {
            if (!c0427hc.b.f().o) {
                return new C0352ec(null, EnumC0341e1.FEATURE_DISABLED, "startup forbade ads identifiers collecting");
            }
            return new C0352ec(null, EnumC0341e1.UNKNOWN, "identifiers collecting is forbidden for unknown reason");
        }
        return new C0352ec(null, EnumC0341e1.NO_STARTUP, "startup has not been received yet");
    }

    public static C0352ec a(C0427hc c0427hc, Context context, InterfaceC0651qc interfaceC0651qc) {
        if (c0427hc.f.a(c0427hc.b)) {
            return c0427hc.i.a(context, interfaceC0651qc);
        }
        return new C0352ec(null, EnumC0341e1.UNKNOWN, "identifiers collecting is forbidden for unknown reason");
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0601oc
    @Nullable
    @Deprecated
    public String a() {
        c();
        C0327dc c0327dc = this.l.a().a;
        if (c0327dc == null) {
            return null;
        }
        return c0327dc.b;
    }
}
