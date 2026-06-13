package ir.taaghche.player.ui.activity;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import com.google.android.exoplayer2.util.MimeTypes;
import defpackage.ef;
import defpackage.gf;
import defpackage.gh2;
import defpackage.jp;
import defpackage.kb;
import defpackage.kf;
import defpackage.ne3;
import defpackage.nf;
import defpackage.nj2;
import defpackage.oh2;
import defpackage.pa;
import defpackage.pj2;
import defpackage.pq0;
import defpackage.rt0;
import defpackage.sj2;
import defpackage.t42;
import defpackage.tj2;
import defpackage.ug1;
import defpackage.uj2;
import defpackage.um1;
import defpackage.wv2;
import defpackage.ye;
import defpackage.yf1;
import defpackage.zf1;
import defpackage.zn;
import ir.mservices.mybook.R;
import ir.taaghche.generics.base.MservicesActivity;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AudioPlayerActivity extends MservicesActivity implements ServiceConnection, zf1, yf1, tj2.a {
    public static final /* synthetic */ int S = 0;
    public boolean J;
    public boolean K;
    public boolean L;
    public AudioPlayerService M;
    public boolean N;
    public gf O;
    public tj2 P;
    public Observer<Boolean> Q;
    public um1 R;

    public static final class a implements Animation.AnimationListener {
        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
        @Override // android.view.animation.Animation.AnimationListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onAnimationEnd(android.view.animation.Animation r4) {
            /*
                r3 = this;
                java.lang.String r0 = "animation"
                defpackage.kb.f(r4, r0)
                ir.taaghche.player.ui.activity.AudioPlayerActivity r4 = ir.taaghche.player.ui.activity.AudioPlayerActivity.this
                r4.getClass()
                ir.taaghche.player.service.AudioPlayerService$a r4 = ir.taaghche.player.service.AudioPlayerService.G
                boolean r4 = ir.taaghche.player.service.AudioPlayerService.H
                r0 = 0
                if (r4 == 0) goto L4e
                ir.taaghche.player.ui.activity.AudioPlayerActivity r4 = ir.taaghche.player.ui.activity.AudioPlayerActivity.this
                boolean r4 = r4.d0()
                r1 = 1
                if (r4 == 0) goto L40
                ir.taaghche.player.ui.activity.AudioPlayerActivity r4 = ir.taaghche.player.ui.activity.AudioPlayerActivity.this
                r4.f0(r0)
                ir.taaghche.player.ui.activity.AudioPlayerActivity r4 = ir.taaghche.player.ui.activity.AudioPlayerActivity.this
                gf r2 = r4.O
                if (r2 == 0) goto L38
                ir.taaghche.player.service.AudioPlayerService r4 = r4.M
                defpackage.kb.c(r4)
                jp r4 = r4.d()
                boolean r4 = r4.hasAudioFileOnLocal()
                boolean r2 = r2.d
                if (r4 != r2) goto L38
                r4 = 1
                goto L39
            L38:
                r4 = 0
            L39:
                r4 = r4 ^ r1
                ir.taaghche.player.ui.activity.AudioPlayerActivity r1 = ir.taaghche.player.ui.activity.AudioPlayerActivity.this
                r1.b0(r0, r4)
                goto L6e
            L40:
                ir.taaghche.player.ui.activity.AudioPlayerActivity r4 = ir.taaghche.player.ui.activity.AudioPlayerActivity.this
                gf r4 = r4.O
                if (r4 == 0) goto L6e
                eh2 r4 = r4.B2()
                r4.d(r1)
                goto L6e
            L4e:
                ir.taaghche.player.ui.activity.AudioPlayerActivity r4 = ir.taaghche.player.ui.activity.AudioPlayerActivity.this
                boolean r4 = r4.d0()
                if (r4 == 0) goto L5b
                ir.taaghche.player.ui.activity.AudioPlayerActivity r4 = ir.taaghche.player.ui.activity.AudioPlayerActivity.this
                r4.f0(r0)
            L5b:
                ir.taaghche.player.ui.activity.AudioPlayerActivity r4 = ir.taaghche.player.ui.activity.AudioPlayerActivity.this
                android.view.View r1 = r4.B
                android.content.res.Resources r4 = r4.getResources()
                r2 = 2131166718(0x7f0705fe, float:1.794769E38)
                float r4 = r4.getDimension(r2)
                int r4 = (int) r4
                r1.setPadding(r0, r0, r0, r4)
            L6e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ir.taaghche.player.ui.activity.AudioPlayerActivity.a.onAnimationEnd(android.view.animation.Animation):void");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
            kb.f(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            kb.f(animation, "animation");
            AudioPlayerActivity.this.getClass();
            AudioPlayerActivity.this.A.setVisibility(0);
        }
    }

    public static final class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            kb.f(animation, "animation");
            AudioPlayerActivity audioPlayerActivity = AudioPlayerActivity.this;
            int i = AudioPlayerActivity.S;
            audioPlayerActivity.A.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
            kb.f(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            kb.f(animation, "animation");
        }
    }

    public AudioPlayerActivity() {
        new LinkedHashMap();
    }

    private final boolean c0() {
        return wv2.l() && this.e.d().subscriptionRemainingTime > 0;
    }

    @Override // ir.taaghche.generics.base.MservicesActivity
    public final void O(t42 t42Var) {
        kb.f(t42Var, "current");
        if (t42Var.F2()) {
            if (!this.C) {
                this.C = true;
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, getResources().getDimension(R.dimen.tab_bar_height), 0.0f);
                translateAnimation.setAnimationListener(new a());
                translateAnimation.setDuration(200L);
                translateAnimation.setFillAfter(true);
                this.A.startAnimation(translateAnimation);
            }
        } else if (this.C) {
            this.C = false;
            TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, 0.0f, getResources().getDimension(R.dimen.tab_bar_height));
            translateAnimation2.setAnimationListener(new b());
            translateAnimation2.setDuration(200L);
            AudioPlayerService.a aVar = AudioPlayerService.G;
            if (AudioPlayerService.H) {
                this.G.setPanelHeight((int) getResources().getDimension(R.dimen.player_panel_height));
            }
            this.B.setPadding(0, 0, 0, 0);
            this.A.startAnimation(translateAnimation2);
        }
        this.A.getMenu().getItem(this.z.b).setChecked(true);
    }

    public final void b0(final boolean z, final boolean z2) {
        getSupportFragmentManager().setFragmentFactory(new kf());
        if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
            int backStackEntryCount = getSupportFragmentManager().getBackStackEntryCount();
            for (int i = 0; i < backStackEntryCount; i++) {
                getSupportFragmentManager().popBackStack();
            }
        }
        Fragment fragmentInstantiate = getSupportFragmentManager().getFragmentFactory().instantiate(getClassLoader(), oh2.class.getSimpleName());
        kb.d(fragmentInstantiate, "null cannot be cast to non-null type ir.taaghche.player.ui.fragments.control.PlayerControlFragment");
        oh2 oh2Var = (oh2) fragmentInstantiate;
        this.O = oh2Var;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kb.e(supportFragmentManager, "supportFragmentManager");
        oh2Var.v2(supportFragmentManager, oh2Var, "PlayerControlFragment");
        Observer<Boolean> observer = new Observer() { // from class: cf
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                boolean z3 = z;
                AudioPlayerActivity audioPlayerActivity = this;
                boolean z4 = z2;
                Boolean bool = (Boolean) obj;
                int i2 = AudioPlayerActivity.S;
                kb.f(audioPlayerActivity, "this$0");
                kb.e(bool, "attached");
                if (bool.booleanValue()) {
                    if (z3) {
                        audioPlayerActivity.e0();
                    } else if (z4) {
                        if (audioPlayerActivity.P != null) {
                            AudioPlayerService audioPlayerService = audioPlayerActivity.M;
                            kb.c(audioPlayerService);
                            jp jpVarD = audioPlayerService.d();
                            jpVarD.setLastAudioFileIndex(0);
                            jpVarD.setLastAudioFilePosition(0);
                        }
                        gf gfVar = audioPlayerActivity.O;
                        if (gfVar != null) {
                            gfVar.U2();
                        }
                    }
                    df dfVar = new df(audioPlayerActivity, null);
                    fi0 fi0Var = ql0.a;
                    m80.f(ic.b(lz1.a), null, 0, new gj0(50L, dfVar, null), 3);
                }
            }
        };
        this.Q = observer;
        oh2Var.b.observe(this, observer);
    }

    @Override // defpackage.yf1
    public final void c(tj2.a aVar) {
        kb.f(aVar, "observer");
        AudioPlayerService audioPlayerService = this.M;
        kb.c(audioPlayerService);
        tj2 tj2VarM = audioPlayerService.m();
        tj2VarM.b.add(aVar);
        sj2 sj2Var = tj2VarM.e;
        if (sj2Var != null) {
            tj2VarM.g(sj2Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.yf1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d(int r5) {
        /*
            r4 = this;
            gf r0 = r4.O
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L49
            boolean r3 = r0.isAdded()
            if (r3 != 0) goto Ld
            goto L32
        Ld:
            ir.taaghche.player.ui.activity.AudioPlayerActivity r3 = r0.i
            defpackage.kb.c(r3)
            ir.taaghche.player.service.AudioPlayerService r3 = r3.M
            defpackage.kb.c(r3)
            jp r3 = r3.d()
            int r3 = r3.getId()
            if (r3 == r5) goto L22
            goto L32
        L22:
            ir.taaghche.player.ui.activity.AudioPlayerActivity r5 = r0.i
            defpackage.kb.c(r5)
            ir.taaghche.player.service.AudioPlayerService r5 = r5.M
            defpackage.kb.c(r5)
            boolean r5 = r5.u()
            if (r5 != 0) goto L34
        L32:
            r5 = 0
            goto L46
        L34:
            ir.taaghche.player.ui.activity.AudioPlayerActivity r5 = r0.i
            defpackage.kb.c(r5)
            ir.taaghche.player.service.AudioPlayerService r5 = r5.M
            defpackage.kb.c(r5)
            tj2 r5 = r5.m()
            sj2 r5 = r5.e
            boolean r5 = r5 instanceof defpackage.bj2
        L46:
            if (r5 != r1) goto L49
            goto L4a
        L49:
            r1 = 0
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.taaghche.player.ui.activity.AudioPlayerActivity.d(int):boolean");
    }

    public final boolean d0() {
        if (this.O != null) {
            return this.K;
        }
        return false;
    }

    public final void e0() {
        this.N = true;
        AudioPlayerService.a aVar = AudioPlayerService.G;
        Intent intent = new Intent(this, (Class<?>) AudioPlayerService.class);
        intent.setAction(null);
        if (Build.VERSION.SDK_INT >= 26) {
            startForegroundService(intent);
        } else {
            startService(intent);
        }
        tj2 tj2Var = this.P;
        if (tj2Var != null) {
            tj2Var.q(new nj2(tj2Var.a));
            AudioPlayerService audioPlayerService = tj2Var.a;
            Object systemService = audioPlayerService.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            kb.d(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            audioPlayerService.D = (AudioManager) systemService;
            audioPlayerService.r = new ye(audioPlayerService.l());
            tj2Var.a.o();
            tj2Var.j();
        }
        gh2 gh2Var = ug1.a;
        if (gh2Var != null) {
            gh2Var.c("ply_open", new Bundle());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.yf1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean f(int r5) {
        /*
            r4 = this;
            gf r0 = r4.O
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L49
            boolean r3 = r0.isAdded()
            if (r3 != 0) goto Ld
            goto L32
        Ld:
            ir.taaghche.player.ui.activity.AudioPlayerActivity r3 = r0.i
            defpackage.kb.c(r3)
            ir.taaghche.player.service.AudioPlayerService r3 = r3.M
            defpackage.kb.c(r3)
            jp r3 = r3.d()
            int r3 = r3.getId()
            if (r3 == r5) goto L22
            goto L32
        L22:
            ir.taaghche.player.ui.activity.AudioPlayerActivity r5 = r0.i
            defpackage.kb.c(r5)
            ir.taaghche.player.service.AudioPlayerService r5 = r5.M
            defpackage.kb.c(r5)
            boolean r5 = r5.u()
            if (r5 != 0) goto L34
        L32:
            r5 = 0
            goto L46
        L34:
            ir.taaghche.player.ui.activity.AudioPlayerActivity r5 = r0.i
            defpackage.kb.c(r5)
            ir.taaghche.player.service.AudioPlayerService r5 = r5.M
            defpackage.kb.c(r5)
            tj2 r5 = r5.m()
            sj2 r5 = r5.e
            boolean r5 = r5 instanceof defpackage.mj2
        L46:
            if (r5 != r1) goto L49
            goto L4a
        L49:
            r1 = 0
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.taaghche.player.ui.activity.AudioPlayerActivity.f(int):boolean");
    }

    public final void f0(boolean z) {
        if (this.O != null) {
            this.K = z;
        }
    }

    public final void g0(String str) {
        kb.f(str, "message");
        a(str, getResources().getString(R.string.player_warning_confirmed));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.yf1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h(int r5) {
        /*
            r4 = this;
            gf r0 = r4.O
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L49
            boolean r3 = r0.isAdded()
            if (r3 != 0) goto Ld
            goto L32
        Ld:
            ir.taaghche.player.ui.activity.AudioPlayerActivity r3 = r0.i
            defpackage.kb.c(r3)
            ir.taaghche.player.service.AudioPlayerService r3 = r3.M
            defpackage.kb.c(r3)
            jp r3 = r3.d()
            int r3 = r3.getId()
            if (r3 == r5) goto L22
            goto L32
        L22:
            ir.taaghche.player.ui.activity.AudioPlayerActivity r5 = r0.i
            defpackage.kb.c(r5)
            ir.taaghche.player.service.AudioPlayerService r5 = r5.M
            defpackage.kb.c(r5)
            boolean r5 = r5.u()
            if (r5 != 0) goto L34
        L32:
            r5 = 0
            goto L46
        L34:
            ir.taaghche.player.ui.activity.AudioPlayerActivity r5 = r0.i
            defpackage.kb.c(r5)
            ir.taaghche.player.service.AudioPlayerService r5 = r5.M
            defpackage.kb.c(r5)
            tj2 r5 = r5.m()
            sj2 r5 = r5.e
            boolean r5 = r5 instanceof defpackage.qj2
        L46:
            if (r5 != r1) goto L49
            goto L4a
        L49:
            r1 = 0
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.taaghche.player.ui.activity.AudioPlayerActivity.h(int):boolean");
    }

    public final void h0(jp jpVar) {
        tj2 tj2Var;
        AudioPlayerService audioPlayerService = this.M;
        kb.c(audioPlayerService);
        boolean zS = audioPlayerService.s(jpVar);
        AudioPlayerService audioPlayerService2 = this.M;
        kb.c(audioPlayerService2);
        boolean z = true;
        boolean z2 = audioPlayerService2.r() && jpVar.hasAudioFileOnLocal() != audioPlayerService2.d().hasAudioFileOnLocal();
        if (zS) {
            AudioPlayerService.a aVar = AudioPlayerService.G;
            if (AudioPlayerService.H) {
                AudioPlayerService audioPlayerService3 = this.M;
                kb.c(audioPlayerService3);
                if (audioPlayerService3.q(jpVar)) {
                    String string = getResources().getString(R.string.network_error);
                    kb.e(string, "resources.getString(R.string.network_error)");
                    g0(string);
                    return;
                }
                rt0 rt0Var = this.i;
                int id = jpVar.getId();
                AudioPlayerService audioPlayerService4 = this.M;
                kb.c(audioPlayerService4);
                jp jpVarD = audioPlayerService4.d();
                boolean zC0 = c0();
                AudioPlayerService audioPlayerService5 = this.M;
                kb.c(audioPlayerService5);
                boolean zIsMine = audioPlayerService5.d().isMine();
                AudioPlayerService audioPlayerService6 = this.M;
                kb.c(audioPlayerService6);
                jp jpVarD2 = audioPlayerService6.d();
                AudioPlayerService audioPlayerService7 = this.M;
                kb.c(audioPlayerService7);
                boolean z3 = !(zC0 || !jpVarD.hasAudioFileOnLocal() || ((jpVarD2.getCurrentPrice(audioPlayerService7.isRestricted()) > 0.0f ? 1 : (jpVarD2.getCurrentPrice(audioPlayerService7.isRestricted()) == 0.0f ? 0 : -1)) == 0) || zIsMine) || (!jpVarD.hasAudioFileOnLocal() && jpVarD.getSampleAudioFiles().size() > 0);
                AudioPlayerService audioPlayerService8 = this.M;
                kb.c(audioPlayerService8);
                rt0Var.d(new ne3(id, 3, z3, audioPlayerService8.d().isBorrowed()));
                rt0 rt0Var2 = this.i;
                AudioPlayerService audioPlayerService9 = this.M;
                kb.c(audioPlayerService9);
                rt0Var2.e(new pq0(audioPlayerService9.d().getId(), 3));
                gf gfVar = this.O;
                if (gfVar != null) {
                    AudioPlayerActivity audioPlayerActivity = gfVar.i;
                    kb.c(audioPlayerActivity);
                    AudioPlayerService audioPlayerService10 = audioPlayerActivity.M;
                    kb.c(audioPlayerService10);
                    tj2 tj2VarM = audioPlayerService10.m();
                    pj2 pj2Var = new pj2(tj2VarM.a);
                    tj2VarM.c.b();
                    AudioPlayerService audioPlayerService11 = tj2VarM.a;
                    audioPlayerService11.E(audioPlayerService11.d());
                    tj2VarM.c(tj2VarM.a.d());
                    tj2VarM.d = false;
                    tj2VarM.a.b();
                    sj2 sj2Var = tj2VarM.e;
                    if (sj2Var != null) {
                        sj2Var.p();
                    }
                    tj2VarM.d().b(1);
                    tj2VarM.e().a();
                    tj2VarM.q(pj2Var);
                    AudioPlayerActivity audioPlayerActivity2 = gfVar.i;
                    kb.c(audioPlayerActivity2);
                    AudioPlayerService audioPlayerService12 = audioPlayerActivity2.M;
                    kb.c(audioPlayerService12);
                    audioPlayerService12.l = jpVar;
                    AudioPlayerActivity audioPlayerActivity3 = gfVar.i;
                    kb.c(audioPlayerActivity3);
                    gfVar.I2(audioPlayerActivity3);
                    if (z2) {
                        gfVar.R2();
                    }
                    AudioPlayerActivity audioPlayerActivity4 = gfVar.i;
                    kb.c(audioPlayerActivity4);
                    AudioPlayerService audioPlayerService13 = audioPlayerActivity4.M;
                    kb.c(audioPlayerService13);
                    audioPlayerService13.m().j();
                    return;
                }
                return;
            }
        }
        AudioPlayerService audioPlayerService14 = this.M;
        kb.c(audioPlayerService14);
        if (audioPlayerService14.q(jpVar)) {
            AudioPlayerService.a aVar2 = AudioPlayerService.G;
            if (!AudioPlayerService.H) {
                String string2 = getResources().getString(R.string.network_error);
                kb.e(string2, "resources.getString(R.string.network_error)");
                g0(string2);
                return;
            }
        }
        AudioPlayerService.a aVar3 = AudioPlayerService.G;
        if (AudioPlayerService.H) {
            if (d0() || (tj2Var = this.P) == null) {
                return;
            }
            tj2Var.r();
            return;
        }
        AudioPlayerService audioPlayerService15 = this.M;
        kb.c(audioPlayerService15);
        audioPlayerService15.l = jpVar;
        b0(true, false);
        rt0 rt0Var3 = this.i;
        AudioPlayerService audioPlayerService16 = this.M;
        kb.c(audioPlayerService16);
        int id2 = audioPlayerService16.d().getId();
        AudioPlayerService audioPlayerService17 = this.M;
        kb.c(audioPlayerService17);
        jp jpVarD3 = audioPlayerService17.d();
        boolean zC02 = c0();
        AudioPlayerService audioPlayerService18 = this.M;
        kb.c(audioPlayerService18);
        boolean zIsMine2 = audioPlayerService18.d().isMine();
        AudioPlayerService audioPlayerService19 = this.M;
        kb.c(audioPlayerService19);
        jp jpVarD4 = audioPlayerService19.d();
        AudioPlayerService audioPlayerService20 = this.M;
        kb.c(audioPlayerService20);
        boolean z4 = jpVarD4.getCurrentPrice(audioPlayerService20.isRestricted()) == 0.0f;
        if ((zC02 || !jpVarD3.hasAudioFileOnLocal() || z4 || zIsMine2) && (jpVarD3.hasAudioFileOnLocal() || jpVarD3.getSampleAudioFiles().size() <= 0)) {
            z = false;
        }
        AudioPlayerService audioPlayerService21 = this.M;
        kb.c(audioPlayerService21);
        rt0Var3.d(new ne3(id2, 3, z, audioPlayerService21.d().isBorrowed()));
    }

    public final void i0() {
        gf gfVar = this.O;
        if (gfVar != null) {
            AudioPlayerFragmentViewModel audioPlayerFragmentViewModelE2 = gfVar.E2();
            AudioPlayerService audioPlayerService = this.M;
            kb.c(audioPlayerService);
            if (audioPlayerFragmentViewModelE2.b(audioPlayerService.d())) {
                AudioPlayerFragmentViewModel audioPlayerFragmentViewModelE22 = gfVar.E2();
                AudioPlayerService audioPlayerService2 = this.M;
                kb.c(audioPlayerService2);
                audioPlayerFragmentViewModelE22.f(audioPlayerService2.d());
            }
        }
    }

    public final void j0() {
        gf gfVar;
        AudioPlayerService.a aVar = AudioPlayerService.G;
        if (!AudioPlayerService.H || (gfVar = this.O) == null) {
            return;
        }
        gfVar.V2();
    }

    @Override // defpackage.yf1
    public final void l(tj2.a aVar) {
        kb.f(aVar, "observer");
        AudioPlayerService audioPlayerService = this.M;
        kb.c(audioPlayerService);
        audioPlayerService.m().b.remove(aVar);
    }

    @Override // tj2.a
    public final void o(jp jpVar, zn znVar, sj2 sj2Var) {
        if (sj2Var instanceof nj2) {
            if (this.N) {
                return;
            }
            b0(false, false);
        } else if (sj2Var instanceof uj2) {
            this.N = false;
        }
    }

    @Override // ir.taaghche.generics.base.MservicesActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getSupportFragmentManager().setFragmentFactory(new kf());
        bindService(new Intent(this, (Class<?>) AudioPlayerService.class), this, 1);
    }

    @Override // ir.taaghche.generics.base.MservicesActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        gf gfVar = this.O;
        if (gfVar != null) {
            gfVar.I2(this);
        }
        gf gfVar2 = this.O;
        if (gfVar2 != null) {
            gfVar2.m.a();
        }
        tj2 tj2Var = this.P;
        if (tj2Var != null) {
            tj2Var.b.clear();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        kb.d(iBinder, "null cannot be cast to non-null type ir.taaghche.player.service.AudioPlayerService.ServiceBinder");
        AudioPlayerService audioPlayerService = AudioPlayerService.this;
        this.M = audioPlayerService;
        kb.c(audioPlayerService);
        tj2 tj2VarM = audioPlayerService.m();
        this.P = tj2VarM;
        tj2VarM.b.add(this);
        sj2 sj2Var = tj2VarM.e;
        if (sj2Var != null) {
            tj2VarM.g(sj2Var);
        }
        AudioPlayerService.a aVar = AudioPlayerService.G;
        if (AudioPlayerService.H) {
            if (!(getSupportFragmentManager().findFragmentByTag("PlayerControlFragment") != null)) {
                b0(false, false);
            }
        }
        this.L = true;
        this.i.d(new nf(true));
        this.R = this.i.b(ne3.class).a(new ef(this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.L = false;
        this.i.d(new nf(false));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.yf1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean p(int r5) {
        /*
            r4 = this;
            gf r0 = r4.O
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L49
            boolean r3 = r0.isAdded()
            if (r3 != 0) goto Ld
            goto L32
        Ld:
            ir.taaghche.player.ui.activity.AudioPlayerActivity r3 = r0.i
            defpackage.kb.c(r3)
            ir.taaghche.player.service.AudioPlayerService r3 = r3.M
            defpackage.kb.c(r3)
            jp r3 = r3.d()
            int r3 = r3.getId()
            if (r3 == r5) goto L22
            goto L32
        L22:
            ir.taaghche.player.ui.activity.AudioPlayerActivity r5 = r0.i
            defpackage.kb.c(r5)
            ir.taaghche.player.service.AudioPlayerService r5 = r5.M
            defpackage.kb.c(r5)
            boolean r5 = r5.u()
            if (r5 != 0) goto L34
        L32:
            r5 = 0
            goto L46
        L34:
            ir.taaghche.player.ui.activity.AudioPlayerActivity r5 = r0.i
            defpackage.kb.c(r5)
            ir.taaghche.player.service.AudioPlayerService r5 = r5.M
            defpackage.kb.c(r5)
            tj2 r5 = r5.m()
            sj2 r5 = r5.e
            boolean r5 = r5 instanceof defpackage.nj2
        L46:
            if (r5 != r1) goto L49
            goto L4a
        L49:
            r1 = 0
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.taaghche.player.ui.activity.AudioPlayerActivity.p(int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.yf1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean q(int r5) {
        /*
            r4 = this;
            gf r0 = r4.O
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L49
            boolean r3 = r0.isAdded()
            if (r3 != 0) goto Ld
            goto L32
        Ld:
            ir.taaghche.player.ui.activity.AudioPlayerActivity r3 = r0.i
            defpackage.kb.c(r3)
            ir.taaghche.player.service.AudioPlayerService r3 = r3.M
            defpackage.kb.c(r3)
            jp r3 = r3.d()
            int r3 = r3.getId()
            if (r3 == r5) goto L22
            goto L32
        L22:
            ir.taaghche.player.ui.activity.AudioPlayerActivity r5 = r0.i
            defpackage.kb.c(r5)
            ir.taaghche.player.service.AudioPlayerService r5 = r5.M
            defpackage.kb.c(r5)
            boolean r5 = r5.u()
            if (r5 != 0) goto L34
        L32:
            r5 = 0
            goto L46
        L34:
            ir.taaghche.player.ui.activity.AudioPlayerActivity r5 = r0.i
            defpackage.kb.c(r5)
            ir.taaghche.player.service.AudioPlayerService r5 = r5.M
            defpackage.kb.c(r5)
            tj2 r5 = r5.m()
            sj2 r5 = r5.e
            boolean r5 = r5 instanceof defpackage.fh2
        L46:
            if (r5 != r1) goto L49
            goto L4a
        L49:
            r1 = 0
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.taaghche.player.ui.activity.AudioPlayerActivity.q(int):boolean");
    }

    @Override // defpackage.yf1
    public final void s(jp jpVar) {
        gh2 gh2Var;
        kb.f(jpVar, "bookWrapper");
        try {
            if (jpVar.getCoverUri() == null) {
                jpVar.setCoverUri(String.valueOf(this.b.b(jpVar.isAudioBook(), jpVar.getId(), jpVar.getCoverUri())));
            }
            h0(jpVar);
            if (jpVar.isSample() || (gh2Var = ug1.a) == null) {
                return;
            }
            gh2Var.getClass();
            gh2Var.c("ply_open", new Bundle());
        } catch (Exception e) {
            e.printStackTrace();
            pa.d(e);
            pa.i(e);
        }
    }
}
