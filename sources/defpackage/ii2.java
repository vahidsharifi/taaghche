package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionInflater;
import androidx.viewbinding.ViewBindings;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.material.appbar.AppBarLayout;
import defpackage.fi2;
import defpackage.ii2;
import defpackage.kf;
import defpackage.vl1;
import defpackage.xi2;
import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.components.progress.CircularProgressBar;
import ir.mservices.presentation.purchase.AudioButtonView;
import ir.mservices.presentation.recyclerview.layoutmanager.BaseLinearLayoutManager;
import ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class ii2 extends rc1 implements xi2.a, fg1 {
    public static final a K = new a();
    public je0 A;
    public yi2 B;
    public e31 C;
    public wi2 D;
    public BaseLinearLayoutManager E;
    public LProgressWheel F;
    public ImageView G;
    public boolean H;
    public wh1 I;
    public Map<Integer, View> J = new LinkedHashMap();
    public ti2 z;

    public static final class a {
    }

    @Override // defpackage.gf
    public final gf C2() {
        return this;
    }

    @Override // defpackage.gf
    public final String D2() {
        return "PlayerIndexFragmentTAG";
    }

    @Override // defpackage.fg1
    public final void L1(int i) {
        je0 je0VarC3 = c3();
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        jp jpVarD = audioPlayerService.d();
        boolean zIsAdded = isAdded();
        e31 e31Var = this.C;
        kb.c(e31Var);
        je0VarC3.Q(jpVarD, zIsAdded, e31Var, E2());
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
        kb.c(audioPlayerService2);
        if (i == audioPlayerService2.e().getId()) {
            wh1 wh1Var = this.I;
            if (wh1Var != null) {
                wh1Var.c();
            }
            AudioPlayerActivity audioPlayerActivity3 = this.i;
            kb.c(audioPlayerActivity3);
            AudioPlayerService audioPlayerService3 = audioPlayerActivity3.M;
            kb.c(audioPlayerService3);
            audioPlayerService3.m().h();
        }
    }

    @Override // sj2.a
    public final void M0() {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        f3(audioPlayerService.d().getLastAudioFileIndex());
    }

    @Override // defpackage.gf
    public final void N2(fi2.a aVar) {
        kb.f(aVar, "type");
        super.N2(aVar);
        ImageView imageView = this.G;
        if (imageView == null) {
            kb.m("rvPlayPauseIcon");
            throw null;
        }
        imageView.setImageResource(R.drawable.ic_play_cl_taaghche);
        ImageView imageView2 = this.G;
        if (imageView2 == null) {
            kb.m("rvPlayPauseIcon");
            throw null;
        }
        LProgressWheel lProgressWheel = this.F;
        if (lProgressWheel != null) {
            Z2(imageView2, lProgressWheel, false);
        } else {
            kb.m("rvProgressBar");
            throw null;
        }
    }

    @Override // defpackage.gf
    public final void O2() {
        super.O2();
        ImageView imageView = this.G;
        if (imageView == null) {
            kb.m("rvPlayPauseIcon");
            throw null;
        }
        LProgressWheel lProgressWheel = this.F;
        if (lProgressWheel == null) {
            kb.m("rvProgressBar");
            throw null;
        }
        Z2(imageView, lProgressWheel, false);
        Integer numValueOf = Integer.valueOf(R.drawable.ic_pause_cl_taaghche);
        Integer numValueOf2 = Integer.valueOf(R.drawable.ic_play_cl_taaghche);
        ImageView[] imageViewArr = new ImageView[1];
        ImageView imageView2 = this.G;
        if (imageView2 == null) {
            kb.m("rvPlayPauseIcon");
            throw null;
        }
        imageViewArr[0] = imageView2;
        W2(numValueOf, numValueOf2, imageViewArr);
    }

    @Override // defpackage.gf
    public final void P2() {
        super.P2();
        ImageView imageView = this.G;
        if (imageView == null) {
            kb.m("rvPlayPauseIcon");
            throw null;
        }
        LProgressWheel lProgressWheel = this.F;
        if (lProgressWheel == null) {
            kb.m("rvProgressBar");
            throw null;
        }
        Z2(imageView, lProgressWheel, false);
        Integer numValueOf = Integer.valueOf(R.drawable.ic_pause_cl_taaghche);
        Integer numValueOf2 = Integer.valueOf(R.drawable.ic_play_cl_taaghche);
        ImageView[] imageViewArr = new ImageView[1];
        ImageView imageView2 = this.G;
        if (imageView2 == null) {
            kb.m("rvPlayPauseIcon");
            throw null;
        }
        imageViewArr[0] = imageView2;
        W2(numValueOf, numValueOf2, imageViewArr);
    }

    @Override // defpackage.gf
    public final void R2() {
        e31 e31Var = this.C;
        kb.c(e31Var);
        ((FrameLayout) e31Var.a.findViewById(R.id.flPlayerIndexRoot)).removeAllViews();
        d3();
        a3();
    }

    @Override // defpackage.gg1
    public final boolean T1() {
        kf.a aVar = kf.a;
        kf.b = 1;
        AudioPlayerService.a aVar2 = AudioPlayerService.G;
        boolean z = false;
        if (AudioPlayerService.H) {
            AudioPlayerActivity audioPlayerActivity = this.i;
            kb.c(audioPlayerActivity);
            if (audioPlayerActivity.J) {
                e31 e31Var = this.C;
                kb.c(e31Var);
                X2((FrameLayout) e31Var.a.findViewById(R.id.flPlayerIndexRoot), true);
                B2().d(true);
                A2(false);
                return true;
            }
            AudioPlayerActivity audioPlayerActivity2 = this.i;
            kb.c(audioPlayerActivity2);
            if (!audioPlayerActivity2.K) {
                jp jpVarB3 = b3();
                boolean zG2 = G2();
                AudioPlayerActivity audioPlayerActivity3 = this.i;
                kb.c(audioPlayerActivity3);
                AudioPlayerService audioPlayerService = audioPlayerActivity3.M;
                kb.c(audioPlayerService);
                boolean zIsMine = audioPlayerService.d().isMine();
                AudioPlayerActivity audioPlayerActivity4 = this.i;
                kb.c(audioPlayerActivity4);
                AudioPlayerService audioPlayerService2 = audioPlayerActivity4.M;
                kb.c(audioPlayerService2);
                jp jpVarD = audioPlayerService2.d();
                AudioPlayerActivity audioPlayerActivity5 = this.i;
                kb.c(audioPlayerActivity5);
                AudioPlayerService audioPlayerService3 = audioPlayerActivity5.M;
                kb.c(audioPlayerService3);
                boolean zJ2 = J2(jpVarD, audioPlayerService3.isRestricted());
                if ((!zG2 && jpVarB3.hasAudioFileOnLocal() && !zJ2 && !zIsMine) || (!jpVarB3.hasAudioFileOnLocal() && jpVarB3.getSampleAudioFiles().size() > 0)) {
                    z = true;
                }
                if (z) {
                    e31 e31Var2 = this.C;
                    kb.c(e31Var2);
                    BookCoverImageView bookCoverImageView = (BookCoverImageView) e31Var2.a.findViewById(R.id.imgIndexCover);
                    if (bookCoverImageView != null) {
                        bookCoverImageView.A();
                    }
                }
                getParentFragmentManager().popBackStack();
                return true;
            }
        } else if (K2()) {
            AudioPlayerActivity audioPlayerActivity6 = this.i;
            kb.c(audioPlayerActivity6);
            if (audioPlayerActivity6.J) {
                eh2 eh2VarB2 = B2();
                eh2VarB2.removeView(eh2VarB2.a.a);
                wi2 wi2Var = this.D;
                if (wi2Var == null) {
                    kb.m("indexRvAdapter");
                    throw null;
                }
                wi2Var.h = -1;
            }
            e31 e31Var3 = this.C;
            kb.c(e31Var3);
            X2((FrameLayout) e31Var3.a.findViewById(R.id.flPlayerIndexRoot), true);
            A2(false);
            return true;
        }
        return false;
    }

    @Override // xi2.a
    public final void V0(ImageView imageView) {
        Q2(Integer.valueOf(R.drawable.ic_pause_cl_taaghche), Integer.valueOf(R.drawable.ic_play_cl_taaghche), "control", imageView);
    }

    @Override // sj2.a
    public final void W1() {
        ImageView imageView = this.G;
        if (imageView == null) {
            kb.m("rvPlayPauseIcon");
            throw null;
        }
        LProgressWheel lProgressWheel = this.F;
        if (lProgressWheel == null) {
            kb.m("rvProgressBar");
            throw null;
        }
        Z2(imageView, lProgressWheel, false);
        Integer numValueOf = Integer.valueOf(R.drawable.ic_pause_cl_taaghche);
        Integer numValueOf2 = Integer.valueOf(R.drawable.ic_play_cl_taaghche);
        ImageView[] imageViewArr = new ImageView[1];
        ImageView imageView2 = this.G;
        if (imageView2 == null) {
            kb.m("rvPlayPauseIcon");
            throw null;
        }
        imageViewArr[0] = imageView2;
        W2(numValueOf, numValueOf2, imageViewArr);
    }

    public final void Z2(View view, LProgressWheel lProgressWheel, boolean z) {
        if (z) {
            lProgressWheel.setVisibility(0);
            view.setVisibility(8);
        } else {
            lProgressWheel.setVisibility(8);
            view.setVisibility(0);
        }
    }

    public final void a3() {
        AudioButtonView audioButtonView;
        yi2 yi2Var = this.B;
        if (yi2Var == null) {
            kb.m("themeSync");
            throw null;
        }
        e31 e31Var = this.C;
        kb.c(e31Var);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kb.e(fragmentActivityRequireActivity, "requireActivity()");
        jp jpVarB3 = b3();
        boolean zG2 = G2();
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        boolean zIsMine = audioPlayerService.d().isMine();
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
        kb.c(audioPlayerService2);
        jp jpVarD = audioPlayerService2.d();
        AudioPlayerActivity audioPlayerActivity3 = this.i;
        kb.c(audioPlayerActivity3);
        AudioPlayerService audioPlayerService3 = audioPlayerActivity3.M;
        kb.c(audioPlayerService3);
        boolean z = !(zG2 || !jpVarB3.hasAudioFileOnLocal() || J2(jpVarD, audioPlayerService3.isRestricted()) || zIsMine) || (!jpVarB3.hasAudioFileOnLocal() && jpVarB3.getSampleAudioFiles().size() > 0);
        yi2Var.c(e31Var, fragmentActivityRequireActivity, z);
        View root = yi2Var.b().getRoot();
        qk3.j(fragmentActivityRequireActivity, yi2Var.a().l0(root.getContext()));
        Context context = root.getContext();
        kb.e(context, "context");
        if (zp3.g(context)) {
            View viewFindViewById = root.findViewById(R.id.layoutMetadataContainer);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(yi2Var.a().w1(root.getContext()));
            }
        } else {
            Toolbar toolbar = (Toolbar) root.findViewById(R.id.tbPlayerIndexToolbar);
            if (toolbar != null) {
                toolbar.setBackgroundColor(yi2Var.a().w1(root.getContext()));
            }
            root.setBackgroundColor(yi2Var.a().w1(root.getContext()));
        }
        if (((AppCompatImageView) root.findViewById(R.id.imgIndexBack)) != null) {
            zp3.k(yi2Var.a().H1(root.getContext()), (AppCompatImageView) root.findViewById(R.id.imgIndexBack));
        }
        if (((AppCompatTextView) root.findViewById(R.id.txtIndexBookTitle)) != null) {
            zp3.m(yi2Var.a().H1(root.getContext()), (AppCompatTextView) root.findViewById(R.id.txtIndexBookTitle));
        }
        if (yi2Var.e) {
            Context context2 = root.getContext();
            kb.e(context2, "context");
            if (zp3.g(context2)) {
                View viewFindViewById2 = root.findViewById(R.id.vIndexSampleLineTop);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setBackgroundColor(yi2Var.a().r1(root.getContext()));
                }
                View viewFindViewById3 = root.findViewById(R.id.vIndexSampleLineBottom);
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setBackgroundColor(yi2Var.a().r1(root.getContext()));
                }
            } else {
                View viewFindViewById4 = root.findViewById(R.id.viewSeparator);
                if (viewFindViewById4 != null) {
                    viewFindViewById4.setBackgroundColor(yi2Var.a().r1(root.getContext()));
                }
            }
        } else {
            Context context3 = root.getContext();
            kb.e(context3, "context");
            if (zp3.g(context3)) {
                View viewFindViewById5 = root.findViewById(R.id.vIndexLineTop);
                if (viewFindViewById5 != null) {
                    viewFindViewById5.setBackgroundColor(yi2Var.a().r1(root.getContext()));
                }
                View viewFindViewById6 = root.findViewById(R.id.vIndexLineBottom);
                if (viewFindViewById6 != null) {
                    viewFindViewById6.setBackgroundColor(yi2Var.a().r1(root.getContext()));
                }
            } else {
                View viewFindViewById7 = root.findViewById(R.id.vSepratorBottom);
                if (viewFindViewById7 != null) {
                    viewFindViewById7.setBackgroundColor(yi2Var.a().r1(root.getContext()));
                }
            }
        }
        View root2 = yi2Var.b().getRoot();
        zp3.m(yi2Var.a().o1(root2.getContext()), (AppCompatTextView) root2.findViewById(R.id.txtAuthorNames), (AppCompatTextView) root2.findViewById(R.id.txtNarratorNames));
        if (yi2Var.e) {
            zp3.m(yi2Var.a().o1(root2.getContext()), (AppCompatTextView) root2.findViewById(R.id.txtIndexDownloadSizeSample), (AppCompatTextView) root2.findViewById(R.id.txtIndexTotalDurationSample));
            zp3.m(yi2Var.a().o1(root2.getContext()), (AppCompatTextView) root2.findViewById(R.id.txtIndexSampleSeparator));
        } else {
            zp3.m(yi2Var.a().Y(root2.getContext()), (AppCompatTextView) root2.findViewById(R.id.txtDownloadAll), (AppCompatTextView) root2.findViewById(R.id.txtIndexSeparator), (AppCompatTextView) root2.findViewById(R.id.txtIndexDownloadSize));
            zp3.m(yi2Var.a().o1(root2.getContext()), (AppCompatTextView) root2.findViewById(R.id.txtIndexTotalDuration), (AppCompatTextView) root2.findViewById(R.id.txtIndexRemainingDuration));
        }
        View root3 = yi2Var.b().getRoot();
        int iV = yi2Var.a().v(root3.getContext());
        ImageView[] imageViewArr = {(AppCompatImageView) root3.findViewById(R.id.imgAuthorsIcon), (AppCompatImageView) root3.findViewById(R.id.imgNarratorsIcon), (AppCompatImageView) root3.findViewById(R.id.imgRemainingTimeIcon)};
        for (int i = 0; i < 3; i++) {
            ImageView imageView = imageViewArr[i];
            if (imageView != null) {
                imageView.setColorFilter(iV);
            }
        }
        if (!yi2Var.e) {
            int iY = yi2Var.a().Y(root3.getContext());
            ImageView[] imageViewArr2 = {(AppCompatImageView) root3.findViewById(R.id.imgIndexDownloadAll)};
            for (int i2 = 0; i2 < 1; i2++) {
                ImageView imageView2 = imageViewArr2[i2];
                if (imageView2 != null) {
                    imageView2.setColorFilter(iY);
                }
            }
            int iV2 = yi2Var.a().v(root3.getContext());
            ImageView[] imageViewArr3 = {(AppCompatImageView) root3.findViewById(R.id.imgAudioBook)};
            for (int i3 = 0; i3 < 1; i3++) {
                ImageView imageView3 = imageViewArr3[i3];
                if (imageView3 != null) {
                    imageView3.setColorFilter(iV2);
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 21) {
            View root4 = yi2Var.b().getRoot();
            if (yi2Var.e && (audioButtonView = (AudioButtonView) root4.findViewById(R.id.btnIndexBuyFullVersion)) != null) {
                audioButtonView.setBackground(yi2Var.a().P(root4.getContext()));
            }
            AppCompatImageView appCompatImageView = (AppCompatImageView) root4.findViewById(R.id.imgIndexBack);
            if (appCompatImageView != null) {
                appCompatImageView.setBackground(yi2Var.a().P(root4.getContext()));
            }
        }
        if (!z) {
            View root5 = yi2Var.b().getRoot();
            CircularProgressBar circularProgressBar = (CircularProgressBar) root5.findViewById(R.id.prgIndexDownloadProgress);
            if (circularProgressBar != null) {
                circularProgressBar.setBackgroundProgressBarColor(yi2Var.a().o1(root5.getContext()));
            }
            CircularProgressBar circularProgressBar2 = (CircularProgressBar) root5.findViewById(R.id.prgIndexDownloadProgress);
            if (circularProgressBar2 != null) {
                circularProgressBar2.setProgressBarColor(yi2Var.a().u(root5.getContext()));
            }
            int iU = yi2Var.a().u(root5.getContext());
            TextView[] textViewArr = {(AppCompatTextView) root5.findViewById(R.id.txtIndexSeparator), (AppCompatTextView) root5.findViewById(R.id.txtIndexDownloadSize)};
            for (int i4 = 0; i4 < 2; i4++) {
                TextView textView = textViewArr[i4];
                if (textView != null) {
                    textView.setTextColor(iU);
                }
            }
            int iU2 = yi2Var.a().u(root5.getContext());
            ImageView[] imageViewArr4 = {(AppCompatImageView) root5.findViewById(R.id.imgIndexProgressCross)};
            for (int i5 = 0; i5 < 1; i5++) {
                ImageView imageView4 = imageViewArr4[i5];
                if (imageView4 != null) {
                    imageView4.setColorFilter(iU2);
                }
            }
            View root6 = yi2Var.b().getRoot();
            CircularProgressBar circularProgressBar3 = (CircularProgressBar) root6.findViewById(R.id.prgIndexDownloadProgress);
            if (circularProgressBar3 != null) {
                circularProgressBar3.setBackgroundProgressBarColor(yi2Var.a().o1(root6.getContext()));
            }
            CircularProgressBar circularProgressBar4 = (CircularProgressBar) root6.findViewById(R.id.prgIndexDownloadProgress);
            if (circularProgressBar4 != null) {
                circularProgressBar4.setProgressBarColor(yi2Var.a().Y(root6.getContext()));
            }
            int iY2 = yi2Var.a().Y(root6.getContext());
            TextView[] textViewArr2 = {(AppCompatTextView) root6.findViewById(R.id.txtIndexSeparator), (AppCompatTextView) root6.findViewById(R.id.txtIndexDownloadSize)};
            for (int i6 = 0; i6 < 2; i6++) {
                TextView textView2 = textViewArr2[i6];
                if (textView2 != null) {
                    textView2.setTextColor(iY2);
                }
            }
            int iY3 = yi2Var.a().Y(root6.getContext());
            ImageView[] imageViewArr5 = {(AppCompatImageView) root6.findViewById(R.id.imgIndexProgressCross)};
            for (int i7 = 0; i7 < 1; i7++) {
                ImageView imageView5 = imageViewArr5[i7];
                if (imageView5 != null) {
                    imageView5.setColorFilter(iY3);
                }
            }
        }
        M2(false);
        e31 e31Var2 = this.C;
        kb.c(e31Var2);
        BookCoverImageView bookCoverImageView = (BookCoverImageView) e31Var2.a.findViewById(R.id.imgIndexCover);
        if (bookCoverImageView != null) {
            bookCoverImageView.setAudioBookCover(true);
        }
        qi2 qi2Var = new qi2(this, null);
        fi0 fi0Var = ql0.a;
        jz1 jz1Var = lz1.a;
        m80.f(ic.b(jz1Var), null, 0, new gj0(50L, qi2Var, null), 3);
        ArrayList<String> arrayList = (ArrayList) b50.g(b3()).get(1);
        ArrayList<String> arrayList2 = (ArrayList) b50.g(b3()).get(4);
        String strD = "";
        if (arrayList != null) {
            String strD2 = "";
            for (String str : arrayList) {
                strD2 = !kb.a(j50.z(arrayList), str) ? ze.d(strD2, str, " | ") : th3.a(strD2, str);
            }
            e31 e31Var3 = this.C;
            kb.c(e31Var3);
            ((AppCompatTextView) e31Var3.a.findViewById(R.id.txtAuthorNames)).setText(strD2);
        } else {
            e31 e31Var4 = this.C;
            kb.c(e31Var4);
            ((AppCompatTextView) e31Var4.a.findViewById(R.id.txtAuthorNames)).setText("...");
        }
        if (arrayList2 != null) {
            for (String str2 : arrayList2) {
                strD = !kb.a(j50.z(arrayList2), str2) ? ze.d(strD, str2, " | ") : th3.a(strD, str2);
            }
            e31 e31Var5 = this.C;
            kb.c(e31Var5);
            ((AppCompatTextView) e31Var5.a.findViewById(R.id.txtNarratorNames)).setText(strD);
        } else {
            e31 e31Var6 = this.C;
            kb.c(e31Var6);
            ((AppCompatTextView) e31Var6.a.findViewById(R.id.txtNarratorNames)).setText("...");
        }
        AudioPlayerActivity audioPlayerActivity4 = this.i;
        kb.c(audioPlayerActivity4);
        if (audioPlayerActivity4.getResources().getConfiguration().orientation != 2) {
            ti2 ti2Var = this.z;
            if (ti2Var == null) {
                kb.m("headerTranslation");
                throw null;
            }
            e31 e31Var7 = this.C;
            kb.c(e31Var7);
            ti2Var.a = e31Var7;
            Context context4 = e31Var7.a.getContext();
            kb.e(context4, "binding.root.context");
            ti2Var.b = context4;
            ti2Var.c = context4.getResources().getDimension(R.dimen.default_expanded_image_size);
            Context context5 = ti2Var.b;
            if (context5 == null) {
                kb.m("context");
                throw null;
            }
            ti2Var.d = context5.getResources().getDimension(R.dimen.default_collapsed_image_size);
            AppBarLayout appBarLayout = (AppBarLayout) e31Var7.a.findViewById(R.id.indexAppBarLayout);
            if (appBarLayout != null) {
                appBarLayout.a(ti2Var);
            }
            AppBarLayout appBarLayout2 = (AppBarLayout) e31Var7.a.findViewById(R.id.indexAppBarLayout);
            ViewGroup.LayoutParams layoutParams = appBarLayout2 != null ? appBarLayout2.getLayoutParams() : null;
            kb.d(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
            if (layoutParams2.getBehavior() == null) {
                layoutParams2.setBehavior(new AppBarLayout.Behavior());
            }
            CoordinatorLayout.Behavior behavior = layoutParams2.getBehavior();
            kb.d(behavior, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.Behavior");
            ((AppBarLayout.Behavior) behavior).q = new si2();
        }
        X2(null, false);
        e31 e31Var8 = this.C;
        kb.c(e31Var8);
        AppCompatTextView appCompatTextView = (AppCompatTextView) e31Var8.a.findViewById(R.id.txtIndexBookTitle);
        if (appCompatTextView != null) {
            appCompatTextView.setText(b3().getTitle());
        }
        jp jpVarB32 = b3();
        boolean zG22 = G2();
        AudioPlayerActivity audioPlayerActivity5 = this.i;
        kb.c(audioPlayerActivity5);
        AudioPlayerService audioPlayerService4 = audioPlayerActivity5.M;
        kb.c(audioPlayerService4);
        boolean zIsMine2 = audioPlayerService4.d().isMine();
        AudioPlayerActivity audioPlayerActivity6 = this.i;
        kb.c(audioPlayerActivity6);
        AudioPlayerService audioPlayerService5 = audioPlayerActivity6.M;
        kb.c(audioPlayerService5);
        jp jpVarD2 = audioPlayerService5.d();
        AudioPlayerActivity audioPlayerActivity7 = this.i;
        kb.c(audioPlayerActivity7);
        AudioPlayerService audioPlayerService6 = audioPlayerActivity7.M;
        kb.c(audioPlayerService6);
        if (b50.h(jpVarB32, zG22, zIsMine2, J2(jpVarD2, audioPlayerService6.isRestricted()))) {
            e31 e31Var9 = this.C;
            kb.c(e31Var9);
            BookCoverImageView bookCoverImageView2 = (BookCoverImageView) e31Var9.a.findViewById(R.id.imgIndexCover);
            if (bookCoverImageView2 != null) {
                bookCoverImageView2.C();
            }
            e31 e31Var10 = this.C;
            kb.c(e31Var10);
            BookCoverImageView bookCoverImageView3 = (BookCoverImageView) e31Var10.a.findViewById(R.id.imgIndexCover);
            if (bookCoverImageView3 != null) {
                bookCoverImageView3.l0 = qk2.c(80.0f, getActivity());
            }
            e31 e31Var11 = this.C;
            kb.c(e31Var11);
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) e31Var11.a.findViewById(R.id.txtIndexTotalDurationSample);
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText(t81.k(b3().getTotalDuration(false)));
            }
            e31 e31Var12 = this.C;
            kb.c(e31Var12);
            AppCompatTextView appCompatTextView3 = (AppCompatTextView) e31Var12.a.findViewById(R.id.txtIndexDownloadSizeSample);
            if (appCompatTextView3 != null) {
                double totalSize = b3().getTotalSize() / ((long) 1024);
                Double.isNaN(totalSize);
                Double.isNaN(totalSize);
                Double.isNaN(totalSize);
                Double.isNaN(totalSize);
                String str3 = String.format("%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(totalSize / 1024.0d)}, 1));
                kb.e(str3, "format(format, *args)");
                appCompatTextView3.setText(str3);
            }
            jp jpVarB33 = b3();
            e31 e31Var13 = this.C;
            kb.c(e31Var13);
            AudioButtonView audioButtonView2 = (AudioButtonView) e31Var13.a.findViewById(R.id.btnIndexBuyFullVersion);
            kb.e(audioButtonView2, "binding.root.btnIndexBuyFullVersion");
            mc mcVar = this.k;
            AudioPlayerActivity audioPlayerActivity8 = this.i;
            kb.c(audioPlayerActivity8);
            H2(jpVarB33, audioButtonView2, mcVar.Y(audioPlayerActivity8));
        } else {
            e31 e31Var14 = this.C;
            kb.c(e31Var14);
            BookCoverImageView bookCoverImageView4 = (BookCoverImageView) e31Var14.a.findViewById(R.id.imgIndexCover);
            if (bookCoverImageView4 != null) {
                bookCoverImageView4.A();
            }
            e31 e31Var15 = this.C;
            kb.c(e31Var15);
            AppCompatTextView appCompatTextView4 = (AppCompatTextView) e31Var15.a.findViewById(R.id.txtIndexTotalDuration);
            if (appCompatTextView4 != null) {
                appCompatTextView4.setText(t81.k(b3().getTotalDuration(false)));
            }
            e31 e31Var16 = this.C;
            kb.c(e31Var16);
            AppCompatTextView appCompatTextView5 = (AppCompatTextView) e31Var16.a.findViewById(R.id.txtIndexRemainingDuration);
            if (appCompatTextView5 != null) {
                appCompatTextView5.setSelected(true);
            }
            h3();
            e31 e31Var17 = this.C;
            kb.c(e31Var17);
            AppCompatTextView appCompatTextView6 = (AppCompatTextView) e31Var17.a.findViewById(R.id.txtIndexDownloadSize);
            if (appCompatTextView6 != null) {
                double totalSize2 = b3().getTotalSize() / ((long) 1024);
                Double.isNaN(totalSize2);
                Double.isNaN(totalSize2);
                Double.isNaN(totalSize2);
                Double.isNaN(totalSize2);
                String str4 = String.format("%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(totalSize2 / 1024.0d)}, 1));
                kb.e(str4, "format(format, *args)");
                appCompatTextView6.setText(str4);
            }
            je0 je0VarC3 = c3();
            AudioPlayerActivity audioPlayerActivity9 = this.i;
            kb.c(audioPlayerActivity9);
            AudioPlayerService audioPlayerService7 = audioPlayerActivity9.M;
            kb.c(audioPlayerService7);
            jp jpVarD3 = audioPlayerService7.d();
            boolean zIsAdded = isAdded();
            e31 e31Var18 = this.C;
            kb.c(e31Var18);
            je0VarC3.Q(jpVarD3, zIsAdded, e31Var18, E2());
        }
        e31 e31Var19 = this.C;
        kb.c(e31Var19);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) e31Var19.a.findViewById(R.id.imgIndexBack);
        if (appCompatImageView2 != null) {
            appCompatImageView2.setOnClickListener(new jm3(this, 10));
        }
        e31 e31Var20 = this.C;
        kb.c(e31Var20);
        View viewFindViewById8 = e31Var20.a.findViewById(R.id.layoutIndexMetadataContainer);
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(new im3(this, 8));
        }
        e31 e31Var21 = this.C;
        kb.c(e31Var21);
        BookCoverImageView bookCoverImageView5 = (BookCoverImageView) e31Var21.a.findViewById(R.id.imgIndexCover);
        if (bookCoverImageView5 != null) {
            bookCoverImageView5.setOnClickListener(new hm3(this, 7));
        }
        e31 e31Var22 = this.C;
        kb.c(e31Var22);
        LinearLayout linearLayout = (LinearLayout) e31Var22.a.findViewById(R.id.llDownloadAll);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new hw0(this, 3));
        }
        ArrayList arrayListF = b50.f(b3());
        if (arrayListF.size() > 0) {
            AudioPlayerActivity audioPlayerActivity10 = this.i;
            kb.c(audioPlayerActivity10);
            AudioPlayerService audioPlayerService8 = audioPlayerActivity10.M;
            kb.c(audioPlayerService8);
            jp jpVarD4 = audioPlayerService8.d();
            AudioPlayerFragmentViewModel audioPlayerFragmentViewModelE2 = E2();
            jp jpVarB34 = b3();
            boolean zG23 = G2();
            AudioPlayerActivity audioPlayerActivity11 = this.i;
            kb.c(audioPlayerActivity11);
            AudioPlayerService audioPlayerService9 = audioPlayerActivity11.M;
            kb.c(audioPlayerService9);
            boolean zIsMine3 = audioPlayerService9.d().isMine();
            AudioPlayerActivity audioPlayerActivity12 = this.i;
            kb.c(audioPlayerActivity12);
            AudioPlayerService audioPlayerService10 = audioPlayerActivity12.M;
            kb.c(audioPlayerService10);
            jp jpVarD5 = audioPlayerService10.d();
            AudioPlayerActivity audioPlayerActivity13 = this.i;
            kb.c(audioPlayerActivity13);
            AudioPlayerService audioPlayerService11 = audioPlayerActivity13.M;
            kb.c(audioPlayerService11);
            this.D = new wi2(this, this, jpVarD4, audioPlayerFragmentViewModelE2, b50.h(jpVarB34, zG23, zIsMine3, J2(jpVarD5, audioPlayerService11.isRestricted())));
            AudioPlayerActivity audioPlayerActivity14 = this.i;
            kb.c(audioPlayerActivity14);
            AudioPlayerService audioPlayerService12 = audioPlayerActivity14.M;
            kb.c(audioPlayerService12);
            if (!audioPlayerService12.s(b3())) {
                AudioPlayerActivity audioPlayerActivity15 = this.i;
                kb.c(audioPlayerActivity15);
                if (audioPlayerActivity15.J) {
                    AudioPlayerService.a aVar = AudioPlayerService.G;
                    if (AudioPlayerService.H) {
                        wi2 wi2Var = this.D;
                        if (wi2Var == null) {
                            kb.m("indexRvAdapter");
                            throw null;
                        }
                        AudioPlayerActivity audioPlayerActivity16 = this.i;
                        kb.c(audioPlayerActivity16);
                        AudioPlayerService audioPlayerService13 = audioPlayerActivity16.M;
                        kb.c(audioPlayerService13);
                        wi2Var.h = audioPlayerService13.h();
                    }
                } else {
                    wi2 wi2Var2 = this.D;
                    if (wi2Var2 == null) {
                        kb.m("indexRvAdapter");
                        throw null;
                    }
                    AudioPlayerActivity audioPlayerActivity17 = this.i;
                    kb.c(audioPlayerActivity17);
                    AudioPlayerService audioPlayerService14 = audioPlayerActivity17.M;
                    kb.c(audioPlayerService14);
                    wi2Var2.h = audioPlayerService14.h();
                }
            }
            AudioPlayerActivity audioPlayerActivity18 = this.i;
            kb.c(audioPlayerActivity18);
            BaseLinearLayoutManager baseLinearLayoutManager = new BaseLinearLayoutManager(audioPlayerActivity18, 1, false, true);
            this.E = baseLinearLayoutManager;
            e31 e31Var23 = this.C;
            kb.c(e31Var23);
            RecyclerView recyclerView = (RecyclerView) e31Var23.a.findViewById(R.id.rvPlayerIndex);
            kb.e(recyclerView, "binding.root.rvPlayerIndex");
            wi2 wi2Var3 = this.D;
            if (wi2Var3 == null) {
                kb.m("indexRvAdapter");
                throw null;
            }
            recyclerView.setLayoutManager(baseLinearLayoutManager);
            recyclerView.setItemViewCacheSize(30);
            recyclerView.setHasFixedSize(true);
            recyclerView.setAdapter(wi2Var3);
            wi2 wi2Var4 = this.D;
            if (wi2Var4 == null) {
                kb.m("indexRvAdapter");
                throw null;
            }
            wi2Var4.p(arrayListF);
            e31 e31Var24 = this.C;
            kb.c(e31Var24);
            RecyclerView.ItemAnimator itemAnimator = ((RecyclerView) e31Var24.a.findViewById(R.id.rvPlayerIndex)).getItemAnimator();
            kb.d(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
            jp jpVarB35 = b3();
            boolean zG24 = G2();
            AudioPlayerActivity audioPlayerActivity19 = this.i;
            kb.c(audioPlayerActivity19);
            AudioPlayerService audioPlayerService15 = audioPlayerActivity19.M;
            kb.c(audioPlayerService15);
            boolean zIsMine4 = audioPlayerService15.d().isMine();
            AudioPlayerActivity audioPlayerActivity20 = this.i;
            kb.c(audioPlayerActivity20);
            AudioPlayerService audioPlayerService16 = audioPlayerActivity20.M;
            kb.c(audioPlayerService16);
            jp jpVarD6 = audioPlayerService16.d();
            AudioPlayerActivity audioPlayerActivity21 = this.i;
            kb.c(audioPlayerActivity21);
            AudioPlayerService audioPlayerService17 = audioPlayerActivity21.M;
            kb.c(audioPlayerService17);
            if (!b50.h(jpVarB35, zG24, zIsMine4, J2(jpVarD6, audioPlayerService17.isRestricted()))) {
                ys2 ys2Var = new ys2();
                m80.f(ic.b(jz1Var), null, 0, new gj0(10L, new ji2(ys2Var, this, null), null), 3);
                e31 e31Var25 = this.C;
                kb.c(e31Var25);
                ((RecyclerView) e31Var25.a.findViewById(R.id.rvPlayerIndex)).addOnScrollListener(new ki2(ys2Var, this));
            }
        }
        this.H = true;
    }

    public final jp b3() {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        if (!audioPlayerActivity.J) {
            AudioPlayerActivity audioPlayerActivity2 = this.i;
            kb.c(audioPlayerActivity2);
            AudioPlayerService audioPlayerService = audioPlayerActivity2.M;
            kb.c(audioPlayerService);
            return audioPlayerService.d();
        }
        jp jpVar = this.e;
        if (jpVar != null) {
            return jpVar;
        }
        AudioPlayerActivity audioPlayerActivity3 = this.i;
        kb.c(audioPlayerActivity3);
        AudioPlayerService audioPlayerService2 = audioPlayerActivity3.M;
        kb.c(audioPlayerService2);
        return audioPlayerService2.d();
    }

    public final je0 c3() {
        je0 je0Var = this.A;
        if (je0Var != null) {
            return je0Var;
        }
        kb.m("downloadViewHelper");
        throw null;
    }

    @Override // sj2.a
    public final void d1() {
        ImageView imageView = this.G;
        if (imageView == null) {
            kb.m("rvPlayPauseIcon");
            throw null;
        }
        LProgressWheel lProgressWheel = this.F;
        if (lProgressWheel == null) {
            kb.m("rvProgressBar");
            throw null;
        }
        Z2(imageView, lProgressWheel, false);
        Integer numValueOf = Integer.valueOf(R.drawable.ic_pause_cl_taaghche);
        Integer numValueOf2 = Integer.valueOf(R.drawable.ic_play_cl_taaghche);
        ImageView[] imageViewArr = new ImageView[1];
        ImageView imageView2 = this.G;
        if (imageView2 == null) {
            kb.m("rvPlayPauseIcon");
            throw null;
        }
        imageViewArr[0] = imageView2;
        W2(numValueOf, numValueOf2, imageViewArr);
    }

    public final void d3() {
        jp jpVarB3 = b3();
        boolean zG2 = G2();
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        boolean zIsMine = audioPlayerService.d().isMine();
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
        kb.c(audioPlayerService2);
        jp jpVarD = audioPlayerService2.d();
        AudioPlayerActivity audioPlayerActivity3 = this.i;
        kb.c(audioPlayerActivity3);
        AudioPlayerService audioPlayerService3 = audioPlayerActivity3.M;
        kb.c(audioPlayerService3);
        boolean z = !(zG2 || !jpVarB3.hasAudioFileOnLocal() || J2(jpVarD, audioPlayerService3.isRestricted()) || zIsMine) || (!jpVarB3.hasAudioFileOnLocal() && jpVarB3.getSampleAudioFiles().size() > 0);
        int i = R.id.indexAppBarLayout;
        if (z) {
            e31 e31Var = this.C;
            kb.c(e31Var);
            FrameLayout frameLayout = (FrameLayout) e31Var.a.findViewById(R.id.flPlayerIndexRoot);
            View viewInflate = getLayoutInflater().inflate(R.layout.layout_player_index_sample, (ViewGroup) null, false);
            if (((AppBarLayout) ViewBindings.findChildViewById(viewInflate, R.id.indexAppBarLayout)) != null) {
                View viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, R.id.layoutBtmBuyFullVersion);
                if (viewFindChildViewById != null) {
                    vp1.a(viewFindChildViewById);
                }
                View viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, R.id.layoutIndexAppbar);
                if (viewFindChildViewById2 != null) {
                    up1.a(viewFindChildViewById2);
                }
                View viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, R.id.layoutIndexCoverContainer);
                if (viewFindChildViewById3 != null) {
                    yp1.a(viewFindChildViewById3);
                }
                View viewFindChildViewById4 = ViewBindings.findChildViewById(viewInflate, R.id.layoutIndexMetadataContainer);
                if (viewFindChildViewById4 != null) {
                    tp1.a(viewFindChildViewById4);
                }
                View viewFindChildViewById5 = ViewBindings.findChildViewById(viewInflate, R.id.layoutMetadataContainer);
                if (viewFindChildViewById5 != null) {
                    yp1.a(viewFindChildViewById5);
                }
                if (((RecyclerView) ViewBindings.findChildViewById(viewInflate, R.id.rvPlayerIndex)) != null) {
                    ViewBindings.findChildViewById(viewInflate, R.id.viewSeparator);
                    frameLayout.addView(viewInflate);
                } else {
                    i = R.id.rvPlayerIndex;
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        }
        View viewInflate2 = getLayoutInflater().inflate(R.layout.layout_player_index, (ViewGroup) null, false);
        if (((AppBarLayout) ViewBindings.findChildViewById(viewInflate2, R.id.indexAppBarLayout)) != null) {
            View viewFindChildViewById6 = ViewBindings.findChildViewById(viewInflate2, R.id.layoutBtmBuyFullVersion);
            if (viewFindChildViewById6 != null) {
                wp1.a(viewFindChildViewById6);
            }
            View viewFindChildViewById7 = ViewBindings.findChildViewById(viewInflate2, R.id.layoutIndexAppbar);
            if (viewFindChildViewById7 != null) {
                up1.a(viewFindChildViewById7);
            }
            View viewFindChildViewById8 = ViewBindings.findChildViewById(viewInflate2, R.id.layoutIndexMetadataContainer);
            if (viewFindChildViewById8 != null) {
                sp1.a(viewFindChildViewById8);
            }
            View viewFindChildViewById9 = ViewBindings.findChildViewById(viewInflate2, R.id.layoutMetadataContainer);
            if (viewFindChildViewById9 != null) {
                View viewFindChildViewById10 = ViewBindings.findChildViewById(viewFindChildViewById9, R.id.layoutBtmBuyFullVersion);
                if (viewFindChildViewById10 != null) {
                    wp1.a(viewFindChildViewById10);
                }
                View viewFindChildViewById11 = ViewBindings.findChildViewById(viewFindChildViewById9, R.id.layoutIndexMetadataContainer);
                if (viewFindChildViewById11 != null) {
                    sp1.a(viewFindChildViewById11);
                }
                ViewBindings.findChildViewById(viewFindChildViewById9, R.id.vIndexLineBottom);
                ViewBindings.findChildViewById(viewFindChildViewById9, R.id.vIndexLineTop);
            }
            if (((RecyclerView) ViewBindings.findChildViewById(viewInflate2, R.id.rvPlayerIndex)) != null) {
                ViewBindings.findChildViewById(viewInflate2, R.id.vSepratorBottom);
                AudioPlayerActivity audioPlayerActivity4 = this.i;
                kb.c(audioPlayerActivity4);
                AudioPlayerService audioPlayerService4 = audioPlayerActivity4.M;
                kb.c(audioPlayerService4);
                wh1 wh1Var = new wh1(this, audioPlayerService4.e());
                AudioPlayerActivity audioPlayerActivity5 = this.i;
                kb.c(audioPlayerActivity5);
                if (audioPlayerActivity5.getResources().getConfiguration().orientation != 2) {
                    CoordinatorLayout.LayoutParams layoutParams = new CoordinatorLayout.LayoutParams(-1, -2);
                    layoutParams.gravity = 80;
                    wh1Var.setLayoutParams(layoutParams);
                } else {
                    ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(0, -2);
                    layoutParams2.bottomToBottom = 0;
                    layoutParams2.leftToLeft = R.id.rvPlayerIndex;
                    layoutParams2.rightToRight = R.id.rvPlayerIndex;
                    wh1Var.setLayoutParams(layoutParams2);
                }
                this.I = wh1Var;
                kb.d(viewInflate2, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) viewInflate2).addView(this.I);
                e31 e31Var2 = this.C;
                kb.c(e31Var2);
                ((FrameLayout) e31Var2.a.findViewById(R.id.flPlayerIndexRoot)).addView(viewInflate2);
            } else {
                i = R.id.rvPlayerIndex;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i)));
        AudioPlayerActivity audioPlayerActivity6 = this.i;
        kb.c(audioPlayerActivity6);
        if (audioPlayerActivity6.J) {
            e31 e31Var3 = this.C;
            kb.c(e31Var3);
            FrameLayout frameLayout2 = (FrameLayout) e31Var3.a.findViewById(R.id.flPlayerIndexRoot);
            kb.e(frameLayout2, "binding.root.flPlayerIndexRoot");
            z2(frameLayout2);
            if (K2()) {
                B2().a.a.setAlpha(0.0f);
                return;
            }
            AudioPlayerService.a aVar = AudioPlayerService.G;
            if (AudioPlayerService.H) {
                mi2 mi2Var = new mi2(this, null);
                fi0 fi0Var = ql0.a;
                m80.f(ic.b(lz1.a), null, 0, new gj0(800L, mi2Var, null), 3);
            } else {
                ni2 ni2Var = new ni2(this, null);
                fi0 fi0Var2 = ql0.a;
                m80.f(ic.b(lz1.a), null, 0, new gj0(100L, ni2Var, null), 3);
            }
        }
    }

    public final void e3(int i) {
        wi2 wi2Var = this.D;
        if (wi2Var != null) {
            wi2Var.notifyItemChanged(i);
        } else {
            kb.m("indexRvAdapter");
            throw null;
        }
    }

    public final void f3(int i) {
        wi2 wi2Var = this.D;
        if (wi2Var == null) {
            kb.m("indexRvAdapter");
            throw null;
        }
        wi2Var.h = i;
        e3(i);
    }

    @Override // sj2.a
    public final void g() {
        ImageView imageView = this.G;
        if (imageView == null) {
            kb.m("rvPlayPauseIcon");
            throw null;
        }
        LProgressWheel lProgressWheel = this.F;
        if (lProgressWheel != null) {
            Z2(imageView, lProgressWheel, true);
        } else {
            kb.m("rvProgressBar");
            throw null;
        }
    }

    public final void g3(int i) {
        wh1 wh1Var;
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        if (i < audioPlayerService.h()) {
            jp jpVarB3 = b3();
            boolean zG2 = G2();
            AudioPlayerActivity audioPlayerActivity2 = this.i;
            kb.c(audioPlayerActivity2);
            AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
            kb.c(audioPlayerService2);
            boolean zIsMine = audioPlayerService2.d().isMine();
            AudioPlayerActivity audioPlayerActivity3 = this.i;
            kb.c(audioPlayerActivity3);
            AudioPlayerService audioPlayerService3 = audioPlayerActivity3.M;
            kb.c(audioPlayerService3);
            jp jpVarD = audioPlayerService3.d();
            AudioPlayerActivity audioPlayerActivity4 = this.i;
            kb.c(audioPlayerActivity4);
            AudioPlayerService audioPlayerService4 = audioPlayerActivity4.M;
            kb.c(audioPlayerService4);
            if (!(!(zG2 || !jpVarB3.hasAudioFileOnLocal() || J2(jpVarD, audioPlayerService4.isRestricted()) || zIsMine) || (!jpVarB3.hasAudioFileOnLocal() && jpVarB3.getSampleAudioFiles().size() > 0)) && (wh1Var = this.I) != null) {
                wh1Var.b(false);
            }
        }
        AudioPlayerActivity audioPlayerActivity5 = this.i;
        kb.c(audioPlayerActivity5);
        if (audioPlayerActivity5.J) {
            AudioPlayerService.a aVar = AudioPlayerService.G;
            if (AudioPlayerService.H) {
                AudioPlayerActivity audioPlayerActivity6 = this.i;
                kb.c(audioPlayerActivity6);
                AudioPlayerService audioPlayerService5 = audioPlayerActivity6.M;
                kb.c(audioPlayerService5);
                if (audioPlayerService5.s(b3())) {
                    AudioPlayerActivity audioPlayerActivity7 = this.i;
                    kb.c(audioPlayerActivity7);
                    AudioPlayerService audioPlayerService6 = audioPlayerActivity7.M;
                    kb.c(audioPlayerService6);
                    AudioPlayerActivity audioPlayerActivity8 = this.i;
                    kb.c(audioPlayerActivity8);
                    AudioPlayerService audioPlayerService7 = audioPlayerActivity8.M;
                    kb.c(audioPlayerService7);
                    audioPlayerService6.E(audioPlayerService7.d());
                    AudioPlayerActivity audioPlayerActivity9 = this.i;
                    kb.c(audioPlayerActivity9);
                    AudioPlayerService audioPlayerService8 = audioPlayerActivity9.M;
                    kb.c(audioPlayerService8);
                    jp jpVar = this.e;
                    kb.d(jpVar, "null cannot be cast to non-null type ir.taaghche.dataprovider.data.BookWrapper");
                    audioPlayerService8.l = jpVar;
                    AudioPlayerActivity audioPlayerActivity10 = this.i;
                    kb.c(audioPlayerActivity10);
                    AudioPlayerService audioPlayerService9 = audioPlayerActivity10.M;
                    kb.c(audioPlayerService9);
                    audioPlayerService9.d().setLastAudioFileIndex(i);
                    B2().h();
                } else {
                    AudioPlayerActivity audioPlayerActivity11 = this.i;
                    kb.c(audioPlayerActivity11);
                    AudioPlayerService audioPlayerService10 = audioPlayerActivity11.M;
                    kb.c(audioPlayerService10);
                    audioPlayerService10.d().setLastAudioFileIndex(i);
                    B2().h();
                }
            } else {
                AudioPlayerActivity audioPlayerActivity12 = this.i;
                kb.c(audioPlayerActivity12);
                AudioPlayerService audioPlayerService11 = audioPlayerActivity12.M;
                kb.c(audioPlayerService11);
                if (audioPlayerService11.s(b3())) {
                    AudioPlayerActivity audioPlayerActivity13 = this.i;
                    kb.c(audioPlayerActivity13);
                    AudioPlayerService audioPlayerService12 = audioPlayerActivity13.M;
                    kb.c(audioPlayerService12);
                    jp jpVar2 = this.e;
                    kb.d(jpVar2, "null cannot be cast to non-null type ir.taaghche.dataprovider.data.BookWrapper");
                    audioPlayerService12.l = jpVar2;
                }
                AudioPlayerActivity audioPlayerActivity14 = this.i;
                kb.c(audioPlayerActivity14);
                AudioPlayerService audioPlayerService13 = audioPlayerActivity14.M;
                kb.c(audioPlayerService13);
                audioPlayerService13.d().setLastAudioFileIndex(i);
                B2().h();
            }
        }
        f3(i);
        AudioPlayerActivity audioPlayerActivity15 = this.i;
        kb.c(audioPlayerActivity15);
        AudioPlayerService audioPlayerService14 = audioPlayerActivity15.M;
        kb.c(audioPlayerService14);
        int id = b3().getId();
        jp jpVarB32 = b3();
        boolean zG22 = G2();
        AudioPlayerActivity audioPlayerActivity16 = this.i;
        kb.c(audioPlayerActivity16);
        AudioPlayerService audioPlayerService15 = audioPlayerActivity16.M;
        kb.c(audioPlayerService15);
        boolean zIsMine2 = audioPlayerService15.d().isMine();
        AudioPlayerActivity audioPlayerActivity17 = this.i;
        kb.c(audioPlayerActivity17);
        AudioPlayerService audioPlayerService16 = audioPlayerActivity17.M;
        kb.c(audioPlayerService16);
        jp jpVarD2 = audioPlayerService16.d();
        AudioPlayerActivity audioPlayerActivity18 = this.i;
        kb.c(audioPlayerActivity18);
        AudioPlayerService audioPlayerService17 = audioPlayerActivity18.M;
        kb.c(audioPlayerService17);
        audioPlayerService14.F(id, i, true ^ b50.h(jpVarB32, zG22, zIsMine2, J2(jpVarD2, audioPlayerService17.isRestricted())));
        jp jpVarB33 = b3();
        boolean zG23 = G2();
        AudioPlayerActivity audioPlayerActivity19 = this.i;
        kb.c(audioPlayerActivity19);
        AudioPlayerService audioPlayerService18 = audioPlayerActivity19.M;
        kb.c(audioPlayerService18);
        boolean zIsMine3 = audioPlayerService18.d().isMine();
        AudioPlayerActivity audioPlayerActivity20 = this.i;
        kb.c(audioPlayerActivity20);
        AudioPlayerService audioPlayerService19 = audioPlayerActivity20.M;
        kb.c(audioPlayerService19);
        jp jpVarD3 = audioPlayerService19.d();
        AudioPlayerActivity audioPlayerActivity21 = this.i;
        kb.c(audioPlayerActivity21);
        AudioPlayerService audioPlayerService20 = audioPlayerActivity21.M;
        kb.c(audioPlayerService20);
        if (!b50.h(jpVarB33, zG23, zIsMine3, J2(jpVarD3, audioPlayerService20.isRestricted()))) {
            h3();
            wh1 wh1Var2 = this.I;
            if (wh1Var2 != null) {
                AudioPlayerActivity audioPlayerActivity22 = this.i;
                kb.c(audioPlayerActivity22);
                AudioPlayerService audioPlayerService21 = audioPlayerActivity22.M;
                kb.c(audioPlayerService21);
                wh1Var2.e(audioPlayerService21.e());
            }
        }
        AudioPlayerActivity audioPlayerActivity23 = this.i;
        kb.c(audioPlayerActivity23);
        AudioPlayerService audioPlayerService22 = audioPlayerActivity23.M;
        kb.c(audioPlayerService22);
        audioPlayerService22.b();
        AudioPlayerActivity audioPlayerActivity24 = this.i;
        kb.c(audioPlayerActivity24);
        AudioPlayerService audioPlayerService23 = audioPlayerActivity24.M;
        kb.c(audioPlayerService23);
        sj2 sj2Var = audioPlayerService23.m().e;
        if (sj2Var != null) {
            sj2Var.e();
        }
        U2();
    }

    public final void h3() {
        e31 e31Var = this.C;
        kb.c(e31Var);
        AppCompatTextView appCompatTextView = (AppCompatTextView) e31Var.a.findViewById(R.id.txtIndexRemainingDuration);
        if (appCompatTextView == null) {
            return;
        }
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        long duration = 0;
        for (zn znVar : b50.f(audioPlayerService.d())) {
            int sequenceNo = znVar.getSequenceNo();
            AudioPlayerActivity audioPlayerActivity2 = this.i;
            kb.c(audioPlayerActivity2);
            AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
            kb.c(audioPlayerService2);
            if (sequenceNo >= audioPlayerService2.d().getLastAudioFileIndex()) {
                duration += znVar.getDuration();
            }
        }
        appCompatTextView.setText(t81.k(duration) + " باقی مانده");
    }

    @Override // dk.a
    public final void i1(int i, View view) {
        Object obj = b50.f(b3()).get(i);
        kb.e(obj, "getActiveBook().getBookFilesList()[index]");
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        if (audioPlayerService.t((zn) obj)) {
            g3(i);
            return;
        }
        if (wv2.m()) {
            g3(i);
            return;
        }
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        audioPlayerActivity2.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putBoolean("ErrorDialogDisplay", false).apply();
        T2(false, fi2.a.c.a);
    }

    @Override // sj2.a
    public final void l() {
        ImageView imageView = this.G;
        if (imageView == null) {
            kb.m("rvPlayPauseIcon");
            throw null;
        }
        LProgressWheel lProgressWheel = this.F;
        if (lProgressWheel != null) {
            Z2(imageView, lProgressWheel, true);
        } else {
            kb.m("rvProgressBar");
            throw null;
        }
    }

    @Override // ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout.c
    public final void m1(SlidingUpPanelLayout.d dVar, SlidingUpPanelLayout.d dVar2) {
        gf gfVar;
        MutableLiveData<Boolean> mutableLiveData;
        if (dVar2 == SlidingUpPanelLayout.d.COLLAPSED) {
            AudioPlayerService.a aVar = AudioPlayerService.G;
            if (AudioPlayerService.H) {
                AudioPlayerActivity audioPlayerActivity = this.i;
                kb.c(audioPlayerActivity);
                if (audioPlayerActivity.J) {
                    AudioPlayerActivity audioPlayerActivity2 = this.i;
                    kb.c(audioPlayerActivity2);
                    if (!audioPlayerActivity2.K) {
                        AudioPlayerActivity audioPlayerActivity3 = this.i;
                        kb.c(audioPlayerActivity3);
                        audioPlayerActivity3.b0(false, false);
                    }
                    AudioPlayerActivity audioPlayerActivity4 = this.i;
                    kb.c(audioPlayerActivity4);
                    audioPlayerActivity4.J = false;
                    this.e = null;
                    return;
                }
                return;
            }
            AudioPlayerActivity audioPlayerActivity5 = this.i;
            kb.c(audioPlayerActivity5);
            Observer<Boolean> observer = audioPlayerActivity5.Q;
            if (observer != null && (gfVar = audioPlayerActivity5.O) != null && (mutableLiveData = gfVar.b) != null) {
                mutableLiveData.removeObserver(observer);
            }
            AudioPlayerActivity audioPlayerActivity6 = this.i;
            kb.c(audioPlayerActivity6);
            if (!audioPlayerActivity6.J) {
                if (isAdded()) {
                    getParentFragmentManager().popBackStack();
                    return;
                }
                return;
            }
            AudioPlayerActivity audioPlayerActivity7 = this.i;
            kb.c(audioPlayerActivity7);
            audioPlayerActivity7.J = false;
            this.e = null;
            if (isAdded()) {
                getParentFragmentManager().beginTransaction().setCustomAnimations(0, 0).remove(this).commitAllowingStateLoss();
            }
        }
    }

    @Override // xi2.a
    public final void o0(final ImageView imageView, final LProgressWheel lProgressWheel) {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        audioPlayerService.m().f.observe(this, new Observer() { // from class: hi2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ii2 ii2Var = this.a;
                ImageView imageView2 = imageView;
                LProgressWheel lProgressWheel2 = lProgressWheel;
                sj2 sj2Var = (sj2) obj;
                ii2.a aVar = ii2.K;
                kb.f(ii2Var, "this$0");
                kb.f(imageView2, "$icon");
                kb.f(lProgressWheel2, "$loading");
                ii2Var.G = imageView2;
                ii2Var.F = lProgressWheel2;
                kb.e(sj2Var, "state");
                ii2Var.y2(sj2Var);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        kb.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        R2();
    }

    @Override // defpackage.gf, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getArguments();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.fragment_player_index, viewGroup, false);
        if (viewInflate == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        this.C = new e31(frameLayout);
        return frameLayout;
    }

    @Override // defpackage.gf, defpackage.ah2, androidx.fragment.app.Fragment
    public final /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        u2();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.H = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.H) {
            return;
        }
        a3();
        wh1 wh1Var = this.I;
        if (wh1Var != null) {
            AudioPlayerActivity audioPlayerActivity = this.i;
            kb.c(audioPlayerActivity);
            AudioPlayerService audioPlayerService = audioPlayerActivity.M;
            kb.c(audioPlayerService);
            wh1Var.e(audioPlayerService.e());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        kb.f(view, Promotion.ACTION_VIEW);
        super.onViewCreated(view, bundle);
        if (Build.VERSION.SDK_INT >= 21) {
            setSharedElementEnterTransition(TransitionInflater.from(getContext()).inflateTransition(R.transition.shared_image));
            setSharedElementReturnTransition(TransitionInflater.from(getContext()).inflateTransition(R.transition.shared_image));
        }
        setEnterTransition(new AutoTransition());
        setReturnTransition(new AutoTransition());
        d3();
        a3();
        this.c.setValue(Boolean.TRUE);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.gf, defpackage.ah2
    public final void u2() {
        this.J.clear();
    }

    @Override // sj2.a
    public final void y() {
        ImageView imageView = this.G;
        if (imageView == null) {
            kb.m("rvPlayPauseIcon");
            throw null;
        }
        LProgressWheel lProgressWheel = this.F;
        if (lProgressWheel != null) {
            Z2(imageView, lProgressWheel, true);
        } else {
            kb.m("rvProgressBar");
            throw null;
        }
    }

    @Override // defpackage.fg1
    public final void z1(vl1 vl1Var, en0 en0Var, int i) {
        if (vl1Var instanceof vl1.b) {
            if (wv2.m()) {
                en0Var.e();
            } else {
                AudioPlayerActivity audioPlayerActivity = this.i;
                kb.c(audioPlayerActivity);
                String string = getResources().getString(R.string.network_error);
                kb.e(string, "resources.getString(R.string.network_error)");
                audioPlayerActivity.g0(string);
            }
        } else if (vl1Var instanceof vl1.c) {
            en0Var.f();
            e3(i);
        } else if (vl1Var instanceof vl1.a) {
            oi2 oi2Var = new oi2(en0Var, this, i);
            jh2 jh2Var = new jh2();
            Bundle bundle = new Bundle();
            bundle.putSerializable("ArgsButtonActions", oi2Var);
            jh2Var.setArguments(bundle);
            jh2Var.show(getParentFragmentManager(), getTag());
            e3(i);
        }
        wh1 wh1Var = this.I;
        if (wh1Var != null) {
            wh1Var.c();
        }
        je0 je0VarC3 = c3();
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        AudioPlayerService audioPlayerService = audioPlayerActivity2.M;
        kb.c(audioPlayerService);
        jp jpVarD = audioPlayerService.d();
        boolean zIsAdded = isAdded();
        e31 e31Var = this.C;
        kb.c(e31Var);
        je0VarC3.Q(jpVarD, zIsAdded, e31Var, E2());
    }
}
