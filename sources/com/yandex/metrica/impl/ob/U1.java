package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.AbstractC0705sh;
import com.yandex.metrica.impl.ob.C0763v0;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class U1<T extends AbstractC0705sh> extends X1<T, C0763v0.a> {

    @NonNull
    private final C0512kn o;

    @NonNull
    private final C0865ym p;

    @NonNull
    private final Rm q;

    public U1(@NonNull T t) {
        this(new C0713t0(), new C0512kn(), new C0865ym(), new Qm(), t);
    }

    public abstract void C();

    public abstract void D();

    @Override // com.yandex.metrica.impl.ob.T1
    public void a(byte[] bArr) {
        super.a(bArr);
    }

    public boolean c(@NonNull byte[] bArr) throws Throwable {
        byte[] bArrA;
        try {
            this.p.getClass();
            byte[] bArrB = V0.b(bArr);
            if (bArrB == null || (bArrA = this.o.a(bArrB)) == null) {
                return false;
            }
            super.a(bArrA);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public boolean p() {
        boolean zP = super.p();
        a(this.q.a());
        return zP;
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public boolean r() {
        C0763v0.a aVarB = B();
        boolean z = aVarB != null && "accepted".equals(aVarB.a);
        if (z) {
            C();
        } else if (m()) {
            D();
        }
        return z;
    }

    public U1(@NonNull S1 s1, @NonNull C0512kn c0512kn, @NonNull C0865ym c0865ym, @NonNull Rm rm, @NonNull T t) {
        super(s1, t);
        this.o = c0512kn;
        this.p = c0865ym;
        this.q = rm;
        t.a(c0512kn);
    }
}
