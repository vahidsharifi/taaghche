package com.yandex.metrica.impl.ob;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.impl.ob.C0837y;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0812x implements C0837y.b {

    @NonNull
    private final Set<b> a = new HashSet();

    @NonNull
    private final InterfaceExecutorC0786vn b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x$a */
    public class a implements Runnable {
        public final /* synthetic */ Activity a;

        public a(Activity activity) {
            this.a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0812x.this.a(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x$b */
    public interface b {
        @WorkerThread
        void a(@NonNull Activity activity);
    }

    public C0812x(@NonNull C0837y c0837y, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this.b = interfaceExecutorC0786vn;
        c0837y.a(this, new C0837y.a[0]);
    }

    public synchronized void a(@NonNull b bVar) {
        this.a.add(bVar);
    }

    public void a(@NonNull Activity activity) {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.a);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(activity);
        }
    }

    @Override // com.yandex.metrica.impl.ob.C0837y.b
    @MainThread
    public void a(@NonNull Activity activity, @NonNull C0837y.a aVar) {
        ((C0761un) this.b).execute(new a(activity));
    }
}
