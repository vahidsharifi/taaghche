package com.yandex.metrica.impl.ob;

import defpackage.ko2;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class Pb {
    private Nm a;
    private volatile boolean b;
    private final InterfaceExecutorC0786vn c;

    public static final class a extends Nm {
        public final /* synthetic */ b b;
        public final /* synthetic */ Ub c;
        public final /* synthetic */ long d;

        public a(b bVar, Ub ub, long j) {
            this.b = bVar;
            this.c = ub;
            this.d = j;
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            if (Pb.this.b) {
                return;
            }
            this.b.a(true);
            this.c.a();
            ((C0761un) Pb.this.c).a(Pb.b(Pb.this), this.d, TimeUnit.SECONDS);
        }
    }

    public static final class b {
        private volatile boolean a;

        public b(boolean z) {
            this.a = z;
        }

        public final boolean a() {
            return this.a;
        }

        public /* synthetic */ b(boolean z, int i) {
            this((i & 1) != 0 ? false : z);
        }

        public final void a(boolean z) {
            this.a = z;
        }
    }

    public Pb(C0831xi c0831xi, b bVar, ko2 ko2Var, InterfaceExecutorC0786vn interfaceExecutorC0786vn, Ub ub) {
        this.c = interfaceExecutorC0786vn;
        this.a = new a(bVar, ub, c0831xi.b());
        if (bVar.a()) {
            Nm nm = this.a;
            if (nm != null) {
                nm.run();
                return;
            } else {
                defpackage.kb.m("periodicRunnable");
                throw null;
            }
        }
        long jB = ko2Var.b(c0831xi.a() + 1);
        Nm nm2 = this.a;
        if (nm2 == null) {
            defpackage.kb.m("periodicRunnable");
            throw null;
        }
        ((C0761un) interfaceExecutorC0786vn).a(nm2, jB, TimeUnit.SECONDS);
    }

    public static final /* synthetic */ Nm b(Pb pb) {
        Nm nm = pb.a;
        if (nm != null) {
            return nm;
        }
        defpackage.kb.m("periodicRunnable");
        throw null;
    }

    public final void a() {
        this.b = true;
        InterfaceExecutorC0786vn interfaceExecutorC0786vn = this.c;
        Nm nm = this.a;
        if (nm != null) {
            ((C0761un) interfaceExecutorC0786vn).a(nm);
        } else {
            defpackage.kb.m("periodicRunnable");
            throw null;
        }
    }
}
