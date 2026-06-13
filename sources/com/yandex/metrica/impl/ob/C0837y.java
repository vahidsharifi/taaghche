package com.yandex.metrica.impl.ob;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0837y extends C0688s0 {

    @Nullable
    private Application a;

    @NonNull
    private volatile c b = c.NOT_WATCHING_YET;

    @NonNull
    private final C0312cn<a, b> c = new C0312cn<>(true);

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y$a */
    public enum a {
        CREATED,
        RESUMED,
        PAUSED,
        STARTED,
        STOPPED,
        DESTROYED
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y$b */
    public interface b {
        @MainThread
        void a(@NonNull Activity activity, @NonNull a aVar);
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y$c */
    public enum c {
        WATCHING(null),
        NO_APPLICATION("Bad application object"),
        NOT_WATCHING_YET("Internal inconsistency");

        public final String a;

        c(String str) {
            this.a = str;
        }
    }

    @AnyThread
    private synchronized void b() {
        c cVar = this.b;
        c cVar2 = c.WATCHING;
        if (cVar != cVar2 && !this.c.b()) {
            if (this.a == null) {
                this.b = c.NO_APPLICATION;
            } else {
                this.b = cVar2;
                this.a.registerActivityLifecycleCallbacks(this);
            }
        }
    }

    @AnyThread
    public synchronized void a(@NonNull Context context) {
        if (this.a == null) {
            try {
                this.a = (Application) context.getApplicationContext();
            } catch (Throwable unused) {
            }
        }
        b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        a(a.CREATED, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
        a(a.DESTROYED, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public void onActivityPaused(@NonNull Activity activity) {
        a(a.PAUSED, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public void onActivityResumed(@NonNull Activity activity) {
        a(a.RESUMED, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
        a(a.STARTED, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
        a(a.STOPPED, activity);
    }

    @AnyThread
    public synchronized void a(@NonNull Application application) {
        if (this.a == null) {
            this.a = application;
        }
        b();
    }

    @NonNull
    @AnyThread
    public c a() {
        return this.b;
    }

    private void a(@NonNull a aVar, @NonNull Activity activity) {
        Collection<b> collectionA;
        synchronized (this) {
            collectionA = this.c.a(aVar);
        }
        if (collectionA != null) {
            Iterator<b> it = collectionA.iterator();
            while (it.hasNext()) {
                it.next().a(activity, aVar);
            }
        }
    }

    @AnyThread
    public synchronized void a(@NonNull b bVar, @Nullable a... aVarArr) {
        if (U2.a((Object[]) aVarArr)) {
            aVarArr = a.values();
        }
        for (a aVar : aVarArr) {
            this.c.a(aVar, bVar);
        }
        b();
    }
}
