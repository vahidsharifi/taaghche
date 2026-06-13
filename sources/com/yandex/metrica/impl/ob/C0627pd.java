package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0627pd<T> implements InterfaceC0250ad<T> {

    @NonNull
    private final AbstractC0602od<T> a;

    @NonNull
    private final InterfaceC0775vc<T> b;

    @NonNull
    private final InterfaceC0676rd c;

    @NonNull
    private final Ac<T> d;

    @NonNull
    private final Runnable e = new a();

    @Nullable
    private T f;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pd$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0627pd.this.b();
        }
    }

    public C0627pd(@NonNull AbstractC0602od<T> abstractC0602od, @NonNull InterfaceC0775vc<T> interfaceC0775vc, @NonNull InterfaceC0676rd interfaceC0676rd, @NonNull Ac<T> ac, @Nullable T t) {
        this.a = abstractC0602od;
        this.b = interfaceC0775vc;
        this.c = interfaceC0676rd;
        this.d = ac;
        this.f = t;
    }

    public void a() {
        T t = this.f;
        if (t != null && this.b.a(t) && this.a.a(this.f)) {
            this.c.a();
            this.d.a(this.e, this.f);
        }
    }

    public void b() {
        this.d.a();
        this.a.a();
    }

    public void c() {
        T t = this.f;
        if (t != null && this.b.b(t)) {
            this.a.b();
        }
        a();
    }

    public void a(@Nullable T t) {
        if (U2.a(this.f, t)) {
            return;
        }
        this.f = t;
        b();
        a();
    }
}
