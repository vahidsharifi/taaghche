package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0464j0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0318d3 implements F2 {

    @NonNull
    private final List<Wm<Context, Intent, Void>> a;
    private boolean b;
    private boolean c;

    @NonNull
    private final Context d;

    @NonNull
    private final C0464j0 e;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d3$a */
    public class a implements Vm<Context, Intent> {
        public a() {
        }

        @Override // com.yandex.metrica.impl.ob.Vm
        public void a(Context context, Intent intent) {
            C0318d3.a(C0318d3.this, context, intent);
        }
    }

    public C0318d3(@NonNull Context context, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this(context, interfaceExecutorC0786vn, new C0464j0.a());
    }

    @Override // com.yandex.metrica.impl.ob.F2
    public synchronized void a() {
        this.c = true;
        if (!this.a.isEmpty()) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
            this.e.a(this.d, intentFilter);
            this.b = true;
        }
    }

    @Override // com.yandex.metrica.impl.ob.F2
    public synchronized void b() {
        this.c = false;
        if (this.b) {
            this.e.a(this.d);
            this.b = false;
        }
    }

    @VisibleForTesting
    public C0318d3(@NonNull Context context, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull C0464j0.a aVar) {
        this.a = new ArrayList();
        this.b = false;
        this.c = false;
        this.d = context;
        this.e = aVar.a(new C0710sm(new a(), interfaceExecutorC0786vn));
    }

    public synchronized void b(@NonNull Wm<Context, Intent, Void> wm) {
        this.a.remove(wm);
        if (this.a.isEmpty() && this.b) {
            this.e.a(this.d);
            this.b = false;
        }
    }

    public synchronized void a(@NonNull Wm<Context, Intent, Void> wm) {
        this.a.add(wm);
        if (this.c && !this.b) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
            this.e.a(this.d, intentFilter);
            this.b = true;
        }
    }

    public static void a(C0318d3 c0318d3, Context context, Intent intent) {
        synchronized (c0318d3) {
            Iterator<Wm<Context, Intent, Void>> it = c0318d3.a.iterator();
            while (it.hasNext()) {
                it.next().a(context, intent);
            }
        }
    }
}
