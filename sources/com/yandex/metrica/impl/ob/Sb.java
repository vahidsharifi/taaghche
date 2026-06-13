package com.yandex.metrica.impl.ob;

import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.E;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes2.dex */
public final class Sb {
    private C0831xi a;
    private Pb b;
    private final E c;
    private final Qb d;

    public static final class a implements E.b {
        public a() {
        }

        @Override // com.yandex.metrica.impl.ob.E.b
        public final void a(E.a aVar) {
            Sb.this.b();
        }
    }

    @VisibleForTesting
    public Sb(E e, Qb qb) {
        this.c = e;
        this.d = qb;
    }

    public synchronized void b(Ti ti) {
        C0831xi c0831xi;
        if (!defpackage.kb.a(ti.n(), this.a)) {
            this.a = ti.n();
            Pb pb = this.b;
            if (pb != null) {
                pb.a();
            }
            this.b = null;
            if (a() && this.b == null && (c0831xi = this.a) != null) {
                this.b = this.d.a(c0831xi);
            }
        }
    }

    public final synchronized void a(Ti ti) {
        this.a = ti.n();
        this.c.a(new a());
        b();
    }

    private final boolean a() {
        boolean zD;
        C0831xi c0831xi = this.a;
        if (c0831xi == null) {
            return false;
        }
        E.a aVarC = this.c.c();
        defpackage.kb.e(aVarC, "applicationStateProvider.currentState");
        if (!(c0831xi.c().length() > 0)) {
            return false;
        }
        int iOrdinal = aVarC.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            zD = c0831xi.d();
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            zD = true;
        }
        return zD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void b() {
        C0831xi c0831xi;
        boolean z = this.b != null;
        if (a() == z) {
            return;
        }
        if (z) {
            Pb pb = this.b;
            if (pb != null) {
                pb.a();
            }
            this.b = null;
            return;
        }
        if (this.b == null && (c0831xi = this.a) != null) {
            this.b = this.d.a(c0831xi);
        }
    }
}
