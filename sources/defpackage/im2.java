package defpackage;

import android.text.SpannableStringBuilder;
import defpackage.me;
import ir.mservices.mybook.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class im2 extends si {

    public static final class a implements vv1 {
        public a() {
        }

        @Override // defpackage.vv1
        public final void m() {
            Runnable runnable = im2.this.p;
            if (runnable != null) {
                runnable.run();
            }
            im2.this.w();
        }

        @Override // defpackage.vv1
        public final void o() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im2(yf1 yf1Var, oi3 oi3Var, pk2 pk2Var, zf zfVar) {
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
            this.a.g(new hm2(this, uc2Var, tc2Var));
        } else {
            x(uc2Var);
        }
    }

    @Override // defpackage.le
    public final void b() {
        if (m()) {
            boolean z = wv2.l() && h().isMine();
            boolean zL = l();
            boolean zK = k();
            boolean zJ = j();
            SpannableStringBuilder spannableStringBuilderI = i();
            SpannableStringBuilder spannableStringBuilderG = g();
            if (!z && !zL) {
                if (zK) {
                    this.d.d(spannableStringBuilderI, spannableStringBuilderG, 1);
                    return;
                } else {
                    this.d.d(spannableStringBuilderI, spannableStringBuilderG, 1);
                    return;
                }
            }
            if (!zJ) {
                this.d.d(new SpannableStringBuilder(this.f.getResources().getString(R.string.play)), null, 0);
                return;
            }
            yf1 yf1Var = this.a;
            if (yf1Var.p(h().getId()) || yf1Var.q(h().getId()) || yf1Var.d(h().getId())) {
                this.d.e(false, false);
                return;
            }
            if (this.a.h(h().getId())) {
                this.d.a();
            } else if (this.a.f(h().getId())) {
                this.d.c();
            } else {
                this.d.d(new SpannableStringBuilder(this.f.getResources().getString(R.string.play)), null, 0);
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
        this.d.e(false, false);
    }

    public final void v(jp jpVar, Runnable runnable) {
        kb.f(jpVar, "book");
        s(jpVar, me.e.a, null);
    }

    public final void w() {
        if (!wv2.m()) {
            this.a.a(this.f.getResources().getString(R.string.network_error), null);
            return;
        }
        a aVar = new a();
        if (!wv2.l()) {
            this.a.k(aVar);
            return;
        }
        if (!(wv2.l() && h().isMine()) && !l()) {
            q(1);
            return;
        }
        if (!j()) {
            q(1);
            return;
        }
        yf1 yf1Var = this.a;
        jp jpVarP = ((he0) this.b.c).p(h().getId());
        kb.e(jpVarP, "repository.dbRepository.….id\n                    )");
        yf1Var.s(jpVarP);
    }

    public final void x(uc2 uc2Var) {
        ArrayList<zn> arrayList = uc2Var.tracks;
        if (arrayList == null || arrayList.size() == 0) {
            this.a.a(this.f.getResources().getString(R.string.server_error), null);
            return;
        }
        da.f("Audio", h().getId(), this.g.e());
        int i = uc2Var.isSubscription ? 11 : 10;
        jp jpVarH = h();
        jpVarH.swapServerAudioFiles(uc2Var.tracks);
        jpVarH.setLastPosition(uc2Var.lastReadingPosition, uc2Var.type);
        ((he0) this.b.c).Z(jpVarH, i);
        Runnable runnable = this.p;
        if (runnable != null) {
            runnable.run();
        }
        this.a.s(jpVarH);
    }
}
