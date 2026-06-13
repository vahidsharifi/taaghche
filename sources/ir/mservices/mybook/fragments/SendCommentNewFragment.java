package ir.mservices.mybook.fragments;

import android.content.res.Configuration;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.b60;
import defpackage.br1;
import defpackage.d73;
import defpackage.e70;
import defpackage.e73;
import defpackage.ha0;
import defpackage.hg0;
import defpackage.id1;
import defpackage.kg3;
import defpackage.ks;
import defpackage.lg3;
import defpackage.lz0;
import defpackage.mc;
import defpackage.o90;
import defpackage.om;
import defpackage.po2;
import defpackage.qk2;
import defpackage.qk3;
import defpackage.sy;
import defpackage.ty;
import defpackage.ul3;
import defpackage.v51;
import defpackage.wv2;
import defpackage.x10;
import defpackage.x63;
import defpackage.xx;
import defpackage.yy;
import defpackage.zh1;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.fragments.SendCommentNewFragment;
import ir.mservices.mybook.fragments.e;
import ir.mservices.mybook.fragments.f;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.Button;
import ir.mservices.presentation.views.EditText;
import ir.taaghche.generics.base.MservicesActivity;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SendCommentNewFragment extends id1 {
    public static final /* synthetic */ int P = 0;
    public b60 B;
    public int C;
    public SparseArray<po2> D;
    public boolean E;
    public boolean F;
    public AnimationSet G;
    public int J;
    public int K;
    public SparseArray<zh1> L;
    public SparseArray<zh1> M;
    public SparseArray<ImageView> N;

    @Optional
    @InjectView(R.id.actionbar)
    public View actionbar;

    @Optional
    @InjectView(R.id.sendCommentLeftArrow)
    public ImageView backButton;

    @Optional
    @InjectView(R.id.sendCommentLeftArrow3)
    public ImageView backButtonL3;

    @Optional
    @InjectView(R.id.sendCommentCoverBig)
    public BookCoverImageView bookCoverL1;

    @Optional
    @InjectView(R.id.sendCommentCoverSmall)
    public BookCoverImageView bookCoverL2;

    @Optional
    @InjectView(R.id.sendCommentCoverSmall2)
    public BookCoverImageView bookCoverL3;

    @Optional
    @InjectView(R.id.sendCommentLayout3)
    public View contentLayout3;

    @Optional
    @InjectView(R.id.sendCommentHintCloseButton)
    public View hintCloseButton;

    @Optional
    @InjectView(R.id.sendCommentLayout1)
    public View layout1;

    @Optional
    @InjectView(R.id.sendCommentLayout2)
    public View layout2;

    @Optional
    @InjectView(R.id.sendCommentRootLayout3)
    public ScrollView layout3;

    @Optional
    @InjectView(R.id.sendCommentMoreReview)
    public TextView moreReviewL2;

    @Optional
    @InjectView(R.id.sendCommentHintOpenButton)
    public View openHintButton;

    @Optional
    @InjectView(R.id.sendCommentRatingBarBig)
    public RatingBar ratingBarL1;

    @Optional
    @InjectView(R.id.sendCommentRatingBarSmall)
    public RatingBar ratingBarL2;

    @Optional
    @InjectView(R.id.sendCommentRatingBar)
    public RatingBar ratingBarL3;

    @Optional
    @InjectView(R.id.sendCommentRecommendImage)
    public ImageView recommendImageL3;

    @Optional
    @InjectView(R.id.sendCommentRecommendMaybe)
    public TextView recommendMaybeButtonL2;

    @Optional
    @InjectView(R.id.sendCommentRecommendNo)
    public TextView recommendNoButtonL2;

    @Optional
    @InjectView(R.id.sendCommentRecommendText)
    public TextView recommendTextL3;

    @Optional
    @InjectView(R.id.sendCommentRecommendYes)
    public TextView recommendYesButtonL2;

    @Optional
    @InjectView(R.id.recommendationAnswersLayout)
    public View recommendationAnswersL2;

    @Optional
    @InjectView(R.id.sendCommentRecommendation)
    public TextView recommendationL2;

    @Optional
    @InjectView(R.id.sendCommentReviewTV1)
    public TextView reviewTV1L3;

    @Optional
    @InjectView(R.id.seekReviewLayout)
    public View reviewViewL3;

    @Optional
    @InjectView(R.id.sendCommentRootLayout1)
    public View rootLayout1;

    @Optional
    @InjectView(R.id.sendCommentRootLayout2)
    public ScrollView rootLayout2;

    @Optional
    @InjectView(R.id.seekBarsLayout3)
    public ViewGroup seekBarsLayoutL3;

    @Optional
    @InjectView(R.id.seekTextsLayout3)
    public ViewGroup seekTextsLayoutL3;

    @Optional
    @InjectView(R.id.seeksLayout2)
    public ViewGroup seeksLayoutL2;

    @Optional
    @InjectView(R.id.sendCommentBtn)
    public Button sendButton;

    @Optional
    @InjectView(R.id.sendCommentEditText)
    public EditText sendCommentEditTextL3;

    @Optional
    @InjectView(R.id.sendCommentHint)
    public View sendCommentHintLayout;

    @Optional
    @InjectView(R.id.sendCommentDivider)
    public View sendDivider;

    @Optional
    @InjectView(R.id.sendCommentMainSubTitle)
    public View subtitleL1;

    @Optional
    @InjectView(R.id.sendCommentMainTitle)
    public TextView titleL1;
    public boolean A = false;
    public int H = 0;
    public int I = 0;
    public float O = -1.0f;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            SendCommentNewFragment sendCommentNewFragment = SendCommentNewFragment.this;
            int i = SendCommentNewFragment.P;
            sendCommentNewFragment.T2();
            SendCommentNewFragment.this.layout3.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    public class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            SendCommentNewFragment sendCommentNewFragment = SendCommentNewFragment.this;
            sendCommentNewFragment.sendButton.setText(sendCommentNewFragment.getString(R.string.continue_str));
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            SendCommentNewFragment.this.ratingBarL2.animate().alpha(1.0f).setDuration(100L);
            SendCommentNewFragment.this.moreReviewL2.animate().alpha(1.0f).setDuration(100L);
            SendCommentNewFragment.this.seeksLayoutL2.animate().alpha(1.0f).setDuration(100L);
            SendCommentNewFragment.this.recommendationL2.animate().alpha(1.0f).setDuration(100L);
            SendCommentNewFragment.this.recommendationAnswersL2.animate().alpha(1.0f).setDuration(100L);
        }
    }

    public interface c {
        void a();

        void delete();
    }

    @Override // defpackage.t42
    public final boolean D2() {
        return false;
    }

    @Override // defpackage.t42
    public final boolean F2() {
        return false;
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        this.rootLayout1.setBackgroundColor(mcVar.S1(this.h));
        this.titleL1.setTextColor(mcVar.Q1(this.h));
        this.rootLayout2.setBackgroundColor(mcVar.S1(this.h));
        this.recommendationL2.setTextColor(mcVar.Q1(this.h));
        this.moreReviewL2.setTextColor(mcVar.Q1(this.h));
        this.layout3.setBackgroundColor(mcVar.S1(this.h));
        this.actionbar.setBackgroundColor(mcVar.S1(this.h));
        this.sendCommentEditTextL3.setTextColor(mcVar.Q1(this.h));
        this.sendCommentEditTextL3.setHintTextColor(mcVar.S(this.h));
        if (mcVar.id() == 2) {
            this.sendCommentEditTextL3.setBackgroundColor(mcVar.O0(this.h));
        }
        this.sendDivider.setBackgroundColor(mcVar.u0(this.h));
        this.reviewTV1L3.setTextColor(mcVar.I1(this.h));
        this.backButton.setColorFilter(mcVar.I1(this.h));
        this.backButtonL3.setColorFilter(mcVar.I1(this.h));
        if (mcVar.id() == 2) {
            DrawableCompat.setTint(DrawableCompat.wrap(this.ratingBarL1.getProgressDrawable()), mcVar.A(this.h));
            DrawableCompat.setTint(DrawableCompat.wrap(this.ratingBarL2.getProgressDrawable()), mcVar.A(this.h));
            DrawableCompat.setTint(DrawableCompat.wrap(this.ratingBarL3.getProgressDrawable()), mcVar.A(this.h));
        } else {
            DrawableCompat.setTintList(DrawableCompat.wrap(this.ratingBarL1.getProgressDrawable()), null);
            DrawableCompat.setTintList(DrawableCompat.wrap(this.ratingBarL2.getProgressDrawable()), null);
            DrawableCompat.setTintList(DrawableCompat.wrap(this.ratingBarL3.getProgressDrawable()), null);
        }
    }

    public final void P2(c cVar) {
        if (this.rootLayout1.getVisibility() == 0) {
            this.E = true;
            this.h.onBackPressed();
            return;
        }
        if (this.layout3.getVisibility() != 0) {
            this.h.R(getString(R.string.delete_comment_question), getString(R.string.yes), getString(R.string.no), new v51(this, cVar, 2), new o90(cVar, 3));
            return;
        }
        this.layout3.setVisibility(8);
        this.layout3.scrollTo(0, 0);
        this.rootLayout2.scrollTo(0, 0);
        this.rootLayout2.setVisibility(0);
        this.rootLayout2.setAlpha(1.0f);
        ha0 ha0VarP = qk2.p(this.bookCoverL1);
        ha0 ha0VarP2 = qk2.p(this.bookCoverL1);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, ((ha0VarP2.c / 2.0f) + ha0VarP2.a) - ((ha0VarP.c / 2.0f) + ha0VarP.a), 0.0f, ((ha0VarP2.d / 2.0f) + ha0VarP2.b) - ((ha0VarP.d / 2.0f) + ha0VarP.b));
        translateAnimation.setDuration(300L);
        AnimationSet animationSet = new AnimationSet(false);
        this.G = animationSet;
        animationSet.addAnimation(translateAnimation);
        this.G.setFillAfter(true);
        this.G.setAnimationListener(new g(this));
        this.bookCoverL2.startAnimation(this.G);
    }

    public final void Q2(BookCoverImageView bookCoverImageView) {
        bookCoverImageView.setAudioBookCover(this.B.isAudioBookComment());
        om omVar = this.b;
        boolean zIsAudioBookComment = this.B.isAudioBookComment();
        b60 b60Var = this.B;
        bookCoverImageView.y(omVar.b(zIsAudioBookComment, b60Var.bookId, b60Var.bookCoverUri), true);
    }

    public final void R2() {
        String string;
        String string2;
        String string3;
        if (this.rootLayout1.getVisibility() == 0) {
            this.E = true;
            this.h.onBackPressed();
            return;
        }
        if (this.layout3.getVisibility() != 0) {
            if (this.A) {
                string = getString(R.string.editting_has_not_ended);
                string2 = getString(R.string.continue_str);
                string3 = getString(R.string.exit);
            } else {
                string = getString(R.string.commenting_has_not_ended);
                string2 = getString(R.string.continue_str);
                string3 = getString(R.string.delete_comment);
            }
            this.h.R(string, string2, string3, x63.b, new e70(this, 2));
            return;
        }
        this.layout3.setVisibility(8);
        this.layout3.scrollTo(0, 0);
        this.rootLayout2.scrollTo(0, 0);
        this.rootLayout2.setVisibility(0);
        this.rootLayout2.setAlpha(1.0f);
        ha0 ha0VarP = qk2.p(this.bookCoverL1);
        ha0 ha0VarP2 = qk2.p(this.bookCoverL1);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, ((ha0VarP2.c / 2.0f) + ha0VarP2.a) - ((ha0VarP.c / 2.0f) + ha0VarP.a), 0.0f, ((ha0VarP2.d / 2.0f) + ha0VarP2.b) - ((ha0VarP.d / 2.0f) + ha0VarP.b));
        translateAnimation.setDuration(300L);
        AnimationSet animationSet = new AnimationSet(false);
        this.G = animationSet;
        animationSet.addAnimation(translateAnimation);
        this.G.setFillAfter(true);
        this.G.setAnimationListener(new b());
        this.bookCoverL2.startAnimation(this.G);
    }

    public final void S2(float f) {
        this.ratingBarL2.setRating(f);
        this.ratingBarL3.setRating(f);
        this.rootLayout2.setAlpha(0.0f);
        this.rootLayout2.setVisibility(0);
        Q2(this.bookCoverL2);
        this.rootLayout2.post(new hg0(this, 3));
    }

    public final void T2() {
        if (this.contentLayout3.getMeasuredHeight() < this.layout3.getMeasuredHeight()) {
            EditText editText = this.sendCommentEditTextL3;
            editText.setHeight((this.layout3.getMeasuredHeight() + editText.getMeasuredHeight()) - this.contentLayout3.getMeasuredHeight());
        }
    }

    public final void U2() {
        if (!this.F) {
            this.openHintButton.setVisibility(0);
            this.sendCommentHintLayout.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.sendDivider.getLayoutParams();
            layoutParams.addRule(3, (this.J < this.H ? this.reviewViewL3 : this.bookCoverL3).getId());
            layoutParams.topMargin = this.J >= this.H ? this.K : 0;
            this.sendDivider.setLayoutParams(layoutParams);
            return;
        }
        this.openHintButton.setVisibility(8);
        this.sendCommentHintLayout.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.sendCommentHintLayout.getLayoutParams();
        layoutParams2.addRule(3, (this.J < this.H ? this.reviewViewL3 : this.bookCoverL3).getId());
        layoutParams2.topMargin = this.J >= this.H ? this.K : 0;
        this.sendCommentHintLayout.setLayoutParams(layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.sendDivider.getLayoutParams();
        layoutParams3.addRule(3, this.sendCommentHintLayout.getId());
        layoutParams3.topMargin = this.K;
        this.sendDivider.setLayoutParams(layoutParams3);
    }

    public final void V2() {
        this.recommendYesButtonL2.setBackground(ContextCompat.getDrawable(this.h, R.drawable.design_btn_gray_border_rounded));
        this.recommendYesButtonL2.setTextColor(ContextCompat.getColor(this.h, R.color.text_secondary));
        this.recommendNoButtonL2.setBackground(ContextCompat.getDrawable(this.h, R.drawable.design_btn_gray_border_rounded));
        this.recommendNoButtonL2.setTextColor(ContextCompat.getColor(this.h, R.color.text_secondary));
        this.recommendMaybeButtonL2.setBackground(ContextCompat.getDrawable(this.h, R.drawable.design_btn_gray_border_rounded));
        this.recommendMaybeButtonL2.setTextColor(ContextCompat.getColor(this.h, R.color.text_secondary));
        int i = this.C;
        if (i == 1) {
            this.recommendTextL3.setText(getString(R.string.i_suggest));
            this.recommendTextL3.setTextColor(ContextCompat.getColor(this.h, R.color.green));
            this.recommendImageL3.setImageDrawable(ContextCompat.getDrawable(this.h, R.drawable.ic_circle_checked));
            this.recommendYesButtonL2.setBackground(ContextCompat.getDrawable(this.h, R.drawable.design_btn_green_border_rounded_full));
            this.recommendYesButtonL2.setTextColor(ContextCompat.getColor(this.h, R.color.green));
            return;
        }
        if (i == 2) {
            this.recommendTextL3.setText(getString(R.string.not_sure));
            this.recommendTextL3.setTextColor(ContextCompat.getColor(this.h, R.color.blue));
            this.recommendImageL3.setImageDrawable(ContextCompat.getDrawable(this.h, R.drawable.ic_maybi));
            this.recommendMaybeButtonL2.setBackground(ContextCompat.getDrawable(this.h, R.drawable.design_btn_blue_border_rounded_full));
            this.recommendMaybeButtonL2.setTextColor(ContextCompat.getColor(this.h, R.color.blue));
            return;
        }
        if (i != 3) {
            return;
        }
        this.recommendTextL3.setText(getString(R.string.i_dont_suggest));
        this.recommendTextL3.setTextColor(ContextCompat.getColor(this.h, R.color.red));
        this.recommendImageL3.setImageDrawable(ContextCompat.getDrawable(this.h, R.drawable.ic_circle_cancel));
        this.recommendNoButtonL2.setBackground(ContextCompat.getDrawable(this.h, R.drawable.design_btn_red_border_rounded_full));
        this.recommendNoButtonL2.setTextColor(ContextCompat.getColor(this.h, R.color.red));
    }

    public final void W2() {
        for (int i = 0; i < this.D.size(); i++) {
            po2 po2Var = this.D.get(this.D.keyAt(i));
            zh1 zh1Var = this.L.get(po2Var.id);
            zh1 zh1Var2 = this.M.get(po2Var.id);
            ImageView imageView = this.N.get(po2Var.id);
            zh1Var.setProgress(po2Var.point * 20.0f);
            zh1Var2.setProgress(po2Var.point * 20.0f);
            if (po2Var.point > 0.0f) {
                zh1Var.x(ContextCompat.getColor(this.h, R.color.green));
                zh1Var2.setVisibility(0);
                imageView.setVisibility(8);
            } else {
                zh1Var.x(ContextCompat.getColor(this.h, R.color.text_third));
                zh1Var2.setVisibility(8);
                imageView.setVisibility(0);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        if (this.layout3.getVisibility() == 0) {
            this.layout3.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.D = new SparseArray<>();
        if (arguments != null) {
            b60 b60VarDeserialize = b60.deserialize(arguments);
            this.B = b60VarDeserialize;
            this.C = b60VarDeserialize.recommendation;
            List<po2> list = b60VarDeserialize.rateDetails;
            if (list != null) {
                for (po2 po2Var : list) {
                    this.D.append(po2Var.id, po2Var);
                }
            }
        }
        b60 b60Var = this.B;
        if (b60Var != null) {
            this.A = b60Var.isInEditMode(true);
        }
        this.L = new SparseArray<>();
        this.M = new SparseArray<>();
        this.N = new SparseArray<>();
        this.F = this.f.a.getBoolean("PREFS_SEND_COMMENT_HINT", true);
        this.E = false;
        this.K = getResources().getDimensionPixelOffset(R.dimen.new_large_padding);
        this.J = getResources().getDimensionPixelOffset(R.dimen.width_row_list_book_cover);
        if (!this.B.isAudioBookComment()) {
            this.J = (int) (this.J * 1.48f);
        }
        this.J = (this.K * 2) + this.J;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ?? r2 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_new_send_comment, viewGroup, false);
        ButterKnife.inject(this, viewInflate);
        if (wv2.l() && !this.a.g.d().hasNickname) {
            MservicesActivity mservicesActivity = this.h;
            ((MainActivity) mservicesActivity).B0(mservicesActivity.getResources().getString(R.string.enter_name));
        }
        this.sendCommentEditTextL3.setText(this.B.comment);
        List<po2> list = this.B.rateDetails;
        int i = 3;
        boolean z = true;
        if (list != null && !list.isEmpty()) {
            int i2 = 1;
            int i3 = 1;
            int i4 = 1;
            for (po2 po2Var : this.B.rateDetails) {
                MservicesActivity mservicesActivity2 = this.h;
                int i5 = zh1.K0;
                ks ksVar = new ks(mservicesActivity2);
                ksVar.c = z;
                ksVar.f = r2;
                ksVar.u = i;
                ksVar.a(20);
                ksVar.t = 6;
                ksVar.v = ContextCompat.getColor(this.h, R.color.background_color);
                ksVar.p = ContextCompat.getColor(this.h, R.color.transparent);
                ksVar.m = ContextCompat.getColor(this.h, R.color.green);
                ksVar.k = ContextCompat.getColor(this.h, R.color.text_third);
                ksVar.b();
                ksVar.c();
                ksVar.e = z;
                ksVar.d = r2;
                zh1 zh1Var = new zh1(ksVar);
                zh1Var.setTag(Integer.valueOf(po2Var.id));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, qk2.c(25.0f, this.h));
                layoutParams.gravity = 16;
                layoutParams.rightMargin = qk2.c(6.0f, this.h);
                zh1Var.setLayoutParams(layoutParams);
                zh1Var.setPadding(r2, r2, r2, r2);
                zh1Var.measure(r2, r2);
                zh1Var.getMeasuredHeight();
                TextView textView = new TextView(this.h);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, qk2.c(25.0f, this.h));
                layoutParams2.gravity = 16;
                textView.setLayoutParams(layoutParams2);
                textView.setIncludeFontPadding(r2);
                textView.setText(po2Var.title);
                textView.setTextColor(ContextCompat.getColor(this.h, R.color.text_third));
                textView.setTextSize(r2, this.h.getResources().getDimension(R.dimen.text_size_mini));
                textView.setGravity(16);
                textView.measure(r2, r2);
                ImageView imageView = new ImageView(this.h);
                imageView.setLayoutParams(new LinearLayout.LayoutParams(qk2.c(25.0f, this.h), qk2.c(25.0f, this.h)));
                imageView.setPadding(qk2.c(6.0f, this.h), qk2.c(6.0f, this.h), qk2.c(6.0f, this.h), qk2.c(6.0f, this.h));
                imageView.setImageResource(R.drawable.ic_circle_question);
                imageView.setTag(po2Var.id + "?");
                imageView.setColorFilter(qk3.b().Q1(this.h));
                this.M.put(po2Var.id, zh1Var);
                this.N.put(po2Var.id, imageView);
                int i6 = i2 + 1;
                this.seekBarsLayoutL3.addView(zh1Var, i2);
                i2 = i6 + 1;
                this.seekBarsLayoutL3.addView(imageView, i6);
                int i7 = i3 + 1;
                this.seekTextsLayoutL3.addView(textView, i3);
                int i8 = layoutParams.height;
                this.I = i8;
                this.H += i8;
                ks ksVar2 = new ks(this.h);
                ksVar2.c = true;
                ksVar2.f = 0;
                ksVar2.u = 3;
                ksVar2.a(15);
                ksVar2.t = 6;
                ksVar2.v = ContextCompat.getColor(this.h, R.color.background_color);
                ksVar2.p = ContextCompat.getColor(this.h, R.color.text_third);
                ksVar2.m = ContextCompat.getColor(this.h, R.color.green);
                ksVar2.k = ContextCompat.getColor(this.h, R.color.text_third);
                ksVar2.b();
                ksVar2.c();
                zh1 zh1Var2 = new zh1(ksVar2);
                zh1Var2.setTag(Integer.valueOf(po2Var.id));
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(this.h.getResources().getDimensionPixelOffset(R.dimen.send_comment_center_width) + qk2.c(18.0f, this.h), -2);
                layoutParams3.topMargin = qk2.c(5.0f, this.h);
                zh1Var2.setLayoutParams(layoutParams3);
                zh1Var2.setOnSeekChangeListener(new e73(this, zh1Var2));
                TextView textView2 = new TextView(this.h);
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(this.h.getResources().getDimensionPixelOffset(R.dimen.send_comment_center_width), -2);
                layoutParams4.topMargin = (int) this.h.getResources().getDimension(R.dimen.new_small_padding);
                textView2.setLayoutParams(layoutParams4);
                textView2.setIncludeFontPadding(false);
                textView2.setText(po2Var.title);
                textView2.setTextColor(ContextCompat.getColor(this.h, R.color.text_third));
                textView2.setTextSize(0, this.h.getResources().getDimension(R.dimen.text_size_mini));
                int i9 = i4 + 1;
                this.seeksLayoutL2.addView(textView2, i4);
                i4 = i9 + 1;
                this.seeksLayoutL2.addView(zh1Var2, i9);
                this.L.put(po2Var.id, zh1Var2);
                i3 = i7;
                r2 = 0;
                i = 3;
                z = true;
            }
        }
        this.H += this.I;
        this.reviewTV1L3.getLayoutParams().height = this.I;
        this.ratingBarL2.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() { // from class: y63
            @Override // android.widget.RatingBar.OnRatingBarChangeListener
            public final void onRatingChanged(RatingBar ratingBar, float f, boolean z2) {
                SendCommentNewFragment sendCommentNewFragment = this.a;
                if (f == 0.0f) {
                    float f2 = sendCommentNewFragment.O;
                    sendCommentNewFragment.P2(new e(sendCommentNewFragment));
                } else {
                    sendCommentNewFragment.O = f;
                    sendCommentNewFragment.ratingBarL3.setRating(f);
                }
            }
        });
        this.ratingBarL1.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() { // from class: z63
            @Override // android.widget.RatingBar.OnRatingBarChangeListener
            public final void onRatingChanged(RatingBar ratingBar, float f, boolean z2) {
                SendCommentNewFragment sendCommentNewFragment = this.a;
                if (f == 0.0f) {
                    float f2 = sendCommentNewFragment.O;
                    sendCommentNewFragment.P2(new f(sendCommentNewFragment));
                } else {
                    sendCommentNewFragment.O = f;
                    sendCommentNewFragment.S2(f);
                }
            }
        });
        int i10 = 2;
        this.seekBarsLayoutL3.setOnClickListener(new ul3(this, i10));
        this.seekTextsLayoutL3.setOnClickListener(new br1(this, 1));
        int i11 = 3;
        this.backButton.setOnClickListener(new xx(this, i11));
        this.backButtonL3.setOnClickListener(new lg3(this, i11));
        this.hintCloseButton.setOnClickListener(new kg3(this, i11));
        this.openHintButton.setOnClickListener(new x10(this, i10));
        this.recommendYesButtonL2.setOnClickListener(new ty(this, i11));
        this.recommendNoButtonL2.setOnClickListener(new sy(this, i11));
        this.recommendMaybeButtonL2.setOnClickListener(new yy(this, 4));
        this.sendButton.setOnClickListener(new lz0(this, i11));
        this.sendCommentEditTextL3.addTextChangedListener(new d73(this));
        this.sendButton.setVisibility(8);
        this.rootLayout2.setVisibility(8);
        this.layout3.setVisibility(8);
        Q2(this.bookCoverL1);
        this.rootLayout1.setVisibility(0);
        V2();
        W2();
        return viewInflate;
    }

    @Override // defpackage.g13, defpackage.t42, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        qk2.s(this.sendCommentEditTextL3);
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        float f = this.B.rate;
        if (f > 0.0f) {
            this.ratingBarL1.setRating(f);
            this.ratingBarL2.setRating(this.B.rate);
            this.ratingBarL3.setRating(this.B.rate);
            S2(this.B.rate);
        }
    }

    @Override // defpackage.t42
    public final boolean u2() {
        if (this.E) {
            return false;
        }
        R2();
        return true;
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return getResources().getString(R.string.send_comment);
    }
}
