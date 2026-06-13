package defpackage;

import android.text.SpannableStringBuilder;
import defpackage.me;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class pq1 extends vi {
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq1(yf1 yf1Var, oi3 oi3Var, pk2 pk2Var, zf zfVar, int i, int i2) {
        super(yf1Var, oi3Var, pk2Var, zfVar, i);
        this.l = i2;
        if (i2 != 1) {
            kb.f(yf1Var, "audioControllerCallback");
            kb.f(oi3Var, "repository");
            kb.f(pk2Var, "prefs");
            return;
        }
        kb.f(yf1Var, "audioControllerCallback");
        kb.f(oi3Var, "repository");
        kb.f(pk2Var, "prefs");
        super(yf1Var, oi3Var, pk2Var, zfVar, i);
    }

    @Override // defpackage.vi
    public final void a(SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        switch (this.l) {
            case 0:
                this.d.d(new SpannableStringBuilder(this.e.getResources().getString(R.string.play)), null, 0);
                break;
        }
    }

    @Override // defpackage.vi
    public final void b(SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        switch (this.l) {
            case 0:
                yf1 yf1Var = this.a;
                if (yf1Var.p(i().getId()) || yf1Var.q(i().getId()) || yf1Var.d(i().getId())) {
                    this.d.e(true, false);
                } else if (yf1Var.h(i().getId())) {
                    this.d.a();
                } else if (!yf1Var.f(i().getId())) {
                    this.d.d(new SpannableStringBuilder(this.e.getResources().getString(R.string.play_from_infinity)), null, 0);
                } else {
                    this.d.c();
                }
                break;
        }
    }

    @Override // defpackage.vi
    public final void c(SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        switch (this.l) {
            case 0:
                this.d.d(new SpannableStringBuilder(this.e.getResources().getString(R.string.play)), null, 0);
                break;
        }
    }

    @Override // defpackage.vi
    public final void d() {
        switch (this.l) {
            case 0:
                yf1 yf1Var = this.a;
                if (yf1Var.p(i().getId()) || yf1Var.q(i().getId()) || yf1Var.d(i().getId())) {
                    this.d.e(false, false);
                } else if (this.a.h(i().getId())) {
                    this.d.a();
                } else if (!this.a.f(i().getId())) {
                    this.d.d(new SpannableStringBuilder(this.e.getResources().getString(R.string.play)), null, 0);
                } else {
                    this.d.c();
                }
                break;
        }
    }

    @Override // defpackage.vi
    public final void e() {
        switch (this.l) {
            case 0:
                this.d.d(new SpannableStringBuilder(this.e.getResources().getString(R.string.play)), null, 0);
                break;
        }
    }

    public final void r(jp jpVar, Runnable runnable) {
        switch (this.l) {
            case 0:
                kb.f(jpVar, "book");
                m(jpVar, me.c.a, null);
                break;
            default:
                kb.f(jpVar, "book");
                m(jpVar, me.a.a, null);
                break;
        }
    }

    public final void s(jp jpVar) {
        kb.f(jpVar, "book");
        m(jpVar, me.e.a, null);
    }
}
