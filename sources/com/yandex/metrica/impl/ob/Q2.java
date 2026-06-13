package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.InterfaceC0468j4;

/* JADX INFO: loaded from: classes2.dex */
public class Q2<C extends InterfaceC0468j4> implements F2 {

    @NonNull
    private C a;
    public final Object b = new Object();
    public boolean c = false;

    @NonNull
    private final InterfaceC0308cj d;

    public Q2(@NonNull C c, @NonNull InterfaceC0308cj interfaceC0308cj) {
        this.a = c;
        this.d = interfaceC0308cj;
    }

    @Override // com.yandex.metrica.impl.ob.F2
    public void a() {
        synchronized (this.b) {
            if (this.c) {
                this.c = false;
            }
        }
    }

    @Override // com.yandex.metrica.impl.ob.F2
    public void b() {
        synchronized (this.b) {
            if (!this.c) {
                c();
                this.c = true;
            }
        }
    }

    public void c() {
    }

    public void d() {
        synchronized (this.b) {
            if (!this.c) {
                synchronized (this.b) {
                    if (!this.c) {
                        f();
                    }
                }
                c();
            }
        }
    }

    @NonNull
    public C e() {
        return this.a;
    }

    public void f() {
        this.d.a();
    }
}
