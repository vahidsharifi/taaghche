package io.realm;

import io.realm.exceptions.RealmException;
import io.realm.internal.RealmNotifier;
import io.realm.internal.SharedRealm;
import io.realm.l;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements Runnable {
    public final /* synthetic */ m a;
    public final /* synthetic */ l.a b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ l.a.b d;
    public final /* synthetic */ RealmNotifier e;
    public final /* synthetic */ l.a.InterfaceC0144a f;
    public final /* synthetic */ l g;

    public class a implements Runnable {
        public final /* synthetic */ SharedRealm.a a;

        /* JADX INFO: renamed from: io.realm.k$a$a, reason: collision with other inner class name */
        public class RunnableC0143a implements Runnable {
            public RunnableC0143a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                k.this.d.m();
            }
        }

        public a(SharedRealm.a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            l lVar = k.this.g;
            if (lVar.a != Thread.currentThread().getId()) {
                throw new IllegalStateException("Realm access from incorrect thread. Realm objects can only be accessed on the thread they were created.");
            }
            SharedRealm sharedRealm = lVar.d;
            if (sharedRealm == null || sharedRealm.isClosed()) {
                k.this.d.m();
            } else if (k.this.g.d.getVersionID().compareTo(this.a) < 0) {
                k.this.g.d.realmNotifier.addTransactionCallback(new RunnableC0143a());
            } else {
                k.this.d.m();
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ Throwable a;

        public b(Throwable th) {
            this.a = th;
        }

        @Override // java.lang.Runnable
        public final void run() {
            l.a.InterfaceC0144a interfaceC0144a = k.this.f;
            if (interfaceC0144a == null) {
                throw new RealmException("Async transaction failed", this.a);
            }
            interfaceC0144a.onError(this.a);
        }
    }

    public k(l lVar, m mVar, l.a aVar, boolean z, l.a.b bVar, RealmNotifier realmNotifier, l.a.InterfaceC0144a interfaceC0144a) {
        this.g = lVar;
        this.a = mVar;
        this.b = aVar;
        this.c = z;
        this.d = bVar;
        this.e = realmNotifier;
        this.f = interfaceC0144a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SharedRealm.a versionID;
        if (Thread.currentThread().isInterrupted()) {
            return;
        }
        l lVarH0 = l.h0(this.a);
        lVarH0.beginTransaction();
        Throwable th = null;
        try {
            this.b.e(lVarH0);
            if (Thread.currentThread().isInterrupted()) {
                try {
                    if (lVarH0.N()) {
                        lVarH0.a();
                    }
                    return;
                } finally {
                }
            } else {
                lVarH0.g();
                versionID = lVarH0.d.getVersionID();
                try {
                    if (lVarH0.N()) {
                        lVarH0.a();
                    }
                } finally {
                }
            }
        } catch (Throwable th2) {
            try {
                if (lVarH0.N()) {
                    lVarH0.a();
                }
                lVarH0.close();
                versionID = null;
                th = th2;
            } finally {
            }
        }
        if (!this.c) {
            if (th != null) {
                throw new RealmException("Async transaction failed", th);
            }
        } else if (versionID != null && this.d != null) {
            this.e.post(new a(versionID));
        } else if (th != null) {
            this.e.post(new b(th));
        }
    }
}
