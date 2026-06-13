package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.StrikethroughSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.FragmentTextBookDetailsTopBinding;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.purchase.ButtonProgressBar;
import ir.mservices.presentation.purchase.InfinityRowBtnProgressBar;
import ir.mservices.presentation.purchase.SampleProgressBar;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class dk3 extends tn implements f8, View.OnAttachStateChangeListener {
    public static final /* synthetic */ int s = 0;
    public final n70 b;
    public final oi3 c;
    public final om d;
    public final rm0 e;
    public final g60 f;
    public final xx2 g;
    public final pk2 h;
    public final rt0 i;
    public final MainActivity j;
    public jp k;
    public wm l;
    public p62<ButtonProgressBar> m;
    public p62<ButtonProgressBar> n;
    public p62<SampleProgressBar> o;
    public p62<ButtonProgressBar> p;
    public p62<ButtonProgressBar> q;
    public FragmentTextBookDetailsTopBinding r;

    public class a implements vv1 {
        public final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        @Override // defpackage.vv1
        public final void m() {
            dk3.this.d(this.a);
        }

        @Override // defpackage.vv1
        public final void o() {
        }
    }

    public class b extends m62<xr3> {
        public b() {
        }

        @Override // defpackage.m62
        public final void e(String str) {
            dk3.this.j.Y();
            if (ma0.m(str)) {
                return;
            }
            dk3.this.j.U(null, str, null, null);
        }

        @Override // defpackage.m62
        public final void f(xr3 xr3Var) {
            dk3.this.j.Y();
            mw3 mw3Var = new mw3();
            mw3Var.setArguments(mw3.S2(xr3Var.paymentUrl));
            mw3Var.H = new ek3(this);
            dk3.this.j.V(mw3Var);
        }
    }

    public class c implements vv1 {
        public c() {
        }

        @Override // defpackage.vv1
        public final void m() {
            dk3.this.c();
        }

        @Override // defpackage.vv1
        public final void o() {
        }
    }

    public class d implements dk2 {
        public d() {
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            dk3.this.j.Y();
            if (ma0.m(str)) {
                return;
            }
            Toast.makeText(dk3.this.j, str, 0).show();
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            dk3.this.j.Y();
            dk3 dk3Var = dk3.this;
            ((he0) dk3Var.c.c).M(dk3Var.k, new dx(this, 3));
        }
    }

    public class e implements dk2 {
        public e() {
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            dk3.this.j.Y();
            if (ma0.m(str)) {
                return;
            }
            Toast.makeText(dk3.this.j, str, 0).show();
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            dk3.this.j.Y();
            dk3 dk3Var = dk3.this;
            ((he0) dk3Var.c.c).P(dk3Var.k.getId(), new so(this, 2));
        }
    }

    public dk3(MainActivity mainActivity, FragmentTextBookDetailsTopBinding fragmentTextBookDetailsTopBinding) {
        super(fragmentTextBookDetailsTopBinding.getRoot());
        this.b = new n70();
        this.j = mainActivity;
        this.r = fragmentTextBookDetailsTopBinding;
        this.c = mainActivity.a;
        this.e = mainActivity.c;
        this.d = mainActivity.b;
        this.f = mainActivity.e;
        this.g = mainActivity.g;
        this.h = mainActivity.f;
        this.i = mainActivity.i;
        this.itemView.addOnAttachStateChangeListener(this);
        this.r.setTextBookDetailTopCellViewHolder(this);
        if (ap.q()) {
            this.r.bookDetailsButtonsBar.getLayoutParams().width = ap.m();
            this.r.shareAndRatingBarPanel.getRoot().getLayoutParams().width = ap.m();
        } else {
            int iMin = Math.min(qk2.j(mainActivity), qk2.h(mainActivity));
            this.r.bookDetailsButtonsBar.getLayoutParams().width = iMin;
            this.r.shareAndRatingBarPanel.getRoot().getLayoutParams().width = iMin;
        }
        this.r.bookDetailsBookCover.postDelayed(new u0(this, 2), 300L);
        mc mcVarB = qk3.b();
        this.r.bookDetailsTitle.setTextColor(mcVarB.A(mainActivity));
        this.r.shareAndRatingBarPanel.currentPrice.setTextColor(mcVarB.A(mainActivity));
        this.r.shareAndRatingBarPanel.oldPrice.setTextColor(mcVarB.A(mainActivity));
        this.r.shareAndRatingBarPanel.divider1.setBackgroundColor(mcVarB.u0(mainActivity));
        this.r.shareAndRatingBarPanel.divider2.setBackgroundColor(mcVarB.u0(mainActivity));
        this.r.shareAndRatingBarPanel.imageViewGift.setColorFilter(mcVarB.A(mainActivity));
        this.r.shareAndRatingBarPanel.imageViewShare.setColorFilter(mcVarB.A(mainActivity));
        k();
        this.r.shareAndRatingBarPanel.bookDetailsCommentNumber.setTextColor(mcVarB.I1(mainActivity));
        DrawableCompat.setTint(DrawableCompat.wrap(this.r.shareAndRatingBarPanel.bookDetailsRatingBar.getProgressDrawable()), mcVarB.A(mainActivity));
        this.r.priceTitle.setTextColor(mcVarB.S(mainActivity));
        this.r.dividerUnderBtns.setBackgroundColor(mcVarB.u0(mainActivity));
        for (int i = 0; i < this.r.correspondingPanel.getChildCount(); i++) {
            View childAt = this.r.correspondingPanel.getChildAt(i);
            if (childAt instanceof InfinityRowBtnProgressBar) {
                ((InfinityRowBtnProgressBar) childAt).setTextColors(mcVarB.z0(this.j));
            } else if (childAt.getId() == R.id.layout_corresponding) {
                ((ImageView) childAt.findViewById(R.id.leftArrow)).setColorFilter(mcVarB.z0(this.j));
                ((ImageView) childAt.findViewById(R.id.layout_corresponding_image)).setColorFilter(mcVarB.z0(this.j));
                ((TextView) childAt.findViewById(R.id.layout_corresponding_title)).setTextColor(mcVarB.z0(this.j));
            }
        }
    }

    @Override // defpackage.f8
    public final void J0() {
        this.r.bookDetailsBookCover.setVisibility(0);
    }

    public final void a() {
        this.r.ownerBookPanel.setVisibility(8);
    }

    @Override // defpackage.f8
    public final void a0() {
        this.r.bookDetailsBookCover.setVisibility(4);
    }

    public final void b() {
        this.r.shareAndRatingBarPanel.pricePanel.setVisibility(8);
        this.r.shareAndRatingBarPanel.divider2.setVisibility(8);
    }

    public final void c() {
        if (!wv2.m()) {
            MainActivity mainActivity = this.j;
            mainActivity.getClass();
            mainActivity.U(null, this.j.getResources().getString(R.string.network_connection_error), null, null);
            return;
        }
        c cVar = new c();
        if (!wv2.l()) {
            this.j.w(cVar);
            return;
        }
        int id = this.k.getId();
        int i = this.j.e.d().id;
        xm xmVar = da.e;
        if (xmVar != null) {
            xmVar.c("bd_click_wishlist", xmVar.d(id, i, "Text"));
        }
        ArrayList arrayList = new ArrayList();
        if (this.k.getCategories() != null) {
            Iterator<hy> it = this.k.getCategories().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().title);
            }
        }
        t81.b(String.valueOf(this.k.getId()), this.k.getTitle(), arrayList, this.k.getPublisher(), this.k.getPrice(), "Text", this.k.getPrice(), String.valueOf(this.j.e.d().id));
        this.j.W();
        if (((he0) this.c.c).E(this.k.getId())) {
            this.c.b.u(this.k.getId(), new d());
        } else {
            this.c.b.w0(this.k.getId(), this.k.getRefId(), new e());
        }
    }

    public final void d(View view) {
        if (!wv2.m()) {
            defpackage.d.c(this.j, R.string.network_error, null, null, null);
            return;
        }
        int id = this.k.getId();
        int i = this.j.e.d().id;
        boolean zN = t81.n(this.k, wv2.l(), this.g.e());
        xm xmVar = da.e;
        if (xmVar != null) {
            Bundle bundleD = xmVar.d(id, i, "Text");
            bundleD.putBoolean("is_user_owned", zN);
            xmVar.c("bd_click_gift", bundleD);
        }
        a aVar = new a(view);
        if (!wv2.l()) {
            this.j.w(aVar);
            return;
        }
        b bVar = new b();
        this.j.X(true, null, new ng3(bVar, 3));
        this.j.X.a(new nm2("", 3, this.k.getId(), this.k.getRefId(), !this.j.j0, this.g.e()), true, bVar);
    }

    public final void e(bg bgVar) {
        int id = this.k.getId();
        int i = this.j.e.d().id;
        xm xmVar = da.e;
        if (xmVar != null) {
            xmVar.c("bd_click_author", xmVar.d(id, i, "Text"));
        }
        ry0 ry0Var = new ry0();
        ry0Var.addItem(2, bgVar.id, bgVar.getFullName());
        this.j.a1(ry0Var, 0);
    }

    public final void f() {
        i();
        l(this.k);
    }

    public final void g() {
        ((ConstraintLayout.LayoutParams) this.r.shareAndRatingBarPanel.imageViewGift.getLayoutParams()).setMargins(0, 0, this.j.getResources().getDimensionPixelSize(R.dimen.new_small_padding), 0);
        this.r.shareAndRatingBarPanel.imageViewBookmark.setVisibility(0);
    }

    public final void h(float f) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.r.textBookDetailsInfinityDownloadBtnInUserNotSubscription.getLayoutParams();
        layoutParams.width = 0;
        layoutParams.leftMargin = 0;
        layoutParams.weight = f;
        this.r.textBookDetailsInfinityDownloadBtnInUserNotSubscription.setLayoutParams(layoutParams);
    }

    public final void i() {
        jp jpVarP = ((he0) this.c.c).p(this.k.getId());
        if (jpVarP == null) {
            this.k.clearDbFiles();
        } else {
            jpVarP.copyServerObject(this.k);
            this.k = jpVarP;
        }
    }

    public final void k() {
        jp jpVar = this.k;
        if (jpVar == null) {
            return;
        }
        if (((he0) this.c.c).E(jpVar.getId())) {
            qk2.f(this.j).m(Integer.valueOf(R.drawable.ic_filled_green_bookmark)).B(this.r.shareAndRatingBarPanel.imageViewBookmark);
        } else if (qk3.b().id() == 2) {
            qk2.f(this.j).m(Integer.valueOf(R.drawable.ic_white_bookmark)).B(this.r.shareAndRatingBarPanel.imageViewBookmark);
        } else {
            qk2.f(this.j).m(Integer.valueOf(R.drawable.ic_black_bookmark)).B(this.r.shareAndRatingBarPanel.imageViewBookmark);
        }
    }

    public final void l(jp jpVar) {
        if (jpVar == null) {
            return;
        }
        this.k = jpVar;
        m();
        if (jpVar.getState() == 2) {
            this.r.bookDetailsMessageText.setVisibility(0);
            if (this.k.getHintText() != null) {
                this.r.bookDetailsMessageText.setText(this.k.getHintText());
            } else {
                this.r.bookDetailsMessageText.setText(R.string.book_not_exist);
            }
            this.r.bookDetailsMessageText.setTextColor(this.k.getHintColor());
            this.r.bookDetailsButtonsBar.setVisibility(8);
        }
        k();
    }

    public final void m() {
        SpannableStringBuilder spannableStringBuilderE;
        SpannableStringBuilder spannableStringBuilderE2;
        SpannableStringBuilder spannableStringBuilderE3;
        SpannableStringBuilder spannableStringBuilderE4;
        boolean z = wv2.l() && this.k.isMine();
        boolean zMatchWithFilter = this.k.matchWithFilter(1);
        boolean z2 = wv2.l() && this.f.d().subscriptionRemainingTime > 0;
        boolean zIsSubscriptionAvailable = this.k.isSubscriptionAvailable();
        boolean z3 = zIsSubscriptionAvailable && z2;
        boolean zHasPreviewOnServer = this.k.hasPreviewOnServer();
        this.r.firstRowPanel.setVisibility(0);
        this.r.bookDetailsBuyOriginTextBtn.setVisibility(0);
        this.r.textSecondRowPanel.setVisibility(0);
        SpannableStringBuilder spannableStringBuilderE5 = null;
        if (z || this.k.getCurrentPrice(this.g.e()) == 0.0f) {
            if (this.k.getCurrentPrice(this.g.e()) == 0.0f) {
                if (this.k.getCurrentBeforeOffPrice(this.g.e()) != 0.0f) {
                    float currentBeforeOffPrice = this.k.getCurrentBeforeOffPrice(this.g.e());
                    boolean zE = this.g.e();
                    String strA = this.g.a();
                    MainActivity mainActivity = this.j;
                    spannableStringBuilderE = tf3.e(currentBeforeOffPrice, zE, strA, mainActivity, mainActivity.getResources().getDimensionPixelSize(R.dimen.text_size_micro));
                } else {
                    spannableStringBuilderE = null;
                }
                this.r.textSecondRowPanel.setVisibility(8);
                this.r.layoutDownloadInfinity.setVisibility(8);
                this.r.textBookDetailsInfinityDownloadBtnInUserSubscription.setVisibility(8);
                this.r.textBookDetailsInfinityDownloadBtnInUserNotSubscription.setVisibility(8);
                if (spannableStringBuilderE == null) {
                    this.r.bookDetailsBuyOriginTextBtn.y(new SpannableStringBuilder(this.j.getResources().getString(R.string.download_free)), null, 0);
                } else {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.j.getResources().getString(R.string.download_free));
                    spannableStringBuilder.append((CharSequence) "  |  ");
                    StrikethroughSpan strikethroughSpan = new StrikethroughSpan();
                    spannableStringBuilder.append((CharSequence) spannableStringBuilderE);
                    spannableStringBuilder.setSpan(strikethroughSpan, spannableStringBuilder.length() - spannableStringBuilderE.length(), spannableStringBuilder.length(), 33);
                    this.r.bookDetailsBuyOriginTextBtn.y(spannableStringBuilder, null, 0);
                }
                b();
                g();
                a();
            } else {
                this.r.textSecondRowPanel.setVisibility(8);
                this.r.layoutDownloadInfinity.setVisibility(8);
                this.r.textBookDetailsInfinityDownloadBtnInUserSubscription.setVisibility(8);
                this.r.textBookDetailsInfinityDownloadBtnInUserNotSubscription.setVisibility(8);
                this.r.bookDetailsBuyOriginTextBtn.setVisibility(0);
                if (zMatchWithFilter) {
                    this.r.bookDetailsBuyOriginTextBtn.y(new SpannableStringBuilder(this.j.getResources().getString(R.string.study)), null, 0);
                } else {
                    this.r.bookDetailsBuyOriginTextBtn.y(new SpannableStringBuilder(this.j.getResources().getString(R.string.download)), null, 0);
                }
                this.r.ownerBookPanel.setVisibility(0);
                this.r.shareAndRatingBarPanel.pricePanel.setVisibility(0);
                this.r.shareAndRatingBarPanel.divider2.setVisibility(0);
                this.r.shareAndRatingBarPanel.imageViewBookmark.setVisibility(8);
                ((ConstraintLayout.LayoutParams) this.r.shareAndRatingBarPanel.imageViewGift.getLayoutParams()).setMargins(0, 0, 0, 0);
                this.r.shareAndRatingBarPanel.bookDetailsDurationPanel.setVisibility(8);
                float currentPrice = this.k.getCurrentPrice(this.g.e());
                boolean zE2 = this.g.e();
                String strA2 = this.g.a();
                MainActivity mainActivity2 = this.j;
                SpannableStringBuilder spannableStringBuilderE6 = tf3.e(currentPrice, zE2, strA2, mainActivity2, mainActivity2.getResources().getDimensionPixelSize(R.dimen.text_size_small));
                if (this.k.getCurrentBeforeOffPrice(this.g.e()) != 0.0f) {
                    float currentBeforeOffPrice2 = this.k.getCurrentBeforeOffPrice(this.g.e());
                    boolean zE3 = this.g.e();
                    String strA3 = this.g.a();
                    MainActivity mainActivity3 = this.j;
                    spannableStringBuilderE5 = tf3.e(currentBeforeOffPrice2, zE3, strA3, mainActivity3, mainActivity3.getResources().getDimensionPixelSize(R.dimen.text_size_mini));
                }
                if (spannableStringBuilderE6 != null) {
                    this.r.shareAndRatingBarPanel.currentPrice.setVisibility(0);
                    this.r.shareAndRatingBarPanel.currentPrice.setSpannableStringBuilder(spannableStringBuilderE6);
                    if (spannableStringBuilderE5 == null || spannableStringBuilderE5.length() <= 0) {
                        this.r.shareAndRatingBarPanel.oldPrice.setVisibility(8);
                    } else {
                        TextView textView = this.r.shareAndRatingBarPanel.oldPrice;
                        textView.setPaintFlags(textView.getPaintFlags() | 16);
                        this.r.shareAndRatingBarPanel.oldPrice.setVisibility(0);
                        this.r.shareAndRatingBarPanel.oldPrice.setSpannableStringBuilder(spannableStringBuilderE5);
                    }
                }
            }
        } else if (z3 && zMatchWithFilter) {
            float currentPrice2 = this.k.getCurrentPrice(this.g.e());
            boolean zE4 = this.g.e();
            String strA4 = this.g.a();
            MainActivity mainActivity4 = this.j;
            SpannableStringBuilder spannableStringBuilderE7 = tf3.e(currentPrice2, zE4, strA4, mainActivity4, mainActivity4.getResources().getDimensionPixelSize(R.dimen.text_size_medium));
            if (this.k.getCurrentBeforeOffPrice(this.g.e()) != 0.0f) {
                float currentBeforeOffPrice3 = this.k.getCurrentBeforeOffPrice(this.g.e());
                boolean zE5 = this.g.e();
                String strA5 = this.g.a();
                MainActivity mainActivity5 = this.j;
                spannableStringBuilderE4 = tf3.e(currentBeforeOffPrice3, zE5, strA5, mainActivity5, mainActivity5.getResources().getDimensionPixelSize(R.dimen.text_size_small));
            } else {
                spannableStringBuilderE4 = null;
            }
            this.r.textSecondRowPanel.setVisibility(0);
            this.r.textBookDetailsBuyInfinityBtn.setVisibility(0);
            this.r.textBookDetailsDownloadSampleTextBtn.setVisibility(8);
            this.r.layoutDownloadInfinity.setVisibility(8);
            this.r.bookDetailsBuyOriginTextBtn.setVisibility(8);
            this.r.textBookDetailsInfinityDownloadBtnInUserNotSubscription.setVisibility(8);
            this.r.firstRowPanel.setVisibility(0);
            this.r.textBookDetailsInfinityDownloadBtnInUserSubscription.setVisibility(0);
            this.r.textBookDetailsInfinityDownloadBtnInUserSubscription.y(new SpannableStringBuilder(this.j.getResources().getString(R.string.study_in_infinity)), null, 4);
            this.r.textBookDetailsBuyInfinityBtn.y(spannableStringBuilderE7, spannableStringBuilderE4, 5);
            n(5.0f);
            b();
            g();
            a();
        } else if (zIsSubscriptionAvailable && z2) {
            float currentPrice3 = this.k.getCurrentPrice(this.g.e());
            boolean zE6 = this.g.e();
            String strA6 = this.g.a();
            MainActivity mainActivity6 = this.j;
            SpannableStringBuilder spannableStringBuilderE8 = tf3.e(currentPrice3, zE6, strA6, mainActivity6, mainActivity6.getResources().getDimensionPixelSize(R.dimen.text_size_medium));
            if (this.k.getCurrentBeforeOffPrice(this.g.e()) != 0.0f) {
                float currentBeforeOffPrice4 = this.k.getCurrentBeforeOffPrice(this.g.e());
                boolean zE7 = this.g.e();
                String strA7 = this.g.a();
                MainActivity mainActivity7 = this.j;
                spannableStringBuilderE3 = tf3.e(currentBeforeOffPrice4, zE7, strA7, mainActivity7, mainActivity7.getResources().getDimensionPixelSize(R.dimen.text_size_small));
            } else {
                spannableStringBuilderE3 = null;
            }
            this.r.textSecondRowPanel.setVisibility(0);
            this.r.layoutDownloadInfinity.setVisibility(8);
            this.r.bookDetailsBuyOriginTextBtn.setVisibility(8);
            this.r.firstRowPanel.setVisibility(0);
            this.r.textBookDetailsInfinityDownloadBtnInUserSubscription.y(new SpannableStringBuilder(this.j.getResources().getString(R.string.download_from_infinity)), null, 6);
            this.r.textBookDetailsInfinityDownloadBtnInUserSubscription.setVisibility(0);
            this.r.textBookDetailsInfinityDownloadBtnInUserNotSubscription.setVisibility(8);
            this.r.textBookDetailsBuyInfinityBtn.y(spannableStringBuilderE8, spannableStringBuilderE3, 7);
            this.r.textBookDetailsBuyInfinityBtn.setVisibility(0);
            if (zHasPreviewOnServer) {
                this.r.textBookDetailsDownloadSampleTextBtn.setVisibility(0);
                p(2.0f, 10);
                n(3.0f);
            } else {
                this.r.textBookDetailsDownloadSampleTextBtn.setVisibility(8);
                n(5.0f);
            }
            b();
            g();
            a();
        } else {
            float currentPrice4 = this.k.getCurrentPrice(this.g.e());
            boolean zE8 = this.g.e();
            String strA8 = this.g.a();
            MainActivity mainActivity8 = this.j;
            SpannableStringBuilder spannableStringBuilderE9 = tf3.e(currentPrice4, zE8, strA8, mainActivity8, mainActivity8.getResources().getDimensionPixelSize(R.dimen.text_size_medium));
            if (this.k.getCurrentBeforeOffPrice(this.g.e()) != 0.0f) {
                float currentBeforeOffPrice5 = this.k.getCurrentBeforeOffPrice(this.g.e());
                boolean zE9 = this.g.e();
                String strA9 = this.g.a();
                MainActivity mainActivity9 = this.j;
                spannableStringBuilderE2 = tf3.e(currentBeforeOffPrice5, zE9, strA9, mainActivity9, mainActivity9.getResources().getDimensionPixelSize(R.dimen.text_size_small));
            } else {
                spannableStringBuilderE2 = null;
            }
            this.r.textSecondRowPanel.setVisibility(0);
            this.r.textBookDetailsBuyInfinityBtn.setVisibility(8);
            if (zHasPreviewOnServer) {
                this.r.textBookDetailsDownloadSampleTextBtn.setVisibility(0);
            } else {
                this.r.textBookDetailsDownloadSampleTextBtn.setVisibility(8);
            }
            if (zIsSubscriptionAvailable) {
                this.k.getTitle();
                this.r.bookDetailsBuyOriginTextBtn.y(spannableStringBuilderE9, spannableStringBuilderE2, 8);
                this.r.textBookDetailsInfinityDownloadBtnInUserNotSubscription.setVisibility(0);
                this.r.textBookDetailsInfinityDownloadBtnInUserNotSubscription.y(new SpannableStringBuilder(this.j.getResources().getString(R.string.download_from_infinity)), null, 9);
                if (zHasPreviewOnServer) {
                    p(2.0f, 10);
                    h(3.0f);
                } else {
                    h(5.0f);
                }
            } else {
                this.k.getTitle();
                this.r.bookDetailsBuyOriginTextBtn.y(spannableStringBuilderE9, spannableStringBuilderE2, 1);
                this.r.textBookDetailsInfinityDownloadBtnInUserNotSubscription.setVisibility(8);
                p(5.0f, 0);
            }
            b();
            g();
            a();
        }
        this.o.g(this.k, true, false);
        this.m.h(this.k, false, false, false, false, true, new n90(this, 4));
        this.n.h(this.k, false, false, false, true, false, new m90(this, 4));
        this.p.h(this.k, false, true, false, false, false, new o90(this, 4));
        this.q.h(this.k, false, false, true, false, false, new p90(this, 5));
    }

    public final void n(float f) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.r.textBookDetailsBuyInfinityBtn.getLayoutParams();
        layoutParams.width = 0;
        layoutParams.leftMargin = 0;
        layoutParams.weight = f;
        this.r.textBookDetailsBuyInfinityBtn.setLayoutParams(layoutParams);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.e.q(this.m);
        this.e.q(this.q);
        this.e.q(this.p);
        this.e.q(this.o);
        this.e.q(this.n);
        f();
        int i = 3;
        this.b.b(this.i.b(qv1.class).a(new fy1(this, i)));
        this.b.b(this.i.b(rv1.class).a(new mx(this, i)));
        int i2 = 2;
        this.b.b(this.i.b(rm.class).a(new dy1(this, i2)));
        this.b.b(this.i.b(q82.class).a(new zy1(this, 3)));
        this.b.b(this.i.b(t82.class).a(new dz1(this, 2)));
        this.b.b(this.i.c(yn.class).a(new az1(this, 3)));
        this.b.b(this.i.b(wy.class).a(new ey1(this, i)));
        this.b.b(this.i.b(go.class).a(new cy1(this, i2)));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.e.u(this.m);
        this.e.u(this.q);
        this.e.u(this.p);
        this.e.u(this.o);
        this.e.u(this.n);
        this.b.a();
    }

    public final void p(float f, int i) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.r.textBookDetailsDownloadSampleTextBtn.getLayoutParams();
        layoutParams.width = 0;
        layoutParams.leftMargin = qk2.b(i);
        layoutParams.weight = f;
        this.r.textBookDetailsDownloadSampleTextBtn.setLayoutParams(layoutParams);
    }
}
