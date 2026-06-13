package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.X3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.r4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0667r4 implements Oi, InterfaceC0518l4 {

    @NonNull
    private final Context a;

    @NonNull
    private final C0293c4 b;

    @NonNull
    private final I4<InterfaceC0543m4> c;

    @NonNull
    private final Vi d;

    @NonNull
    private final C0792w4 e;

    @Nullable
    private InterfaceC0543m4 f;

    @Nullable
    private InterfaceC0493k4 g;
    private List<Oi> h = new ArrayList();

    @NonNull
    private final C0319d4 i;

    public C0667r4(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull X3 x3, @NonNull C0792w4 c0792w4, @NonNull I4<InterfaceC0543m4> i4, @NonNull C0319d4 c0319d4, @NonNull Ii ii) {
        this.a = context;
        this.b = c0293c4;
        this.e = c0792w4;
        this.c = i4;
        this.i = c0319d4;
        this.d = ii.a(context, c0293c4, x3.a);
        ii.a(c0293c4, this);
    }

    public void a(@NonNull C0489k0 c0489k0, @NonNull X3 x3) {
        InterfaceC0543m4 interfaceC0543m4A;
        ((T4) a()).b();
        if (J0.a(c0489k0.n())) {
            interfaceC0543m4A = a();
        } else {
            if (this.f == null) {
                synchronized (this) {
                    InterfaceC0543m4 interfaceC0543m4A2 = this.c.a(this.a, this.b, this.e.a(), this.d);
                    this.f = interfaceC0543m4A2;
                    this.h.add(interfaceC0543m4A2);
                }
            }
            interfaceC0543m4A = this.f;
        }
        if (!J0.b(c0489k0.n())) {
            X3.a aVar = x3.b;
            synchronized (this) {
                this.e.a(aVar);
                InterfaceC0493k4 interfaceC0493k4 = this.g;
                if (interfaceC0493k4 != null) {
                    ((T4) interfaceC0493k4).a(aVar);
                }
                InterfaceC0543m4 interfaceC0543m4 = this.f;
                if (interfaceC0543m4 != null) {
                    interfaceC0543m4.a(aVar);
                }
            }
        }
        interfaceC0543m4A.a(c0489k0);
    }

    public synchronized void b(@NonNull E4 e4) {
        this.i.b(e4);
    }

    public synchronized void a(@NonNull E4 e4) {
        this.i.a(e4);
    }

    private InterfaceC0493k4 a() {
        if (this.g == null) {
            synchronized (this) {
                InterfaceC0493k4 interfaceC0493k4B = this.c.b(this.a, this.b, this.e.a(), this.d);
                this.g = interfaceC0493k4B;
                this.h.add(interfaceC0493k4B);
            }
        }
        return this.g;
    }

    @Override // com.yandex.metrica.impl.ob.Oi
    public synchronized void a(@NonNull Ti ti) {
        Iterator<Oi> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().a(ti);
        }
    }

    @Override // com.yandex.metrica.impl.ob.Oi
    public synchronized void a(@NonNull Ki ki, @Nullable Ti ti) {
        Iterator<Oi> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().a(ki, ti);
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0518l4
    public void a(@NonNull X3 x3) {
        this.d.a(x3.a);
        X3.a aVar = x3.b;
        synchronized (this) {
            this.e.a(aVar);
            InterfaceC0493k4 interfaceC0493k4 = this.g;
            if (interfaceC0493k4 != null) {
                ((T4) interfaceC0493k4).a(aVar);
            }
            InterfaceC0543m4 interfaceC0543m4 = this.f;
            if (interfaceC0543m4 != null) {
                interfaceC0543m4.a(aVar);
            }
        }
    }
}
