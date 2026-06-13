package com.yandex.metrica.impl.ob;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.wifi.WifiManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0266b3 {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile C0266b3 l;
    private static final Object m = new Object();
    private final Context a;

    @Nullable
    private final WifiManager b;

    @NonNull
    private C0454ie c;

    @NonNull
    private C0603oe d;

    @NonNull
    private Pm e;

    @Nullable
    private Wm<Context, Intent, Void> f;
    private Ti g;
    private final InterfaceC0478je h;
    private final InterfaceC0478je i;

    @NonNull
    private final C0292c3 j;

    @NonNull
    private final C0318d3 k;

    private C0266b3(@NonNull Context context, @Nullable WifiManager wifiManager, @NonNull C0603oe c0603oe) {
        this(context, wifiManager, c0603oe, new C0454ie(c0603oe.a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<com.yandex.metrica.impl.ob.Z2> c() {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0266b3.c():java.util.List");
    }

    public static C0266b3 a(Context context) {
        if (l == null) {
            synchronized (m) {
                if (l == null) {
                    Context applicationContext = context.getApplicationContext();
                    l = new C0266b3(applicationContext, (WifiManager) applicationContext.getApplicationContext().getSystemService("wifi"), new C0603oe());
                }
            }
        }
        return l;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.util.List<com.yandex.metrica.impl.ob.Z2> b() {
        /*
            r2 = this;
            monitor-enter(r2)
            com.yandex.metrica.impl.ob.ie r0 = r2.c     // Catch: java.lang.Throwable -> L33
            android.content.Context r1 = r2.a     // Catch: java.lang.Throwable -> L33
            boolean r0 = r0.c(r1)     // Catch: java.lang.Throwable -> L33
            if (r0 != 0) goto Ld
            r0 = 0
            goto L25
        Ld:
            android.net.wifi.WifiManager r0 = r2.b     // Catch: java.lang.Throwable -> L33
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto L1c
            boolean r0 = r0.isWifiEnabled()     // Catch: java.lang.Throwable -> L1c
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L1c
            goto L1d
        L1c:
            r0 = 0
        L1d:
            if (r0 != 0) goto L20
            goto L21
        L20:
            r1 = r0
        L21:
            boolean r0 = r1.booleanValue()     // Catch: java.lang.Throwable -> L33
        L25:
            if (r0 != 0) goto L2d
            java.util.List r0 = java.util.Collections.emptyList()     // Catch: java.lang.Throwable -> L33
            monitor-exit(r2)
            return r0
        L2d:
            java.util.List r0 = r2.c()     // Catch: java.lang.Throwable -> L33
            monitor-exit(r2)
            return r0
        L33:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0266b3.b():java.util.List");
    }

    private C0266b3(@NonNull Context context, @Nullable WifiManager wifiManager, @NonNull C0603oe c0603oe, @NonNull C0454ie c0454ie) {
        this(context, wifiManager, c0603oe, new Pm(), c0454ie, new C0239a2(), new C0292c3(), P0.i().j().d());
    }

    @VisibleForTesting
    public C0266b3(Context context, @Nullable WifiManager wifiManager, @NonNull C0603oe c0603oe, @NonNull Pm pm, @NonNull C0454ie c0454ie, @NonNull C0239a2 c0239a2, @NonNull C0292c3 c0292c3, @NonNull C0318d3 c0318d3) {
        this.a = context;
        this.b = wifiManager;
        this.d = c0603oe;
        this.c = c0454ie;
        this.h = c0239a2.d(c0454ie);
        this.i = c0239a2.e(c0454ie);
        this.e = pm;
        this.j = c0292c3;
        this.k = c0318d3;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void a(@NonNull Ti ti) {
        this.g = ti;
        this.d.a(ti);
        this.c.a(this.d.a());
        if (ti.d() != null) {
            C0292c3 c0292c3 = this.j;
            C0706si c0706siD = ti.d();
            c0292c3.a.a(c0706siD.b, c0292c3.a(c0706siD));
        }
    }

    public void a(boolean z) {
        this.d.a(z);
        this.c.a(this.d.a());
    }

    @SuppressLint({"MissingPermission"})
    public synchronized boolean a(@NonNull CountDownLatch countDownLatch, @NonNull AbstractC0315d0 abstractC0315d0) {
        Boolean boolValueOf;
        if (!this.i.a(this.a)) {
            return false;
        }
        if (this.f == null) {
            this.f = new C0240a3(this, abstractC0315d0, countDownLatch);
        }
        this.k.a(this.f);
        WifiManager wifiManager = this.b;
        if (wifiManager != null) {
            try {
                boolValueOf = Boolean.valueOf(wifiManager.startScan());
            } catch (Throwable unused) {
                boolValueOf = null;
            }
            return Boolean.TRUE.equals(boolValueOf);
        }
        boolValueOf = null;
        return Boolean.TRUE.equals(boolValueOf);
    }

    @NonNull
    public C0292c3 a() {
        return this.j;
    }
}
