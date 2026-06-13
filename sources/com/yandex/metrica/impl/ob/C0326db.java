package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yandex.metrica.YandexMetricaConfig;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.db, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0326db {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.db$a */
    public class a implements Ym<C0248ab, Za> {
        public a(C0326db c0326db) {
        }

        @Override // com.yandex.metrica.impl.ob.Ym
        public Za a(@NonNull C0248ab c0248ab) {
            return c0248ab.a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.db$b */
    public class b implements Ym<C0248ab, Za> {
        public b(C0326db c0326db) {
        }

        @Override // com.yandex.metrica.impl.ob.Ym
        public Za a(@NonNull C0248ab c0248ab) {
            return c0248ab.c;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.db$c */
    public class c implements InterfaceC0376fb {
        public c(C0326db c0326db) {
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0376fb
        public long a(@NonNull G9 g9) {
            return g9.c(Long.MAX_VALUE);
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0376fb
        public void a(@NonNull G9 g9, long j) {
            g9.e(j);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.db$d */
    public class d implements Ym<C0248ab, Za> {
        public d(C0326db c0326db) {
        }

        @Override // com.yandex.metrica.impl.ob.Ym
        public Za a(@NonNull C0248ab c0248ab) {
            return c0248ab.b;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.db$e */
    public class e implements InterfaceC0376fb {
        public e(C0326db c0326db) {
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0376fb
        public long a(@NonNull G9 g9) {
            return g9.b(Long.MAX_VALUE);
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0376fb
        public void a(@NonNull G9 g9, long j) {
            g9.d(j);
        }
    }

    @NonNull
    public C0300cb<YandexMetricaConfig> a(@NonNull Context context, @NonNull InterfaceC0238a1 interfaceC0238a1) {
        Gm gm = new Gm();
        return new C0300cb<>(context, interfaceC0238a1, "activation", new Wa(gm, new C0426hb()), new a(this), new Xa(gm));
    }

    @NonNull
    public C0300cb<P3> b(@NonNull Context context, @NonNull InterfaceC0238a1 interfaceC0238a1) {
        return new C0300cb<>(context, interfaceC0238a1, "clids_info", new Ya(), new d(this), new e(this));
    }

    @NonNull
    public C0300cb<Ee> c(@NonNull Context context, @NonNull InterfaceC0238a1 interfaceC0238a1) {
        return new C0300cb<>(context, interfaceC0238a1, "preload_info", new C0401gb(), new b(this), new c(this));
    }
}
