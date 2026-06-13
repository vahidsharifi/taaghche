package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0369f4;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0541m2<C extends C0369f4> extends Q2<C> {
    private Runnable e;
    private final InterfaceExecutorC0786vn f;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m2$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0541m2.this.d();
        }
    }

    public C0541m2(@NonNull C c, @NonNull InterfaceC0308cj interfaceC0308cj, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        super(c, interfaceC0308cj);
        this.e = new a();
        this.f = interfaceExecutorC0786vn;
    }

    @Override // com.yandex.metrica.impl.ob.Q2
    public void c() {
        ((C0761un) this.f).a(this.e);
    }

    @Override // com.yandex.metrica.impl.ob.Q2
    public void f() {
        super.f();
        C0556mh c0556mhM = e().m();
        if (c0556mhM.G()) {
            String strC = c0556mhM.C();
            if ((TextUtils.isEmpty(strC) || "-1".equals(strC)) ? false : true) {
                try {
                    C0466j2 c0466j2 = new C0466j2(e());
                    R1 r1L = P0.i().l();
                    if (r1L != null) {
                        r1L.b(c0466j2);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public void g() {
        synchronized (this.b) {
            if (!this.c) {
                c();
                if (e().m().H() > 0) {
                    ((C0761un) this.f).a(this.e, TimeUnit.SECONDS.toMillis(e().m().H()));
                }
            }
        }
    }
}
