package io.realm;

import android.content.Context;
import android.os.SystemClock;
import defpackage.ar2;
import defpackage.fn4;
import defpackage.gr2;
import defpackage.ih1;
import defpackage.lr2;
import defpackage.n5;
import defpackage.p12;
import defpackage.q50;
import defpackage.ur2;
import defpackage.vr2;
import defpackage.xr2;
import defpackage.yo0;
import defpackage.yq2;
import defpackage.zr2;
import io.realm.exceptions.RealmMigrationNeededException;
import io.realm.internal.OsObject;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.RealmNotifier;
import io.realm.internal.SharedRealm;
import io.realm.internal.Table;
import io.realm.log.RealmLog;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends io.realm.a {
    public static final Object k = new Object();
    public static m l;
    public final ih1 j;

    public interface a {

        /* JADX INFO: renamed from: io.realm.l$a$a, reason: collision with other inner class name */
        public interface InterfaceC0144a {
            void onError(Throwable th);
        }

        public interface b {
            void m();
        }

        void e(l lVar);
    }

    public l(SharedRealm sharedRealm) {
        super(sharedRealm);
        this.j = new ih1(this, new q50(this.b.j, sharedRealm.getSchemaInfo()));
    }

    public static void V(Context context) {
        File filesDir = context.getFilesDir();
        if (filesDir != null) {
            if (filesDir.exists()) {
                return;
            } else {
                try {
                    filesDir.mkdirs();
                } catch (SecurityException unused) {
                }
            }
        }
        if (filesDir == null || !filesDir.exists()) {
            long[] jArr = {1, 2, 5, 10, 16};
            long j = 0;
            int i = -1;
            do {
                if (context.getFilesDir() != null && context.getFilesDir().exists()) {
                    break;
                }
                i++;
                long j2 = jArr[Math.min(i, 4)];
                SystemClock.sleep(j2);
                j += j2;
            } while (j <= 200);
        }
        if (context.getFilesDir() == null || !context.getFilesDir().exists()) {
            StringBuilder sbA = p12.a("Context.getFilesDir() returns ");
            sbA.append(context.getFilesDir());
            sbA.append(" which is not an existing directory. See https://issuetracker.google.com/issues/36918154");
            throw new IllegalStateException(sbA.toString());
        }
    }

    public static l g0() {
        m mVar;
        synchronized (k) {
            mVar = l;
        }
        if (mVar != null) {
            return (l) ar2.b(mVar, l.class);
        }
        if (io.realm.a.g == null) {
            throw new IllegalStateException("Call `Realm.init(Context)` before calling this method.");
        }
        throw new IllegalStateException("Set default configuration by using `Realm.setDefaultConfiguration(RealmConfiguration)`.");
    }

    public static l h0(m mVar) {
        if (mVar != null) {
            return (l) ar2.b(mVar, l.class);
        }
        throw new IllegalArgumentException("A non-null RealmConfiguration must be provided");
    }

    public static void l0(m mVar) {
        synchronized (k) {
            l = mVar;
        }
    }

    @Override // io.realm.a
    public final xr2 I() {
        return this.j;
    }

    public final <E extends gr2> void X(E e) {
        if (e == null) {
            throw new IllegalArgumentException("Null objects cannot be copied from Realm.");
        }
        if (!lr2.isManaged(e) || !lr2.isValid(e)) {
            throw new IllegalArgumentException("Only valid managed objects can be copied from Realm.");
        }
        if (e instanceof yo0) {
            throw new IllegalArgumentException("DynamicRealmObject cannot be copied from Realm.");
        }
    }

    public final <E extends gr2> E Z(E e) {
        X(e);
        HashMap map = new HashMap();
        b();
        return (E) this.b.j.d(e, map);
    }

    public final <E extends gr2> List<E> a0(Iterable<E> iterable) {
        if (iterable == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (E e : iterable) {
            X(e);
            b();
            arrayList.add(this.b.j.d(e, map));
        }
        return arrayList;
    }

    public final gr2 b0(gr2 gr2Var, Map map) {
        b();
        return this.b.j.b(this, gr2Var, true, map);
    }

    public final <E extends gr2> E c0(E e) {
        if (e == null) {
            throw new IllegalArgumentException("Null objects cannot be copied into Realm.");
        }
        HashMap map = new HashMap();
        b();
        return (E) this.b.j.b(this, e, false, map);
    }

    public final gr2 d0(Class cls, Object obj, List list) {
        return this.b.j.l(cls, this, OsObject.createWithPrimaryKey(this.j.f(cls), obj), this.j.b(cls), list);
    }

    public final void e0(a aVar) {
        beginTransaction();
        try {
            aVar.e(this);
            g();
        } catch (Throwable th) {
            if (N()) {
                a();
            } else {
                RealmLog.b("Could not cancel transaction, not currently in a transaction.", new Object[0]);
            }
            throw th;
        }
    }

    public final yq2 f0(a aVar, a.b bVar, a.InterfaceC0144a interfaceC0144a) {
        b();
        boolean zA = ((n5) this.d.capabilities).a();
        ((n5) this.d.capabilities).b("Callback cannot be delivered on current thread.");
        m mVar = this.b;
        RealmNotifier realmNotifier = this.d.realmNotifier;
        zr2 zr2Var = io.realm.a.h;
        k kVar = new k(this, mVar, aVar, zA, bVar, realmNotifier, interfaceC0144a);
        zr2Var.getClass();
        return new yq2(zr2Var.submit(new fn4(kVar, 1)));
    }

    public final Table i0(Class<? extends gr2> cls) {
        return this.j.f(cls);
    }

    public final void j0(gr2 gr2Var) {
        if (!N()) {
            throw new IllegalStateException("Changing Realm data can only be done from inside a transaction.");
        }
        if (gr2Var == null) {
            throw new IllegalArgumentException("Null object cannot be inserted into Realm.");
        }
        this.b.j.j(this, gr2Var, new HashMap());
    }

    public final void k0(gr2 gr2Var) {
        if (!N()) {
            throw new IllegalStateException("Changing Realm data can only be done from inside a transaction.");
        }
        if (gr2Var == null) {
            throw new IllegalArgumentException("Null object cannot be inserted into Realm.");
        }
        this.b.j.k(this, gr2Var, new HashMap());
    }

    public final <E extends gr2> vr2<E> m0(Class<E> cls) {
        b();
        return new vr2<>(this, cls);
    }

    public l(ar2 ar2Var) {
        super(ar2Var, new OsSchemaInfo(ar2Var.c.j.e().values()));
        this.j = new ih1(this, new q50(this.b.j, this.d.getSchemaInfo()));
        m mVar = this.b;
        if (mVar.m) {
            ur2 ur2Var = mVar.j;
            Iterator<Class<? extends gr2>> it = ur2Var.g().iterator();
            while (it.hasNext()) {
                String strN = Table.n(ur2Var.h(it.next()));
                if (!this.d.hasTable(strN)) {
                    this.d.close();
                    throw new RealmMigrationNeededException(this.b.c, String.format(Locale.US, "Cannot open the read only Realm. '%s' is missing.", Table.h(strN)));
                }
            }
        }
    }
}
