package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0480jg;

/* JADX INFO: loaded from: classes2.dex */
public class Oa {
    private C0413gn a;

    @VisibleForTesting
    public Oa(C0413gn c0413gn) {
        this.a = c0413gn;
    }

    @NonNull
    public S9<C0356eg> a() {
        return new Q9(new N9(), new C0438hn("AES/CBC/PKCS5Padding", this.a.b(), this.a.a()));
    }

    @NonNull
    public S9<C0381fg> b() {
        return new Q9(new C0716t3(), new C0438hn("AES/CBC/PKCS5Padding", this.a.b(), this.a.a()));
    }

    @NonNull
    public S9<C0406gg> c() {
        return new Q9(new P9(), new C0438hn("AES/CBC/PKCS5Padding", this.a.b(), this.a.a()));
    }

    @NonNull
    public S9<C0455ig> d() {
        return new Q9(new R9(), new C0438hn("AES/CBC/PKCS5Padding", this.a.b(), this.a.a()));
    }

    @NonNull
    public S9<C0480jg> e() {
        return new Q9(new Je(), new C0438hn("AES/CBC/PKCS5Padding", this.a.b(), this.a.a()));
    }

    @NonNull
    @Deprecated
    public S9<C0480jg.a> f() {
        return new Q9(new Re(), new C0438hn("AES/CBC/PKCS5Padding", this.a.b(), this.a.a()));
    }

    public S9<C0505kg> g() {
        return new Q9(new U9(), new C0438hn("AES/CBC/PKCS5Padding", this.a.b(), this.a.a()));
    }

    @NonNull
    public S9<C0555mg> h() {
        return new Q9(new W9(), new C0438hn("AES/CBC/PKCS5Padding", this.a.b(), this.a.a()));
    }

    public S9<C0580ng> i() {
        return new Q9(new X9(), new C0438hn("AES/CBC/PKCS5Padding", this.a.b(), this.a.a()));
    }
}
