package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.impl.ob.X3;
import com.yandex.metrica.impl.ob.Xg;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0593o4 extends C0369f4 implements Ng, Mg {

    @NonNull
    private final Yg A;

    @NonNull
    private final M2 B;

    @NonNull
    private final M7<File> C;

    @NonNull
    private final C0841y3 D;

    @NonNull
    private final Xg z;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o4$a */
    public class a implements Xm<File> {
        public a() {
        }

        @Override // com.yandex.metrica.impl.ob.Xm
        public void b(@NonNull File file) {
            C0593o4.a(C0593o4.this, file);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o4$b */
    public class b implements Xg.a {
        public b() {
        }

        @Override // com.yandex.metrica.impl.ob.Xg.a
        public void a(@Nullable Ig ig) {
            if (ig == null) {
                return;
            }
            C0593o4.this.a(new C0489k0().a(ig.a()).a(EnumC0490k1.EVENT_TYPE_SEND_REFERRER.b()));
        }
    }

    public C0593o4(@NonNull Context context, @NonNull Ti ti, @NonNull C0293c4 c0293c4, @NonNull X3.a aVar, @NonNull Xg xg, @NonNull M2 m2, @NonNull Zi zi) {
        this(context, c0293c4, ti, aVar, new V3(), new R2(), new L0(), new C0618p4(context, c0293c4, aVar, zi, ti, new C0568n4(m2), P0.i().s().e(), U2.b(context, c0293c4.b()), P0.i().s(), P0.i().j()), xg, m2);
    }

    private void a(@NonNull Context context, @NonNull L0 l0) {
        File fileA = l0.a(context, "YandexMetricaNativeCrashes");
        if (fileA != null) {
            new G7(fileA, new a()).a();
        }
    }

    @Override // com.yandex.metrica.impl.ob.C0369f4
    public void F() {
        this.z.a(this.A);
    }

    @Override // com.yandex.metrica.impl.ob.C0369f4
    @NonNull
    public CounterConfiguration.b s() {
        return CounterConfiguration.b.MAIN;
    }

    @Override // com.yandex.metrica.impl.ob.Mg
    public void a() {
        w().c(true);
    }

    @Override // com.yandex.metrica.impl.ob.C0369f4, com.yandex.metrica.impl.ob.InterfaceC0543m4
    public synchronized void a(@NonNull X3.a aVar) {
        super.a(aVar);
        this.B.a(aVar.l);
    }

    @Override // com.yandex.metrica.impl.ob.C0369f4, com.yandex.metrica.impl.ob.Oi
    public void a(@NonNull Ti ti) {
        super.a(ti);
        this.D.a(ti);
    }

    @VisibleForTesting
    public C0593o4(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull Ti ti, @NonNull X3.a aVar, @NonNull V3 v3, @NonNull R2 r2, @NonNull L0 l0, @NonNull C0618p4 c0618p4, @NonNull Xg xg, @NonNull M2 m2) {
        super(context, c0293c4, v3, r2, c0618p4);
        this.z = xg;
        C0320d5 c0320d5K = k();
        c0320d5K.a(EnumC0490k1.EVENT_TYPE_REGULAR, new W5(c0320d5K.b()));
        this.A = c0618p4.c(this);
        this.B = m2;
        V7 v7A = c0618p4.a(c0618p4.e(), c0618p4.b(this), f());
        this.C = v7A;
        v7A.a();
        a(context, l0);
        C0841y3 c0841y3A = c0618p4.a(this);
        this.D = c0841y3A;
        c0841y3A.a(ti, aVar.q);
    }

    public static void a(C0593o4 c0593o4, File file) {
        c0593o4.C.a(file);
    }
}
