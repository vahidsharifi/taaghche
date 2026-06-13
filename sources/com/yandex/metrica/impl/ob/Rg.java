package com.yandex.metrica.impl.ob;

import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import defpackage.bq1;
import defpackage.fp1;
import defpackage.t81;
import defpackage.w31;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class Rg {
    private final bq1 a = t81.o(new c());
    private final bq1 b = t81.o(new b());
    private final bq1 c = t81.o(new d());
    private final List<Ig> d = new ArrayList();
    private final Xg e;
    private final C0280bh f;
    private final Lg g;
    private final C0306ch h;

    public interface a {
        @WorkerThread
        void a();
    }

    public static final class b extends fp1 implements w31<Sg> {
        public b() {
            super(0);
        }

        @Override // defpackage.w31
        public Sg invoke() {
            return new Sg(this);
        }
    }

    public static final class c extends fp1 implements w31<Tg> {
        public c() {
            super(0);
        }

        @Override // defpackage.w31
        public Tg invoke() {
            return new Tg(this);
        }
    }

    public static final class d extends fp1 implements w31<Ug> {
        public d() {
            super(0);
        }

        @Override // defpackage.w31
        public Ug invoke() {
            return new Ug(this);
        }
    }

    @VisibleForTesting
    public Rg(Xg xg, C0280bh c0280bh, Lg lg, C0306ch c0306ch) {
        this.e = xg;
        this.f = c0280bh;
        this.g = lg;
        this.h = c0306ch;
    }

    public static final a b(Rg rg) {
        return (a) rg.b.getValue();
    }

    public static final a c(Rg rg) {
        return (a) rg.a.getValue();
    }

    public static final void a(Rg rg, Ig ig, a aVar) {
        rg.d.add(ig);
        if (rg.h.a(ig)) {
            rg.e.a(ig);
        } else {
            aVar.a();
        }
    }

    public final void b() {
        this.f.a((InterfaceC0254ah) this.c.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        List<Ig> list = this.d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (this.h.b((Ig) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (obj2 != null) {
                arrayList2.add(obj2);
            }
        }
        this.e.a(this.h.a(arrayList2));
    }
}
