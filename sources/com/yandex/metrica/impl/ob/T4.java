package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.impl.ob.X3;
import com.yandex.metrica.impl.ob.X4;

/* JADX INFO: loaded from: classes2.dex */
public class T4 implements InterfaceC0468j4, Y4, InterfaceC0493k4 {

    @NonNull
    private final C0293c4 a;

    @NonNull
    private final C0868z0 b;

    @NonNull
    private U4 c;

    @NonNull
    private C0872z4 d;

    public static class a {
        public U4 a(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull Ti ti, @NonNull X4.a aVar) {
            return new U4(new X4.b(context, c0293c4.b()), ti, aVar);
        }
    }

    public static class b {

        @NonNull
        private final C0590o1 a;

        public b() {
            this(P0.i().j());
        }

        public C0868z0<T4> a(@NonNull T4 t4, @NonNull Zi zi, @NonNull Z4 z4, @NonNull J8 j8) {
            C0868z0<T4> c0868z0 = new C0868z0<>(t4, zi.a(), z4, j8);
            this.a.a(c0868z0);
            return c0868z0;
        }

        @VisibleForTesting
        public b(@NonNull C0590o1 c0590o1) {
            this.a = c0590o1;
        }
    }

    public T4(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull X3.a aVar, @NonNull Ti ti, @NonNull Zi zi, @NonNull CounterConfiguration.b bVar) {
        this(context, c0293c4, aVar, ti, zi, bVar, new Z4(), new b(), new a(), new C0872z4(context, c0293c4), P0.i().y().a(c0293c4));
    }

    @Override // com.yandex.metrica.impl.ob.Oi
    public void a(@NonNull Ki ki, @Nullable Ti ti) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0543m4
    public void a(@NonNull X3.a aVar) {
        this.c.a(aVar);
    }

    public void b() {
        if (this.d.a(this.c.b().E())) {
            this.b.a(J0.a());
            this.d.a();
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0543m4
    public void a(@NonNull C0489k0 c0489k0) {
        this.b.a(c0489k0);
    }

    @Override // com.yandex.metrica.impl.ob.Oi
    public synchronized void a(@Nullable Ti ti) {
        this.c.a(ti);
        this.d.a(ti.P());
    }

    public T4(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull X3.a aVar, @NonNull Ti ti, @NonNull Zi zi, @NonNull CounterConfiguration.b bVar, @NonNull Z4 z4, @NonNull b bVar2, @NonNull a aVar2, @NonNull C0872z4 c0872z4, @NonNull J8 j8) {
        this.a = c0293c4;
        this.d = c0872z4;
        this.b = bVar2.a(this, zi, z4, j8);
        synchronized (this) {
            this.d.a(ti.P());
            this.c = aVar2.a(context, c0293c4, ti, new X4.a(aVar));
        }
    }

    @Override // com.yandex.metrica.impl.ob.Y4
    @NonNull
    public X4 a() {
        return this.c.b();
    }
}
