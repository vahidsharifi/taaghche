package defpackage;

import android.text.SpannableStringBuilder;
import defpackage.me;
import ir.mservices.mybook.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class fi1 extends si {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi1(yf1 yf1Var, oi3 oi3Var, pk2 pk2Var, zf zfVar) {
        super(yf1Var, oi3Var, pk2Var, zfVar);
        kb.f(yf1Var, "audioControllerCallback");
        kb.f(oi3Var, "repository");
        kb.f(pk2Var, "prefs");
        kb.f(zfVar, "audioViewInterface");
    }

    @Override // defpackage.le
    public final void a(uc2 uc2Var, tc2 tc2Var) {
        kb.f(tc2Var, "orderBookRequest");
        if (uc2Var == null) {
            this.a.a(this.f.getResources().getString(R.string.server_error), null);
        } else if (uc2Var.paymentUrl != null) {
            this.a.g(new ei1(this, uc2Var, tc2Var));
        } else {
            x(uc2Var);
        }
    }

    @Override // defpackage.le
    public final void b() {
        if (m()) {
            boolean zK = k();
            boolean zN = n();
            boolean zJ = j();
            i();
            g();
            if (!zJ || !zK || !zN) {
                if (zK && zN) {
                    this.d.d(new SpannableStringBuilder(this.f.getResources().getString(R.string.play_from_infinity)), null, 1);
                    return;
                }
                return;
            }
            yf1 yf1Var = this.a;
            if (yf1Var.p(h().getId()) || yf1Var.q(h().getId()) || yf1Var.d(h().getId())) {
                this.d.e(true, false);
                return;
            }
            if (yf1Var.h(h().getId())) {
                this.d.a();
            } else if (yf1Var.f(h().getId())) {
                this.d.c();
            } else {
                this.d.d(new SpannableStringBuilder(this.f.getResources().getString(R.string.play_from_infinity)), null, 0);
            }
        }
    }

    @Override // defpackage.le
    public final void c(String str) {
        b();
        if (str != null) {
            this.a.a(str, null);
        }
    }

    @Override // defpackage.le
    public final void d(uc2 uc2Var) {
        kb.f(uc2Var, "response");
        x(uc2Var);
    }

    @Override // defpackage.le
    public final void e() {
        this.d.e(j(), false);
    }

    public final void v(jp jpVar, Runnable runnable) {
        kb.f(jpVar, "book");
        s(jpVar, me.c.a, runnable);
    }

    public final void w() {
        if (!wv2.m()) {
            this.a.a(this.f.getResources().getString(R.string.network_error), null);
            return;
        }
        boolean z = true;
        boolean z2 = this.c.d() == h().getId();
        boolean zJ = j();
        if (this.c.a() == 0) {
            this.c.e(1);
        }
        yf1 yf1Var = this.a;
        if (yf1Var.h(h().getId()) && !h().isSample()) {
            this.a.s(h());
        } else if (yf1Var.f(h().getId()) && !h().isSample()) {
            this.a.s(h());
        } else if (z2 && zJ) {
            this.d.e(true, false);
            this.a.s(h());
        } else {
            z = false;
        }
        if (z) {
            return;
        }
        q(2);
    }

    public final void x(uc2 uc2Var) {
        ArrayList<zn> arrayList = uc2Var.tracks;
        if (arrayList == null || arrayList.size() == 0) {
            this.a.a(this.f.getResources().getString(R.string.server_error), null);
            return;
        }
        h().swapServerAudioFiles(uc2Var.tracks);
        h().setLastPosition(uc2Var.lastReadingPosition, uc2Var.type);
        int i = uc2Var.isSubscription ? 11 : 10;
        da.e("Audio", h().getId(), this.g.e());
        ((he0) this.b.c).Z(h(), i);
        Runnable runnable = this.p;
        if (runnable != null) {
            runnable.run();
        }
        this.a.s(h());
    }
}
