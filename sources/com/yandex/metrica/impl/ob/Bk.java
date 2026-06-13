package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class Bk extends Uj {
    private int a;
    private Uj b;

    public Bk(@NonNull Context context, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this(context.getApplicationContext(), new Zn(), interfaceExecutorC0786vn);
    }

    @Override // com.yandex.metrica.impl.ob.Uj
    public synchronized void a() {
        int i = this.a + 1;
        this.a = i;
        if (i == 1) {
            this.b.a();
        }
    }

    @Override // com.yandex.metrica.impl.ob.Uj
    public synchronized void b() {
        int i = this.a - 1;
        this.a = i;
        if (i == 0) {
            this.b.b();
        }
    }

    @VisibleForTesting
    public Bk(Context context, @NonNull Zn zn, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        if (zn.a(context, "android.hardware.telephony")) {
            this.b = new C0559mk(context, interfaceExecutorC0786vn);
        } else {
            this.b = new C0609ok();
        }
    }

    @Override // com.yandex.metrica.impl.ob.Uj
    public synchronized void a(Ek ek) {
        this.b.a(ek);
    }

    @Override // com.yandex.metrica.impl.ob.Uj
    public synchronized void a(Zj zj) {
        this.b.a(zj);
    }

    @Override // com.yandex.metrica.impl.ob.Uj
    public void a(boolean z) {
        this.b.a(z);
    }

    @Override // com.yandex.metrica.impl.ob.Uj
    public void a(@NonNull Ti ti) {
        this.b.a(ti);
    }

    @Override // com.yandex.metrica.impl.ob.Yc
    public void a(@Nullable Xc xc) {
        this.b.a(xc);
    }
}
