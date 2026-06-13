package androidx.room;

import android.annotation.SuppressLint;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.lifecycle.LiveData;
import androidx.room.InvalidationTracker;
import defpackage.dk1;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class b<T> extends LiveData<T> {
    public final RoomDatabase a;
    public final boolean b;
    public final Callable<T> c;
    public final dk1 d;
    public final c e;
    public final AtomicBoolean f = new AtomicBoolean(true);
    public final AtomicBoolean g = new AtomicBoolean(false);
    public final AtomicBoolean h = new AtomicBoolean(false);
    public final a i = new a();
    public final RunnableC0048b j = new RunnableC0048b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        @WorkerThread
        public final void run() {
            boolean z;
            if (b.this.h.compareAndSet(false, true)) {
                b.this.a.getInvalidationTracker().addWeakObserver(b.this.e);
            }
            do {
                if (b.this.g.compareAndSet(false, true)) {
                    T tCall = null;
                    z = false;
                    while (b.this.f.compareAndSet(true, false)) {
                        try {
                            try {
                                tCall = b.this.c.call();
                                z = true;
                            } catch (Exception e) {
                                throw new RuntimeException("Exception while computing database live data.", e);
                            }
                        } finally {
                            b.this.g.set(false);
                        }
                    }
                    if (z) {
                        b.this.postValue(tCall);
                    }
                } else {
                    z = false;
                }
                if (!z) {
                    return;
                }
            } while (b.this.f.get());
        }
    }

    /* JADX INFO: renamed from: androidx.room.b$b, reason: collision with other inner class name */
    public class RunnableC0048b implements Runnable {
        public RunnableC0048b() {
        }

        @Override // java.lang.Runnable
        @MainThread
        public final void run() {
            boolean zHasActiveObservers = b.this.hasActiveObservers();
            if (b.this.f.compareAndSet(false, true) && zHasActiveObservers) {
                b bVar = b.this;
                (bVar.b ? bVar.a.getTransactionExecutor() : bVar.a.getQueryExecutor()).execute(b.this.i);
            }
        }
    }

    public class c extends InvalidationTracker.Observer {
        public c(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.InvalidationTracker.Observer
        public final void onInvalidated(@NonNull Set<String> set) {
            ArchTaskExecutor.getInstance().executeOnMainThread(b.this.j);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public b(RoomDatabase roomDatabase, dk1 dk1Var, boolean z, Callable<T> callable, String[] strArr) {
        this.a = roomDatabase;
        this.b = z;
        this.c = callable;
        this.d = dk1Var;
        this.e = new c(strArr);
    }

    @Override // androidx.lifecycle.LiveData
    public final void onActive() {
        super.onActive();
        this.d.a.add(this);
        (this.b ? this.a.getTransactionExecutor() : this.a.getQueryExecutor()).execute(this.i);
    }

    @Override // androidx.lifecycle.LiveData
    public final void onInactive() {
        super.onInactive();
        this.d.a.remove(this);
    }
}
