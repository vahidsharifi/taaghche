package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Bh {

    @NonNull
    private T9 a;

    @NonNull
    private Hh b;

    @NonNull
    private Qm c;

    @NonNull
    private Jh d;

    @NonNull
    private a e;

    public interface a {
    }

    public Bh(@NonNull T9 t9, @NonNull a aVar) {
        this(t9, aVar, new Qm(), new Jh(t9));
    }

    public void a(@NonNull Hh hh) {
        this.a.a(hh);
        this.b = hh;
        this.d.a();
        Eh eh = (Eh) this.e;
        eh.a.b();
        eh.a.h = false;
    }

    @VisibleForTesting
    public Bh(@NonNull T9 t9, @NonNull a aVar, @NonNull Qm qm, @NonNull Jh jh) {
        this.a = t9;
        this.b = (Hh) t9.b();
        this.c = qm;
        this.d = jh;
        this.e = aVar;
    }

    public void a() {
        Hh hh = this.b;
        List<Kh> list = hh.a;
        String str = hh.b;
        this.c.getClass();
        Hh hh2 = new Hh(list, str, System.currentTimeMillis(), true, true);
        this.a.a(hh2);
        this.b = hh2;
        Eh eh = (Eh) this.e;
        eh.a.b();
        eh.a.h = false;
    }
}
