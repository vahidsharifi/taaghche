package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import defpackage.fi2;
import defpackage.sj2;
import ir.mservices.mybook.R;
import ir.mservices.presentation.purchase.AudioButtonView;
import ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class gf extends ah2 implements sj2.a, SlidingUpPanelLayout.c {
    public static final /* synthetic */ int o = 0;
    public boolean d;
    public jp e;
    public eh2 f;
    public h22 g;
    public AudioPlayerActivity i;
    public mc k;
    public pq1 l;
    public final n70 m;
    public Map<Integer, View> n = new LinkedHashMap();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final bq1 h = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(AudioPlayerFragmentViewModel.class), new b(this), new c(this), new d(this));
    public final MutableLiveData<Boolean> j = new MutableLiveData<>();

    public static final class a extends pc0<Bitmap> {
        public final /* synthetic */ AppCompatImageView e;

        public a(AppCompatImageView appCompatImageView) {
            this.e = appCompatImageView;
        }

        @Override // defpackage.mj3
        public final void e(Object obj) {
            Bitmap bitmap = (Bitmap) obj;
            if (gf.this.isAdded()) {
                gf.x2(gf.this, bitmap, this.e);
            }
        }

        @Override // defpackage.pc0, defpackage.mj3
        public final void h(Drawable drawable) {
            if (gf.this.isAdded()) {
                AudioPlayerActivity audioPlayerActivity = gf.this.i;
                kb.c(audioPlayerActivity);
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(audioPlayerActivity.getResources(), R.drawable.ic_audiobook_placeholder);
                gf gfVar = gf.this;
                kb.e(bitmapDecodeResource, "darkPlaceholder");
                gf.x2(gfVar, bitmapDecodeResource, this.e);
            }
        }

        @Override // defpackage.mj3
        public final void j(Drawable drawable) {
        }
    }

    public static final class b extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.a.requireActivity().getViewModelStore();
            kb.e(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    public static final class c extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final CreationExtras invoke() {
            CreationExtras defaultViewModelCreationExtras = this.a.requireActivity().getDefaultViewModelCreationExtras();
            kb.e(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    public static final class d extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory = this.a.requireActivity().getDefaultViewModelProviderFactory();
            kb.e(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public gf() {
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        this.k = mcVarB;
        this.m = new n70();
    }

    public static final void x2(gf gfVar, Bitmap bitmap, AppCompatImageView appCompatImageView) {
        gfVar.getClass();
        if (Build.VERSION.SDK_INT < 17) {
            appCompatImageView.setImageDrawable(new BitmapDrawable(gfVar.getResources(), bitmap));
            return;
        }
        AudioPlayerActivity audioPlayerActivity = gfVar.i;
        kb.c(audioPlayerActivity);
        appCompatImageView.setImageDrawable(new BitmapDrawable(gfVar.getResources(), gm.a(audioPlayerActivity, bitmap)));
    }

    public final void A2(boolean z) {
        SlidingUpPanelLayout slidingUpPanelLayoutR = E2().a().r();
        if (z) {
            slidingUpPanelLayoutR.setPanelState(SlidingUpPanelLayout.d.EXPANDED);
            gh2 gh2Var = ug1.a;
            if (gh2Var != null) {
                gh2Var.c("ply_panel_expand", new Bundle());
                return;
            }
            return;
        }
        slidingUpPanelLayoutR.setPanelState(SlidingUpPanelLayout.d.COLLAPSED);
        gh2 gh2Var2 = ug1.a;
        if (gh2Var2 != null) {
            gh2Var2.c("ply_panel_collapse", new Bundle());
        }
    }

    public final eh2 B2() {
        eh2 eh2Var = this.f;
        if (eh2Var != null) {
            return eh2Var;
        }
        kb.m("bottomPanelView");
        throw null;
    }

    public abstract gf C2();

    public abstract String D2();

    public final AudioPlayerFragmentViewModel E2() {
        return (AudioPlayerFragmentViewModel) this.h.getValue();
    }

    public final h22 F2() {
        h22 h22Var = this.g;
        if (h22Var != null) {
            return h22Var;
        }
        kb.m("volumeObserver");
        throw null;
    }

    public final boolean G2() {
        if (wv2.l()) {
            AudioPlayerActivity audioPlayerActivity = this.i;
            kb.c(audioPlayerActivity);
            if (audioPlayerActivity.e.d().subscriptionRemainingTime > 0) {
                return true;
            }
        }
        return false;
    }

    public final void H2(jp jpVar, AudioButtonView audioButtonView, int i) {
        FragmentActivity activity = getActivity();
        kb.d(activity, "null cannot be cast to non-null type ir.taaghche.player.ui.activity.AudioPlayerActivity");
        this.l = new pq1((AudioPlayerActivity) activity, E2().c, E2().e, audioButtonView, 4, 1);
        FragmentActivity activity2 = getActivity();
        audioButtonView.setBuyTitle(activity2 != null ? activity2.getString(R.string.player_click_on_buy) : null);
        pq1 pq1Var = this.l;
        if (pq1Var == null) {
            kb.m("buyFullVersionViewController");
            throw null;
        }
        pq1Var.r(jpVar, null);
        View rootView = audioButtonView.getRootView();
        if (rootView != null) {
            rootView.setOnClickListener(new ty(this, 11));
        }
        audioButtonView.setBuyTitleColor(i);
        audioButtonView.setProgressColor(i);
    }

    public final void I2(Context context) {
        kb.f(context, "context");
        zp3.n(context);
        zp3.o(context);
        zp3.p(context);
    }

    public final boolean J2(jp jpVar, boolean z) {
        return jpVar.getCurrentPrice(z) == 0.0f;
    }

    public final boolean K2() {
        return E2().a().r().getPanelState() == SlidingUpPanelLayout.d.EXPANDED;
    }

    public final void L2(AppCompatImageView appCompatImageView) {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        AudioPlayerService audioPlayerService = audioPlayerActivity2.M;
        kb.c(audioPlayerService);
        String coverUri = audioPlayerService.d().getCoverUri();
        a aVar = new a(appCompatImageView);
        if (coverUri != null) {
            ew2<Bitmap> ew2VarB = com.bumptech.glide.a.e(audioPlayerActivity).b();
            ew2VarB.K = coverUri;
            ew2VarB.M = true;
            ew2 ew2VarS = ew2VarB.s(in0.a, new dz0());
            ew2VarS.D = true;
            ew2VarS.z(aVar);
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public final void M2(boolean z) {
        if (z) {
            requireActivity().setRequestedOrientation(1);
        } else {
            requireActivity().setRequestedOrientation(-1);
        }
    }

    public void N2(fi2.a aVar) {
        kb.f(aVar, "type");
        T2(false, aVar);
    }

    public void O2() {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        if (audioPlayerActivity.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getBoolean("FinishDialogDisplay", false)) {
            return;
        }
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        String string = getString(R.string.end_audio_book_reached);
        kb.e(string, "getString(R.string.end_audio_book_reached)");
        audioPlayerActivity2.g0(string);
        AudioPlayerActivity audioPlayerActivity3 = this.i;
        kb.c(audioPlayerActivity3);
        audioPlayerActivity3.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putBoolean("FinishDialogDisplay", true).apply();
    }

    public void P2() {
        if (F2().b) {
            AudioPlayerActivity audioPlayerActivity = this.i;
            kb.c(audioPlayerActivity);
            if (audioPlayerActivity.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getBoolean("VolumeDialogDisplay", false)) {
                return;
            }
            AudioPlayerActivity audioPlayerActivity2 = this.i;
            kb.c(audioPlayerActivity2);
            AudioPlayerActivity audioPlayerActivity3 = this.i;
            kb.c(audioPlayerActivity3);
            String string = audioPlayerActivity3.getResources().getString(R.string.player_zero_volume_warning);
            kb.e(string, "parentActivity.resources…ayer_zero_volume_warning)");
            audioPlayerActivity2.g0(string);
            AudioPlayerActivity audioPlayerActivity4 = this.i;
            kb.c(audioPlayerActivity4);
            audioPlayerActivity4.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putBoolean("VolumeDialogDisplay", true).apply();
        }
    }

    public final void Q2(@DrawableRes Integer num, @DrawableRes Integer num2, String str, ImageView... imageViewArr) {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        sj2 sj2Var = audioPlayerService.m().e;
        if (sj2Var instanceof uj2) {
            U2();
            return;
        }
        if (!(sj2Var instanceof fi2)) {
            AudioPlayerActivity audioPlayerActivity2 = this.i;
            kb.c(audioPlayerActivity2);
            AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
            kb.c(audioPlayerService2);
            audioPlayerService2.z(str);
            AudioPlayerActivity audioPlayerActivity3 = this.i;
            kb.c(audioPlayerActivity3);
            audioPlayerActivity3.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putBoolean("ErrorDialogDisplay", false).apply();
            AudioPlayerActivity audioPlayerActivity4 = this.i;
            kb.c(audioPlayerActivity4);
            audioPlayerActivity4.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putBoolean("FinishDialogDisplay", false).apply();
            AudioPlayerActivity audioPlayerActivity5 = this.i;
            kb.c(audioPlayerActivity5);
            AudioPlayerService audioPlayerService3 = audioPlayerActivity5.M;
            kb.c(audioPlayerService3);
            audioPlayerService3.m().r();
            W2(num, num2, (ImageView[]) Arrays.copyOf(imageViewArr, imageViewArr.length));
            return;
        }
        AudioPlayerActivity audioPlayerActivity6 = this.i;
        kb.c(audioPlayerActivity6);
        AudioPlayerService audioPlayerService4 = audioPlayerActivity6.M;
        kb.c(audioPlayerService4);
        sj2 sj2Var2 = audioPlayerService4.m().e;
        kb.d(sj2Var2, "null cannot be cast to non-null type ir.taaghche.player.service.state.concrete.PlayerErrorState");
        fi2.a aVar = ((fi2) sj2Var2).b;
        if (aVar instanceof fi2.a.c) {
            S2(fi2.a.c.a);
            return;
        }
        if (aVar instanceof fi2.a.C0134a) {
            S2(new fi2.a.C0134a(-1));
            return;
        }
        if (aVar instanceof fi2.a.b) {
            AudioPlayerActivity audioPlayerActivity7 = this.i;
            kb.c(audioPlayerActivity7);
            String string = getString(R.string.player_internal_error);
            kb.e(string, "getString(R.string.player_internal_error)");
            audioPlayerActivity7.g0(string);
        }
    }

    public abstract void R2();

    public final void S2(fi2.a aVar) {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
        kb.c(audioPlayerService2);
        if (audioPlayerService.p(audioPlayerService2.e())) {
            T2(true, aVar);
            return;
        }
        AudioPlayerActivity audioPlayerActivity3 = this.i;
        kb.c(audioPlayerActivity3);
        AudioPlayerService audioPlayerService3 = audioPlayerActivity3.M;
        kb.c(audioPlayerService3);
        audioPlayerService3.m().j();
        AudioPlayerActivity audioPlayerActivity4 = this.i;
        kb.c(audioPlayerActivity4);
        audioPlayerActivity4.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putBoolean("ErrorDialogDisplay", false).apply();
    }

    public final void T2(boolean z, fi2.a aVar) {
        String string;
        kb.f(aVar, "errorState");
        if (aVar instanceof fi2.a.b) {
            ug1.d("internal", ((fi2.a.b) aVar).a);
            string = getString(R.string.player_internal_error);
        } else if (kb.a(aVar, fi2.a.c.a)) {
            ug1.d("network", -1);
            AudioPlayerActivity audioPlayerActivity = this.i;
            kb.c(audioPlayerActivity);
            AudioPlayerService audioPlayerService = audioPlayerActivity.M;
            kb.c(audioPlayerService);
            AudioPlayerActivity audioPlayerActivity2 = this.i;
            kb.c(audioPlayerActivity2);
            AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
            kb.c(audioPlayerService2);
            string = audioPlayerService.n(audioPlayerService2.d()) ? getResources().getString(R.string.offline_mode_with_downloaded_file) : getResources().getString(R.string.network_connection_error);
        } else if (aVar instanceof fi2.a.C0134a) {
            ug1.d("connection", ((fi2.a.C0134a) aVar).a);
            string = getString(R.string.player_connection_error);
        } else {
            if (!kb.a(aVar, fi2.a.d.a)) {
                throw new NoWhenBranchMatchedException();
            }
            ug1.d("retrieve_file", -1);
            string = getString(R.string.player_connection_error);
        }
        kb.e(string, "when (errorState) {\n    …)\n            }\n        }");
        AudioPlayerActivity audioPlayerActivity3 = this.i;
        kb.c(audioPlayerActivity3);
        boolean z2 = audioPlayerActivity3.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getBoolean("ErrorDialogDisplay", false);
        if (z || !z2) {
            AudioPlayerActivity audioPlayerActivity4 = this.i;
            kb.c(audioPlayerActivity4);
            audioPlayerActivity4.g0(string);
            AudioPlayerActivity audioPlayerActivity5 = this.i;
            kb.c(audioPlayerActivity5);
            audioPlayerActivity5.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putBoolean("ErrorDialogDisplay", true).apply();
        }
    }

    public final void U2() {
        AudioPlayerService.a aVar = AudioPlayerService.G;
        if (!AudioPlayerService.H) {
            AudioPlayerActivity audioPlayerActivity = this.i;
            kb.c(audioPlayerActivity);
            audioPlayerActivity.e0();
        } else {
            AudioPlayerActivity audioPlayerActivity2 = this.i;
            kb.c(audioPlayerActivity2);
            AudioPlayerService audioPlayerService = audioPlayerActivity2.M;
            kb.c(audioPlayerService);
            audioPlayerService.m().j();
        }
    }

    public final void V2() {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        audioPlayerService.m().p();
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        I2(audioPlayerActivity2);
        this.m.a();
    }

    public final void W2(@DrawableRes Integer num, @DrawableRes Integer num2, ImageView... imageViewArr) {
        kb.f(imageViewArr, "imageViews");
        for (ImageView imageView : imageViewArr) {
            AudioPlayerActivity audioPlayerActivity = this.i;
            kb.c(audioPlayerActivity);
            AudioPlayerService audioPlayerService = audioPlayerActivity.M;
            kb.c(audioPlayerService);
            sj2 sj2Var = audioPlayerService.m().e;
            if (sj2Var instanceof qj2) {
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (imageView != null) {
                        imageView.setImageResource(iIntValue);
                    }
                }
                if (num != null) {
                    num.intValue();
                    if (imageView != null) {
                        imageView.setContentDescription(getString(R.string.pause));
                    }
                }
            } else if (sj2Var instanceof mj2 ? true : sj2Var instanceof uj2 ? true : sj2Var instanceof gi2) {
                if (num2 != null) {
                    int iIntValue2 = num2.intValue();
                    if (imageView != null) {
                        imageView.setImageResource(iIntValue2);
                    }
                }
                if (num != null) {
                    num.intValue();
                    if (imageView != null) {
                        imageView.setContentDescription(getString(R.string.play));
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to gf for r2v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public final void X2(android.view.ViewGroup r3, boolean r4) {
        /*
            r2 = this;
            ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel r0 = r2.E2()
            zf1 r0 = r0.a()
            ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout r0 = r0.r()
            r0.setDragView(r3)
            java.util.List<ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout$c> r3 = r0.I
            monitor-enter(r3)
            java.util.List<ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout$c> r1 = r0.I     // Catch: java.lang.Throwable -> L2a
            r1.add(r2)     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2a
            r3 = 0
            r0.setShadowHeight(r3)
            r0.setTouchEnabled(r4)
            sy r3 = new sy
            r4 = 11
            r3.<init>(r2, r4)
            r0.setFadeOnClickListener(r3)
            return
        L2a:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2a
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf.X2(android.view.ViewGroup, boolean):void");
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        kb.f(context, "context");
        super.onAttach(context);
        try {
            AudioPlayerFragmentViewModel audioPlayerFragmentViewModelE2 = E2();
            KeyEventDispatcher.Component activity = getActivity();
            kb.d(activity, "null cannot be cast to non-null type ir.taaghche.player.ui.activity.IAudioPlayerActivityCallback");
            audioPlayerFragmentViewModelE2.getClass();
            audioPlayerFragmentViewModelE2.h = (zf1) activity;
            FragmentActivity activity2 = getActivity();
            kb.d(activity2, "null cannot be cast to non-null type ir.taaghche.player.ui.activity.AudioPlayerActivity");
            this.i = (AudioPlayerActivity) activity2;
        } catch (ClassCastException unused) {
            throw new ClassCastException(requireActivity().getClass().getSimpleName() + " Should be a subclass of AudioPlayerActivity");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        this.g = new h22(audioPlayerService);
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        audioPlayerActivity2.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, F2());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        audioPlayerActivity.getContentResolver().unregisterContentObserver(F2());
    }

    @Override // defpackage.ah2, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        u2();
    }

    @Override // ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout.c
    public void onPanelSlide(View view, float f) {
        if (E2().a().r().getMeasuredHeight() * f > 0.0f) {
            E2().a().n().setTranslationY(E2().a().n().getHeight() * f);
        }
        if (this.f != null) {
            B2().setAlpha(1 - f);
            if (f < 1.0f) {
                B2().setVisibility(0);
                return;
            }
            if (f == 1.0f) {
                B2().setVisibility(8);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.ah2
    public void u2() {
        this.n.clear();
    }

    public final void y2(sj2 sj2Var) {
        kb.f(sj2Var, "state");
        if (sj2Var instanceof bj2) {
            g();
            return;
        }
        if (sj2Var instanceof wh2) {
            l();
            return;
        }
        if (sj2Var instanceof fh2) {
            y();
            return;
        }
        if (sj2Var instanceof qj2) {
            W1();
            return;
        }
        if (sj2Var instanceof mj2) {
            P2();
            return;
        }
        if (sj2Var instanceof rj2) {
            M0();
            return;
        }
        if (sj2Var instanceof uj2) {
            d1();
        } else if (sj2Var instanceof gi2) {
            O2();
        } else if (sj2Var instanceof fi2) {
            N2(((fi2) sj2Var).b);
        }
    }

    public final void z2(FrameLayout frameLayout) {
        View view = C2().getView();
        if ((view != null ? (FrameLayout) view.findViewById(R.id.flBtmPanelPlayPauseContainer) : null) != null) {
            return;
        }
        this.f = new eh2(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 48;
        B2().setLayoutParams(layoutParams);
        frameLayout.addView(B2());
    }
}
