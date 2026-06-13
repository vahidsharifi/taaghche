package defpackage;

import android.text.SpannableStringBuilder;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class nj0 extends vi {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj0(yf1 yf1Var, oi3 oi3Var, pk2 pk2Var, zf zfVar) {
        super(yf1Var, oi3Var, pk2Var, zfVar, 8);
        kb.f(yf1Var, "audioControllerCallback");
        kb.f(oi3Var, "repository");
    }

    @Override // defpackage.vi
    public final void a(SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        this.d.d(new SpannableStringBuilder(this.e.getResources().getString(R.string.play)), null, 0);
    }

    @Override // defpackage.vi
    public final void b(SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        yf1 yf1Var = this.a;
        if (yf1Var.p(i().getId()) || yf1Var.q(i().getId()) || yf1Var.d(i().getId())) {
            this.d.e(true, false);
            return;
        }
        if (yf1Var.h(i().getId())) {
            this.d.a();
        } else if (yf1Var.f(i().getId())) {
            this.d.c();
        } else {
            this.d.d(new SpannableStringBuilder(this.e.getResources().getString(R.string.play_from_infinity)), null, 0);
        }
    }

    @Override // defpackage.vi
    public final void c(SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        this.d.d(new SpannableStringBuilder(this.e.getResources().getString(R.string.play)), null, 0);
    }

    @Override // defpackage.vi
    public final void d() {
        yf1 yf1Var = this.a;
        if (yf1Var.p(i().getId()) || yf1Var.q(i().getId()) || yf1Var.d(i().getId())) {
            this.d.e(false, false);
            return;
        }
        if (this.a.h(i().getId())) {
            this.d.a();
        } else if (this.a.f(i().getId())) {
            this.d.c();
        } else {
            this.d.d(new SpannableStringBuilder(this.e.getResources().getString(R.string.play)), null, 0);
        }
    }

    @Override // defpackage.vi
    public final void e() {
        this.d.d(new SpannableStringBuilder(this.e.getResources().getString(R.string.play)), null, 0);
    }

    @Override // defpackage.vi
    public final void f(SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        this.d.d(new SpannableStringBuilder(this.e.getResources().getString(R.string.play)), null, 0);
    }
}
