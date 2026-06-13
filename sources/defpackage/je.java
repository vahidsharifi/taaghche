package defpackage;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import defpackage.tj2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.FragmentAudioBookDetailsTopBinding;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.purchase.InfinityRowBtnProgressBar;
import ir.taaghche.player.service.AudioPlayerService;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class je extends tn implements f8, tj2.a, View.OnAttachStateChangeListener {
    public static final /* synthetic */ int r = 0;
    public final n70 b;
    public final oi3 c;
    public final om d;
    public final g60 e;
    public final xx2 f;
    public final rt0 g;
    public final pk2 h;
    public final MainActivity i;
    public jp j;
    public wm k;
    public im2 l;
    public j13 m;
    public km2 n;
    public fi1 o;
    public vm0 p;
    public FragmentAudioBookDetailsTopBinding q;

    public class a extends CountDownTimer {
        public a() {
            super(500L, 1L);
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            je.this.q.audioBookDetailsInfinityDownloadBtnInUserSubscription.getRootView().setEnabled(true);
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
        }
    }

    public class b implements vv1 {
        public final /* synthetic */ View a;

        public b(View view) {
            this.a = view;
        }

        @Override // defpackage.vv1
        public final void m() {
            je.this.h(this.a);
        }

        @Override // defpackage.vv1
        public final void o() {
        }
    }

    public class c extends m62<xr3> {
        public c() {
        }

        @Override // defpackage.m62
        public final void e(String str) {
            je.this.i.Y();
            if (ma0.m(str)) {
                return;
            }
            je.this.i.U(null, str, null, null);
        }

        @Override // defpackage.m62
        public final void f(xr3 xr3Var) {
            je.this.i.Y();
            mw3 mw3Var = new mw3();
            mw3Var.setArguments(mw3.S2(xr3Var.paymentUrl));
            mw3Var.H = new qq1(this);
            je.this.i.V(mw3Var);
        }
    }

    public class d implements vv1 {
        public d() {
        }

        @Override // defpackage.vv1
        public final void m() {
            je.this.f();
        }

        @Override // defpackage.vv1
        public final void o() {
        }
    }

    public class e implements dk2 {
        public e() {
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            je.this.i.Y();
            if (ma0.m(str)) {
                return;
            }
            Toast.makeText(je.this.i, str, 0).show();
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            je.this.i.Y();
            je jeVar = je.this;
            ((he0) jeVar.c.c).M(jeVar.j, new lu1(this, 3));
        }
    }

    public class f implements dk2 {
        public f() {
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            je.this.i.Y();
            if (ma0.m(str)) {
                return;
            }
            Toast.makeText(je.this.i, str, 0).show();
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            je.this.i.Y();
            je jeVar = je.this;
            ((he0) jeVar.c.c).P(jeVar.j.getId(), new hg0(this, 4));
            int id = je.this.j.getId();
            int i = je.this.i.e.d().id;
            xm xmVar = da.e;
            if (xmVar != null) {
                xmVar.c("bd_click_wishlist", xmVar.d(id, i, "Audio"));
            }
            ArrayList arrayList = new ArrayList();
            Iterator<hy> it = je.this.j.getCategories().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().title);
            }
            t81.b(String.valueOf(je.this.j.getId()), je.this.j.getTitle(), arrayList, je.this.j.getPublisher(), je.this.j.getPrice(), "Audio", je.this.j.getPrice(), String.valueOf(je.this.i.e.d().id));
        }
    }

    public je(MainActivity mainActivity, FragmentAudioBookDetailsTopBinding fragmentAudioBookDetailsTopBinding) {
        super(fragmentAudioBookDetailsTopBinding.getRoot());
        this.i = mainActivity;
        this.q = fragmentAudioBookDetailsTopBinding;
        this.c = mainActivity.a;
        this.d = mainActivity.b;
        this.e = mainActivity.e;
        this.f = mainActivity.g;
        this.g = mainActivity.i;
        this.h = mainActivity.f;
        this.b = new n70();
        this.itemView.addOnAttachStateChangeListener(this);
        this.q.setAudioBookDetailTopCellViewHolder(this);
        if (ap.q()) {
            this.q.bookDetailsButtonsBar.getLayoutParams().width = ap.m();
            this.q.shareAndRatingBarPanel.getRoot().getLayoutParams().width = ap.m();
        } else {
            int iMin = Math.min(qk2.j(mainActivity), qk2.h(mainActivity));
            this.q.bookDetailsButtonsBar.getLayoutParams().width = iMin;
            this.q.shareAndRatingBarPanel.getRoot().getLayoutParams().width = iMin;
        }
        mc mcVarB = qk3.b();
        this.q.bookDetailsTitle.setTextColor(mcVarB.A(mainActivity));
        this.q.shareAndRatingBarPanel.currentPrice.setTextColor(mcVarB.A(mainActivity));
        this.q.shareAndRatingBarPanel.oldPrice.setTextColor(mcVarB.A(mainActivity));
        this.q.shareAndRatingBarPanel.divider1.setBackgroundColor(mcVarB.u0(mainActivity));
        this.q.shareAndRatingBarPanel.divider2.setBackgroundColor(mcVarB.u0(mainActivity));
        this.q.shareAndRatingBarPanel.imageViewGift.setColorFilter(mcVarB.A(mainActivity));
        this.q.shareAndRatingBarPanel.imageViewShare.setColorFilter(mcVarB.A(mainActivity));
        t();
        this.q.shareAndRatingBarPanel.durationHourValue.setTextColor(mcVarB.A(mainActivity));
        this.q.shareAndRatingBarPanel.durationMinuteValue.setTextColor(mcVarB.A(mainActivity));
        this.q.shareAndRatingBarPanel.bookDetailsCommentNumber.setTextColor(mcVarB.I1(mainActivity));
        DrawableCompat.setTint(DrawableCompat.wrap(this.q.shareAndRatingBarPanel.bookDetailsRatingBar.getProgressDrawable()), mcVarB.A(mainActivity));
        this.q.priceTitle.setTextColor(mcVarB.S(mainActivity));
        this.q.dividerUnderBtns.setBackgroundColor(mcVarB.u0(mainActivity));
        for (int i = 0; i < this.q.correspondingPanel.getChildCount(); i++) {
            View childAt = this.q.correspondingPanel.getChildAt(i);
            if (childAt instanceof InfinityRowBtnProgressBar) {
                ((InfinityRowBtnProgressBar) childAt).setTextColors(mcVarB.z0(this.i));
            } else if (childAt.getId() == R.id.layout_corresponding) {
                ((ImageView) childAt.findViewById(R.id.leftArrow)).setColorFilter(mcVarB.z0(this.i));
                ((ImageView) childAt.findViewById(R.id.layout_corresponding_image)).setColorFilter(mcVarB.z0(this.i));
                ((TextView) childAt.findViewById(R.id.layout_corresponding_title)).setTextColor(mcVarB.z0(this.i));
            }
        }
    }

    public static void a(je jeVar) {
        jeVar.s();
        jeVar.e();
        jeVar.v();
        jeVar.p();
        jeVar.l();
    }

    @Override // defpackage.f8
    public final void J0() {
        this.q.bookDetailsBookCover.setVisibility(0);
    }

    @Override // defpackage.f8
    public final void a0() {
        this.q.bookDetailsBookCover.setVisibility(4);
    }

    public final void b() {
        sl0 sl0Var = this.m.q;
        if ((this.i.p(this.j.getId()) || this.i.q(this.j.getId()) || this.i.d(this.j.getId())) && this.j.isSample()) {
            this.q.bookDetailsDownloadSampleAudioBtn.c();
            n();
        } else if (this.i.h(this.j.getId()) && this.j.isSample()) {
            this.q.bookDetailsDownloadSampleAudioBtn.c();
            n();
        } else if (this.i.f(this.j.getId()) && this.j.isSample()) {
            n();
        } else if (sl0Var != null) {
            sl0Var.dispose();
            this.q.bookDetailsDownloadSampleAudioBtn.c();
            n();
        }
        g();
    }

    public final void c() {
        this.q.ownerBookPanel.setVisibility(8);
    }

    public final void d() {
        this.q.shareAndRatingBarPanel.pricePanel.setVisibility(8);
        this.q.shareAndRatingBarPanel.divider2.setVisibility(8);
    }

    public final void e() {
        this.l = new im2(this.i, this.c, this.h, this.q.bookDetailsAudioMainButton);
        this.o = new fi1(this.i, this.c, this.h, this.q.audioBookDetailsInfinityDownloadBtnInUserSubscription);
        this.m = new j13(this.i, this.c, this.h, this.q.bookDetailsDownloadSampleAudioBtn);
        this.n = new km2(this.i, this.c, this.h, this.q.bookDetailsAudioBuyInfinityBtn);
        this.p = new vm0(this.i, this.c, this.h, this.q.bookDetailsAudioInfinityDownloadBtnInUserNotSubscription);
        this.q.bookDetailsAudioMainButton.getRootView().setOnClickListener(new xo(this, 2));
        int i = 1;
        this.q.bookDetailsDownloadSampleAudioBtn.getRootView().setOnClickListener(new tq1(this, i));
        this.q.bookDetailsAudioBuyInfinityBtn.getRootView().setOnClickListener(new sq1(this, i));
        this.q.audioBookDetailsInfinityDownloadBtnInUserSubscription.getRootView().setOnClickListener(new vq1(this, i));
        this.q.bookDetailsAudioInfinityDownloadBtnInUserNotSubscription.getRootView().setOnClickListener(new jm3(this, i));
    }

    public final void f() {
        if (!wv2.m()) {
            MainActivity mainActivity = this.i;
            mainActivity.getClass();
            mainActivity.U(null, this.i.getResources().getString(R.string.network_connection_error), null, null);
            return;
        }
        d dVar = new d();
        if (!wv2.l()) {
            this.i.w(dVar);
            return;
        }
        this.i.W();
        if (((he0) this.c.c).E(this.j.getId())) {
            this.c.b.u(this.j.getId(), new e());
        } else {
            this.c.b.w0(this.j.getId(), this.j.getRefId(), new f());
        }
    }

    public final void g() {
        this.q.audioBookDetailsInfinityDownloadBtnInUserSubscription.getRootView().setEnabled(false);
        this.o.w();
        new a().start();
    }

    public final void h(View view) {
        if (!wv2.m()) {
            defpackage.d.c(this.i, R.string.network_error, null, null, null);
            return;
        }
        int id = this.j.getId();
        int i = this.i.e.d().id;
        boolean zN = t81.n(this.j, wv2.l(), this.f.e());
        xm xmVar = da.e;
        if (xmVar != null) {
            Bundle bundleD = xmVar.d(id, i, "Audio");
            bundleD.putBoolean("is_user_owned", zN);
            xmVar.c("bd_click_gift", bundleD);
        }
        b bVar = new b(view);
        if (!wv2.l()) {
            this.i.w(bVar);
            return;
        }
        c cVar = new c();
        this.i.X(true, null, new qy1(cVar, 2));
        this.i.X.a(new nm2("", 3, this.j.getId(), this.j.getRefId(), !this.i.j0, this.f.e()), true, cVar);
    }

    public final void i(bg bgVar) {
        int id = this.j.getId();
        int i = this.i.e.d().id;
        xm xmVar = da.e;
        if (xmVar != null) {
            xmVar.c("bd_click_author", xmVar.d(id, i, "Audio"));
        }
        ry0 ry0Var = new ry0();
        ry0Var.addItem(2, bgVar.id, bgVar.getFullName());
        this.i.a1(ry0Var, 0);
    }

    public final void k() {
        s();
        u(this.j);
    }

    public final void l() {
        this.l.r();
        this.m.r();
        this.n.r();
        this.o.r();
        this.p.r();
        this.i.c(this);
        k();
        int i = 2;
        this.b.b(this.g.b(qv1.class).a(new fy1(this, i)));
        this.b.b(this.g.b(rv1.class).a(new mx(this, i)));
        int i2 = 1;
        this.b.b(this.g.b(rm.class).a(new dy1(this, i2)));
        this.b.b(this.g.b(q82.class).a(new zy1(this, i)));
        this.b.b(this.g.c(yn.class).a(new dz1(this, i2)));
        this.b.b(this.g.b(wy.class).a(new az1(this, i2)));
        this.b.b(this.g.b(go.class).a(new ey1(this, i2)));
    }

    public final void m() {
        ((ConstraintLayout.LayoutParams) this.q.shareAndRatingBarPanel.imageViewGift.getLayoutParams()).setMargins(0, 0, this.i.getResources().getDimensionPixelSize(R.dimen.new_small_padding), 0);
        this.q.shareAndRatingBarPanel.imageViewBookmark.setVisibility(0);
    }

    public final void n() {
        this.i.getClass();
        AudioPlayerService.a aVar = AudioPlayerService.G;
        if (AudioPlayerService.H) {
            this.i.j0();
            this.i.i0();
        }
    }

    @Override // tj2.a
    public final void o(jp jpVar, zn znVar, sj2 sj2Var) {
        if (this.j.getId() == this.j.getId() && this.j.getLastAudioFileIndex() != this.j.getLastAudioFileIndex()) {
            this.j = jpVar;
            u(jpVar);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        l();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        p();
    }

    public final void p() {
        this.l.u();
        this.m.u();
        this.n.u();
        this.o.u();
        this.p.u();
        this.i.l(this);
        this.b.a();
    }

    public final void q(float f2, int i) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.q.bookDetailsDownloadSampleAudioBtn.getLayoutParams();
        layoutParams.width = 0;
        layoutParams.leftMargin = qk2.b(i);
        layoutParams.weight = f2;
        this.q.bookDetailsDownloadSampleAudioBtn.setLayoutParams(layoutParams);
    }

    public final void r(float f2) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.q.bookDetailsAudioInfinityDownloadBtnInUserNotSubscription.getLayoutParams();
        layoutParams.width = 0;
        layoutParams.leftMargin = 0;
        layoutParams.weight = f2;
        this.q.bookDetailsAudioInfinityDownloadBtnInUserNotSubscription.setLayoutParams(layoutParams);
    }

    public final void s() {
        jp jpVarP = ((he0) this.c.c).p(this.j.getId());
        if (jpVarP == null) {
            this.j.clearDbFiles();
        } else {
            jpVarP.copyServerObject(this.j);
            this.j = jpVarP;
        }
    }

    public final void t() {
        jp jpVar = this.j;
        if (jpVar == null) {
            return;
        }
        if (((he0) this.c.c).E(jpVar.getId())) {
            qk2.f(this.i).m(Integer.valueOf(R.drawable.ic_filled_green_bookmark)).B(this.q.shareAndRatingBarPanel.imageViewBookmark);
        } else if (qk3.b().id() == 2) {
            qk2.f(this.i).m(Integer.valueOf(R.drawable.ic_white_bookmark)).B(this.q.shareAndRatingBarPanel.imageViewBookmark);
        } else {
            qk2.f(this.i).m(Integer.valueOf(R.drawable.ic_black_bookmark)).B(this.q.shareAndRatingBarPanel.imageViewBookmark);
        }
    }

    public final void u(jp jpVar) {
        if (jpVar == null) {
            return;
        }
        this.j = jpVar;
        v();
        if (jpVar.getState() == 2) {
            this.q.bookDetailsMessageText.setVisibility(0);
            if (this.j.getHintText() != null) {
                this.q.bookDetailsMessageText.setText(this.j.getHintText());
            } else {
                this.q.bookDetailsMessageText.setText(R.string.book_not_exist);
            }
            this.q.bookDetailsMessageText.setTextColor(this.j.getHintColor());
            this.q.bookDetailsButtonsBar.setVisibility(8);
        }
        t();
    }

    public final void v() {
        SpannableStringBuilder spannableStringBuilderE;
        boolean z = wv2.l() && this.j.isMine();
        boolean zHasAudioFileOnLocal = this.j.hasAudioFileOnLocal();
        boolean z2 = wv2.l() && this.e.d().subscriptionRemainingTime > 0;
        boolean zIsSubscriptionAvailable = this.j.isSubscriptionAvailable();
        boolean zHasPreviewOnServer = this.j.hasPreviewOnServer();
        this.q.audioSecondRowPanel.setVisibility(0);
        this.q.firstRowPanel.setVisibility(0);
        this.q.bookDetailsAudioMainButton.setVisibility(0);
        if (z || this.j.getCurrentPrice(this.f.e()) == 0.0f) {
            if (this.j.getCurrentPrice(this.f.e()) == 0.0f) {
                this.q.audioSecondRowPanel.setVisibility(8);
                this.q.ownerBookPanel.setVisibility(8);
                this.q.layoutDownloadInfinity.setVisibility(8);
                this.q.audioBookDetailsInfinityDownloadBtnInUserSubscription.setVisibility(8);
                this.q.layoutDownloadInfinity.setVisibility(8);
                d();
                m();
                c();
            } else {
                this.q.firstRowPanel.setVisibility(0);
                this.q.audioSecondRowPanel.setVisibility(8);
                this.q.layoutDownloadInfinity.setVisibility(8);
                this.q.audioBookDetailsInfinityDownloadBtnInUserSubscription.setVisibility(8);
                this.q.bookDetailsAudioInfinityDownloadBtnInUserNotSubscription.setVisibility(8);
                this.q.bookDetailsAudioMainButton.setVisibility(0);
                this.q.ownerBookPanel.setVisibility(0);
                this.q.shareAndRatingBarPanel.pricePanel.setVisibility(0);
                this.q.shareAndRatingBarPanel.divider2.setVisibility(0);
                this.q.shareAndRatingBarPanel.divider1.setVisibility(0);
                this.q.shareAndRatingBarPanel.imageViewBookmark.setVisibility(8);
                ((ConstraintLayout.LayoutParams) this.q.shareAndRatingBarPanel.imageViewGift.getLayoutParams()).setMargins(0, 0, 0, 0);
                this.q.shareAndRatingBarPanel.bookDetailsDurationPanel.setVisibility(0);
                float currentPrice = this.j.getCurrentPrice(this.f.e());
                boolean zE = this.f.e();
                String strA = this.f.a();
                MainActivity mainActivity = this.i;
                SpannableStringBuilder spannableStringBuilderE2 = tf3.e(currentPrice, zE, strA, mainActivity, mainActivity.getResources().getDimensionPixelSize(R.dimen.text_size_small));
                if (this.j.getCurrentBeforeOffPrice(this.f.e()) != 0.0f) {
                    float currentBeforeOffPrice = this.j.getCurrentBeforeOffPrice(this.f.e());
                    boolean zE2 = this.f.e();
                    String strA2 = this.f.a();
                    MainActivity mainActivity2 = this.i;
                    spannableStringBuilderE = tf3.e(currentBeforeOffPrice, zE2, strA2, mainActivity2, mainActivity2.getResources().getDimensionPixelSize(R.dimen.text_size_mini));
                } else {
                    spannableStringBuilderE = null;
                }
                if (spannableStringBuilderE2 != null) {
                    this.q.shareAndRatingBarPanel.currentPrice.setVisibility(0);
                    this.q.shareAndRatingBarPanel.currentPrice.setSpannableStringBuilder(spannableStringBuilderE2);
                    if (spannableStringBuilderE == null || spannableStringBuilderE.length() <= 0) {
                        this.q.shareAndRatingBarPanel.oldPrice.setVisibility(8);
                    } else {
                        TextView textView = this.q.shareAndRatingBarPanel.oldPrice;
                        textView.setPaintFlags(textView.getPaintFlags() | 16);
                        this.q.shareAndRatingBarPanel.oldPrice.setVisibility(0);
                        this.q.shareAndRatingBarPanel.oldPrice.setSpannableStringBuilder(spannableStringBuilderE);
                    }
                }
            }
        } else if (zIsSubscriptionAvailable && z2 && zHasAudioFileOnLocal) {
            this.q.layoutDownloadInfinity.setVisibility(8);
            this.q.bookDetailsAudioMainButton.setVisibility(8);
            this.q.bookDetailsDownloadSampleAudioBtn.setVisibility(8);
            this.q.firstRowPanel.setVisibility(0);
            this.q.audioBookDetailsInfinityDownloadBtnInUserSubscription.setVisibility(0);
            this.q.bookDetailsAudioInfinityDownloadBtnInUserNotSubscription.setVisibility(8);
            this.q.audioSecondRowPanel.setVisibility(0);
            this.q.bookDetailsAudioBuyInfinityBtn.setVisibility(0);
            w(5.0f);
            d();
            m();
            c();
        } else if (zIsSubscriptionAvailable && z2) {
            this.q.layoutDownloadInfinity.setVisibility(8);
            this.q.firstRowPanel.setVisibility(0);
            this.q.bookDetailsAudioMainButton.setVisibility(8);
            this.q.audioBookDetailsInfinityDownloadBtnInUserSubscription.setVisibility(0);
            this.q.bookDetailsAudioInfinityDownloadBtnInUserNotSubscription.setVisibility(8);
            this.q.audioSecondRowPanel.setVisibility(0);
            this.q.bookDetailsAudioBuyInfinityBtn.setVisibility(0);
            if (zHasPreviewOnServer) {
                this.q.bookDetailsDownloadSampleAudioBtn.setVisibility(0);
                q(2.0f, 10);
                w(3.0f);
            } else {
                this.q.bookDetailsDownloadSampleAudioBtn.setVisibility(8);
                w(5.0f);
            }
            d();
            m();
            c();
        } else {
            this.q.bookDetailsAudioBuyInfinityBtn.setVisibility(8);
            if (zHasPreviewOnServer) {
                this.q.bookDetailsDownloadSampleAudioBtn.setVisibility(0);
            } else {
                this.q.bookDetailsDownloadSampleAudioBtn.setVisibility(8);
            }
            if (zIsSubscriptionAvailable) {
                this.q.bookDetailsAudioInfinityDownloadBtnInUserNotSubscription.setVisibility(0);
                if (zHasPreviewOnServer) {
                    q(2.0f, 10);
                    r(3.0f);
                } else {
                    r(5.0f);
                }
            } else {
                this.q.bookDetailsAudioMainButton.setVisibility(0);
                this.q.bookDetailsAudioInfinityDownloadBtnInUserNotSubscription.setVisibility(8);
                q(5.0f, 0);
            }
            d();
            m();
            c();
        }
        this.l.v(this.j, null);
        this.m.v(this.j, null);
        int i = 2;
        this.n.v(this.j, new ng3(this, i));
        this.o.v(this.j, new qz0(this, 4));
        this.p.v(this.j, new py1(this, i));
    }

    public final void w(float f2) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.q.bookDetailsAudioBuyInfinityBtn.getLayoutParams();
        layoutParams.width = 0;
        layoutParams.leftMargin = 0;
        layoutParams.weight = f2;
        this.q.bookDetailsAudioBuyInfinityBtn.setLayoutParams(layoutParams);
    }
}
