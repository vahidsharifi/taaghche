package defpackage;

import android.animation.ObjectAnimator;
import android.os.Handler;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.motion.widget.Key;
import defpackage.dn0;
import ir.mservices.presentation.components.progress.CircularProgressBar;
import ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class en0 implements nm0 {
    public final AudioPlayerFragmentViewModel a;
    public final dn0.a b;
    public final CircularProgressBar c;
    public final jp d;
    public final zn e;

    public en0(AudioPlayerFragmentViewModel audioPlayerFragmentViewModel, dn0.a aVar, CircularProgressBar circularProgressBar, jp jpVar, zn znVar) {
        kb.f(audioPlayerFragmentViewModel, "viewModel");
        kb.f(aVar, "statesAction");
        kb.f(jpVar, "activeBook");
        this.a = audioPlayerFragmentViewModel;
        this.b = aVar;
        this.c = circularProgressBar;
        this.d = jpVar;
        this.e = znVar;
    }

    @Override // defpackage.nm0
    public final void G0(wm0 wm0Var) {
        CircularProgressBar circularProgressBar;
        if (wm0Var == null || this.e.getDownloadId() != ((xm0) wm0Var).a) {
            return;
        }
        float fG = this.a.d.g(wm0Var);
        if (fG <= 2.0f || (circularProgressBar = this.c) == null) {
            return;
        }
        CircularProgressBar.g(circularProgressBar, fG, 500L, 12);
    }

    public final void a() {
        CircularProgressBar circularProgressBar = this.c;
        if (circularProgressBar != null) {
            circularProgressBar.clearAnimation();
        }
        CircularProgressBar circularProgressBar2 = this.c;
        if (circularProgressBar2 == null) {
            return;
        }
        circularProgressBar2.setProgress(0.0f);
    }

    public final dn0 b() {
        if (this.a.c(this.e)) {
            return new cn0(this.d, this.a);
        }
        AudioPlayerFragmentViewModel audioPlayerFragmentViewModel = this.a;
        zn znVar = this.e;
        audioPlayerFragmentViewModel.getClass();
        kb.f(znVar, "bookFile");
        wm0 wm0VarF = audioPlayerFragmentViewModel.d.f(znVar.getDownloadId());
        boolean z = false;
        if (wm0VarF != null && ((xm0) wm0VarF).f == 140) {
            z = true;
        }
        return z ? new qm0(this.d, this.a) : new fn0(this.d, this.a);
    }

    public final void c() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.c, Key.ROTATION, 0.0f, 360.0f);
        kb.e(objectAnimatorOfFloat, "ofFloat(progressBar, ANI…ATION_NAME, 0.0f, 360.0f)");
        objectAnimatorOfFloat.setDuration(1600L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.start();
        CircularProgressBar circularProgressBar = this.c;
        if (circularProgressBar != null) {
            CircularProgressBar.g(circularProgressBar, 2.0f, 500L, 12);
        }
    }

    public final void d() {
        jp jpVar = this.d;
        AudioPlayerFragmentViewModel audioPlayerFragmentViewModel = this.a;
        kb.f(jpVar, "bookWrapper");
        kb.f(audioPlayerFragmentViewModel, "viewModel");
        zn znVar = this.e;
        kb.f(znVar, "bookFile");
        int downloadId = znVar.getDownloadId();
        rm0 rm0Var = audioPlayerFragmentViewModel.d;
        wm0 wm0VarF = rm0Var.f(downloadId);
        if (wm0VarF != null) {
            rm0Var.s(downloadId);
            if (rm0Var.h(wm0VarF).intValue() == 8) {
                new Handler().post(new ap3(rm0Var, wm0VarF, 4));
            }
        }
        znVar.setDownloadId(-4);
        znVar.deleteFromStorage();
        ((he0) audioPlayerFragmentViewModel.c.c).c0(znVar);
        this.b.N();
    }

    public final void e() {
        this.a.d(this);
        jp jpVar = this.d;
        AudioPlayerFragmentViewModel audioPlayerFragmentViewModel = this.a;
        kb.f(jpVar, "bookWrapper");
        kb.f(audioPlayerFragmentViewModel, "viewModel");
        zn znVar = this.e;
        kb.f(znVar, "bookFile");
        if (jpVar.hasAudioFileOnLocal()) {
            rm0 rm0Var = audioPlayerFragmentViewModel.d;
            rm0Var.getClass();
            if (jpVar.hasAudioFileOnLocal()) {
                rm0Var.g = false;
                if (rm0Var.b(jpVar, znVar)) {
                    rm0Var.f.d(new xe(jpVar.getId(), znVar.getId()));
                }
            }
        }
        this.b.p1();
    }

    public final void f() {
        this.a.d(this);
        jp jpVar = this.d;
        AudioPlayerFragmentViewModel audioPlayerFragmentViewModel = this.a;
        kb.f(jpVar, "bookWrapper");
        kb.f(audioPlayerFragmentViewModel, "viewModel");
        zn znVar = this.e;
        kb.f(znVar, "bookFile");
        audioPlayerFragmentViewModel.d.p(znVar.getDownloadId());
        this.b.j();
        this.a.g(this);
    }

    @Override // defpackage.nm0
    public final void n0(wm0 wm0Var, int i) {
        Integer numValueOf = wm0Var != null ? Integer.valueOf(wm0Var.getStatus()) : null;
        boolean z = true;
        if ((numValueOf == null || numValueOf.intValue() != 150) && (numValueOf == null || numValueOf.intValue() != 130)) {
            z = false;
        }
        if (z) {
            if (this.e.getDownloadId() == wm0Var.getId()) {
                f();
                a();
                this.a.g(this);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 140 && this.e.getDownloadId() == wm0Var.getId()) {
            jp jpVar = this.d;
            AudioPlayerFragmentViewModel audioPlayerFragmentViewModel = this.a;
            kb.f(jpVar, "activeBook");
            kb.f(audioPlayerFragmentViewModel, "viewModel");
            kb.f(this.e, "bookFile");
            this.b.X();
            a();
            this.a.g(this);
        }
    }
}
