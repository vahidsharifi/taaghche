package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class Ad {

    @NonNull
    private c a;

    @NonNull
    private a b;

    @NonNull
    private b c;

    @NonNull
    private Context d;

    @Nullable
    private Xc e;

    @Nullable
    private Cd f;

    @NonNull
    private Dd g;

    @NonNull
    private Bc h;

    @NonNull
    private final C0453id i;

    @Nullable
    private Ic j;

    @NonNull
    private Map<String, C0477jd> k;

    public static class a {
    }

    public static class b {
    }

    public static class c {
    }

    public Ad(@NonNull Context context, @Nullable Xc xc, @NonNull Dd dd, @NonNull Bc bc, @Nullable C0706si c0706si) {
        this(context, xc, new c(), new C0453id(c0706si), new a(), new b(), dd, bc);
    }

    public void a(@NonNull Location location) {
        String provider = location.getProvider();
        C0477jd c0477jd = this.k.get(provider);
        if (c0477jd == null) {
            if (this.f == null) {
                c cVar = this.a;
                Context context = this.d;
                cVar.getClass();
                this.f = new Cd(null, Ta.a(context).f(), new Fc(context), new Qm(), P0.i().d(), P0.i().c());
            }
            if (this.j == null) {
                a aVar = this.b;
                Cd cd = this.f;
                C0453id c0453id = this.i;
                aVar.getClass();
                this.j = new Ic(cd, c0453id);
            }
            b bVar = this.c;
            Xc xc = this.e;
            Ic ic = this.j;
            Dd dd = this.g;
            Bc bc = this.h;
            bVar.getClass();
            c0477jd = new C0477jd(xc, ic, null, 0L, new R2(), dd, bc);
            this.k.put(provider, c0477jd);
        } else {
            c0477jd.a(this.e);
        }
        c0477jd.a(location);
    }

    @NonNull
    public C0453id b() {
        return this.i;
    }

    @VisibleForTesting
    public Ad(@NonNull Context context, @Nullable Xc xc, @NonNull c cVar, @NonNull C0453id c0453id, @NonNull a aVar, @NonNull b bVar, @NonNull Dd dd, @NonNull Bc bc) {
        this.k = new HashMap();
        this.d = context;
        this.e = xc;
        this.a = cVar;
        this.i = c0453id;
        this.b = aVar;
        this.c = bVar;
        this.g = dd;
        this.h = bc;
    }

    @Nullable
    public Location a() {
        return this.i.a();
    }

    public void a(@Nullable Xc xc) {
        this.e = xc;
    }

    public void a(@NonNull Ti ti) {
        if (ti.d() != null) {
            this.i.c(ti.d());
        }
    }
}
