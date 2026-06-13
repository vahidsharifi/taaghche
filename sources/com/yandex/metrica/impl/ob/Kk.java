package com.yandex.metrica.impl.ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import defpackage.p12;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class Kk implements InterfaceC0337dm {

    @NonNull
    private final Ok a;

    @NonNull
    private final I9 b;

    @NonNull
    private final InterfaceC0635pl c;

    @NonNull
    private final a d;
    private final boolean e;

    public static class a {
    }

    public static class b {
    }

    @VisibleForTesting
    public Kk(@NonNull Ok ok, @NonNull I9 i9, boolean z, @NonNull InterfaceC0635pl interfaceC0635pl, @NonNull a aVar) {
        this.a = ok;
        this.b = i9;
        this.e = z;
        this.c = interfaceC0635pl;
        this.d = aVar;
    }

    private boolean b(@NonNull Ll ll) {
        if (!ll.c || ll.g == null) {
            return false;
        }
        return this.e || this.b.a(false);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0337dm
    public void a(long j, @NonNull Activity activity, @NonNull Jl jl, @NonNull List<Zl> list, @NonNull Ll ll, @NonNull C0386fl c0386fl) {
        if (b(ll)) {
            a aVar = this.d;
            Nl nl = ll.g;
            aVar.getClass();
            this.a.a((nl.h ? new C0485jl() : new C0411gl(list)).a(activity, jl, ll.g, c0386fl.a(), j));
            this.c.onResult(this.a.a());
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0337dm
    public void a(@NonNull Throwable th, @NonNull C0362em c0362em) {
        InterfaceC0635pl interfaceC0635pl = this.c;
        StringBuilder sbA = p12.a("exception: ");
        sbA.append(th.getMessage());
        interfaceC0635pl.onError(sbA.toString());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0337dm
    public boolean a(@NonNull Ll ll) {
        return b(ll) && !ll.g.h;
    }
}
