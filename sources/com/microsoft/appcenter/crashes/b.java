package com.microsoft.appcenter.crashes;

import com.microsoft.appcenter.crashes.Crashes;
import defpackage.g81;
import defpackage.gv1;
import defpackage.l2;
import defpackage.n81;
import defpackage.nz1;
import defpackage.oz;
import defpackage.p44;
import defpackage.vs0;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements oz.a {
    public final /* synthetic */ Crashes a;

    public class a implements Runnable {
        public final /* synthetic */ gv1 a;
        public final /* synthetic */ Crashes.b b;

        /* JADX INFO: renamed from: com.microsoft.appcenter.crashes.b$a$a, reason: collision with other inner class name */
        public class RunnableC0097a implements Runnable {
            public final /* synthetic */ p44 a;

            public RunnableC0097a(p44 p44Var) {
                this.a = p44Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a.this.b.a();
            }
        }

        public a(gv1 gv1Var, Crashes.b bVar) {
            this.a = gv1Var;
            this.b = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            gv1 gv1Var = this.a;
            if (!(gv1Var instanceof nz1)) {
                if ((gv1Var instanceof vs0) || (gv1Var instanceof g81)) {
                    return;
                }
                this.a.getClass();
                return;
            }
            nz1 nz1Var = (nz1) gv1Var;
            p44 p44VarP = b.this.a.p(nz1Var);
            UUID uuid = nz1Var.g;
            if (p44VarP == null) {
                l2.c(uuid);
                return;
            }
            if (this.b.b()) {
                b.this.a.u(uuid);
            }
            n81.a(new RunnableC0097a(p44VarP));
        }
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.crashes.b$b, reason: collision with other inner class name */
    public class C0098b implements Crashes.b {
        public C0098b() {
        }

        @Override // com.microsoft.appcenter.crashes.Crashes.b
        public final void a() {
            b.this.a.k.getClass();
        }

        @Override // com.microsoft.appcenter.crashes.Crashes.b
        public final boolean b() {
            return false;
        }
    }

    public class c implements Crashes.b {
        public c(Exception exc) {
        }

        @Override // com.microsoft.appcenter.crashes.Crashes.b
        public final void a() {
            b.this.a.k.getClass();
        }

        @Override // com.microsoft.appcenter.crashes.Crashes.b
        public final boolean b() {
            return true;
        }
    }

    public b(Crashes crashes) {
        this.a = crashes;
    }

    public final void a(gv1 gv1Var) {
        c(gv1Var, new C0098b());
    }

    public final void b(gv1 gv1Var, Exception exc) {
        c(gv1Var, new c(exc));
    }

    public final void c(gv1 gv1Var, Crashes.b bVar) {
        this.a.l(new a(gv1Var, bVar));
    }
}
