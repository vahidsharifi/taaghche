package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0624pa implements InterfaceC0425ha {

    @NonNull
    private final C0599oa a;

    public C0624pa() {
        this(new C0599oa());
    }

    @VisibleForTesting
    public C0624pa(@NonNull C0599oa c0599oa) {
        this.a = c0599oa;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.k.a.C0126a b(@NonNull Hc hc) {
        C0580ng.k.a.C0126a c0126a = new C0580ng.k.a.C0126a();
        Bd bd = hc.a;
        c0126a.b = bd.a;
        c0126a.c = bd.b;
        Gc gc = hc.b;
        if (gc != null) {
            this.a.getClass();
            C0580ng.k.a.C0126a.C0127a c0127a = new C0580ng.k.a.C0126a.C0127a();
            c0127a.b = gc.a;
            c0127a.c = gc.b;
            c0126a.d = c0127a;
        }
        return c0126a;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Hc a(@NonNull C0580ng.k.a.C0126a c0126a) {
        Gc gc;
        C0580ng.k.a.C0126a.C0127a c0127a = c0126a.d;
        if (c0127a != null) {
            this.a.getClass();
            gc = new Gc(c0127a.b, c0127a.c);
        } else {
            gc = null;
        }
        return new Hc(new Bd(c0126a.b, c0126a.c), gc);
    }
}
