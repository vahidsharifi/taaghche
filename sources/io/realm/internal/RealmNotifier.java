package io.realm.internal;

import defpackage.br2;
import io.realm.internal.c;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public abstract class RealmNotifier implements Closeable {
    private SharedRealm sharedRealm;
    private c<b> realmObserverPairs = new c<>();
    private final c.a<b> onChangeCallBack = new a();
    private List<Runnable> transactionCallbacks = new ArrayList();

    public class a implements c.a<b> {
        public a() {
        }

        @Override // io.realm.internal.c.a
        public final void a(c.b bVar, Object obj) {
            b bVar2 = (b) bVar;
            if (RealmNotifier.this.sharedRealm == null || RealmNotifier.this.sharedRealm.isClosed()) {
                return;
            }
            ((br2) bVar2.b).a(obj);
        }
    }

    public static class b<T> extends c.b<T, br2<T>> {
        public b(T t, br2<T> br2Var) {
            super(t, br2Var);
        }
    }

    public RealmNotifier(SharedRealm sharedRealm) {
        this.sharedRealm = sharedRealm;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List<T extends io.realm.internal.c$b>, java.util.concurrent.CopyOnWriteArrayList] */
    private void removeAllChangeListeners() {
        c<b> cVar = this.realmObserverPairs;
        cVar.b = true;
        cVar.a.clear();
    }

    public <T> void addChangeListener(T t, br2<T> br2Var) {
        this.realmObserverPairs.a(new b(t, br2Var));
    }

    public void addTransactionCallback(Runnable runnable) {
        this.transactionCallbacks.add(runnable);
    }

    public void beforeNotify() {
        this.sharedRealm.invalidateIterators();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        removeAllChangeListeners();
    }

    public void didChange() {
        this.realmObserverPairs.b(this.onChangeCallBack);
        if (this.transactionCallbacks.isEmpty()) {
            return;
        }
        List<Runnable> list = this.transactionCallbacks;
        this.transactionCallbacks = new ArrayList();
        Iterator<Runnable> it = list.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List<T extends io.realm.internal.c$b>, java.util.concurrent.CopyOnWriteArrayList] */
    public int getListenersListSize() {
        return this.realmObserverPairs.a.size();
    }

    public abstract boolean post(Runnable runnable);

    public <E> void removeChangeListener(E e, br2<E> br2Var) {
        this.realmObserverPairs.d(e, br2Var);
    }

    public <E> void removeChangeListeners(E e) {
        this.realmObserverPairs.e(e);
    }
}
