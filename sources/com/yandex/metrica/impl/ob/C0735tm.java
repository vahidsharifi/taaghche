package com.yandex.metrica.impl.ob;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0735tm<T> {

    @Nullable
    private T a;

    @NonNull
    private final InterfaceExecutorC0786vn b;
    private final List<Y1<T>> c = new ArrayList();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tm$a */
    public class a implements Runnable {
        public final /* synthetic */ Y1 a;

        public a(Y1 y1) {
            this.a = y1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            synchronized (C0735tm.this) {
                Object obj = C0735tm.this.a;
                if (obj == null) {
                    C0735tm.this.c.add(this.a);
                } else {
                    this.a.b(obj);
                }
            }
        }
    }

    @AnyThread
    public C0735tm(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this.b = interfaceExecutorC0786vn;
    }

    @AnyThread
    public void a(@NonNull Y1<T> y1) {
        ((C0761un) this.b).execute(new a(y1));
    }

    @WorkerThread
    public synchronized void a(@NonNull T t) {
        this.a = t;
        Iterator<Y1<T>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().b(t);
        }
        this.c.clear();
    }
}
