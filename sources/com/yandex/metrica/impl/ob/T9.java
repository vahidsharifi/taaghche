package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class T9 {

    @NonNull
    private final String a;

    @NonNull
    private final InterfaceC0876z8 b;

    @NonNull
    private final S9<AbstractC0339e> c;

    @NonNull
    private final InterfaceC0425ha<Object, AbstractC0339e> d;

    public T9(@NonNull String str, @NonNull InterfaceC0876z8 interfaceC0876z8, @NonNull S9<AbstractC0339e> s9, @NonNull InterfaceC0425ha<Object, AbstractC0339e> interfaceC0425ha) {
        this.a = str;
        this.b = interfaceC0876z8;
        this.c = s9;
        this.d = interfaceC0425ha;
    }

    public void a(@NonNull Object obj) {
        this.b.a(this.a, this.c.a(this.d.b(obj)));
    }

    @NonNull
    public Object b() {
        try {
            byte[] bArrA = this.b.a(this.a);
            return U2.a(bArrA) ? this.d.a(this.c.a()) : this.d.a(this.c.a(bArrA));
        } catch (Throwable unused) {
            return this.d.a(this.c.a());
        }
    }

    public void a() {
        this.b.b(this.a);
    }
}
