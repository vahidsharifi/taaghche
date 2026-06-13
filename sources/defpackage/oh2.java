package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentFactory;
import androidx.lifecycle.Observer;
import androidx.transition.Fade;
import androidx.viewbinding.ViewBindings;
import com.google.android.gms.analytics.ecommerce.Promotion;
import defpackage.dn0;
import defpackage.fi2;
import defpackage.fj2;
import defpackage.nt;
import defpackage.oh2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.components.progress.CircularProgressBar;
import ir.mservices.presentation.purchase.AudioButtonView;
import ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class oh2 extends pc1 implements nt.a, dn0.a, fj2.a {
    public static final a H = new a();
    public fj2 A;
    public c31 B;
    public en0 C;
    public boolean E;
    public boolean F;
    public vh2 z;
    public Map<Integer, View> G = new LinkedHashMap();
    public final aj2 D = new aj2();

    public static final class a {
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SlidingUpPanelLayout.d.values().length];
            iArr[0] = 1;
            iArr[1] = 2;
            a = iArr;
        }
    }

    @ie0(c = "ir.taaghche.player.ui.fragments.control.PlayerControlFragment$onBookDetailsClick$1", f = "PlayerControlFragment.kt", l = {}, m = "invokeSuspend")
    public static final class c extends xh3 implements y31<x90<? super jq3>, Object> {
        public c(x90<? super c> x90Var) {
            super(1, x90Var);
        }

        @Override // defpackage.zi
        public final x90<jq3> create(x90<?> x90Var) {
            return oh2.this.new c(x90Var);
        }

        @Override // defpackage.y31
        public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
            c cVar = (c) create(x90Var);
            jq3 jq3Var = jq3.a;
            cVar.invokeSuspend(jq3Var);
            return jq3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            oh2.this.A2(false);
            return jq3.a;
        }
    }

    @ie0(c = "ir.taaghche.player.ui.fragments.control.PlayerControlFragment$onPlayerResumingActions$1", f = "PlayerControlFragment.kt", l = {}, m = "invokeSuspend")
    public static final class d extends xh3 implements y31<x90<? super jq3>, Object> {
        public d(x90<? super d> x90Var) {
            super(1, x90Var);
        }

        @Override // defpackage.zi
        public final x90<jq3> create(x90<?> x90Var) {
            return oh2.this.new d(x90Var);
        }

        @Override // defpackage.y31
        public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
            d dVar = (d) create(x90Var);
            jq3 jq3Var = jq3.a;
            dVar.invokeSuspend(jq3Var);
            return jq3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            oh2 oh2Var = oh2.this;
            a aVar = oh2.H;
            oh2Var.n3();
            oh2.this.x3();
            AudioPlayerActivity audioPlayerActivity = oh2.this.i;
            kb.c(audioPlayerActivity);
            AudioPlayerService audioPlayerService = audioPlayerActivity.M;
            kb.c(audioPlayerService);
            audioPlayerService.F = false;
            return jq3.a;
        }
    }

    public /* synthetic */ class e extends z41 implements w31<jq3> {
        public e(Object obj) {
            super(0, obj, oh2.class, "syncSeekbarPosition", "syncSeekbarPosition()V");
        }

        @Override // defpackage.w31
        public final jq3 invoke() {
            ((oh2) this.b).q3();
            return jq3.a;
        }
    }

    @ie0(c = "ir.taaghche.player.ui.fragments.control.PlayerControlFragment$updateControlMetadata$2", f = "PlayerControlFragment.kt", l = {}, m = "invokeSuspend")
    public static final class f extends xh3 implements y31<x90<? super jq3>, Object> {
        public f(x90<? super f> x90Var) {
            super(1, x90Var);
        }

        @Override // defpackage.zi
        public final x90<jq3> create(x90<?> x90Var) {
            return oh2.this.new f(x90Var);
        }

        @Override // defpackage.y31
        public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
            f fVar = (f) create(x90Var);
            jq3 jq3Var = jq3.a;
            fVar.invokeSuspend(jq3Var);
            return jq3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            oh2 oh2Var = oh2.this;
            a aVar = oh2.H;
            if (oh2Var.k3()) {
                oh2Var.a3(true);
                AudioPlayerActivity audioPlayerActivity = oh2Var.i;
                kb.c(audioPlayerActivity);
                AudioPlayerService audioPlayerService = audioPlayerActivity.M;
                kb.c(audioPlayerService);
                if (audioPlayerService.i != null) {
                    nt ntVarF = audioPlayerService.f();
                    if (ntVarF.c != null) {
                        Context context = ntVarF.a;
                        kb.f(context, "context");
                        long j = context.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getLong("CdTimerValueKey", 0L);
                        CountDownTimer countDownTimer = ntVarF.c;
                        if (countDownTimer == null) {
                            kb.m("cdTimer");
                            throw null;
                        }
                        countDownTimer.cancel();
                        ntVarF.b(j, oh2Var);
                    }
                }
            } else if (oh2Var.i3()) {
                oh2Var.a3(true);
            } else {
                oh2Var.a3(false);
            }
            return jq3.a;
        }
    }

    public static final void Z2(oh2 oh2Var, boolean z) {
        Context context;
        Animation animationLoadAnimation;
        Animation animationLoadAnimation2;
        int i = 0;
        if (z) {
            c31 c31Var = oh2Var.B;
            kb.c(c31Var);
            c31Var.a.findViewById(R.id.clSeekBarDetailsBadgeContainer).setVisibility(0);
            c31 c31Var2 = oh2Var.B;
            kb.c(c31Var2);
            View[] viewArr = {c31Var2.a.findViewById(R.id.clSeekBarDetailsBadgeContainer)};
            View view = viewArr[0];
            context = view != null ? view.getContext() : null;
            if (context == null || (animationLoadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.fade_in_fast)) == null) {
                return;
            }
            animationLoadAnimation2.setFillAfter(true);
            while (i < 1) {
                View view2 = viewArr[i];
                if (view2 != null) {
                    view2.startAnimation(animationLoadAnimation2);
                }
                i++;
            }
            return;
        }
        c31 c31Var3 = oh2Var.B;
        kb.c(c31Var3);
        c31Var3.a.findViewById(R.id.clSeekBarDetailsBadgeContainer).setVisibility(8);
        c31 c31Var4 = oh2Var.B;
        kb.c(c31Var4);
        View[] viewArr2 = {c31Var4.a.findViewById(R.id.clSeekBarDetailsBadgeContainer)};
        View view3 = viewArr2[0];
        context = view3 != null ? view3.getContext() : null;
        if (context == null || (animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.fade_out_fast)) == null) {
            return;
        }
        animationLoadAnimation.setFillAfter(true);
        while (i < 1) {
            View view4 = viewArr2[i];
            if (view4 != null) {
                view4.startAnimation(animationLoadAnimation);
            }
            i++;
        }
    }

    @Override // defpackage.gf
    public final gf C2() {
        return this;
    }

    @Override // defpackage.gf
    public final String D2() {
        return "PlayerControlFragment";
    }

    @Override // nt.a
    public final void E(long j) {
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j / ((long) 60000)), Long.valueOf((j / ((long) 1000)) % ((long) 60))}, 2));
        kb.e(str, "format(format, *args)");
        String strJ = zp3.j(str);
        c31 c31Var = this.B;
        kb.c(c31Var);
        ((AppCompatTextView) c31Var.a.findViewById(R.id.txtAutoTurnOff)).setText(strJ);
    }

    @Override // sj2.a
    public final void M0() {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        t3(audioPlayerService.e());
    }

    @Override // dn0.a
    public final void N() {
        v3();
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        audioPlayerService.m().h();
    }

    @Override // defpackage.gf
    public final void N2(fi2.a aVar) {
        kb.f(aVar, "type");
        super.N2(aVar);
        c31 c31Var = this.B;
        kb.c(c31Var);
        ((AppCompatImageView) c31Var.a.findViewById(R.id.imgPlayPause)).setImageResource(R.drawable.ic_player_play);
        b3(false);
    }

    @Override // defpackage.gf
    public final void O2() {
        super.O2();
        b3(false);
        Integer numValueOf = Integer.valueOf(R.drawable.ic_player_pause);
        Integer numValueOf2 = Integer.valueOf(R.drawable.ic_player_play);
        c31 c31Var = this.B;
        kb.c(c31Var);
        W2(numValueOf, numValueOf2, (AppCompatImageView) c31Var.a.findViewById(R.id.imgPlayPause));
    }

    @Override // defpackage.gf
    public final void P2() {
        super.P2();
        b3(false);
        Integer numValueOf = Integer.valueOf(R.drawable.ic_player_pause);
        Integer numValueOf2 = Integer.valueOf(R.drawable.ic_player_play);
        c31 c31Var = this.B;
        kb.c(c31Var);
        W2(numValueOf, numValueOf2, (AppCompatImageView) c31Var.a.findViewById(R.id.imgPlayPause));
        this.E = true;
    }

    @Override // defpackage.gf
    public final void R2() {
        c31 c31Var = this.B;
        kb.c(c31Var);
        ((FrameLayout) c31Var.a.findViewById(R.id.flPlayerControlRoot)).removeAllViews();
        g3();
        d3();
    }

    @Override // defpackage.gg1
    public final boolean T1() {
        if (!K2()) {
            return false;
        }
        A2(false);
        return true;
    }

    @Override // sj2.a
    public final void W1() {
        b3(false);
        Integer numValueOf = Integer.valueOf(R.drawable.ic_player_pause);
        Integer numValueOf2 = Integer.valueOf(R.drawable.ic_player_play);
        c31 c31Var = this.B;
        kb.c(c31Var);
        W2(numValueOf, numValueOf2, (AppCompatImageView) c31Var.a.findViewById(R.id.imgPlayPause));
        if (i3() && this.E) {
            s3();
        }
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        if (audioPlayerService.F) {
            d dVar = new d(null);
            fi0 fi0Var = ql0.a;
            m80.f(ic.b(lz1.a), null, 0, new gj0(100L, dVar, null), 3);
        }
    }

    @Override // dn0.a
    public final void X() {
        v3();
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        audioPlayerService.m().h();
    }

    public final void a3(boolean z) {
        int i = 0;
        if (z) {
            c31 c31Var = this.B;
            kb.c(c31Var);
            ((AppCompatTextView) c31Var.a.findViewById(R.id.txtAutoTurnOff)).setVisibility(0);
            mc mcVar = this.k;
            AudioPlayerActivity audioPlayerActivity = this.i;
            kb.c(audioPlayerActivity);
            int iH1 = mcVar.H1(audioPlayerActivity);
            c31 c31Var2 = this.B;
            kb.c(c31Var2);
            ImageView[] imageViewArr = {(AppCompatImageView) c31Var2.a.findViewById(R.id.imgAutoTurnOff)};
            int length = imageViewArr.length;
            while (i < length) {
                ImageView imageView = imageViewArr[i];
                if (imageView != null) {
                    imageView.setColorFilter(iH1);
                }
                i++;
            }
            return;
        }
        c31 c31Var3 = this.B;
        kb.c(c31Var3);
        ((AppCompatTextView) c31Var3.a.findViewById(R.id.txtAutoTurnOff)).setVisibility(8);
        mc mcVar2 = this.k;
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        int iO1 = mcVar2.o1(audioPlayerActivity2);
        c31 c31Var4 = this.B;
        kb.c(c31Var4);
        ImageView[] imageViewArr2 = {(AppCompatImageView) c31Var4.a.findViewById(R.id.imgAutoTurnOff)};
        int length2 = imageViewArr2.length;
        while (i < length2) {
            ImageView imageView2 = imageViewArr2[i];
            if (imageView2 != null) {
                imageView2.setColorFilter(iO1);
            }
            i++;
        }
    }

    public final void b3(boolean z) {
        if (z) {
            c31 c31Var = this.B;
            kb.c(c31Var);
            ((LProgressWheel) c31Var.a.findViewById(R.id.prgControllerLoading)).setVisibility(0);
            c31 c31Var2 = this.B;
            kb.c(c31Var2);
            ((AppCompatImageView) c31Var2.a.findViewById(R.id.imgPlayPause)).setVisibility(8);
            return;
        }
        c31 c31Var3 = this.B;
        kb.c(c31Var3);
        ((AppCompatImageView) c31Var3.a.findViewById(R.id.imgPlayPause)).setVisibility(0);
        c31 c31Var4 = this.B;
        kb.c(c31Var4);
        ((LProgressWheel) c31Var4.a.findViewById(R.id.prgControllerLoading)).setVisibility(8);
    }

    public final void c3(boolean z) {
        int i = 0;
        if (z) {
            c31 c31Var = this.B;
            kb.c(c31Var);
            ((AppCompatTextView) c31Var.a.findViewById(R.id.txtPlaybackSpeed)).setVisibility(0);
            mc mcVar = this.k;
            AudioPlayerActivity audioPlayerActivity = this.i;
            kb.c(audioPlayerActivity);
            int iH1 = mcVar.H1(audioPlayerActivity);
            c31 c31Var2 = this.B;
            kb.c(c31Var2);
            ImageView[] imageViewArr = {(AppCompatImageView) c31Var2.a.findViewById(R.id.imgPlaybackSpeed)};
            int length = imageViewArr.length;
            while (i < length) {
                ImageView imageView = imageViewArr[i];
                if (imageView != null) {
                    imageView.setColorFilter(iH1);
                }
                i++;
            }
            return;
        }
        c31 c31Var3 = this.B;
        kb.c(c31Var3);
        ((AppCompatTextView) c31Var3.a.findViewById(R.id.txtPlaybackSpeed)).setVisibility(8);
        mc mcVar2 = this.k;
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        int iO1 = mcVar2.o1(audioPlayerActivity2);
        c31 c31Var4 = this.B;
        kb.c(c31Var4);
        ImageView[] imageViewArr2 = {(AppCompatImageView) c31Var4.a.findViewById(R.id.imgPlaybackSpeed)};
        int length2 = imageViewArr2.length;
        while (i < length2) {
            ImageView imageView2 = imageViewArr2[i];
            if (imageView2 != null) {
                imageView2.setColorFilter(iO1);
            }
            i++;
        }
    }

    @Override // sj2.a
    public final void d1() {
        if (K2()) {
            B2().d(false);
            A2(false);
        }
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        if (audioPlayerActivity.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getBoolean("CdTimerActiveKey", false)) {
            AudioPlayerActivity audioPlayerActivity2 = this.i;
            kb.c(audioPlayerActivity2);
            AudioPlayerService audioPlayerService = audioPlayerActivity2.M;
            kb.c(audioPlayerService);
            audioPlayerService.c();
            a3(false);
            AudioPlayerActivity audioPlayerActivity3 = this.i;
            kb.c(audioPlayerActivity3);
            audioPlayerActivity3.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putInt("TurnOffAlarmIndexKey", 0).apply();
        }
        if (k3()) {
            AudioPlayerActivity audioPlayerActivity4 = this.i;
            kb.c(audioPlayerActivity4);
            AudioPlayerService audioPlayerService2 = audioPlayerActivity4.M;
            kb.c(audioPlayerService2);
            audioPlayerService2.a();
        }
        fj2 fj2Var = this.A;
        if (fj2Var != null && fj2Var.isVisible()) {
            fj2 fj2Var2 = this.A;
            if (fj2Var2 == null) {
                kb.m("moreBottomSheetFragment");
                throw null;
            }
            fj2Var2.dismissAllowingStateLoss();
        }
        this.D.b();
    }

    public final void d3() {
        M2(false);
        c31 c31Var = this.B;
        kb.c(c31Var);
        X2((ConstraintLayout) c31Var.a.findViewById(R.id.layoutPlayerControlContainer), true);
        u3();
        c31 c31Var2 = this.B;
        kb.c(c31Var2);
        ((AppCompatTextView) c31Var2.a.findViewById(R.id.txtSectionTitle)).setSelected(true);
        c31 c31Var3 = this.B;
        kb.c(c31Var3);
        AppCompatTextView appCompatTextView = (AppCompatTextView) c31Var3.a.findViewById(R.id.layoutAppBar).findViewById(R.id.txtToolbarTitle);
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        appCompatTextView.setText(audioPlayerService.d().getTitle());
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
        kb.c(audioPlayerService2);
        jp jpVarD = audioPlayerService2.d();
        boolean zG2 = G2();
        AudioPlayerActivity audioPlayerActivity3 = this.i;
        kb.c(audioPlayerActivity3);
        AudioPlayerService audioPlayerService3 = audioPlayerActivity3.M;
        kb.c(audioPlayerService3);
        boolean zIsMine = audioPlayerService3.d().isMine();
        AudioPlayerActivity audioPlayerActivity4 = this.i;
        kb.c(audioPlayerActivity4);
        AudioPlayerService audioPlayerService4 = audioPlayerActivity4.M;
        kb.c(audioPlayerService4);
        jp jpVarD2 = audioPlayerService4.d();
        AudioPlayerActivity audioPlayerActivity5 = this.i;
        kb.c(audioPlayerActivity5);
        AudioPlayerService audioPlayerService5 = audioPlayerActivity5.M;
        kb.c(audioPlayerService5);
        if (b50.h(jpVarD, zG2, zIsMine, J2(jpVarD2, audioPlayerService5.isRestricted()))) {
            c31 c31Var4 = this.B;
            kb.c(c31Var4);
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) c31Var4.a.findViewById(R.id.txtTrackListSize);
            AudioPlayerActivity audioPlayerActivity6 = this.i;
            kb.c(audioPlayerActivity6);
            AudioPlayerService audioPlayerService6 = audioPlayerActivity6.M;
            kb.c(audioPlayerService6);
            appCompatTextView2.setText(zp3.i(audioPlayerService6.d().getSampleAudioFiles().size()));
            c31 c31Var5 = this.B;
            kb.c(c31Var5);
            ((BookCoverImageView) c31Var5.a.findViewById(R.id.imgControllerCover)).C();
            c31 c31Var6 = this.B;
            kb.c(c31Var6);
            ((BookCoverImageView) c31Var6.a.findViewById(R.id.imgControllerCover)).l0 = qk2.c(150.0f, getActivity());
        } else {
            c31 c31Var7 = this.B;
            kb.c(c31Var7);
            AppCompatTextView appCompatTextView3 = (AppCompatTextView) c31Var7.a.findViewById(R.id.txtTrackListSize);
            AudioPlayerActivity audioPlayerActivity7 = this.i;
            kb.c(audioPlayerActivity7);
            AudioPlayerService audioPlayerService7 = audioPlayerActivity7.M;
            kb.c(audioPlayerService7);
            appCompatTextView3.setText(zp3.i(b50.f(audioPlayerService7.d()).size()));
            c31 c31Var8 = this.B;
            kb.c(c31Var8);
            ((BookCoverImageView) c31Var8.a.findViewById(R.id.imgControllerCover)).A();
        }
        w3();
        r3();
        AudioPlayerActivity audioPlayerActivity8 = this.i;
        kb.c(audioPlayerActivity8);
        if (!audioPlayerActivity8.K) {
            AudioPlayerService.a aVar = AudioPlayerService.G;
            if (AudioPlayerService.H) {
                h3();
                if (K2()) {
                    B2().setVisibility(8);
                }
            }
        }
        this.F = true;
    }

    @Override // fj2.a
    public final void e(com.google.android.material.bottomsheet.b bVar) {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        AudioPlayerService audioPlayerService = audioPlayerActivity2.M;
        kb.c(audioPlayerService);
        ((MainActivity) audioPlayerActivity).A0(audioPlayerService.d());
        bVar.dismissAllowingStateLoss();
    }

    public final long e3() {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        int iJ = audioPlayerService.j();
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
        kb.c(audioPlayerService2);
        long duration = audioPlayerService2.e().getDuration();
        AudioPlayerActivity audioPlayerActivity3 = this.i;
        kb.c(audioPlayerActivity3);
        long j = (long) ((duration - ((long) iJ)) / audioPlayerActivity3.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getFloat("PlaybackSpeedKey", 1.0f));
        if (j > 0) {
            return j;
        }
        return 0L;
    }

    public final vh2 f3() {
        vh2 vh2Var = this.z;
        if (vh2Var != null) {
            return vh2Var;
        }
        kb.m("themeSync");
        throw null;
    }

    @Override // sj2.a
    public final void g() {
        b3(true);
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        t3(audioPlayerService.e());
        if (i3()) {
            s3();
        }
    }

    public final void g3() {
        int i;
        int i2;
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        jp jpVarD = audioPlayerService.d();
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
        jp jpVarD2 = audioPlayerService3.d();
        AudioPlayerActivity audioPlayerActivity4 = this.i;
        kb.c(audioPlayerActivity4);
        AudioPlayerService audioPlayerService4 = audioPlayerActivity4.M;
        kb.c(audioPlayerService4);
        boolean zJ2 = J2(jpVarD2, audioPlayerService4.isRestricted());
        boolean z = true;
        if ((zG2 || !jpVarD.hasAudioFileOnLocal() || zJ2 || zIsMine) && (jpVarD.hasAudioFileOnLocal() || jpVarD.getSampleAudioFiles().size() <= 0)) {
            z = false;
        }
        int i3 = R.id.txtIndex;
        int i4 = R.id.layoutAppBar;
        if (z) {
            c31 c31Var = this.B;
            kb.c(c31Var);
            FrameLayout frameLayout = (FrameLayout) c31Var.a.findViewById(R.id.flPlayerControlRoot);
            View viewInflate = getLayoutInflater().inflate(R.layout.layout_player_control_sample, (ViewGroup) null, false);
            View viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, R.id.clSeekBarDetailsBadgeContainer);
            if (viewFindChildViewById != null) {
                zp1.a(viewFindChildViewById);
                View viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, R.id.layoutAppBar);
                if (viewFindChildViewById2 != null) {
                    op1.a(viewFindChildViewById2);
                    i4 = R.id.layoutBuyFullVersion;
                    View viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, R.id.layoutBuyFullVersion);
                    if (viewFindChildViewById3 != null) {
                        if (((AudioButtonView) ViewBindings.findChildViewById(viewFindChildViewById3, R.id.btnControlBuyFullVersion)) == null) {
                            throw new NullPointerException("Missing required view with ID: ".concat(viewFindChildViewById3.getResources().getResourceName(R.id.btnControlBuyFullVersion)));
                        }
                        View viewFindChildViewById4 = ViewBindings.findChildViewById(viewInflate, R.id.layoutPlayerAccessories);
                        if (viewFindChildViewById4 != null) {
                            if (((AppCompatImageView) ViewBindings.findChildViewById(viewFindChildViewById4, R.id.imgDrivingMode)) == null) {
                                i = R.id.imgDrivingMode;
                            } else if (((AppCompatImageView) ViewBindings.findChildViewById(viewFindChildViewById4, R.id.imgIndex)) == null) {
                                i = R.id.imgIndex;
                            } else if (((LinearLayout) ViewBindings.findChildViewById(viewFindChildViewById4, R.id.llDrivingModeSample)) == null) {
                                i = R.id.llDrivingModeSample;
                            } else if (((LinearLayout) ViewBindings.findChildViewById(viewFindChildViewById4, R.id.llIndexContainerSample)) == null) {
                                i = R.id.llIndexContainerSample;
                            } else if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById4, R.id.txtDrivingMode)) == null) {
                                i = R.id.txtDrivingMode;
                            } else if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById4, R.id.txtIndex)) == null) {
                                i = R.id.txtIndex;
                            } else if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById4, R.id.txtPartsSlash)) == null) {
                                i = R.id.txtPartsSlash;
                            } else if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById4, R.id.txtSectionTitle)) == null) {
                                i = R.id.txtSectionTitle;
                            } else if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById4, R.id.txtTrackIndex)) == null) {
                                i = R.id.txtTrackIndex;
                            } else if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById4, R.id.txtTrackListSize)) != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                                View viewFindChildViewById5 = ViewBindings.findChildViewById(viewInflate, R.id.layoutPlayerControls);
                                if (viewFindChildViewById5 != null) {
                                    pp1.a(viewFindChildViewById5);
                                    View viewFindChildViewById6 = ViewBindings.findChildViewById(viewInflate, R.id.layoutPlayerCoverContainer);
                                    if (viewFindChildViewById6 != null) {
                                        qp1.a(viewFindChildViewById6);
                                        View viewFindChildViewById7 = ViewBindings.findChildViewById(viewInflate, R.id.layoutSeekBarContainer);
                                        if (viewFindChildViewById7 != null) {
                                            rp1.a(viewFindChildViewById7);
                                            frameLayout.addView(constraintLayout);
                                        } else {
                                            i4 = R.id.layoutSeekBarContainer;
                                        }
                                    } else {
                                        i4 = R.id.layoutPlayerCoverContainer;
                                    }
                                } else {
                                    i4 = R.id.layoutPlayerControls;
                                }
                            } else {
                                i = R.id.txtTrackListSize;
                            }
                            throw new NullPointerException("Missing required view with ID: ".concat(viewFindChildViewById4.getResources().getResourceName(i)));
                        }
                        i4 = R.id.layoutPlayerAccessories;
                    }
                }
            } else {
                i4 = R.id.clSeekBarDetailsBadgeContainer;
            }
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i4)));
        }
        c31 c31Var2 = this.B;
        kb.c(c31Var2);
        FrameLayout frameLayout2 = (FrameLayout) c31Var2.a.findViewById(R.id.flPlayerControlRoot);
        View viewInflate2 = getLayoutInflater().inflate(R.layout.layout_player_control, (ViewGroup) null, false);
        View viewFindChildViewById8 = ViewBindings.findChildViewById(viewInflate2, R.id.clSeekBarDetailsBadgeContainer);
        if (viewFindChildViewById8 != null) {
            zp1.a(viewFindChildViewById8);
            View viewFindChildViewById9 = ViewBindings.findChildViewById(viewInflate2, R.id.layoutAppBar);
            if (viewFindChildViewById9 != null) {
                op1.a(viewFindChildViewById9);
                View viewFindChildViewById10 = ViewBindings.findChildViewById(viewInflate2, R.id.layoutPlayerAccessories);
                if (viewFindChildViewById10 != null) {
                    if (((AppCompatImageView) ViewBindings.findChildViewById(viewFindChildViewById10, R.id.imgDownloadFile)) == null) {
                        i3 = R.id.imgDownloadFile;
                    } else if (((AppCompatImageView) ViewBindings.findChildViewById(viewFindChildViewById10, R.id.imgDrivingMode)) == null) {
                        i3 = R.id.imgDrivingMode;
                    } else if (((AppCompatImageView) ViewBindings.findChildViewById(viewFindChildViewById10, R.id.imgIndex)) == null) {
                        i3 = R.id.imgIndex;
                    } else if (((LinearLayout) ViewBindings.findChildViewById(viewFindChildViewById10, R.id.llDownloadFile)) == null) {
                        i3 = R.id.llDownloadFile;
                    } else if (((LinearLayout) ViewBindings.findChildViewById(viewFindChildViewById10, R.id.llDrivingMode)) == null) {
                        i3 = R.id.llDrivingMode;
                    } else if (((LinearLayout) ViewBindings.findChildViewById(viewFindChildViewById10, R.id.llIndexContainer)) != null) {
                        View viewFindChildViewById11 = ViewBindings.findChildViewById(viewFindChildViewById10, R.id.prgItemDlProgress);
                        if (viewFindChildViewById11 != null) {
                            int i5 = R.id.imgProgressCross;
                            if (((AppCompatImageView) ViewBindings.findChildViewById(viewFindChildViewById11, R.id.imgProgressCross)) != null) {
                                if (((CircularProgressBar) ViewBindings.findChildViewById(viewFindChildViewById11, R.id.prgDownloadProgress)) != null) {
                                    if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById10, R.id.txtDownloadFile)) == null) {
                                        i3 = R.id.txtDownloadFile;
                                    } else if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById10, R.id.txtDrivingMode)) == null) {
                                        i3 = R.id.txtDrivingMode;
                                    } else if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById10, R.id.txtIndex)) != null) {
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) viewInflate2;
                                        View viewFindChildViewById12 = ViewBindings.findChildViewById(viewInflate2, R.id.layoutPlayerControls);
                                        if (viewFindChildViewById12 != null) {
                                            pp1.a(viewFindChildViewById12);
                                            View viewFindChildViewById13 = ViewBindings.findChildViewById(viewInflate2, R.id.layoutPlayerCoverContainer);
                                            if (viewFindChildViewById13 != null) {
                                                qp1.a(viewFindChildViewById13);
                                                View viewFindChildViewById14 = ViewBindings.findChildViewById(viewInflate2, R.id.layoutSectionDetails);
                                                if (viewFindChildViewById14 != null) {
                                                    if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById14, R.id.txtPartsSlash)) == null) {
                                                        i2 = R.id.txtPartsSlash;
                                                    } else if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById14, R.id.txtSectionTitle)) == null) {
                                                        i2 = R.id.txtSectionTitle;
                                                    } else if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById14, R.id.txtTrackIndex)) == null) {
                                                        i2 = R.id.txtTrackIndex;
                                                    } else if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById14, R.id.txtTrackListSize)) != null) {
                                                        View viewFindChildViewById15 = ViewBindings.findChildViewById(viewInflate2, R.id.layoutSeekBarContainer);
                                                        if (viewFindChildViewById15 != null) {
                                                            rp1.a(viewFindChildViewById15);
                                                            frameLayout2.addView(constraintLayout2);
                                                        } else {
                                                            i4 = R.id.layoutSeekBarContainer;
                                                        }
                                                    } else {
                                                        i2 = R.id.txtTrackListSize;
                                                    }
                                                    throw new NullPointerException("Missing required view with ID: ".concat(viewFindChildViewById14.getResources().getResourceName(i2)));
                                                }
                                                i4 = R.id.layoutSectionDetails;
                                            } else {
                                                i4 = R.id.layoutPlayerCoverContainer;
                                            }
                                        } else {
                                            i4 = R.id.layoutPlayerControls;
                                        }
                                    }
                                } else {
                                    i5 = R.id.prgDownloadProgress;
                                }
                            }
                            throw new NullPointerException("Missing required view with ID: ".concat(viewFindChildViewById11.getResources().getResourceName(i5)));
                        }
                        i3 = R.id.prgItemDlProgress;
                    } else {
                        i3 = R.id.llIndexContainer;
                    }
                    throw new NullPointerException("Missing required view with ID: ".concat(viewFindChildViewById10.getResources().getResourceName(i3)));
                }
                i4 = R.id.layoutPlayerAccessories;
            }
        } else {
            i4 = R.id.clSeekBarDetailsBadgeContainer;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i4)));
        c31 c31Var3 = this.B;
        kb.c(c31Var3);
        FrameLayout frameLayout3 = (FrameLayout) c31Var3.a.findViewById(R.id.flPlayerControlRoot);
        kb.e(frameLayout3, "binding.root.flPlayerControlRoot");
        z2(frameLayout3);
    }

    public final void h3() {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        t3(audioPlayerService.e());
        B2().d(true);
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
        kb.c(audioPlayerService2);
        audioPlayerService2.m().f.observe(getViewLifecycleOwner(), new ff(this, 0));
        c31 c31Var = this.B;
        kb.c(c31Var);
        ConstraintLayout constraintLayout = (ConstraintLayout) c31Var.a.findViewById(R.id.layoutPlayerControlContainer);
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: lh2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    oh2.a aVar = oh2.H;
                }
            });
        }
        c31 c31Var2 = this.B;
        kb.c(c31Var2);
        AppCompatImageView appCompatImageView = (AppCompatImageView) c31Var2.a.findViewById(R.id.imgArrowDown);
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new hw0(this, 2));
        }
        c31 c31Var3 = this.B;
        kb.c(c31Var3);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) c31Var3.a.findViewById(R.id.imgPlayPause);
        if (appCompatImageView2 != null) {
            appCompatImageView2.setOnClickListener(new jp0(this, 4));
        }
        c31 c31Var4 = this.B;
        kb.c(c31Var4);
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) c31Var4.a.findViewById(R.id.imgNext15Secs);
        int i = 11;
        if (appCompatImageView3 != null) {
            appCompatImageView3.setOnClickListener(new i20(this, i));
        }
        c31 c31Var5 = this.B;
        kb.c(c31Var5);
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) c31Var5.a.findViewById(R.id.imgPrev15Secs);
        if (appCompatImageView4 != null) {
            appCompatImageView4.setOnClickListener(new kz0(this, i));
        }
        c31 c31Var6 = this.B;
        kb.c(c31Var6);
        AppCompatImageView appCompatImageView5 = (AppCompatImageView) c31Var6.a.findViewById(R.id.imgToolbarMore);
        int i2 = 10;
        if (appCompatImageView5 != null) {
            appCompatImageView5.setOnClickListener(new lz0(this, i2));
        }
        c31 c31Var7 = this.B;
        kb.c(c31Var7);
        LinearLayout linearLayout = (LinearLayout) c31Var7.a.findViewById(R.id.llDownloadFile);
        int i3 = 7;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new ul3(this, i3));
        }
        AudioPlayerActivity audioPlayerActivity3 = this.i;
        kb.c(audioPlayerActivity3);
        AudioPlayerService audioPlayerService3 = audioPlayerActivity3.M;
        kb.c(audioPlayerService3);
        jp jpVarD = audioPlayerService3.d();
        boolean zG2 = G2();
        AudioPlayerActivity audioPlayerActivity4 = this.i;
        kb.c(audioPlayerActivity4);
        AudioPlayerService audioPlayerService4 = audioPlayerActivity4.M;
        kb.c(audioPlayerService4);
        boolean zIsMine = audioPlayerService4.d().isMine();
        AudioPlayerActivity audioPlayerActivity5 = this.i;
        kb.c(audioPlayerActivity5);
        AudioPlayerService audioPlayerService5 = audioPlayerActivity5.M;
        kb.c(audioPlayerService5);
        jp jpVarD2 = audioPlayerService5.d();
        AudioPlayerActivity audioPlayerActivity6 = this.i;
        kb.c(audioPlayerActivity6);
        AudioPlayerService audioPlayerService6 = audioPlayerActivity6.M;
        kb.c(audioPlayerService6);
        boolean zH = b50.h(jpVarD, zG2, zIsMine, J2(jpVarD2, audioPlayerService6.isRestricted()));
        int i4 = 8;
        if (zH) {
            c31 c31Var8 = this.B;
            kb.c(c31Var8);
            LinearLayout linearLayout2 = (LinearLayout) c31Var8.a.findViewById(R.id.llIndexContainerSample);
            if (linearLayout2 != null) {
                linearLayout2.setOnClickListener(new br1(this, i2));
            }
        } else {
            c31 c31Var9 = this.B;
            kb.c(c31Var9);
            LinearLayout linearLayout3 = (LinearLayout) c31Var9.a.findViewById(R.id.llIndexContainer);
            if (linearLayout3 != null) {
                linearLayout3.setOnClickListener(new xx(this, i4));
            }
        }
        AudioPlayerActivity audioPlayerActivity7 = this.i;
        kb.c(audioPlayerActivity7);
        AudioPlayerService audioPlayerService7 = audioPlayerActivity7.M;
        kb.c(audioPlayerService7);
        jp jpVarD3 = audioPlayerService7.d();
        boolean zG22 = G2();
        AudioPlayerActivity audioPlayerActivity8 = this.i;
        kb.c(audioPlayerActivity8);
        AudioPlayerService audioPlayerService8 = audioPlayerActivity8.M;
        kb.c(audioPlayerService8);
        boolean zIsMine2 = audioPlayerService8.d().isMine();
        AudioPlayerActivity audioPlayerActivity9 = this.i;
        kb.c(audioPlayerActivity9);
        AudioPlayerService audioPlayerService9 = audioPlayerActivity9.M;
        kb.c(audioPlayerService9);
        jp jpVarD4 = audioPlayerService9.d();
        AudioPlayerActivity audioPlayerActivity10 = this.i;
        kb.c(audioPlayerActivity10);
        AudioPlayerService audioPlayerService10 = audioPlayerActivity10.M;
        kb.c(audioPlayerService10);
        boolean zH2 = b50.h(jpVarD3, zG22, zIsMine2, J2(jpVarD4, audioPlayerService10.isRestricted()));
        int i5 = 9;
        if (zH2) {
            c31 c31Var10 = this.B;
            kb.c(c31Var10);
            LinearLayout linearLayout4 = (LinearLayout) c31Var10.a.findViewById(R.id.llDrivingModeSample);
            if (linearLayout4 != null) {
                linearLayout4.setOnClickListener(new lg3(this, i5));
            }
        } else {
            c31 c31Var11 = this.B;
            kb.c(c31Var11);
            LinearLayout linearLayout5 = (LinearLayout) c31Var11.a.findViewById(R.id.llDrivingMode);
            if (linearLayout5 != null) {
                linearLayout5.setOnClickListener(new vq1(this, i3));
            }
        }
        c31 c31Var12 = this.B;
        kb.c(c31Var12);
        LinearLayout linearLayout6 = (LinearLayout) c31Var12.a.findViewById(R.id.llPlaybackSpeedContainer);
        if (linearLayout6 != null) {
            linearLayout6.setOnClickListener(new jm3(this, i5));
        }
        c31 c31Var13 = this.B;
        kb.c(c31Var13);
        LinearLayout linearLayout7 = (LinearLayout) c31Var13.a.findViewById(R.id.llAutoTurnOffContainer);
        if (linearLayout7 != null) {
            linearLayout7.setOnClickListener(new im3(this, i3));
        }
        AudioPlayerActivity audioPlayerActivity11 = this.i;
        kb.c(audioPlayerActivity11);
        AudioPlayerService audioPlayerService11 = audioPlayerActivity11.M;
        kb.c(audioPlayerService11);
        jp jpVarD5 = audioPlayerService11.d();
        boolean zG23 = G2();
        AudioPlayerActivity audioPlayerActivity12 = this.i;
        kb.c(audioPlayerActivity12);
        AudioPlayerService audioPlayerService12 = audioPlayerActivity12.M;
        kb.c(audioPlayerService12);
        boolean zIsMine3 = audioPlayerService12.d().isMine();
        AudioPlayerActivity audioPlayerActivity13 = this.i;
        kb.c(audioPlayerActivity13);
        AudioPlayerService audioPlayerService13 = audioPlayerActivity13.M;
        kb.c(audioPlayerService13);
        jp jpVarD6 = audioPlayerService13.d();
        AudioPlayerActivity audioPlayerActivity14 = this.i;
        kb.c(audioPlayerActivity14);
        AudioPlayerService audioPlayerService14 = audioPlayerActivity14.M;
        kb.c(audioPlayerService14);
        if (b50.h(jpVarD5, zG23, zIsMine3, J2(jpVarD6, audioPlayerService14.isRestricted()))) {
            c31 c31Var14 = this.B;
            kb.c(c31Var14);
            AudioButtonView audioButtonView = (AudioButtonView) c31Var14.a.findViewById(R.id.btnControlBuyFullVersion);
            if (audioButtonView != null) {
                audioButtonView.setOnClickListener(new View.OnClickListener() { // from class: mh2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        oh2.a aVar = oh2.H;
                        gh2 gh2Var = ug1.a;
                        if (gh2Var != null) {
                            Bundle bundle = new Bundle();
                            bundle.putString("keyPurchaseWhere", "control");
                            gh2Var.c("ply_purchase_select", bundle);
                        }
                    }
                });
            }
        }
        c31 c31Var15 = this.B;
        kb.c(c31Var15);
        ((AppCompatImageView) c31Var15.a.findViewById(R.id.imgNext15Secs)).setOnTouchListener(new ce1(new x10(this, i4)));
        ((AppCompatImageView) c31Var15.a.findViewById(R.id.imgPrev15Secs)).setOnTouchListener(new ce1(new ty(this, 12)));
        xs2 xs2Var = new xs2();
        ys2 ys2Var = new ys2();
        c31 c31Var16 = this.B;
        kb.c(c31Var16);
        ((AppCompatSeekBar) c31Var16.a.findViewById(R.id.sbPlayerControllerSeekBar)).setOnSeekBarChangeListener(new rh2(xs2Var, this, ys2Var));
        if (j3()) {
            c3(true);
        } else {
            c3(false);
        }
        c31 c31Var17 = this.B;
        kb.c(c31Var17);
        ((AppCompatImageView) c31Var17.a.findViewById(R.id.imgArrowDown)).setContentDescription(getString(R.string.minimize));
        c31 c31Var18 = this.B;
        kb.c(c31Var18);
        ((AppCompatImageView) c31Var18.a.findViewById(R.id.imgToolbarMore)).setContentDescription(getString(R.string.more_option));
        c31 c31Var19 = this.B;
        kb.c(c31Var19);
        ((AppCompatImageView) c31Var19.a.findViewById(R.id.imgPrev15Secs)).setContentDescription(getString(R.string.previous_15_sec));
        c31 c31Var20 = this.B;
        kb.c(c31Var20);
        ((AppCompatImageView) c31Var20.a.findViewById(R.id.imgNext15Secs)).setContentDescription(getString(R.string.forward_15_sec));
        c31 c31Var21 = this.B;
        kb.c(c31Var21);
        ((AppCompatImageView) c31Var21.a.findViewById(R.id.imgAutoTurnOff)).setContentDescription(getString(R.string.auto_turn_off_title));
        c31 c31Var22 = this.B;
        kb.c(c31Var22);
        ((AppCompatImageView) c31Var22.a.findViewById(R.id.imgPlaybackSpeed)).setContentDescription(getString(R.string.playing_speed));
        AudioPlayerActivity audioPlayerActivity15 = this.i;
        kb.c(audioPlayerActivity15);
        AudioPlayerService audioPlayerService15 = audioPlayerActivity15.M;
        kb.c(audioPlayerService15);
        jp jpVarD7 = audioPlayerService15.d();
        boolean zG24 = G2();
        AudioPlayerActivity audioPlayerActivity16 = this.i;
        kb.c(audioPlayerActivity16);
        AudioPlayerService audioPlayerService16 = audioPlayerActivity16.M;
        kb.c(audioPlayerService16);
        boolean zIsMine4 = audioPlayerService16.d().isMine();
        AudioPlayerActivity audioPlayerActivity17 = this.i;
        kb.c(audioPlayerActivity17);
        AudioPlayerService audioPlayerService17 = audioPlayerActivity17.M;
        kb.c(audioPlayerService17);
        jp jpVarD8 = audioPlayerService17.d();
        AudioPlayerActivity audioPlayerActivity18 = this.i;
        kb.c(audioPlayerActivity18);
        AudioPlayerService audioPlayerService18 = audioPlayerActivity18.M;
        kb.c(audioPlayerService18);
        if (b50.h(jpVarD7, zG24, zIsMine4, J2(jpVarD8, audioPlayerService18.isRestricted()))) {
            AudioPlayerActivity audioPlayerActivity19 = this.i;
            kb.c(audioPlayerActivity19);
            AudioPlayerService audioPlayerService19 = audioPlayerActivity19.M;
            kb.c(audioPlayerService19);
            jp jpVarD9 = audioPlayerService19.d();
            c31 c31Var23 = this.B;
            kb.c(c31Var23);
            AudioButtonView audioButtonView2 = (AudioButtonView) c31Var23.a.findViewById(R.id.btnControlBuyFullVersion);
            kb.e(audioButtonView2, "binding.root.btnControlBuyFullVersion");
            mc mcVar = this.k;
            AudioPlayerActivity audioPlayerActivity20 = this.i;
            kb.c(audioPlayerActivity20);
            H2(jpVarD9, audioButtonView2, mcVar.Y(audioPlayerActivity20));
        }
    }

    public final boolean i3() {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        if (!audioPlayerActivity.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getBoolean("CdTimerActiveKey", false)) {
            return false;
        }
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        return audioPlayerActivity2.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getInt("TurnOffAlarmResultKey", -1) == -2;
    }

    @Override // dn0.a
    public final void j() {
        v3();
    }

    @Override // fj2.a
    public final void j1(com.google.android.material.bottomsheet.b bVar) {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        AudioPlayerService audioPlayerService = audioPlayerActivity2.M;
        kb.c(audioPlayerService);
        jp jpVarD = audioPlayerService.d();
        c31 c31Var = this.B;
        kb.c(c31Var);
        ((MainActivity) audioPlayerActivity).I0(jpVarD, (BookCoverImageView) c31Var.a.findViewById(R.id.imgControllerCover));
        bVar.dismissAllowingStateLoss();
        c cVar = new c(null);
        fi0 fi0Var = ql0.a;
        m80.f(ic.b(lz1.a), null, 0, new gj0(250L, cVar, null), 3);
    }

    public final boolean j3() {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        double d2 = audioPlayerActivity.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getFloat("PlaybackSpeedKey", 1.0f);
        Double.isNaN(d2);
        return Math.abs(d2 - 1.0d) >= 0.1d;
    }

    public final boolean k3() {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        if (!audioPlayerActivity.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getBoolean("CdTimerActiveKey", false)) {
            return false;
        }
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        if (audioPlayerActivity2.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getInt("TurnOffAlarmResultKey", -1) == -2) {
            return false;
        }
        AudioPlayerActivity audioPlayerActivity3 = this.i;
        kb.c(audioPlayerActivity3);
        return audioPlayerActivity3.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getInt("TurnOffAlarmResultKey", -1) != -1;
    }

    @Override // sj2.a
    public final void l() {
        b3(true);
    }

    public final void l3(boolean z) {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        FragmentFactory fragmentFactory = audioPlayerActivity.getSupportFragmentManager().getFragmentFactory();
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        Fragment fragmentInstantiate = fragmentFactory.instantiate(audioPlayerActivity2.getClassLoader(), xh2.class.getSimpleName());
        kb.e(fragmentInstantiate, "parentActivity.supportFr…pleName\n                )");
        E2().a().m();
        if (z) {
            c12 c12Var = new c12(false);
            c12Var.setDuration(500L);
            setExitTransition(c12Var);
            c12 c12Var2 = new c12(false);
            c12Var2.setDuration(500L);
            setReenterTransition(c12Var2);
            w2(fragmentInstantiate, R.id.fcSlideUpContainer, 0, 0, true);
        } else {
            w2(fragmentInstantiate, R.id.fcSlideUpContainer, R.anim.slide_in_top_fast, R.anim.slide_out_down_fast, false);
        }
        B2().d(false);
    }

    @Override // ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout.c
    public final void m1(SlidingUpPanelLayout.d dVar, SlidingUpPanelLayout.d dVar2) {
        int i = dVar2 == null ? -1 : b.a[dVar2.ordinal()];
        if (i != 1) {
            if (i == 2 && isVisible() && dVar != SlidingUpPanelLayout.d.COLLAPSED) {
                AudioPlayerActivity audioPlayerActivity = this.i;
                kb.c(audioPlayerActivity);
                AudioPlayerService audioPlayerService = audioPlayerActivity.M;
                kb.c(audioPlayerService);
                if (audioPlayerService.m().e instanceof uj2) {
                    getParentFragmentManager().beginTransaction().setCustomAnimations(0, 0).detach(this).commitAllowingStateLoss();
                    return;
                }
                return;
            }
            return;
        }
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        View currentFocus = audioPlayerActivity2.getCurrentFocus();
        if (qk2.u(currentFocus)) {
            qk2.s(currentFocus);
        }
        vh2 vh2VarF3 = f3();
        FragmentActivity fragmentActivity = vh2VarF3.c;
        if (fragmentActivity == null) {
            kb.m("activity");
            throw null;
        }
        mc mcVarA = vh2VarF3.a();
        Context context = vh2VarF3.d;
        if (context != null) {
            qk3.j(fragmentActivity, mcVarA.l0(context));
        } else {
            kb.m("context");
            throw null;
        }
    }

    public final void m3(boolean z) {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        FragmentFactory fragmentFactory = audioPlayerActivity.getSupportFragmentManager().getFragmentFactory();
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        Fragment fragmentInstantiate = fragmentFactory.instantiate(audioPlayerActivity2.getClassLoader(), ii2.class.getSimpleName());
        kb.e(fragmentInstantiate, "parentActivity.supportFr…pleName\n                )");
        E2().a().m();
        if (z) {
            c12 c12Var = new c12(false);
            c12Var.setDuration(500L);
            setExitTransition(c12Var);
            setReenterTransition(new Fade());
            c31 c31Var = this.B;
            kb.c(c31Var);
            View sharedElement = ((BookCoverImageView) c31Var.a.findViewById(R.id.imgControllerCover)).getSharedElement();
            kb.e(sharedElement, "binding.root.imgControllerCover.sharedElement");
            getParentFragmentManager().beginTransaction().addSharedElement(sharedElement, getResources().getString(R.string.control_cover_transition_name)).addToBackStack("PlayerControlFragment").replace(R.id.fcSlideUpContainer, fragmentInstantiate).commitAllowingStateLoss();
        } else {
            w2(fragmentInstantiate, R.id.fcSlideUpContainer, R.anim.slide_in_top_fast, R.anim.slide_out_down_fast, false);
        }
        B2().d(false);
    }

    public final void n3() {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        long duration = audioPlayerService.e().getDuration();
        c31 c31Var = this.B;
        kb.c(c31Var);
        AppCompatTextView appCompatTextView = (AppCompatTextView) c31Var.a.findViewById(R.id.txtSeekbarDurationTime);
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(duration / ((long) 60000)), Long.valueOf((duration / ((long) 1000)) % ((long) 60))}, 2));
        kb.e(str, "format(format, *args)");
        appCompatTextView.setText(zp3.j(str));
        c31 c31Var2 = this.B;
        kb.c(c31Var2);
        ((AppCompatSeekBar) c31Var2.a.findViewById(R.id.sbPlayerControllerSeekBar)).setMax((int) duration);
    }

    public final void o3() {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        audioPlayerService.m().m();
        y3();
        x3();
        if (i3()) {
            s3();
        }
        ug1.f("control");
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
        qk3.a().observe(this, new t0(this, 2));
        this.j.observe(this, new Observer() { // from class: nh2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                oh2 oh2Var = this.a;
                Boolean bool = (Boolean) obj;
                oh2.a aVar = oh2.H;
                kb.f(oh2Var, "this$0");
                kb.e(bool, "confirm");
                if (bool.booleanValue()) {
                    oh2Var.v3();
                }
            }
        });
        getArguments();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.fragment_player_control, viewGroup, false);
        if (viewInflate == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        this.B = new c31(frameLayout);
        return frameLayout;
    }

    @Override // defpackage.gf, defpackage.ah2, androidx.fragment.app.Fragment
    public final /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        u2();
    }

    @Override // defpackage.gf, ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout.c
    public final void onPanelSlide(View view, float f2) {
        super.onPanelSlide(view, f2);
        c31 c31Var = this.B;
        kb.c(c31Var);
        View viewFindViewById = c31Var.a.findViewById(R.id.layoutAppBar).findViewById(R.id.toolbarLayout);
        viewFindViewById.setAlpha(f2);
        if (f2 == 0.0f) {
            viewFindViewById.setVisibility(8);
        } else if (f2 < 1.0f) {
            viewFindViewById.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.F = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.F) {
            return;
        }
        d3();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.D.b();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        kb.f(view, Promotion.ACTION_VIEW);
        super.onViewCreated(view, bundle);
        g3();
        d3();
        h3();
        if (K2()) {
            return;
        }
        this.b.setValue(Boolean.TRUE);
    }

    @Override // nt.a
    public final void p0() {
        a3(false);
    }

    @Override // dn0.a
    public final void p1() {
        v3();
    }

    public final void p3() {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        audioPlayerService.m().n();
        y3();
        x3();
        if (i3()) {
            s3();
        }
        ug1.e("control");
    }

    public final void q3() {
        y3();
        B2().i();
        x3();
        if (i3()) {
            s3();
        }
    }

    public final void r3() {
        vh2 vh2VarF3 = f3();
        c31 c31Var = this.B;
        kb.c(c31Var);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kb.e(fragmentActivityRequireActivity, "requireActivity()");
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        jp jpVarD = audioPlayerService.d();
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
        jp jpVarD2 = audioPlayerService3.d();
        AudioPlayerActivity audioPlayerActivity4 = this.i;
        kb.c(audioPlayerActivity4);
        AudioPlayerService audioPlayerService4 = audioPlayerActivity4.M;
        kb.c(audioPlayerService4);
        boolean zJ2 = J2(jpVarD2, audioPlayerService4.isRestricted());
        boolean z = true;
        if ((zG2 || !jpVarD.hasAudioFileOnLocal() || zJ2 || zIsMine) && (jpVarD.hasAudioFileOnLocal() || jpVarD.getSampleAudioFiles().size() <= 0)) {
            z = false;
        }
        vh2VarF3.c(c31Var, fragmentActivityRequireActivity, z);
        if (K2()) {
            return;
        }
        FragmentActivity fragmentActivity = f3().c;
        if (fragmentActivity != null) {
            qk3.e(fragmentActivity);
        } else {
            kb.m("activity");
            throw null;
        }
    }

    public final void s3() {
        c31 c31Var = this.B;
        kb.c(c31Var);
        AppCompatTextView appCompatTextView = (AppCompatTextView) c31Var.a.findViewById(R.id.txtAutoTurnOff);
        long jE3 = e3();
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(jE3 / ((long) 60000)), Long.valueOf((jE3 / ((long) 1000)) % ((long) 60))}, 2));
        kb.e(str, "format(format, *args)");
        appCompatTextView.setText(zp3.j(str));
    }

    public final void t3(zn znVar) {
        Animation animationLoadAnimation;
        u3();
        n3();
        y3();
        B2().e();
        B2().i();
        x3();
        aj2.a(this.D, new e(this), 0L, 14);
        f fVar = new f(null);
        fi0 fi0Var = ql0.a;
        xa0 xa0VarB = ic.b(lz1.a);
        gj0 gj0Var = new gj0(100L, fVar, null);
        m80.f(xa0VarB, null, 0, gj0Var, 3);
        c31 c31Var = this.B;
        kb.c(c31Var);
        AppCompatTextView appCompatTextView = (AppCompatTextView) c31Var.a.findViewById(R.id.txtSectionTitle);
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        appCompatTextView.setText(audioPlayerService.e().getTitle());
        c31 c31Var2 = this.B;
        kb.c(c31Var2);
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) c31Var2.a.findViewById(R.id.txtTrackIndex);
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
        kb.c(audioPlayerService2);
        appCompatTextView2.setText(zp3.i(audioPlayerService2.e().getSequenceNo() + 1));
        c31 c31Var3 = this.B;
        kb.c(c31Var3);
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) c31Var3.a.findViewById(R.id.txtToolbarTitle);
        AudioPlayerActivity audioPlayerActivity3 = this.i;
        kb.c(audioPlayerActivity3);
        AudioPlayerService audioPlayerService3 = audioPlayerActivity3.M;
        kb.c(audioPlayerService3);
        appCompatTextView3.setText(audioPlayerService3.d().getTitle());
        c31 c31Var4 = this.B;
        kb.c(c31Var4);
        ((AppCompatTextView) c31Var4.a.findViewById(R.id.txtSectionTitle)).setText(znVar.getTitle());
        c31 c31Var5 = this.B;
        kb.c(c31Var5);
        ((AppCompatTextView) c31Var5.a.findViewById(R.id.txtSectionTitle)).setSelected(true);
        c31 c31Var6 = this.B;
        kb.c(c31Var6);
        c31 c31Var7 = this.B;
        kb.c(c31Var7);
        View[] viewArr = {(AppCompatTextView) c31Var6.a.findViewById(R.id.txtToolbarTitle), (AppCompatTextView) c31Var7.a.findViewById(R.id.txtSectionTitle)};
        View view = viewArr[0];
        Context context = view != null ? view.getContext() : null;
        if (context != null && (animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.fade_in)) != null) {
            animationLoadAnimation.setFillAfter(true);
            for (int i = 0; i < 2; i++) {
                View view2 = viewArr[i];
                if (view2 != null) {
                    view2.startAnimation(animationLoadAnimation);
                }
            }
        }
        AudioPlayerActivity audioPlayerActivity4 = this.i;
        kb.c(audioPlayerActivity4);
        AudioPlayerService audioPlayerService4 = audioPlayerActivity4.M;
        kb.c(audioPlayerService4);
        jp jpVarD = audioPlayerService4.d();
        boolean zG2 = G2();
        AudioPlayerActivity audioPlayerActivity5 = this.i;
        kb.c(audioPlayerActivity5);
        AudioPlayerService audioPlayerService5 = audioPlayerActivity5.M;
        kb.c(audioPlayerService5);
        boolean zIsMine = audioPlayerService5.d().isMine();
        AudioPlayerActivity audioPlayerActivity6 = this.i;
        kb.c(audioPlayerActivity6);
        AudioPlayerService audioPlayerService6 = audioPlayerActivity6.M;
        kb.c(audioPlayerService6);
        jp jpVarD2 = audioPlayerService6.d();
        AudioPlayerActivity audioPlayerActivity7 = this.i;
        kb.c(audioPlayerActivity7);
        AudioPlayerService audioPlayerService7 = audioPlayerActivity7.M;
        kb.c(audioPlayerService7);
        if (b50.h(jpVarD, zG2, zIsMine, J2(jpVarD2, audioPlayerService7.isRestricted()))) {
            c31 c31Var8 = this.B;
            kb.c(c31Var8);
            AppCompatTextView appCompatTextView4 = (AppCompatTextView) c31Var8.a.findViewById(R.id.txtTrackListSize);
            AudioPlayerActivity audioPlayerActivity8 = this.i;
            kb.c(audioPlayerActivity8);
            AudioPlayerService audioPlayerService8 = audioPlayerActivity8.M;
            kb.c(audioPlayerService8);
            appCompatTextView4.setText(zp3.i(audioPlayerService8.d().getSampleAudioFiles().size()));
            return;
        }
        c31 c31Var9 = this.B;
        kb.c(c31Var9);
        AppCompatTextView appCompatTextView5 = (AppCompatTextView) c31Var9.a.findViewById(R.id.txtTrackListSize);
        AudioPlayerActivity audioPlayerActivity9 = this.i;
        kb.c(audioPlayerActivity9);
        AudioPlayerService audioPlayerService9 = audioPlayerActivity9.M;
        kb.c(audioPlayerService9);
        appCompatTextView5.setText(zp3.i(b50.f(audioPlayerService9.d()).size()));
        AudioPlayerFragmentViewModel audioPlayerFragmentViewModelE2 = E2();
        c31 c31Var10 = this.B;
        kb.c(c31Var10);
        CircularProgressBar circularProgressBar = (CircularProgressBar) c31Var10.a.findViewById(R.id.prgDownloadProgress);
        AudioPlayerActivity audioPlayerActivity10 = this.i;
        kb.c(audioPlayerActivity10);
        AudioPlayerService audioPlayerService10 = audioPlayerActivity10.M;
        kb.c(audioPlayerService10);
        jp jpVarD3 = audioPlayerService10.d();
        AudioPlayerActivity audioPlayerActivity11 = this.i;
        kb.c(audioPlayerActivity11);
        AudioPlayerService audioPlayerService11 = audioPlayerActivity11.M;
        kb.c(audioPlayerService11);
        this.C = new en0(audioPlayerFragmentViewModelE2, this, circularProgressBar, jpVarD3, audioPlayerService11.e());
        v3();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.gf, defpackage.ah2
    public final void u2() {
        this.G.clear();
    }

    public final void u3() {
        c31 c31Var = this.B;
        kb.c(c31Var);
        ((BookCoverImageView) c31Var.a.findViewById(R.id.imgControllerCover)).setAudioBookCover(true);
        c31 c31Var2 = this.B;
        kb.c(c31Var2);
        BookCoverImageView bookCoverImageView = (BookCoverImageView) c31Var2.a.findViewById(R.id.imgControllerCover);
        om omVar = E2().f;
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        boolean zIsAudioBook = audioPlayerService.d().isAudioBook();
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
        kb.c(audioPlayerService2);
        int id = audioPlayerService2.d().getId();
        AudioPlayerActivity audioPlayerActivity3 = this.i;
        kb.c(audioPlayerActivity3);
        AudioPlayerService audioPlayerService3 = audioPlayerActivity3.M;
        kb.c(audioPlayerService3);
        bookCoverImageView.y(omVar.b(zIsAudioBook, id, audioPlayerService3.d().getCoverUri()), false);
        AudioPlayerActivity audioPlayerActivity4 = this.i;
        kb.c(audioPlayerActivity4);
        if (audioPlayerActivity4.getResources().getBoolean(R.bool.isTablet)) {
            AudioPlayerActivity audioPlayerActivity5 = this.i;
            kb.c(audioPlayerActivity5);
            if (audioPlayerActivity5.getResources().getConfiguration().orientation != 2) {
                c31 c31Var3 = this.B;
                kb.c(c31Var3);
                AppCompatImageView appCompatImageView = (AppCompatImageView) c31Var3.a.findViewById(R.id.imgCoverTabletBackground);
                kb.e(appCompatImageView, "binding.root.imgCoverTabletBackground");
                L2(appCompatImageView);
            }
        }
    }

    @Override // fj2.a
    public final void v1(com.google.android.material.bottomsheet.b bVar) {
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        AudioPlayerService audioPlayerService = audioPlayerActivity2.M;
        kb.c(audioPlayerService);
        ((MainActivity) audioPlayerActivity).s0(audioPlayerService.d());
        bVar.dismissAllowingStateLoss();
    }

    public final void v3() {
        Context context;
        Animation animationLoadAnimation;
        Animation animationLoadAnimation2;
        en0 en0Var = this.C;
        if (en0Var == null) {
            kb.m("downloadStateSwitcher");
            throw null;
        }
        int i = 0;
        if (en0Var.b() instanceof cn0) {
            AudioPlayerFragmentViewModel audioPlayerFragmentViewModelE2 = E2();
            en0 en0Var2 = this.C;
            if (en0Var2 == null) {
                kb.m("downloadStateSwitcher");
                throw null;
            }
            audioPlayerFragmentViewModelE2.d(en0Var2);
            c31 c31Var = this.B;
            kb.c(c31Var);
            y53.l(R.anim.fade_in_fast, c31Var.a.findViewById(R.id.prgItemDlProgress));
            c31 c31Var2 = this.B;
            kb.c(c31Var2);
            y53.l(R.anim.fade_out_fast, (AppCompatImageView) c31Var2.a.findViewById(R.id.imgDownloadFile));
            c31 c31Var3 = this.B;
            kb.c(c31Var3);
            View viewFindViewById = c31Var3.a.findViewById(R.id.prgItemDlProgress);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            c31 c31Var4 = this.B;
            kb.c(c31Var4);
            AppCompatTextView appCompatTextView = (AppCompatTextView) c31Var4.a.findViewById(R.id.txtDownloadFile);
            if (appCompatTextView != null) {
                appCompatTextView.setText(getString(R.string.downloading));
            }
            c31 c31Var5 = this.B;
            kb.c(c31Var5);
            AppCompatImageView appCompatImageView = (AppCompatImageView) c31Var5.a.findViewById(R.id.imgDownloadFile);
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(8);
            }
            en0 en0Var3 = this.C;
            if (en0Var3 != null) {
                en0Var3.c();
                return;
            } else {
                kb.m("downloadStateSwitcher");
                throw null;
            }
        }
        c31 c31Var6 = this.B;
        kb.c(c31Var6);
        y53.l(R.anim.fade_in_fast, (AppCompatImageView) c31Var6.a.findViewById(R.id.imgDownloadFile));
        c31 c31Var7 = this.B;
        kb.c(c31Var7);
        y53.l(R.anim.fade_out_fast, c31Var7.a.findViewById(R.id.prgItemDlProgress));
        c31 c31Var8 = this.B;
        kb.c(c31Var8);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) c31Var8.a.findViewById(R.id.imgDownloadFile);
        if (appCompatImageView2 != null) {
            appCompatImageView2.setVisibility(0);
        }
        c31 c31Var9 = this.B;
        kb.c(c31Var9);
        View viewFindViewById2 = c31Var9.a.findViewById(R.id.prgItemDlProgress);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        AudioPlayerFragmentViewModel audioPlayerFragmentViewModelE22 = E2();
        en0 en0Var4 = this.C;
        if (en0Var4 == null) {
            kb.m("downloadStateSwitcher");
            throw null;
        }
        audioPlayerFragmentViewModelE22.g(en0Var4);
        if (isAdded()) {
            en0 en0Var5 = this.C;
            if (en0Var5 == null) {
                kb.m("downloadStateSwitcher");
                throw null;
            }
            dn0 dn0VarB = en0Var5.b();
            if (dn0VarB instanceof qm0) {
                c31 c31Var10 = this.B;
                kb.c(c31Var10);
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) c31Var10.a.findViewById(R.id.imgDownloadFile);
                if (appCompatImageView3 != null) {
                    appCompatImageView3.setImageResource(R.drawable.ic_downloaded);
                }
                c31 c31Var11 = this.B;
                kb.c(c31Var11);
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) c31Var11.a.findViewById(R.id.txtDownloadFile);
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setText(getString(R.string.downloaded));
                }
                c31 c31Var12 = this.B;
                kb.c(c31Var12);
                c31 c31Var13 = this.B;
                kb.c(c31Var13);
                View[] viewArr = {(AppCompatImageView) c31Var12.a.findViewById(R.id.imgDownloadFile), (AppCompatTextView) c31Var13.a.findViewById(R.id.txtDownloadFile)};
                View view = viewArr[0];
                context = view != null ? view.getContext() : null;
                if (context == null || (animationLoadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.fade_in_fast)) == null) {
                    return;
                }
                animationLoadAnimation2.setFillAfter(true);
                while (i < 2) {
                    View view2 = viewArr[i];
                    if (view2 != null) {
                        view2.startAnimation(animationLoadAnimation2);
                    }
                    i++;
                }
                return;
            }
            if (dn0VarB instanceof fn0) {
                c31 c31Var14 = this.B;
                kb.c(c31Var14);
                AppCompatImageView appCompatImageView4 = (AppCompatImageView) c31Var14.a.findViewById(R.id.imgDownloadFile);
                if (appCompatImageView4 != null) {
                    appCompatImageView4.setImageResource(R.drawable.ic_not_downloaded);
                }
                c31 c31Var15 = this.B;
                kb.c(c31Var15);
                AppCompatTextView appCompatTextView3 = (AppCompatTextView) c31Var15.a.findViewById(R.id.txtDownloadFile);
                if (appCompatTextView3 != null) {
                    appCompatTextView3.setText(getString(R.string.download_file));
                }
                c31 c31Var16 = this.B;
                kb.c(c31Var16);
                c31 c31Var17 = this.B;
                kb.c(c31Var17);
                View[] viewArr2 = {(AppCompatImageView) c31Var16.a.findViewById(R.id.imgDownloadFile), (AppCompatTextView) c31Var17.a.findViewById(R.id.txtDownloadFile)};
                View view3 = viewArr2[0];
                context = view3 != null ? view3.getContext() : null;
                if (context == null || (animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.fade_in_fast)) == null) {
                    return;
                }
                animationLoadAnimation.setFillAfter(true);
                while (i < 2) {
                    View view4 = viewArr2[i];
                    if (view4 != null) {
                        view4.startAnimation(animationLoadAnimation);
                    }
                    i++;
                }
            }
        }
    }

    public final void w3() {
        if (!j3()) {
            c3(false);
            return;
        }
        c3(true);
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        String strJ = zp3.j(String.valueOf(audioPlayerActivity.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getFloat("PlaybackSpeedKey", 1.0f)));
        c31 c31Var = this.B;
        kb.c(c31Var);
        AppCompatTextView appCompatTextView = (AppCompatTextView) c31Var.a.findViewById(R.id.txtPlaybackSpeed);
        StringBuilder sbA = p12.a(strJ);
        sbA.append(getString(R.string.playback_speed_x));
        appCompatTextView.setText(sbA.toString());
    }

    public final void x3() {
        c31 c31Var = this.B;
        kb.c(c31Var);
        AppCompatTextView appCompatTextView = (AppCompatTextView) c31Var.a.findViewById(R.id.txtSeekbarRemainingTime);
        long jE3 = e3();
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(jE3 / ((long) 60000)), Long.valueOf((jE3 / ((long) 1000)) % ((long) 60))}, 2));
        kb.e(str, "format(format, *args)");
        appCompatTextView.setText(zp3.j(str));
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        float f2 = audioPlayerActivity.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getFloat("PlaybackSpeedKey", 1.0f);
        if (f2 <= 1.0d) {
            c31 c31Var2 = this.B;
            kb.c(c31Var2);
            ((AppCompatTextView) c31Var2.a.findViewById(R.id.txtSeekbarRemainingTimeSpeed)).setVisibility(8);
            return;
        }
        c31 c31Var3 = this.B;
        kb.c(c31Var3);
        ((AppCompatTextView) c31Var3.a.findViewById(R.id.txtSeekbarRemainingTimeSpeed)).setVisibility(0);
        c31 c31Var4 = this.B;
        kb.c(c31Var4);
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) c31Var4.a.findViewById(R.id.txtSeekbarRemainingTimeSpeed);
        String str2 = String.format("(%s %.1f)", Arrays.copyOf(new Object[]{"سرعت", Float.valueOf(f2)}, 2));
        kb.e(str2, "format(format, *args)");
        appCompatTextView2.setText(zp3.j(str2));
    }

    @Override // sj2.a
    public final void y() {
        b3(true);
    }

    public final void y3() {
        c31 c31Var = this.B;
        kb.c(c31Var);
        AppCompatTextView appCompatTextView = (AppCompatTextView) c31Var.a.findViewById(R.id.txtSeekbarCurrentTime);
        AudioPlayerActivity audioPlayerActivity = this.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        long j = audioPlayerService.j();
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j / ((long) 60000)), Long.valueOf((j / ((long) 1000)) % ((long) 60))}, 2));
        kb.e(str, "format(format, *args)");
        appCompatTextView.setText(zp3.j(str));
        AudioPlayerActivity audioPlayerActivity2 = this.i;
        kb.c(audioPlayerActivity2);
        AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
        kb.c(audioPlayerService2);
        int iJ = audioPlayerService2.j();
        if (Build.VERSION.SDK_INT >= 24) {
            c31 c31Var2 = this.B;
            kb.c(c31Var2);
            ((AppCompatSeekBar) c31Var2.a.findViewById(R.id.sbPlayerControllerSeekBar)).setProgress(iJ, true);
        } else {
            c31 c31Var3 = this.B;
            kb.c(c31Var3);
            ((AppCompatSeekBar) c31Var3.a.findViewById(R.id.sbPlayerControllerSeekBar)).setProgress(iJ);
        }
    }
}
