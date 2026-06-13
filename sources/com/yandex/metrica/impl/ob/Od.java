package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.T1;

/* JADX INFO: loaded from: classes2.dex */
public class Od extends U1<C0680rh> {

    @NonNull
    private Sd r;

    @NonNull
    private final M2 s;

    @NonNull
    private final Xc t;

    @NonNull
    private final I8 u;

    @NonNull
    private final Qd v;

    @NonNull
    private final InterfaceC0652qd w;
    private long x;
    private Pd y;

    @VisibleForTesting
    public Od(@NonNull Context context, @NonNull Sd sd, @NonNull M2 m2, @NonNull InterfaceC0652qd interfaceC0652qd, @NonNull I8 i8, @NonNull C0680rh c0680rh, @NonNull Qd qd) {
        super(c0680rh);
        this.r = sd;
        this.s = m2;
        this.w = interfaceC0652qd;
        this.t = sd.A();
        this.u = i8;
        this.v = qd;
        F();
        a(this.r.B());
    }

    private boolean E() {
        Pd pdA = this.v.a(this.t.d);
        this.y = pdA;
        Xf xf = pdA.c;
        if (xf.c.length == 0 && xf.b.length == 0) {
            return false;
        }
        return c(AbstractC0339e.a(xf));
    }

    private void F() {
        long jF = this.u.f() + 1;
        this.x = jF;
        ((C0680rh) this.j).a(jF);
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public boolean A() {
        return super.A() & (!m());
    }

    @Override // com.yandex.metrica.impl.ob.U1
    public void C() {
        this.v.a(this.y);
    }

    @Override // com.yandex.metrica.impl.ob.U1
    public void D() {
        this.v.a(this.y);
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public void a(@NonNull Uri.Builder builder) {
        ((C0680rh) this.j).a(builder, this.r);
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public void b(@Nullable Throwable th) {
        this.u.c(this.x);
    }

    @Override // com.yandex.metrica.impl.ob.T1
    @Nullable
    public Fi j() {
        return this.r.r();
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public boolean o() {
        if (this.s.d() || TextUtils.isEmpty(this.r.g()) || TextUtils.isEmpty(this.r.x()) || U2.b(c())) {
            return false;
        }
        return E();
    }

    @Override // com.yandex.metrica.impl.ob.U1, com.yandex.metrica.impl.ob.T1
    public boolean r() {
        boolean zR = super.r();
        this.u.c(this.x);
        return zR;
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public void t() {
        this.w.a();
    }

    @Override // com.yandex.metrica.impl.ob.T1
    @Nullable
    public T1.a b() {
        return T1.a.LOCATION;
    }
}
