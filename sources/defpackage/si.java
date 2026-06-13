package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import defpackage.me;
import defpackage.tj2;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class si implements le, tj2.a {
    public yf1 a;
    public oi3 b;
    public pk2 c;
    public zf d;
    public int e;
    public final Context f;
    public final g60 g;
    public xx2 h;
    public jp i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public me o;
    public Runnable p;
    public sl0 q;

    public static final class a extends b72<uc2> {
        public final /* synthetic */ tc2 b;

        public a(tc2 tc2Var) {
            this.b = tc2Var;
        }

        @Override // defpackage.b72
        public final void a(String str) {
            si.this.c(str);
        }

        @Override // defpackage.b72
        public final void b(uc2 uc2Var) {
            si.this.a(uc2Var, this.b);
        }

        @Override // defpackage.b72
        public final void c(fh3 fh3Var) {
            kb.f(fh3Var, "subscriptionInfo");
            si.this.g.o(fh3Var);
            List<em1> list = fh3Var.itemsOnDesk;
            if (list != null && list.size() > 0) {
                si.this.c.h(fh3Var.itemsOnDesk.get(0).bookId);
            }
            ((he0) si.this.b.c).C(fh3Var.itemsOnDesk);
        }
    }

    public si(yf1 yf1Var, oi3 oi3Var, pk2 pk2Var, zf zfVar) {
        kb.f(yf1Var, "audioControllerCallback");
        kb.f(oi3Var, "repository");
        kb.f(pk2Var, "prefs");
        kb.f(zfVar, "audioViewInterface");
        this.a = yf1Var;
        this.b = oi3Var;
        this.c = pk2Var;
        this.d = zfVar;
        this.e = 1;
        this.f = yf1Var.getContext();
        g60 g60Var = this.b.g;
        kb.e(g60Var, "repository.commonServiceProxy");
        this.g = g60Var;
        xx2 xx2Var = this.b.i;
        kb.e(xx2Var, "repository.restrictedUtils");
        this.h = xx2Var;
    }

    public final me f() {
        me meVar = this.o;
        if (meVar != null) {
            return meVar;
        }
        kb.m("audioBookDetailsType");
        throw null;
    }

    public final SpannableStringBuilder g() {
        xx2 xx2Var = this.h;
        if (h().getCurrentBeforeOffPrice(xx2Var.e()) == 0.0f) {
            return null;
        }
        float currentBeforeOffPrice = h().getCurrentBeforeOffPrice(xx2Var.e());
        boolean zE = xx2Var.e();
        String strA = xx2Var.a();
        Context context = this.f;
        return tf3.e(currentBeforeOffPrice, zE, strA, context, context.getResources().getDimensionPixelSize(R.dimen.text_size_small));
    }

    public final jp h() {
        jp jpVar = this.i;
        if (jpVar != null) {
            return jpVar;
        }
        kb.m("bookWrapper");
        throw null;
    }

    public final SpannableStringBuilder i() {
        xx2 xx2Var = this.h;
        float currentPrice = h().getCurrentPrice(xx2Var.e());
        boolean zE = xx2Var.e();
        String strA = xx2Var.a();
        Context context = this.f;
        SpannableStringBuilder spannableStringBuilderE = tf3.e(currentPrice, zE, strA, context, context.getResources().getDimensionPixelSize(R.dimen.text_size_medium));
        kb.e(spannableStringBuilderE, "getPersianPriceString(\n …ize_medium)\n            )");
        return spannableStringBuilderE;
    }

    public final boolean j() {
        return h().hasAudioFileOnLocal();
    }

    public final boolean k() {
        return h().isSubscriptionAvailable();
    }

    public final boolean l() {
        return h().getCurrentPrice(this.h.e()) == 0.0f;
    }

    public final boolean m() {
        return this.i != null;
    }

    public final boolean n() {
        return wv2.l() && this.b.g.d().subscriptionRemainingTime > 0;
    }

    @Override // tj2.a
    public final void o(jp jpVar, zn znVar, sj2 sj2Var) {
        if (this.i == null) {
            return;
        }
        if ((h().hasAudioFileOnLocal() || (f() instanceof me.f)) && !(f() instanceof me.d)) {
            if (((f() instanceof me.a) && jpVar.isBorrowed()) || this.k || this.n || this.j || this.l || this.m) {
                return;
            }
            if (jpVar.getId() != h().getId()) {
                if (sj2Var instanceof bj2) {
                    this.d.c();
                    return;
                }
                return;
            }
            boolean zHasAudioFileOnLocal = h().hasAudioFileOnLocal();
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
                zfVar.e((f() instanceof me.c) && zHasAudioFileOnLocal, false);
            } else if (sj2Var instanceof fh2) {
                zfVar.e((f() instanceof me.c) && zHasAudioFileOnLocal, false);
            } else if (sj2Var instanceof nj2) {
                zfVar.e((f() instanceof me.c) && zHasAudioFileOnLocal, false);
            }
        }
    }

    public final void p(uc2 uc2Var, tc2 tc2Var) {
        kb.f(uc2Var, "orderBookResponse");
        kb.f(tc2Var, "orderBookRequest");
        StringBuilder sb = new StringBuilder();
        ArrayList<bk2> arrayList = uc2Var.parameters;
        if (arrayList != null) {
            for (bk2 bk2Var : arrayList) {
                sb.append(bk2Var.key);
                sb.append("=");
                sb.append(bk2Var.value);
                sb.append("&");
            }
        }
        yf1 yf1Var = this.a;
        String str = uc2Var.paymentUrl;
        kb.e(str, "orderBookResponse.paymentUrl");
        String string = sb.toString();
        kb.e(string, "postData.toString()");
        yf1Var.t(str, string, tc2Var, new ri(this));
    }

    public final void q(int i) {
        e();
        tc2 tc2Var = new tc2("", i, h().getId(), h().getRefId(), !this.a.b(), this.h.e(), qk3.b().id());
        this.q = this.b.b.j0(tc2Var, true, new a(tc2Var));
    }

    public final void r() {
        this.a.c(this);
    }

    public final void s(jp jpVar, me meVar, Runnable runnable) {
        kb.f(jpVar, "bookWrapper");
        this.i = jpVar;
        this.o = meVar;
        this.p = runnable;
        b();
    }

    public final void t(jp jpVar) {
        this.a.s(jpVar);
    }

    public final void u() {
        this.a.l(this);
    }
}
