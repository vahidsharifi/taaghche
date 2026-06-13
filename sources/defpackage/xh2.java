package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.viewbinding.ViewBindings;
import carbon.widget.FrameLayout;
import carbon.widget.ImageView;
import com.google.android.gms.analytics.ecommerce.Promotion;
import defpackage.fi2;
import defpackage.kf;
import ir.mservices.mybook.R;
import ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class xh2 extends qc1 {
    public static final a D = new a();
    public lp1 A;
    public mp1 B;
    public Map<Integer, View> C = new LinkedHashMap();
    public d31 z;

    public static final class a {
    }

    public static final void Z2(xh2 xh2Var, boolean z) {
        Animation animationLoadAnimation;
        if (!z) {
            lp1 lp1Var = xh2Var.A;
            kb.c(lp1Var);
            lp1Var.b.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L);
            lp1 lp1Var2 = xh2Var.A;
            kb.c(lp1Var2);
            lp1Var2.e.animate().alpha(0.1f).setDuration(100L);
            zh2 zh2Var = new zh2(xh2Var, null);
            fi0 fi0Var = ql0.a;
            m80.f(ic.b(lz1.a), null, 0, new gj0(100L, zh2Var, null), 3);
            return;
        }
        lp1 lp1Var3 = xh2Var.A;
        kb.c(lp1Var3);
        lp1Var3.b.animate().scaleX(1.4f).scaleY(1.4f).setDuration(100L);
        lp1 lp1Var4 = xh2Var.A;
        kb.c(lp1Var4);
        FrameLayout frameLayout = lp1Var4.e;
        AudioPlayerActivity audioPlayerActivity = xh2Var.i;
        kb.c(audioPlayerActivity);
        frameLayout.setBackground(ContextCompat.getDrawable(audioPlayerActivity, R.drawable.bg_driving_control_swipe_selected));
        lp1 lp1Var5 = xh2Var.A;
        kb.c(lp1Var5);
        View[] viewArr = {lp1Var5.e};
        View view = viewArr[0];
        Context context = view != null ? view.getContext() : null;
        if (context != null && (animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.fade_in_fast)) != null) {
            animationLoadAnimation.setFillAfter(true);
            for (int i = 0; i < 1; i++) {
                View view2 = viewArr[i];
                if (view2 != null) {
                    view2.startAnimation(animationLoadAnimation);
                }
            }
        }
        lp1 lp1Var6 = xh2Var.A;
        kb.c(lp1Var6);
        lp1Var6.e.animate().alpha(0.25f).setDuration(100L);
    }

    public static final void a3(xh2 xh2Var, boolean z) {
        Animation animationLoadAnimation;
        if (!z) {
            lp1 lp1Var = xh2Var.A;
            kb.c(lp1Var);
            lp1Var.c.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L);
            lp1 lp1Var2 = xh2Var.A;
            kb.c(lp1Var2);
            lp1Var2.f.animate().alpha(0.1f).setDuration(100L);
            ai2 ai2Var = new ai2(xh2Var, null);
            fi0 fi0Var = ql0.a;
            m80.f(ic.b(lz1.a), null, 0, new gj0(100L, ai2Var, null), 3);
            return;
        }
        lp1 lp1Var3 = xh2Var.A;
        kb.c(lp1Var3);
        lp1Var3.c.animate().scaleX(1.4f).scaleY(1.4f).setDuration(100L);
        lp1 lp1Var4 = xh2Var.A;
        kb.c(lp1Var4);
        FrameLayout frameLayout = lp1Var4.f;
        AudioPlayerActivity audioPlayerActivity = xh2Var.i;
        kb.c(audioPlayerActivity);
        frameLayout.setBackground(ContextCompat.getDrawable(audioPlayerActivity, R.drawable.bg_driving_control_swipe_selected));
        lp1 lp1Var5 = xh2Var.A;
        kb.c(lp1Var5);
        View[] viewArr = {lp1Var5.f};
        View view = viewArr[0];
        Context context = view != null ? view.getContext() : null;
        if (context != null && (animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.fade_in_fast)) != null) {
            animationLoadAnimation.setFillAfter(true);
            for (int i = 0; i < 1; i++) {
                View view2 = viewArr[i];
                if (view2 != null) {
                    view2.startAnimation(animationLoadAnimation);
                }
            }
        }
        lp1 lp1Var6 = xh2Var.A;
        kb.c(lp1Var6);
        lp1Var6.f.animate().alpha(0.25f).setDuration(100L);
    }

    @Override // defpackage.gf
    public final gf C2() {
        return this;
    }

    @Override // defpackage.gf
    public final String D2() {
        return "PlayerDrivingFragmentTAG";
    }

    @Override // sj2.a
    public final void M0() {
    }

    @Override // defpackage.gf
    public final void N2(fi2.a aVar) {
        kb.f(aVar, "type");
        super.N2(aVar);
        lp1 lp1Var = this.A;
        kb.c(lp1Var);
        lp1Var.d.setText(getString(R.string.driving_mode_start_reading));
    }

    @Override // defpackage.gf
    public final void O2() {
        super.O2();
        lp1 lp1Var = this.A;
        kb.c(lp1Var);
        lp1Var.d.setText(getString(R.string.driving_mode_start_reading));
    }

    @Override // defpackage.gf
    public final void P2() {
        super.P2();
        lp1 lp1Var = this.A;
        kb.c(lp1Var);
        lp1Var.d.setText(getString(R.string.driving_mode_start_reading));
    }

    @Override // defpackage.gf
    public final void R2() {
    }

    @Override // defpackage.gg1
    public final boolean T1() {
        kf.a aVar = kf.a;
        kf.b = 1;
        AudioPlayerService.a aVar2 = AudioPlayerService.G;
        if (AudioPlayerService.H) {
            lp1 lp1Var = this.A;
            kb.c(lp1Var);
            ConstraintLayout constraintLayout = lp1Var.a;
            kb.e(constraintLayout, "controlBinding.root");
            c3(constraintLayout);
            mp1 mp1Var = this.B;
            kb.c(mp1Var);
            ConstraintLayout constraintLayout2 = mp1Var.a;
            kb.e(constraintLayout2, "guideBinding.root");
            c3(constraintLayout2);
            getParentFragmentManager().popBackStack();
        } else {
            d31 d31Var = this.z;
            kb.c(d31Var);
            X2((android.widget.FrameLayout) d31Var.a.findViewById(R.id.flDrivingContentContainer), true);
            A2(false);
        }
        return true;
    }

    @Override // sj2.a
    public final void W1() {
        lp1 lp1Var = this.A;
        kb.c(lp1Var);
        lp1Var.d.setText(getString(R.string.driving_mode_stop_reading));
    }

    public final void b3(View view) {
        Animation animationLoadAnimation;
        View[] viewArr = {view};
        View view2 = viewArr[0];
        Context context = view2 != null ? view2.getContext() : null;
        if (context != null && (animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.fade_in)) != null) {
            animationLoadAnimation.setFillAfter(true);
            for (int i = 0; i < 1; i++) {
                View view3 = viewArr[i];
                if (view3 != null) {
                    view3.startAnimation(animationLoadAnimation);
                }
            }
        }
        d31 d31Var = this.z;
        kb.c(d31Var);
        ((android.widget.FrameLayout) d31Var.a.findViewById(R.id.flDrivingContentContainer)).addView(view);
    }

    public final void c3(View view) {
        Animation animationLoadAnimation;
        View[] viewArr = {view};
        View view2 = viewArr[0];
        Context context = view2 != null ? view2.getContext() : null;
        if (context != null && (animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.fade_out)) != null) {
            animationLoadAnimation.setFillAfter(true);
            for (int i = 0; i < 1; i++) {
                View view3 = viewArr[i];
                if (view3 != null) {
                    view3.startAnimation(animationLoadAnimation);
                }
            }
        }
        d31 d31Var = this.z;
        kb.c(d31Var);
        ((android.widget.FrameLayout) d31Var.a.findViewById(R.id.flDrivingContentContainer)).removeView(view);
    }

    @Override // sj2.a
    public final void d1() {
        lp1 lp1Var = this.A;
        kb.c(lp1Var);
        lp1Var.d.setText(getString(R.string.driving_mode_start_reading));
    }

    @Override // sj2.a
    public final void g() {
        lp1 lp1Var = this.A;
        kb.c(lp1Var);
        lp1Var.d.setText(getString(R.string.driving_mode_loading));
    }

    @Override // sj2.a
    public final void l() {
        lp1 lp1Var = this.A;
        kb.c(lp1Var);
        lp1Var.d.setText(getString(R.string.driving_mode_loading));
    }

    @Override // ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout.c
    public final void m1(SlidingUpPanelLayout.d dVar, SlidingUpPanelLayout.d dVar2) {
        gf gfVar;
        MutableLiveData<Boolean> mutableLiveData;
        if (dVar2 == SlidingUpPanelLayout.d.COLLAPSED) {
            AudioPlayerService.a aVar = AudioPlayerService.G;
            if (AudioPlayerService.H) {
                return;
            }
            AudioPlayerActivity audioPlayerActivity = this.i;
            kb.c(audioPlayerActivity);
            Observer<Boolean> observer = audioPlayerActivity.Q;
            if (observer != null && (gfVar = audioPlayerActivity.O) != null && (mutableLiveData = gfVar.b) != null) {
                mutableLiveData.removeObserver(observer);
            }
            if (isAdded()) {
                getParentFragmentManager().popBackStack();
            }
        }
    }

    @Override // defpackage.gf, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c12 c12Var = new c12(true);
        c12Var.setDuration(500L);
        setEnterTransition(c12Var);
        c12 c12Var2 = new c12(false);
        c12Var2.setDuration(500L);
        setReturnTransition(c12Var2);
        getArguments();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.fragment_player_driving_mode, viewGroup, false);
        int i = R.id.flDrivingContentContainer;
        if (((android.widget.FrameLayout) ViewBindings.findChildViewById(viewInflate, R.id.flDrivingContentContainer)) != null) {
            i = R.id.imgDrivingBackground;
            if (((AppCompatImageView) ViewBindings.findChildViewById(viewInflate, R.id.imgDrivingBackground)) != null) {
                i = R.id.vDrivingShade;
                View viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, R.id.vDrivingShade);
                if (viewFindChildViewById != null) {
                    this.z = new d31((android.widget.FrameLayout) viewInflate, viewFindChildViewById);
                    View viewInflate2 = getLayoutInflater().inflate(R.layout.layout_driving_mode_controls, (ViewGroup) null, false);
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate2, R.id.appCompatImageView);
                    int i2 = R.id.layoutSwipeRightArrow;
                    if (appCompatImageView == null) {
                        i2 = R.id.appCompatImageView;
                    } else if (((AppCompatImageView) ViewBindings.findChildViewById(viewInflate2, R.id.appCompatImageView2)) == null) {
                        i2 = R.id.appCompatImageView2;
                    } else if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate2, R.id.appCompatTextView)) != null) {
                        if (((AppCompatImageView) ViewBindings.findChildViewById(viewInflate2, R.id.imgDrivingControlBack)) == null) {
                            i2 = R.id.imgDrivingControlBack;
                        } else if (((AppCompatImageView) ViewBindings.findChildViewById(viewInflate2, R.id.imgDrivingControlSwipLeft)) != null) {
                            View viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate2, R.id.layoutSwipeLeftArrow);
                            if (viewFindChildViewById2 != null) {
                                View viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate2, R.id.layoutSwipeRightArrow);
                                if (viewFindChildViewById3 != null) {
                                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate2, R.id.txtDrivingControl15SecsBackward);
                                    if (appCompatTextView != null) {
                                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate2, R.id.txtDrivingControl15SecsForeward);
                                        if (appCompatTextView2 == null) {
                                            i2 = R.id.txtDrivingControl15SecsForeward;
                                        } else if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate2, R.id.txtDrivingControlGuide)) != null) {
                                            AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate2, R.id.txtDrivingControlPlayPause);
                                            if (appCompatTextView3 != null) {
                                                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate2, R.id.vDrivingControlSwipeLeft);
                                                if (frameLayout != null) {
                                                    FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(viewInflate2, R.id.vDrivingControlSwipeRight);
                                                    if (frameLayout2 != null) {
                                                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate2, R.id.vDrivingControlTap);
                                                        if (imageView != null) {
                                                            View viewFindChildViewById4 = ViewBindings.findChildViewById(viewInflate2, R.id.vDrivingControlToolbar);
                                                            if (viewFindChildViewById4 == null) {
                                                                i2 = R.id.vDrivingControlToolbar;
                                                            } else {
                                                                if (((android.widget.FrameLayout) ViewBindings.findChildViewById(viewInflate2, R.id.vDrivingControlTouchZone)) != null) {
                                                                    this.A = new lp1((ConstraintLayout) viewInflate2, appCompatTextView, appCompatTextView2, appCompatTextView3, frameLayout, frameLayout2, imageView, viewFindChildViewById4);
                                                                    View viewInflate3 = getLayoutInflater().inflate(R.layout.layout_driving_mode_guide, (ViewGroup) null, false);
                                                                    int i3 = R.id.clDrivingGuildSwipeLeftContainer;
                                                                    if (((ConstraintLayout) ViewBindings.findChildViewById(viewInflate3, R.id.clDrivingGuildSwipeLeftContainer)) != null) {
                                                                        i3 = R.id.clDrivingGuildSwipeRightContainer;
                                                                        if (((ConstraintLayout) ViewBindings.findChildViewById(viewInflate3, R.id.clDrivingGuildSwipeRightContainer)) != null) {
                                                                            i3 = R.id.clDrivingGuildTapContainer;
                                                                            if (((ConstraintLayout) ViewBindings.findChildViewById(viewInflate3, R.id.clDrivingGuildTapContainer)) != null) {
                                                                                i3 = R.id.imgDrivingGuideBack;
                                                                                if (((AppCompatImageView) ViewBindings.findChildViewById(viewInflate3, R.id.imgDrivingGuideBack)) != null) {
                                                                                    i3 = R.id.imgDrivingGuideSwipeLeft;
                                                                                    if (((AppCompatImageView) ViewBindings.findChildViewById(viewInflate3, R.id.imgDrivingGuideSwipeLeft)) != null) {
                                                                                        i3 = R.id.imgDrivingGuideSwipeRight;
                                                                                        if (((AppCompatImageView) ViewBindings.findChildViewById(viewInflate3, R.id.imgDrivingGuideSwipeRight)) != null) {
                                                                                            i3 = R.id.imgDrivingGuideTap;
                                                                                            if (((AppCompatImageView) ViewBindings.findChildViewById(viewInflate3, R.id.imgDrivingGuideTap)) != null) {
                                                                                                i3 = R.id.txtDrivingGudideTapToContinue;
                                                                                                if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate3, R.id.txtDrivingGudideTapToContinue)) != null) {
                                                                                                    i3 = R.id.txtDrivingGuideYouCan;
                                                                                                    if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate3, R.id.txtDrivingGuideYouCan)) != null) {
                                                                                                        i3 = R.id.vDrivingGuideToolbar;
                                                                                                        View viewFindChildViewById5 = ViewBindings.findChildViewById(viewInflate3, R.id.vDrivingGuideToolbar);
                                                                                                        if (viewFindChildViewById5 != null) {
                                                                                                            i3 = R.id.vDrivingGuideTouchZone;
                                                                                                            View viewFindChildViewById6 = ViewBindings.findChildViewById(viewInflate3, R.id.vDrivingGuideTouchZone);
                                                                                                            if (viewFindChildViewById6 != null) {
                                                                                                                this.B = new mp1((ConstraintLayout) viewInflate3, viewFindChildViewById5, viewFindChildViewById6);
                                                                                                                d31 d31Var = this.z;
                                                                                                                kb.c(d31Var);
                                                                                                                android.widget.FrameLayout frameLayout3 = d31Var.a;
                                                                                                                kb.e(frameLayout3, "rootBinding.root");
                                                                                                                return frameLayout3;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    throw new NullPointerException("Missing required view with ID: ".concat(viewInflate3.getResources().getResourceName(i3)));
                                                                }
                                                                i2 = R.id.vDrivingControlTouchZone;
                                                            }
                                                        } else {
                                                            i2 = R.id.vDrivingControlTap;
                                                        }
                                                    } else {
                                                        i2 = R.id.vDrivingControlSwipeRight;
                                                    }
                                                } else {
                                                    i2 = R.id.vDrivingControlSwipeLeft;
                                                }
                                            } else {
                                                i2 = R.id.txtDrivingControlPlayPause;
                                            }
                                        } else {
                                            i2 = R.id.txtDrivingControlGuide;
                                        }
                                    } else {
                                        i2 = R.id.txtDrivingControl15SecsBackward;
                                    }
                                }
                            } else {
                                i2 = R.id.layoutSwipeLeftArrow;
                            }
                        } else {
                            i2 = R.id.imgDrivingControlSwipLeft;
                        }
                    } else {
                        i2 = R.id.appCompatTextView;
                    }
                    throw new NullPointerException("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i2)));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // defpackage.gf, defpackage.ah2, androidx.fragment.app.Fragment
    public final /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        u2();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        M2(true);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        kb.f(view, Promotion.ACTION_VIEW);
        super.onViewCreated(view, bundle);
        d31 d31Var = this.z;
        kb.c(d31Var);
        AppCompatImageView appCompatImageView = (AppCompatImageView) d31Var.a.findViewById(R.id.imgDrivingBackground);
        kb.e(appCompatImageView, "rootBinding.root.imgDrivingBackground");
        L2(appCompatImageView);
        X2(null, false);
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        if (audioPlayerActivity.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getBoolean("DisplayDrivingModeGuide", false)) {
            lp1 lp1Var = this.A;
            kb.c(lp1Var);
            ConstraintLayout constraintLayout = lp1Var.a;
            kb.e(constraintLayout, "controlBinding.root");
            b3(constraintLayout);
        } else {
            mp1 mp1Var = this.B;
            kb.c(mp1Var);
            ConstraintLayout constraintLayout2 = mp1Var.a;
            kb.e(constraintLayout2, "guideBinding.root");
            b3(constraintLayout2);
            AudioPlayerActivity audioPlayerActivity2 = this.i;
            kb.c(audioPlayerActivity2);
            audioPlayerActivity2.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putBoolean("DisplayDrivingModeGuide", true).apply();
        }
        d31 d31Var2 = this.z;
        kb.c(d31Var2);
        d31Var2.a.findViewById(R.id.vDrivingShade).setVisibility(0);
        mp1 mp1Var2 = this.B;
        kb.c(mp1Var2);
        int i = 6;
        ((AppCompatImageView) mp1Var2.a.findViewById(R.id.imgDrivingGuideBack)).setOnClickListener(new uq1(this, i));
        mp1 mp1Var3 = this.B;
        kb.c(mp1Var3);
        mp1Var3.a.findViewById(R.id.vDrivingGuideTouchZone).setOnClickListener(new xo(this, 8));
        lp1 lp1Var2 = this.A;
        kb.c(lp1Var2);
        ((AppCompatImageView) lp1Var2.a.findViewById(R.id.imgDrivingControlBack)).setOnClickListener(new tq1(this, 9));
        lp1 lp1Var3 = this.A;
        kb.c(lp1Var3);
        ((AppCompatTextView) lp1Var3.a.findViewById(R.id.txtDrivingControlGuide)).setOnClickListener(new sq1(this, i));
        lp1 lp1Var4 = this.A;
        kb.c(lp1Var4);
        android.widget.FrameLayout frameLayout = (android.widget.FrameLayout) lp1Var4.a.findViewById(R.id.vDrivingControlTouchZone);
        AudioPlayerActivity audioPlayerActivity3 = this.i;
        kb.c(audioPlayerActivity3);
        frameLayout.setOnTouchListener(new yh2(this, audioPlayerActivity3));
        AudioPlayerActivity audioPlayerActivity4 = this.i;
        kb.c(audioPlayerActivity4);
        AudioPlayerService audioPlayerService = audioPlayerActivity4.M;
        kb.c(audioPlayerService);
        audioPlayerService.m().f.observe(getViewLifecycleOwner(), new gp2(this, 1));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.gf, defpackage.ah2
    public final void u2() {
        this.C.clear();
    }

    @Override // sj2.a
    public final void y() {
        lp1 lp1Var = this.A;
        kb.c(lp1Var);
        lp1Var.d.setText(getString(R.string.driving_mode_loading));
    }
}
