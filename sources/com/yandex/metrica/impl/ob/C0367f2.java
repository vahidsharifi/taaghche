package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0323d8;
import com.yandex.metrica.impl.ob.C0581nh;
import com.yandex.metrica.impl.ob.S;
import com.yandex.metrica.impl.ob.X3;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0367f2 {

    @NonNull
    private final Context a;

    @NonNull
    private final InterfaceExecutorC0786vn b;

    @NonNull
    private final D4 c;

    @NonNull
    private final L0 d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f2$a */
    public class a implements Xm<H7> {
        public a() {
        }

        @Override // com.yandex.metrica.impl.ob.Xm
        public void b(H7 h7) {
            H7 h72 = h7;
            C0367f2 c0367f2 = C0367f2.this;
            C4 c4 = new C4(h72.a(), h72.f(), h72.g(), h72.h(), h72.i());
            String strE = h72.e();
            byte[] bArrC = h72.c();
            int iB = h72.b();
            HashMap<S.a, Integer> mapJ = h72.j();
            String strD = h72.d();
            Lm lmB = Cm.b(h72.a());
            List<Integer> list = J0.i;
            S sA = new S(bArrC, strE, EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE.b(), lmB).a(mapJ);
            sA.h = iB;
            c0367f2.a(c4, sA.c(strD), new X3(new C0581nh.b(null, null, null, null, null, null, false, null), new X3.a(), null));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f2$b */
    @VisibleForTesting
    public class b implements Xm<String> {
        private final C4 a;
        private final Ym<String, C0489k0> b;

        public b(C4 c4, Ym<String, C0489k0> ym) {
            this.a = c4;
            this.b = ym;
        }

        @Override // com.yandex.metrica.impl.ob.Xm
        public void b(@NonNull String str) {
            C0367f2.this.a(this.a, this.b.a(str), new X3(new C0581nh.b(null, null, null, null, null, null, false, null), new X3.a(), null));
        }
    }

    @VisibleForTesting
    public C0367f2(@NonNull Context context, @NonNull D4 d4, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull L0 l0) {
        this.a = context;
        this.b = interfaceExecutorC0786vn;
        this.c = d4;
        this.d = l0;
    }

    public void a(@NonNull File file) {
        I7 i7 = new I7();
        ((C0761un) this.b).execute(new RunnableC0270b7(file, i7, i7, new a()));
    }

    public void a(@NonNull C4 c4, @NonNull C0489k0 c0489k0, @NonNull X3 x3) {
        this.c.a(c4, x3).a(c0489k0, x3);
        this.c.a(c4.b(), c4.c().intValue(), c4.d());
    }

    @RequiresApi(21)
    public void a(@NonNull Z7 z7, @NonNull Ym<String, C0489k0> ym) {
        InterfaceExecutorC0786vn interfaceExecutorC0786vn = this.b;
        L0 l0 = this.d;
        String str = z7.a.b;
        l0.getClass();
        ((C0761un) interfaceExecutorC0786vn).execute(new RunnableC0270b7(new File(str), new Q7(new K7(O7.CRASHPAD, z7.c.b), new P7(new C0820x7())), new C0323d8.c(z7.a.a), new b(z7.b, ym)));
    }

    public void a(C0489k0 c0489k0, Bundle bundle) {
        if (EnumC0490k1.EVENT_TYPE_UNDEFINED.b() == c0489k0.e) {
            return;
        }
        ((C0761un) this.b).execute(new RunnableC0417h2(this.a, c0489k0, bundle, this.c));
    }
}
