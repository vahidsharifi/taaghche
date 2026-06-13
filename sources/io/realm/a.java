package io.realm;

import android.content.Context;
import defpackage.ar2;
import defpackage.ck;
import defpackage.gr2;
import defpackage.ir2;
import defpackage.p12;
import defpackage.q50;
import defpackage.qz2;
import defpackage.r50;
import defpackage.th3;
import defpackage.va2;
import defpackage.xr2;
import defpackage.yo0;
import defpackage.zr2;
import io.realm.internal.CheckedRow;
import io.realm.internal.OsObjectStore;
import io.realm.internal.OsRealmConfig;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.SharedRealm;
import io.realm.internal.UncheckedRow;
import io.realm.l;
import io.realm.log.RealmLog;
import java.io.Closeable;
import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements Closeable {
    public static volatile Context g;
    public static final zr2 h;
    public static final d i;
    public final long a;
    public final m b;
    public ar2 c;
    public SharedRealm d;
    public boolean e;
    public C0142a f;

    /* JADX INFO: renamed from: io.realm.a$a, reason: collision with other inner class name */
    public class C0142a implements SharedRealm.SchemaChangedCallback {
        public C0142a() {
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.HashMap, java.util.Map<java.lang.String, or2>] */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.util.HashMap, java.util.Map<java.lang.String, io.realm.internal.Table>] */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.util.HashMap, java.util.Map<java.lang.Class<? extends gr2>, io.realm.internal.Table>] */
        /* JADX WARN: Type inference failed for: r1v3, types: [java.util.HashMap, java.util.Map<java.lang.Class<? extends gr2>, or2>] */
        /* JADX WARN: Type inference failed for: r2v0, types: [java.util.HashMap, java.util.Map<java.lang.Class<? extends gr2>, r50>] */
        @Override // io.realm.internal.SharedRealm.SchemaChangedCallback
        public final void onSchemaChanged() {
            xr2 xr2VarI = a.this.I();
            if (xr2VarI != null) {
                q50 q50Var = xr2VarI.f;
                if (q50Var != null) {
                    for (Map.Entry entry : q50Var.a.entrySet()) {
                        ((r50) entry.getValue()).c(q50Var.c.c((Class) entry.getKey(), q50Var.d));
                    }
                }
                xr2VarI.a.clear();
                xr2VarI.b.clear();
                xr2VarI.c.clear();
                xr2VarI.d.clear();
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ m a;
        public final /* synthetic */ AtomicBoolean b;

        public b(m mVar, AtomicBoolean atomicBoolean) {
            this.a = mVar;
            this.b = atomicBoolean;
        }

        @Override // java.lang.Runnable
        public final void run() {
            m mVar = this.a;
            String str = mVar.c;
            File file = mVar.a;
            String str2 = mVar.b;
            AtomicBoolean atomicBoolean = this.b;
            File file2 = new File(file, th3.a(str2, ".management"));
            File file3 = new File(str);
            File[] fileArrListFiles = file2.listFiles();
            boolean z = true;
            if (fileArrListFiles != null) {
                for (File file4 : fileArrListFiles) {
                    if (!file4.delete()) {
                        RealmLog.b(String.format(Locale.ENGLISH, "Realm temporary file at %s cannot be deleted", file4.getAbsolutePath()), new Object[0]);
                    }
                }
            }
            if (file2.exists() && !file2.delete()) {
                RealmLog.b(String.format(Locale.ENGLISH, "Realm temporary folder at %s cannot be deleted", file2.getAbsolutePath()), new Object[0]);
            }
            if (file3.exists()) {
                boolean zDelete = file3.delete();
                if (!zDelete) {
                    RealmLog.b(String.format(Locale.ENGLISH, "Realm file at %s cannot be deleted", file3.getAbsolutePath()), new Object[0]);
                }
                z = zDelete;
            }
            atomicBoolean.set(z);
        }
    }

    public static final class c {
        public a a;
        public qz2 b;
        public r50 c;
        public boolean d;
        public List<String> e;

        public final void a() {
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = false;
            this.e = null;
        }

        public final void b(a aVar, qz2 qz2Var, r50 r50Var, List list) {
            this.a = aVar;
            this.b = qz2Var;
            this.c = r50Var;
            this.d = false;
            this.e = list;
        }
    }

    public static final class d extends ThreadLocal<c> {
        @Override // java.lang.ThreadLocal
        public final c initialValue() {
            return new c();
        }
    }

    static {
        int i2 = zr2.b;
        h = new zr2(i2, i2);
        i = new d();
    }

    public a(SharedRealm sharedRealm) {
        this.f = new C0142a();
        this.a = Thread.currentThread().getId();
        this.b = sharedRealm.getConfiguration();
        this.c = null;
        this.d = sharedRealm;
        this.e = false;
    }

    public static boolean x(m mVar) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        if (OsObjectStore.a(mVar, new b(mVar, atomicBoolean))) {
            return atomicBoolean.get();
        }
        StringBuilder sbA = p12.a("It's not allowed to delete the file associated with an open Realm. Remember to close() all the instances of the Realm before deleting its file: ");
        sbA.append(mVar.c);
        throw new IllegalStateException(sbA.toString());
    }

    public final <E extends gr2> E E(Class<E> cls, String str, UncheckedRow uncheckedRow) {
        return str != null ? new yo0(this, new CheckedRow(uncheckedRow)) : (E) this.b.j.l(cls, this, uncheckedRow, I().b(cls), Collections.emptyList());
    }

    public abstract xr2 I();

    public final boolean N() {
        b();
        return this.d.isInTransaction();
    }

    public final void R(File file, byte[] bArr) {
        b();
        this.d.writeCopy(file, bArr);
    }

    public final void a() {
        b();
        this.d.cancelTransaction();
    }

    public final void b() {
        SharedRealm sharedRealm = this.d;
        if (sharedRealm == null || sharedRealm.isClosed()) {
            throw new IllegalStateException("This Realm instance has already been closed, making it unusable.");
        }
        if (this.a != Thread.currentThread().getId()) {
            throw new IllegalStateException("Realm access from incorrect thread. Realm objects can only be accessed on the thread they were created.");
        }
    }

    public final void beginTransaction() {
        b();
        this.d.beginTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.a != Thread.currentThread().getId()) {
            throw new IllegalStateException("Realm access from incorrect thread. Realm instance can only be closed on the thread it was created.");
        }
        ar2 ar2Var = this.c;
        if (ar2Var == null) {
            this.c = null;
            SharedRealm sharedRealm = this.d;
            if (sharedRealm == null || !this.e) {
                return;
            }
            sharedRealm.close();
            this.d = null;
            return;
        }
        synchronized (ar2Var) {
            String str = this.b.c;
            ar2.b bVar = ar2Var.a.get(ar2.a.a(getClass()));
            Integer num = bVar.b.get();
            if (num == null) {
                num = 0;
            }
            if (num.intValue() <= 0) {
                RealmLog.b("%s has been closed already. refCount is %s", str, num);
                return;
            }
            Integer numValueOf = Integer.valueOf(num.intValue() - 1);
            if (numValueOf.intValue() == 0) {
                bVar.b.set(null);
                bVar.a.set(null);
                int i2 = bVar.c - 1;
                bVar.c = i2;
                if (i2 < 0) {
                    throw new IllegalStateException("Global reference counter of Realm" + str + " got corrupted.");
                }
                this.c = null;
                SharedRealm sharedRealm2 = this.d;
                if (sharedRealm2 != null && this.e) {
                    sharedRealm2.close();
                    this.d = null;
                }
                if (ar2Var.d() == 0) {
                    ar2Var.c = null;
                    this.b.getClass();
                    va2 va2Var = va2.a;
                    va2 va2Var2 = va2.a;
                }
            } else {
                bVar.b.set(numValueOf);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.Collection<ar2>, java.util.concurrent.ConcurrentLinkedQueue] */
    public final void finalize() throws Throwable {
        SharedRealm sharedRealm;
        if (this.e && (sharedRealm = this.d) != null && !sharedRealm.isClosed()) {
            RealmLog.b("Remember to call close() on all Realm instances. Realm %s is being finalized without being closed, this can lead to running out of native memory.", this.b.c);
            ar2 ar2Var = this.c;
            if (ar2Var != null && !ar2Var.d.getAndSet(true)) {
                ar2.f.add(ar2Var);
            }
        }
        super.finalize();
    }

    public final void g() {
        b();
        this.d.commitTransaction();
    }

    public final gr2 y(Class cls, long j, List list) {
        return this.b.j.l(cls, this, I().f(cls).o(j), I().b(cls), list);
    }

    public a(ar2 ar2Var, OsSchemaInfo osSchemaInfo) {
        ir2 ir2Var;
        m mVar = ar2Var.c;
        this.f = new C0142a();
        this.a = Thread.currentThread().getId();
        this.b = mVar;
        this.c = null;
        ck ckVar = (osSchemaInfo == null || (ir2Var = mVar.g) == null) ? null : new ck(ir2Var);
        l.a aVar = mVar.l;
        io.realm.b bVar = aVar != null ? new io.realm.b(this, aVar) : null;
        OsRealmConfig.a aVar2 = new OsRealmConfig.a(mVar);
        aVar2.e = true;
        aVar2.c = ckVar;
        aVar2.b = osSchemaInfo;
        aVar2.d = bVar;
        SharedRealm sharedRealm = SharedRealm.getInstance(aVar2);
        this.d = sharedRealm;
        this.e = true;
        sharedRealm.registerSchemaChangedCallback(this.f);
        this.c = ar2Var;
    }
}
