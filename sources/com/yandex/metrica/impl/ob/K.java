package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0464j0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class K implements F2 {

    @NonNull
    private final List<Xm<Intent>> a;

    @Nullable
    private Intent b;

    @NonNull
    private final Context c;

    @NonNull
    private final C0464j0 d;

    public class a implements Vm<Context, Intent> {
        public a() {
        }

        @Override // com.yandex.metrica.impl.ob.Vm
        public void a(Context context, Intent intent) {
            Intent intent2 = intent;
            synchronized (K.this) {
                K.this.b = intent2;
                K.this.a(intent2);
            }
        }
    }

    public K(@NonNull Context context, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this(context, interfaceExecutorC0786vn, new C0464j0.a());
    }

    @Nullable
    public synchronized Intent c(@NonNull Xm<Intent> xm) {
        this.a.add(xm);
        return this.b;
    }

    @VisibleForTesting
    public K(@NonNull Context context, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull C0464j0.a aVar) {
        this.a = new ArrayList();
        this.b = null;
        this.c = context;
        this.d = aVar.a(new C0710sm(new a(), interfaceExecutorC0786vn));
    }

    @Override // com.yandex.metrica.impl.ob.F2
    public synchronized void a() {
        Intent intentA = this.d.a(this.c, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        this.b = intentA;
        a(intentA);
    }

    @Override // com.yandex.metrica.impl.ob.F2
    public synchronized void b() {
        this.b = null;
        this.d.a(this.c);
        a(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(@Nullable Intent intent) {
        Iterator<Xm<Intent>> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().b(intent);
        }
    }
}
