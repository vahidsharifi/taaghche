package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class Oc {

    @NonNull
    private final L9 a;

    @NonNull
    private final C0577nd b;

    @NonNull
    private final Rc c;

    @NonNull
    private final Lc d;

    @NonNull
    private final Jc e;

    @NonNull
    private final Nc f;

    public class a implements Rc {
        public a() {
        }

        @Override // com.yandex.metrica.impl.ob.Rc
        public long a() {
            return Oc.this.a.b(0L);
        }

        @Override // com.yandex.metrica.impl.ob.Rc
        public void a(long j) {
            Oc.this.a.g(j);
        }
    }

    public Oc(@NonNull C0577nd c0577nd, @NonNull L9 l9, @NonNull Ad ad) {
        this.b = c0577nd;
        this.a = l9;
        Rc rcB = b();
        this.c = rcB;
        this.e = a(rcB);
        this.d = a();
        this.f = a(ad);
    }

    @NonNull
    private Rc b() {
        return new a();
    }

    @NonNull
    private Lc a() {
        return new Lc(this.b.a.b);
    }

    @NonNull
    private Jc a(@NonNull Rc rc) {
        return new Jc(rc, new R2());
    }

    @NonNull
    private Nc a(@NonNull Ad ad) {
        Cc cc = this.b.a;
        return new Nc(cc.a, ad, cc.b, cc.c);
    }

    @NonNull
    public C0627pd<Mc> a(@Nullable Mc mc) {
        return new C0627pd<>(this.f, this.e, new C0850yc(this.c, new Qm()), this.d, mc);
    }
}
