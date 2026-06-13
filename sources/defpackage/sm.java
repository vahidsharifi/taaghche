package defpackage;

import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import defpackage.me;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.BookDetailsActionbarBinding;
import ir.mservices.presentation.purchase.AudioButtonView;
import ir.mservices.presentation.purchase.ButtonProgressBar;

/* JADX INFO: loaded from: classes2.dex */
public final class sm implements View.OnAttachStateChangeListener {
    public final n70 a = new n70();
    public final FragmentActivity b;
    public final BookDetailsActionbarBinding c;
    public final rm0 d;
    public final pk2 e;
    public final xx2 f;
    public final oi3 g;
    public final rt0 h;
    public jp i;
    public p62<ButtonProgressBar> j;
    public k1 k;

    public sm(FragmentActivity fragmentActivity, oi3 oi3Var, pk2 pk2Var, rm0 rm0Var, rt0 rt0Var) {
        BookDetailsActionbarBinding bookDetailsActionbarBindingInflate = BookDetailsActionbarBinding.inflate(LayoutInflater.from(fragmentActivity));
        this.c = bookDetailsActionbarBindingInflate;
        this.b = fragmentActivity;
        this.g = oi3Var;
        this.f = oi3Var.i;
        this.e = pk2Var;
        this.d = rm0Var;
        this.h = rt0Var;
        bookDetailsActionbarBindingInflate.getRoot().addOnAttachStateChangeListener(this);
        mc mcVarB = qk3.b();
        bookDetailsActionbarBindingInflate.bookDetailsActionBarBg.setBackgroundColor(mcVarB.S1(fragmentActivity));
        bookDetailsActionbarBindingInflate.bookDetailsActionBarTitle.setTextColor(mcVarB.A(fragmentActivity));
    }

    public final void a() {
        jp jpVarP = ((he0) this.g.c).p(this.i.getId());
        if (jpVarP != null) {
            jpVarP.copyServerObject(this.i);
            this.i = jpVarP;
        } else {
            this.i.clearDbFiles();
        }
        c(this.i);
    }

    public final void b(jp jpVar) {
        this.i = jpVar;
        this.c.bookDetailsActionBarTitle.setText(jpVar.getTitle());
        if (jpVar.isAudioBook()) {
            AudioButtonView audioButtonView = this.c.toolbarAudioBuyBtn;
            audioButtonView.i.setTextSize(0, audioButtonView.getResources().getDimension(R.dimen.text_size_small));
            this.c.toolbarAudioBuyBtn.setIsSample(false);
            this.k = new k1((MainActivity) this.b, this.g, this.e, this.c.toolbarAudioBuyBtn);
            this.c.toolbarAudioBuyBtn.getRootView().setOnClickListener(new sy(this, 4));
        } else {
            this.j = new p62<>(this.b, this.g, this.d, this.e, this.c.toolbarBuyBtn, 4);
            this.c.toolbarBuyBtn.setOnClickListener(new yy(this, 7));
        }
        c(jpVar);
        if (this.i.isAudioBook()) {
            this.c.toolbarAudioBuyBtn.setVisibility(0);
            this.c.toolbarBuyBtn.setVisibility(8);
        } else {
            this.c.toolbarBuyBtn.setVisibility(0);
            this.c.toolbarAudioBuyBtn.setVisibility(8);
        }
    }

    public final void c(jp jpVar) {
        SpannableStringBuilder spannableStringBuilderE = null;
        if (jpVar.isAudioBook()) {
            k1 k1Var = this.k;
            k1Var.getClass();
            k1Var.m(jpVar, me.a.a, null);
            return;
        }
        boolean z = wv2.l() && jpVar.isMine();
        boolean z2 = wv2.l() && jpVar.isBorrowed();
        boolean zMatchWithFilter = jpVar.matchWithFilter(1);
        boolean z3 = wv2.l() && this.g.g.d().subscriptionRemainingTime > 0;
        boolean zIsSubscriptionAvailable = jpVar.isSubscriptionAvailable();
        this.j.g(jpVar, false, false);
        if (z) {
            if (zMatchWithFilter) {
                this.c.toolbarBuyBtn.y(SpannableStringBuilder.valueOf(this.b.getString(R.string.study)), null, 3);
                return;
            } else {
                this.c.toolbarBuyBtn.y(SpannableStringBuilder.valueOf(this.b.getString(R.string.download)), null, 3);
                return;
            }
        }
        if (!z2 && (!zIsSubscriptionAvailable || !z3)) {
            if (jpVar.getCurrentPrice(this.f.e()) == 0.0f) {
                this.c.toolbarBuyBtn.y(SpannableStringBuilder.valueOf(this.b.getString(R.string.download)), null, 3);
                return;
            }
            float currentPrice = jpVar.getCurrentPrice(this.f.e());
            boolean zE = this.f.e();
            String strA = this.f.a();
            FragmentActivity fragmentActivity = this.b;
            this.c.toolbarBuyBtn.y(tf3.e(currentPrice, zE, strA, fragmentActivity, fragmentActivity.getResources().getDimensionPixelSize(R.dimen.text_size_micro)), null, 3);
            return;
        }
        float currentPrice2 = jpVar.getCurrentPrice(this.f.e());
        boolean zE2 = this.f.e();
        String strA2 = this.f.a();
        FragmentActivity fragmentActivity2 = this.b;
        SpannableStringBuilder spannableStringBuilderE2 = tf3.e(currentPrice2, zE2, strA2, fragmentActivity2, fragmentActivity2.getResources().getDimensionPixelSize(R.dimen.text_size_micro));
        if (jpVar.getCurrentBeforeOffPrice(this.f.e()) != 0.0f) {
            float currentBeforeOffPrice = jpVar.getCurrentBeforeOffPrice(this.f.e());
            boolean zE3 = this.f.e();
            String strA3 = this.f.a();
            FragmentActivity fragmentActivity3 = this.b;
            spannableStringBuilderE = tf3.e(currentBeforeOffPrice, zE3, strA3, fragmentActivity3, fragmentActivity3.getResources().getDimensionPixelSize(R.dimen.text_size_micro));
        }
        this.c.toolbarBuyBtn.y(spannableStringBuilderE2, spannableStringBuilderE, 3);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        jp jpVar = this.i;
        if (jpVar == null) {
            return;
        }
        if (jpVar.isAudioBook()) {
            this.k.l();
        } else {
            this.d.q(this.j);
        }
        a();
        this.a.b(this.h.b(qv1.class).a(new az1(this, 2)));
        this.a.b(this.h.b(rv1.class).a(new ey1(this, 2)));
        this.a.b(this.h.b(rm.class).a(new cy1(this, 1)));
        this.a.b(this.h.b(q82.class).a(new gy1(this, 1)));
        this.a.b(this.h.b(t82.class).a(new oo(this, 2)));
        int i = 3;
        this.a.b(this.h.c(yn.class).a(new mo(this, i)));
        this.a.b(this.h.b(wy.class).a(new no(this, i)));
        this.a.b(this.h.b(go.class).a(new po(this, i)));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        jp jpVar = this.i;
        if (jpVar == null) {
            return;
        }
        if (jpVar.isAudioBook()) {
            this.k.q();
        } else {
            this.d.u(this.j);
        }
        this.a.a();
    }
}
