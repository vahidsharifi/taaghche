package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import com.yandex.metrica.impl.ob.Yf;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0442i2 implements Ek {
    public final /* synthetic */ Yf a;
    public final /* synthetic */ C0466j2 b;

    public C0442i2(C0466j2 c0466j2, Yf yf) {
        this.b = c0466j2;
        this.a = yf;
    }

    @Override // com.yandex.metrica.impl.ob.Ek
    public void a(Dk dk) {
        Yf yf = this.a;
        List<C0833xk> listC = dk.c();
        if (U2.b(listC)) {
            return;
        }
        yf.e = new Yf.e[listC.size()];
        for (int i = 0; i < listC.size(); i++) {
            C0833xk c0833xk = listC.get(i);
            Yf.e[] eVarArr = yf.e;
            int i2 = C0317d2.e;
            Yf.e eVar = new Yf.e();
            if (c0833xk.b() != null) {
                eVar.b = c0833xk.b().intValue();
            }
            if (c0833xk.c() != null) {
                eVar.c = c0833xk.c().intValue();
            }
            if (!TextUtils.isEmpty(c0833xk.a())) {
                eVar.d = c0833xk.a();
            }
            eVar.e = c0833xk.d();
            eVarArr[i] = eVar;
            C0466j2 c0466j2 = this.b;
            c0466j2.x = C0262b.a(yf.e[i]) + c0466j2.x;
            C0466j2 c0466j22 = this.b;
            c0466j22.x = C0262b.c(10) + c0466j22.x;
        }
    }
}
