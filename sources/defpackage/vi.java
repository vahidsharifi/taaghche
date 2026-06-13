package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import defpackage.me;
import defpackage.tj2;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class vi implements tj2.a {
    public yf1 a;
    public oi3 b;
    public pk2 c;
    public zf d;
    public final Context e;
    public final g60 f;
    public xx2 g;
    public jp h;
    public me i;
    public Runnable j;
    public sl0 k;

    public static final class a extends b72<uc2> {
        public final /* synthetic */ tc2 b;

        public a(tc2 tc2Var) {
            this.b = tc2Var;
        }

        @Override // defpackage.b72
        public final void a(String str) {
            if (vi.this.h() instanceof me.f) {
                vi.this.d.c();
            } else {
                vi.this.g();
            }
            if (str != null) {
                vi.this.a.a(str, null);
            }
        }

        @Override // defpackage.b72
        public final void b(uc2 uc2Var) {
            uc2 uc2Var2 = uc2Var;
            if (uc2Var2 == null) {
                vi viVar = vi.this;
                viVar.a.a(viVar.e.getResources().getString(R.string.server_error), null);
                return;
            }
            if (!(vi.this.h() instanceof me.f)) {
                vi viVar2 = vi.this;
                tc2 tc2Var = this.b;
                if (uc2Var2.paymentUrl != null) {
                    viVar2.a.g(new ui(viVar2, uc2Var2, tc2Var));
                    return;
                } else {
                    viVar2.p(uc2Var2);
                    return;
                }
            }
            vi viVar3 = vi.this;
            viVar3.getClass();
            ArrayList<zn> arrayList = uc2Var2.tracks;
            if (arrayList == null || arrayList.size() == 0) {
                viVar3.a.a(viVar3.e.getResources().getString(R.string.server_error), null);
            } else {
                viVar3.i().swapSampleAudioFiles(uc2Var2.tracks);
                viVar3.n(viVar3.i());
            }
        }

        @Override // defpackage.b72
        public final void c(fh3 fh3Var) {
            kb.f(fh3Var, "subscriptionInfo");
            vi.this.f.o(fh3Var);
            List<em1> list = fh3Var.itemsOnDesk;
            if (list != null && list.size() > 0) {
                vi.this.c.h(fh3Var.itemsOnDesk.get(0).bookId);
            }
            ((he0) vi.this.b.c).C(fh3Var.itemsOnDesk);
        }
    }

    public static final class b implements vv1 {
        public b() {
        }

        @Override // defpackage.vv1
        public final void m() {
            Runnable runnable = vi.this.j;
            if (runnable != null) {
                runnable.run();
            }
            vi.this.k();
        }

        @Override // defpackage.vv1
        public final void o() {
        }
    }

    public vi(yf1 yf1Var, oi3 oi3Var, pk2 pk2Var, zf zfVar, int i) {
        kb.f(yf1Var, "audioControllerCallback");
        kb.f(oi3Var, "repository");
        kb.f(pk2Var, "prefs");
        kb.f(zfVar, "audioViewInterface");
        this.a = yf1Var;
        this.b = oi3Var;
        this.c = pk2Var;
        this.d = zfVar;
        this.e = yf1Var.getContext();
        g60 g60Var = this.b.g;
        kb.e(g60Var, "repository.commonServiceProxy");
        this.f = g60Var;
        xx2 xx2Var = this.b.i;
        kb.e(xx2Var, "repository.restrictedUtils");
        this.g = xx2Var;
    }

    public abstract void a(SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2);

    public abstract void b(SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2);

    public abstract void c(SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2);

    public abstract void d();

    public abstract void e();

    public void f(SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
    }

    public final void g() {
        if (this.h == null) {
            return;
        }
        jp jpVarI = i();
        boolean z = wv2.l() && jpVarI.isMine();
        boolean zIsSubscriptionAvailable = jpVarI.isSubscriptionAvailable();
        boolean z2 = wv2.l() && this.b.g.d().subscriptionRemainingTime > 0;
        boolean zHasAudioFileOnLocal = jpVarI.hasAudioFileOnLocal();
        jp jpVarI2 = i();
        xx2 xx2Var = this.g;
        float currentPrice = jpVarI2.getCurrentPrice(xx2Var.e());
        boolean zE = xx2Var.e();
        String strA = xx2Var.a();
        Context context = this.e;
        SpannableStringBuilder spannableStringBuilderE = tf3.e(currentPrice, zE, strA, context, context.getResources().getDimensionPixelSize(R.dimen.text_size_micro));
        kb.e(spannableStringBuilderE, "getPersianPriceString(\n …size_micro)\n            )");
        SpannableStringBuilder spannableStringBuilderE2 = null;
        if (!(jpVarI.getCurrentBeforeOffPrice(this.g.e()) == 0.0f)) {
            jp jpVarI3 = i();
            xx2 xx2Var2 = this.g;
            float currentBeforeOffPrice = jpVarI3.getCurrentBeforeOffPrice(xx2Var2.e());
            boolean zE2 = xx2Var2.e();
            String strA2 = xx2Var2.a();
            Context context2 = this.e;
            spannableStringBuilderE2 = tf3.e(currentBeforeOffPrice, zE2, strA2, context2, context2.getResources().getDimensionPixelSize(R.dimen.text_size_small));
            kb.e(spannableStringBuilderE2, "getPersianPriceString(\n …size_small)\n            )");
        }
        if (!z) {
            if (!(jpVarI.getCurrentPrice(this.g.e()) == 0.0f)) {
                if (h() instanceof me.f) {
                    return;
                }
                if (zHasAudioFileOnLocal && zIsSubscriptionAvailable && z2) {
                    b(spannableStringBuilderE, spannableStringBuilderE2);
                    return;
                }
                if (zIsSubscriptionAvailable && z2) {
                    c(spannableStringBuilderE, spannableStringBuilderE2);
                    return;
                } else if (zIsSubscriptionAvailable) {
                    a(spannableStringBuilderE, spannableStringBuilderE2);
                    return;
                } else {
                    f(spannableStringBuilderE, spannableStringBuilderE2);
                    return;
                }
            }
        }
        if (zHasAudioFileOnLocal) {
            d();
        } else {
            e();
        }
    }

    public final me h() {
        me meVar = this.i;
        if (meVar != null) {
            return meVar;
        }
        kb.m("audioBookDetailsType");
        throw null;
    }

    public final jp i() {
        jp jpVar = this.h;
        if (jpVar != null) {
            return jpVar;
        }
        kb.m("bookWrapper");
        throw null;
    }

    public final void j() {
        if (!wv2.m() && !i().isSample()) {
            this.a.a(this.e.getResources().getString(R.string.network_error), null);
            return;
        }
        if (h() instanceof me.f) {
            if (this.a.h(i().getId()) && i().isSample()) {
                n(i());
                return;
            } else if (this.a.f(i().getId()) && i().isSample()) {
                n(i());
                return;
            } else {
                k();
                return;
            }
        }
        boolean z = false;
        boolean z2 = wv2.l() && i().isMine();
        boolean z3 = this.c.d() == i().getId();
        boolean z4 = (wv2.l() && (this.f.d().subscriptionRemainingTime > 0L ? 1 : (this.f.d().subscriptionRemainingTime == 0L ? 0 : -1)) > 0) && i().isSubscriptionAvailable();
        boolean zHasAudioFileOnLocal = i().hasAudioFileOnLocal();
        if (!z2) {
            if (!(i().getCurrentPrice(this.g.e()) == 0.0f)) {
                if (z4 && (h() instanceof me.c) && !(h() instanceof me.b) && !(h() instanceof me.d)) {
                    if (this.c.a() == 0) {
                        this.c.e(1);
                    }
                    yf1 yf1Var = this.a;
                    if (yf1Var.h(i().getId()) && !i().isSample()) {
                        n(i());
                    } else if (yf1Var.f(i().getId()) && !i().isSample()) {
                        n(i());
                    } else if (z3 && zHasAudioFileOnLocal) {
                        this.d.e(true, false);
                        n(i());
                    }
                    z = true;
                }
                if (z) {
                    return;
                }
                k();
                return;
            }
        }
        if (!zHasAudioFileOnLocal) {
            k();
            return;
        }
        dg1 dg1Var = this.b.c;
        if (dg1Var != null) {
            jp jpVarP = ((he0) dg1Var).p(i().getId());
            if (jpVarP != null) {
                this.a.s(jpVarP);
            }
        }
    }

    public final void k() {
        int i;
        b bVar = new b();
        if (!(h() instanceof me.f) && !wv2.l()) {
            this.a.k(bVar);
            return;
        }
        boolean z = false;
        boolean z2 = wv2.l() && this.f.d().subscriptionRemainingTime > 0;
        boolean zIsSubscriptionAvailable = i().isSubscriptionAvailable();
        boolean z3 = z2 && zIsSubscriptionAvailable;
        boolean zHasAudioFileOnLocal = i().hasAudioFileOnLocal();
        this.d.e((h() instanceof me.c) && zHasAudioFileOnLocal, (h() instanceof me.d) && zHasAudioFileOnLocal);
        if (h() instanceof me.f) {
            i = 0;
        } else {
            if ((z3 && (h() instanceof me.c)) || (zIsSubscriptionAvailable && (h() instanceof me.b))) {
                z = true;
            }
            i = z ? 2 : 1;
        }
        tc2 tc2Var = new tc2("", i, i().getId(), i().getRefId(), !this.a.b(), this.g.e(), qk3.b().id());
        this.k = this.b.b.j0(tc2Var, true, new a(tc2Var));
    }

    public final void l() {
        this.a.c(this);
    }

    public final void m(jp jpVar, me meVar, Runnable runnable) {
        kb.f(jpVar, "bookWrapper");
        this.h = jpVar;
        this.i = meVar;
        this.j = null;
        g();
    }

    public final void n(jp jpVar) {
        this.a.s(jpVar);
    }

    @Override // tj2.a
    public final void o(jp jpVar, zn znVar, sj2 sj2Var) {
        if (this.h == null) {
            return;
        }
        if ((i().hasAudioFileOnLocal() || (h() instanceof me.f)) && !(h() instanceof me.d)) {
            if ((h() instanceof me.a) && jpVar.isBorrowed()) {
                return;
            }
            if (jpVar.getId() != i().getId()) {
                if (sj2Var instanceof bj2) {
                    this.d.c();
                    return;
                }
                return;
            }
            boolean zHasAudioFileOnLocal = i().hasAudioFileOnLocal();
            zf zfVar = this.d;
            if (sj2Var instanceof qj2) {
                zfVar.a();
                return;
            }
            if (sj2Var instanceof mj2) {
                zfVar.c();
                return;
            }
            if (sj2Var instanceof fi2) {
                zfVar.c();
                return;
            }
            if (sj2Var instanceof uj2) {
                zfVar.c();
                return;
            }
            if (sj2Var instanceof bj2) {
                zfVar.e((h() instanceof me.c) && zHasAudioFileOnLocal, false);
            } else if (sj2Var instanceof fh2) {
                zfVar.e((h() instanceof me.c) && zHasAudioFileOnLocal, false);
            } else if (sj2Var instanceof nj2) {
                zfVar.e((h() instanceof me.c) && zHasAudioFileOnLocal, false);
            }
        }
    }

    public final void p(uc2 uc2Var) {
        ArrayList<zn> arrayList = uc2Var.tracks;
        if (arrayList == null || arrayList.size() == 0) {
            this.a.a(this.e.getResources().getString(R.string.server_error), null);
            return;
        }
        i().swapServerAudioFiles(uc2Var.tracks);
        i().setLastPosition(uc2Var.lastReadingPosition, uc2Var.type);
        int i = 10;
        if (((h() instanceof me.c) || (h() instanceof me.b)) && uc2Var.isSubscription) {
            i = 11;
        }
        ((he0) this.b.c).Z(i(), i);
        Runnable runnable = this.j;
        if (runnable != null) {
            runnable.run();
        }
        n(i());
    }

    public final void q() {
        this.a.l(this);
    }
}
