package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import defpackage.sj2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class eh2 extends FrameLayout implements sj2.a {
    public static final /* synthetic */ int e = 0;
    public final cv3 a;
    public gf b;
    public mc c;
    public Map<Integer, View> d;

    @ie0(c = "ir.taaghche.player.ui.view.PlayerBottomPanelView$onPlayerResumingActions$1", f = "PlayerBottomPanelView.kt", l = {}, m = "invokeSuspend")
    public static final class a extends xh3 implements y31<x90<? super jq3>, Object> {
        public a(x90<? super a> x90Var) {
            super(1, x90Var);
        }

        @Override // defpackage.zi
        public final x90<jq3> create(x90<?> x90Var) {
            return eh2.this.new a(x90Var);
        }

        @Override // defpackage.y31
        public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
            a aVar = (a) create(x90Var);
            jq3 jq3Var = jq3.a;
            aVar.invokeSuspend(jq3Var);
            return jq3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            eh2.this.e();
            return jq3.a;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public eh2(gf gfVar) {
        this.d = new LinkedHashMap();
        AudioPlayerActivity audioPlayerActivity = gfVar.i;
        kb.c(audioPlayerActivity);
        super(audioPlayerActivity);
        this.a = cv3.a(LayoutInflater.from(getContext()), this);
        this.c = qk3.b();
        this.b = gfVar;
    }

    private final void setProgress(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            ((ProgressBar) this.a.a.findViewById(R.id.prgBtmPanelProgress)).setProgress(i, true);
        } else {
            ((ProgressBar) this.a.a.findViewById(R.id.prgBtmPanelProgress)).setProgress(i);
        }
    }

    @Override // sj2.a
    public final void M0() {
        h();
    }

    @Override // sj2.a
    public final void W1() {
        c(false);
        gf gfVar = this.b;
        if (gfVar == null) {
            kb.m("parentFragment");
            throw null;
        }
        gfVar.W2(Integer.valueOf(R.drawable.ic_player_pause), Integer.valueOf(R.drawable.ic_player_play), (AppCompatImageView) this.a.a.findViewById(R.id.imgBtmPanelPlayPause));
        b(false);
        gf gfVar2 = this.b;
        if (gfVar2 == null) {
            kb.m("parentFragment");
            throw null;
        }
        AudioPlayerActivity audioPlayerActivity = gfVar2.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        if (audioPlayerService.F) {
            a aVar = new a(null);
            fi0 fi0Var = ql0.a;
            m80.f(ic.b(lz1.a), null, 0, new gj0(100L, aVar, null), 3);
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.LinkedHashMap, java.util.Map, java.util.Map<java.lang.Integer, android.view.View>] */
    public final View a(int i) {
        ?? r4 = this.d;
        Integer numValueOf = Integer.valueOf(R.id.llBtmPanelMetadata);
        View view = (View) r4.get(numValueOf);
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(R.id.llBtmPanelMetadata);
        if (viewFindViewById == null) {
            return null;
        }
        r4.put(numValueOf, viewFindViewById);
        return viewFindViewById;
    }

    public final void b(boolean z) {
        Context context = getContext();
        kb.e(context, "context");
        float fQ = zp3.q(context, 48);
        Context context2 = getContext();
        kb.e(context2, "context");
        int iQ = zp3.q(context2, 8);
        if (z) {
            Context context3 = getContext();
            kb.e(context3, "context");
            int iQ2 = zp3.q(context3, 48);
            ((AppCompatImageView) this.a.a.findViewById(R.id.imgBtmPanelCancel)).setVisibility(0);
            ((AppCompatImageView) this.a.a.findViewById(R.id.imgBtmPanelCancel)).setEnabled(true);
            ((AppCompatImageView) this.a.a.findViewById(R.id.imgBtmPanelCancel)).setContentDescription(getResources().getString(R.string.player_click_on_close));
            y53.l(R.anim.fade_in, (AppCompatImageView) this.a.a.findViewById(R.id.imgBtmPanelCancel));
            BookCoverImageView bookCoverImageView = (BookCoverImageView) this.a.a.findViewById(R.id.imgBtmPanelCover);
            kb.e(bookCoverImageView, "bottomPanelBinding.root.imgBtmPanelCover");
            LinearLayout linearLayout = (LinearLayout) this.a.a.findViewById(R.id.llBtmPanelMetadata);
            kb.e(linearLayout, "bottomPanelBinding.root.llBtmPanelMetadata");
            y53.p(fQ * (-1), bookCoverImageView, linearLayout);
            LinearLayout linearLayout2 = (LinearLayout) a(R.id.llBtmPanelMetadata);
            kb.e(linearLayout2, "llBtmPanelMetadata");
            zp3.l(linearLayout2, iQ2, iQ);
            return;
        }
        Context context4 = getContext();
        kb.e(context4, "context");
        int iQ3 = zp3.q(context4, 3);
        ((AppCompatImageView) this.a.a.findViewById(R.id.imgBtmPanelCancel)).setVisibility(8);
        ((AppCompatImageView) this.a.a.findViewById(R.id.imgBtmPanelCancel)).setEnabled(false);
        ((AppCompatImageView) this.a.a.findViewById(R.id.imgBtmPanelCancel)).setContentDescription(null);
        y53.l(R.anim.fade_out_fast, (AppCompatImageView) this.a.a.findViewById(R.id.imgBtmPanelCancel));
        BookCoverImageView bookCoverImageView2 = (BookCoverImageView) this.a.a.findViewById(R.id.imgBtmPanelCover);
        kb.e(bookCoverImageView2, "bottomPanelBinding.root.imgBtmPanelCover");
        LinearLayout linearLayout3 = (LinearLayout) this.a.a.findViewById(R.id.llBtmPanelMetadata);
        kb.e(linearLayout3, "bottomPanelBinding.root.llBtmPanelMetadata");
        y53.p(0.0f, bookCoverImageView2, linearLayout3);
        LinearLayout linearLayout4 = (LinearLayout) a(R.id.llBtmPanelMetadata);
        kb.e(linearLayout4, "llBtmPanelMetadata");
        zp3.l(linearLayout4, iQ3, iQ);
    }

    public final void c(boolean z) {
        if (z) {
            ((LProgressWheel) this.a.a.findViewById(R.id.prgBtmPanelLoading)).setVisibility(0);
            ((AppCompatImageView) this.a.a.findViewById(R.id.imgBtmPanelPlayPause)).setVisibility(8);
        } else {
            ((AppCompatImageView) this.a.a.findViewById(R.id.imgBtmPanelPlayPause)).setVisibility(0);
            ((LProgressWheel) this.a.a.findViewById(R.id.prgBtmPanelLoading)).setVisibility(8);
        }
    }

    public final void d(boolean z) {
        gf gfVar = this.b;
        if (gfVar == null) {
            kb.m("parentFragment");
            throw null;
        }
        SlidingUpPanelLayout slidingUpPanelLayoutR = gfVar.E2().a().r();
        if (z) {
            slidingUpPanelLayoutR.setPanelHeight((int) getResources().getDimension(R.dimen.player_btm_controller_height));
            gf gfVar2 = this.b;
            if (gfVar2 == null) {
                kb.m("parentFragment");
                throw null;
            }
            AudioPlayerActivity audioPlayerActivity = gfVar2.i;
            kb.c(audioPlayerActivity);
            ((MainActivity) audioPlayerActivity).w0().setPadding(0, 0, 0, 0);
            return;
        }
        slidingUpPanelLayoutR.setPanelHeight(0);
        gf gfVar3 = this.b;
        if (gfVar3 == null) {
            kb.m("parentFragment");
            throw null;
        }
        AudioPlayerActivity audioPlayerActivity2 = gfVar3.i;
        kb.c(audioPlayerActivity2);
        ((MainActivity) audioPlayerActivity2).w0().setPadding(0, 0, 0, (int) getResources().getDimension(R.dimen.tab_bar_height));
    }

    @Override // sj2.a
    public final void d1() {
        d(false);
        b(false);
    }

    public final void e() {
        gf gfVar = this.b;
        if (gfVar == null) {
            kb.m("parentFragment");
            throw null;
        }
        AudioPlayerActivity audioPlayerActivity = gfVar.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        ((ProgressBar) this.a.a.findViewById(R.id.prgBtmPanelProgress)).setMax((int) audioPlayerService.e().getDuration());
    }

    public final void f() {
        ((LProgressWheel) this.a.a.findViewById(R.id.prgBtmPanelLoading)).setBarColor(this.c.H1(getContext()));
        this.a.a.setBackgroundColor(this.c.l0(getContext()));
        zp3.m(this.c.H1(getContext()), (AppCompatTextView) this.a.a.findViewById(R.id.txtBtmPanelTitle));
        zp3.m(this.c.o1(getContext()), (AppCompatTextView) this.a.a.findViewById(R.id.txtBtmPanelSubtitle));
        zp3.k(this.c.H1(getContext()), (AppCompatImageView) this.a.a.findViewById(R.id.imgBtmPanelPlayPause));
        zp3.k(this.c.H1(getContext()), (AppCompatImageView) this.a.a.findViewById(R.id.imgBtmPanelCancel));
    }

    @Override // sj2.a
    public final void g() {
        c(true);
        h();
        b(true);
    }

    public final void h() {
        Animation animationLoadAnimation;
        gf gfVar = this.b;
        if (gfVar == null) {
            kb.m("parentFragment");
            throw null;
        }
        AudioPlayerActivity audioPlayerActivity = gfVar.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        jp jpVarD = audioPlayerService.d();
        gf gfVar2 = this.b;
        if (gfVar2 == null) {
            kb.m("parentFragment");
            throw null;
        }
        AudioPlayerActivity audioPlayerActivity2 = gfVar2.i;
        kb.c(audioPlayerActivity2);
        AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
        kb.c(audioPlayerService2);
        zn znVarE = audioPlayerService2.e();
        ((AppCompatTextView) this.a.a.findViewById(R.id.txtBtmPanelTitle)).setText(znVarE.getTitle());
        ((AppCompatTextView) this.a.a.findViewById(R.id.txtBtmPanelTitle)).setImportantForAccessibility(2);
        ((AppCompatTextView) this.a.a.findViewById(R.id.txtBtmPanelSubtitle)).setText(jpVarD.getTitle());
        ((AppCompatTextView) this.a.a.findViewById(R.id.txtBtmPanelSubtitle)).setImportantForAccessibility(2);
        LinearLayout linearLayout = (LinearLayout) this.a.a.findViewById(R.id.llBtmPanelMetadata);
        StringBuilder sbA = p12.a(" عنوان :");
        sbA.append(znVarE.getTitle());
        sbA.append(jpVarD.getTitle());
        sbA.append(" بازکردن پخش کننده ");
        linearLayout.setContentDescription(sbA.toString());
        ((AppCompatTextView) this.a.a.findViewById(R.id.txtBtmPanelSubtitle)).setSelected(true);
        e();
        ((BookCoverImageView) this.a.a.findViewById(R.id.imgBtmPanelCover)).setAudioBookCover(true);
        BookCoverImageView bookCoverImageView = (BookCoverImageView) this.a.a.findViewById(R.id.imgBtmPanelCover);
        gf gfVar3 = this.b;
        if (gfVar3 == null) {
            kb.m("parentFragment");
            throw null;
        }
        bookCoverImageView.y(gfVar3.E2().f.b(jpVarD.isAudioBook(), jpVarD.getId(), jpVarD.getCoverUri()), false);
        View[] viewArr = {(AppCompatTextView) this.a.a.findViewById(R.id.txtBtmPanelTitle), (AppCompatTextView) this.a.a.findViewById(R.id.txtBtmPanelSubtitle)};
        View view = viewArr[0];
        Context context = view != null ? view.getContext() : null;
        if (context == null || (animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.fade_in)) == null) {
            return;
        }
        animationLoadAnimation.setFillAfter(true);
        for (View view2 : viewArr) {
            if (view2 != null) {
                view2.startAnimation(animationLoadAnimation);
            }
        }
    }

    public final void i() {
        gf gfVar = this.b;
        if (gfVar == null) {
            kb.m("parentFragment");
            throw null;
        }
        AudioPlayerActivity audioPlayerActivity = gfVar.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        setProgress(audioPlayerService.j());
    }

    @Override // sj2.a
    public final void l() {
        c(true);
        b(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 1;
        ((AppCompatTextView) this.a.a.findViewById(R.id.txtBtmPanelTitle)).setSelected(true);
        ((FrameLayout) this.a.a.findViewById(R.id.flBtmPanelPlayPauseContainer)).setClickable(true);
        ((FrameLayout) this.a.a.findViewById(R.id.flBtmPanelPlayPauseContainer)).setFocusable(true);
        h();
        ((AppCompatImageView) this.a.a.findViewById(R.id.imgBtmPanelCancel)).setOnClickListener(new sy(this, 12));
        ((FrameLayout) this.a.a.findViewById(R.id.flBtmPanelPlayPauseContainer)).setOnClickListener(new yy(this, 13));
        ((LinearLayout) this.a.a.findViewById(R.id.llBtmPanelMetadata)).setOnClickListener(new xy(this, 5));
        ConstraintLayout constraintLayout = this.a.a;
        kb.e(constraintLayout, "bottomPanelBinding.root");
        if (indexOfChild(constraintLayout) != -1) {
            removeView(this.a.a);
        }
        addView(this.a.a);
        gf gfVar = this.b;
        if (gfVar == null) {
            kb.m("parentFragment");
            throw null;
        }
        AudioPlayerActivity audioPlayerActivity = gfVar.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        MutableLiveData<sj2> mutableLiveData = audioPlayerService.m().f;
        gf gfVar2 = this.b;
        if (gfVar2 == null) {
            kb.m("parentFragment");
            throw null;
        }
        mutableLiveData.observe(gfVar2, new ff(this, i));
        MutableLiveData<mc> mutableLiveDataA = qk3.a();
        gf gfVar3 = this.b;
        if (gfVar3 == null) {
            kb.m("parentFragment");
            throw null;
        }
        mutableLiveDataA.observe(gfVar3, new Observer() { // from class: dh2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                eh2 eh2Var = this.a;
                mc mcVar = (mc) obj;
                int i2 = eh2.e;
                kb.f(eh2Var, "this$0");
                kb.f(mcVar, "appTheme");
                eh2Var.c = mcVar;
                eh2Var.f();
            }
        });
        f();
    }

    @Override // sj2.a
    public final void y() {
        c(true);
        b(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kb.f(context, "context");
        kb.f(attributeSet, "attrs");
        this.d = new LinkedHashMap();
        this.a = cv3.a(LayoutInflater.from(getContext()), this);
        this.c = qk3.b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kb.f(context, "context");
        kb.f(attributeSet, "attrs");
        this.d = new LinkedHashMap();
        this.a = cv3.a(LayoutInflater.from(getContext()), this);
        this.c = qk3.b();
    }
}
