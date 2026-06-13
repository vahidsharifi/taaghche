package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import defpackage.dn0;
import defpackage.fi2;
import defpackage.sj2;
import defpackage.vl1;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.components.progress.CircularProgressBar;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class wh1 extends FrameLayout implements sj2.a, dn0.a {
    public static final /* synthetic */ int e = 0;
    public xl1 a;
    public zn b;
    public ii2 c;
    public en0 d;

    public wh1(ii2 ii2Var, zn znVar) {
        kb.f(ii2Var, "parent");
        new LinkedHashMap();
        AudioPlayerActivity audioPlayerActivity = ii2Var.i;
        kb.c(audioPlayerActivity);
        super(audioPlayerActivity);
        this.c = ii2Var;
        this.b = znVar;
    }

    public static void a(wh1 wh1Var) {
        kb.f(wh1Var, "this$0");
        en0 en0Var = wh1Var.d;
        if (en0Var == null) {
            kb.m("dlStateSwitcher");
            throw null;
        }
        dn0 dn0VarB = en0Var.b();
        if (dn0VarB instanceof cn0) {
            ii2 ii2Var = wh1Var.c;
            if (ii2Var == null) {
                kb.m("parentFragment");
                throw null;
            }
            vl1.c cVar = vl1.c.a;
            en0 en0Var2 = wh1Var.d;
            if (en0Var2 != null) {
                ii2Var.z1(cVar, en0Var2, wh1Var.getActiveIndex());
                return;
            } else {
                kb.m("dlStateSwitcher");
                throw null;
            }
        }
        if (dn0VarB instanceof qm0) {
            ii2 ii2Var2 = wh1Var.c;
            if (ii2Var2 == null) {
                kb.m("parentFragment");
                throw null;
            }
            vl1.a aVar = vl1.a.a;
            en0 en0Var3 = wh1Var.d;
            if (en0Var3 != null) {
                ii2Var2.z1(aVar, en0Var3, wh1Var.getActiveIndex());
                return;
            } else {
                kb.m("dlStateSwitcher");
                throw null;
            }
        }
        if (dn0VarB instanceof fn0) {
            ii2 ii2Var3 = wh1Var.c;
            if (ii2Var3 == null) {
                kb.m("parentFragment");
                throw null;
            }
            vl1.b bVar = vl1.b.a;
            en0 en0Var4 = wh1Var.d;
            if (en0Var4 != null) {
                ii2Var3.z1(bVar, en0Var4, wh1Var.getActiveIndex());
            } else {
                kb.m("dlStateSwitcher");
                throw null;
            }
        }
    }

    private final int getActiveIndex() {
        ii2 ii2Var = this.c;
        if (ii2Var == null) {
            kb.m("parentFragment");
            throw null;
        }
        AudioPlayerActivity audioPlayerActivity = ii2Var.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        return audioPlayerService.h();
    }

    private final ConstraintLayout.LayoutParams getPlayPauseParams() {
        int iQ;
        int iQ2;
        Context context = getContext();
        kb.e(context, "context");
        if (zp3.h(context)) {
            Context context2 = getContext();
            kb.e(context2, "context");
            iQ = zp3.q(context2, 24);
        } else {
            Context context3 = getContext();
            kb.e(context3, "context");
            iQ = zp3.q(context3, 22);
        }
        Context context4 = getContext();
        kb.e(context4, "context");
        if (zp3.h(context4)) {
            Context context5 = getContext();
            kb.e(context5, "context");
            iQ2 = zp3.q(context5, 0);
        } else {
            Context context6 = getContext();
            kb.e(context6, "context");
            iQ2 = zp3.q(context6, 8);
        }
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(iQ, iQ);
        layoutParams.topToTop = 0;
        layoutParams.bottomToBottom = 0;
        layoutParams.leftToLeft = R.id.txtIndexRowNum;
        layoutParams.setMargins(0, iQ2, 0, 0);
        return layoutParams;
    }

    @Override // sj2.a
    public final void M0() {
        ii2 ii2Var = this.c;
        if (ii2Var == null) {
            kb.m("parentFragment");
            throw null;
        }
        ii2Var.f3(getActiveIndex());
        ii2 ii2Var2 = this.c;
        if (ii2Var2 == null) {
            kb.m("parentFragment");
            throw null;
        }
        ii2Var2.h3();
        ii2 ii2Var3 = this.c;
        if (ii2Var3 == null) {
            kb.m("parentFragment");
            throw null;
        }
        AudioPlayerActivity audioPlayerActivity = ii2Var3.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        e(audioPlayerService.e());
    }

    @Override // dn0.a
    public final void N() {
        c();
        d();
        ii2 ii2Var = this.c;
        if (ii2Var == null) {
            kb.m("parentFragment");
            throw null;
        }
        AudioPlayerActivity audioPlayerActivity = ii2Var.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        audioPlayerService.m().h();
    }

    @Override // sj2.a
    public final void W1() {
        ii2 ii2Var = this.c;
        if (ii2Var == null) {
            kb.m("parentFragment");
            throw null;
        }
        xl1 xl1Var = this.a;
        if (xl1Var == null) {
            kb.m("binding");
            throw null;
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) xl1Var.a.findViewById(R.id.imgIndexRowPlayPause);
        kb.e(appCompatImageView, "binding.root.imgIndexRowPlayPause");
        xl1 xl1Var2 = this.a;
        if (xl1Var2 == null) {
            kb.m("binding");
            throw null;
        }
        LProgressWheel lProgressWheel = (LProgressWheel) xl1Var2.a.findViewById(R.id.prgIndexRowLoading);
        kb.e(lProgressWheel, "binding.root.prgIndexRowLoading");
        ii2Var.Z2(appCompatImageView, lProgressWheel, false);
        ii2 ii2Var2 = this.c;
        if (ii2Var2 == null) {
            kb.m("parentFragment");
            throw null;
        }
        Integer numValueOf = Integer.valueOf(R.drawable.ic_pause_cl_taaghche);
        Integer numValueOf2 = Integer.valueOf(R.drawable.ic_play_cl_taaghche);
        ImageView[] imageViewArr = new ImageView[1];
        xl1 xl1Var3 = this.a;
        if (xl1Var3 == null) {
            kb.m("binding");
            throw null;
        }
        imageViewArr[0] = (AppCompatImageView) xl1Var3.a.findViewById(R.id.imgIndexRowPlayPause);
        ii2Var2.W2(numValueOf, numValueOf2, imageViewArr);
    }

    @Override // dn0.a
    public final void X() {
        c();
        ii2 ii2Var = this.c;
        if (ii2Var == null) {
            kb.m("parentFragment");
            throw null;
        }
        AudioPlayerActivity audioPlayerActivity = ii2Var.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        ii2Var.L1(audioPlayerService.e().getId());
        ii2 ii2Var2 = this.c;
        if (ii2Var2 == null) {
            kb.m("parentFragment");
            throw null;
        }
        AudioPlayerActivity audioPlayerActivity2 = ii2Var2.i;
        kb.c(audioPlayerActivity2);
        AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
        kb.c(audioPlayerService2);
        audioPlayerService2.m().h();
    }

    public final void b(boolean z) {
        if (z) {
            xl1 xl1Var = this.a;
            if (xl1Var != null) {
                xl1Var.a.setVisibility(0);
                return;
            } else {
                kb.m("binding");
                throw null;
            }
        }
        xl1 xl1Var2 = this.a;
        if (xl1Var2 != null) {
            xl1Var2.a.setVisibility(8);
        } else {
            kb.m("binding");
            throw null;
        }
    }

    public final void c() {
        en0 en0Var = this.d;
        if (en0Var == null) {
            kb.m("dlStateSwitcher");
            throw null;
        }
        if (en0Var.b() instanceof cn0) {
            en0 en0Var2 = this.d;
            if (en0Var2 == null) {
                kb.m("dlStateSwitcher");
                throw null;
            }
            en0Var2.c();
            xl1 xl1Var = this.a;
            if (xl1Var == null) {
                kb.m("binding");
                throw null;
            }
            xl1Var.a.findViewById(R.id.layoutIndexRowDownloadProgress).setVisibility(0);
            xl1 xl1Var2 = this.a;
            if (xl1Var2 != null) {
                ((AppCompatImageView) xl1Var2.a.findViewById(R.id.imgIndexRowDownload)).setVisibility(8);
                return;
            } else {
                kb.m("binding");
                throw null;
            }
        }
        xl1 xl1Var3 = this.a;
        if (xl1Var3 == null) {
            kb.m("binding");
            throw null;
        }
        ((AppCompatImageView) xl1Var3.a.findViewById(R.id.imgIndexRowDownload)).setVisibility(0);
        xl1 xl1Var4 = this.a;
        if (xl1Var4 == null) {
            kb.m("binding");
            throw null;
        }
        xl1Var4.a.findViewById(R.id.layoutIndexRowDownloadProgress).setVisibility(8);
        en0 en0Var3 = this.d;
        if (en0Var3 == null) {
            kb.m("dlStateSwitcher");
            throw null;
        }
        if (en0Var3.b() instanceof qm0) {
            xl1 xl1Var5 = this.a;
            if (xl1Var5 == null) {
                kb.m("binding");
                throw null;
            }
            ((AppCompatImageView) xl1Var5.a.findViewById(R.id.imgIndexRowDownload)).setImageResource(R.drawable.ic_delete);
        } else {
            en0 en0Var4 = this.d;
            if (en0Var4 == null) {
                kb.m("dlStateSwitcher");
                throw null;
            }
            if (en0Var4.b() instanceof fn0) {
                xl1 xl1Var6 = this.a;
                if (xl1Var6 == null) {
                    kb.m("binding");
                    throw null;
                }
                ((AppCompatImageView) xl1Var6.a.findViewById(R.id.imgIndexRowDownload)).setImageResource(R.drawable.ic_not_downloaded);
            }
        }
        en0 en0Var5 = this.d;
        if (en0Var5 != null) {
            en0Var5.a();
        } else {
            kb.m("dlStateSwitcher");
            throw null;
        }
    }

    public final void d() {
        xl1 xl1Var = this.a;
        if (xl1Var == null) {
            kb.m("binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) xl1Var.a.findViewById(R.id.txtIndexRowTitle);
        zn znVar = this.b;
        if (znVar == null) {
            kb.m("bookFile");
            throw null;
        }
        appCompatTextView.setText(znVar.getTitle());
        xl1 xl1Var2 = this.a;
        if (xl1Var2 == null) {
            kb.m("binding");
            throw null;
        }
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) xl1Var2.a.findViewById(R.id.txtIndexRowDuration);
        zn znVar2 = this.b;
        if (znVar2 == null) {
            kb.m("bookFile");
            throw null;
        }
        appCompatTextView2.setText(t81.j(znVar2.getDuration()));
        xl1 xl1Var3 = this.a;
        if (xl1Var3 == null) {
            kb.m("binding");
            throw null;
        }
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) xl1Var3.a.findViewById(R.id.txtIndexRowSize);
        zn znVar3 = this.b;
        if (znVar3 == null) {
            kb.m("bookFile");
            throw null;
        }
        appCompatTextView3.setText(t81.g(znVar3.getSize()));
        if (this.d != null) {
            ii2 ii2Var = this.c;
            if (ii2Var == null) {
                kb.m("parentFragment");
                throw null;
            }
            AudioPlayerFragmentViewModel audioPlayerFragmentViewModelE2 = ii2Var.E2();
            en0 en0Var = this.d;
            if (en0Var == null) {
                kb.m("dlStateSwitcher");
                throw null;
            }
            audioPlayerFragmentViewModelE2.g(en0Var);
        }
        ii2 ii2Var2 = this.c;
        if (ii2Var2 == null) {
            kb.m("parentFragment");
            throw null;
        }
        AudioPlayerFragmentViewModel audioPlayerFragmentViewModelE22 = ii2Var2.E2();
        xl1 xl1Var4 = this.a;
        if (xl1Var4 == null) {
            kb.m("binding");
            throw null;
        }
        CircularProgressBar circularProgressBar = (CircularProgressBar) xl1Var4.a.findViewById(R.id.prgIndexDownloadProgress);
        ii2 ii2Var3 = this.c;
        if (ii2Var3 == null) {
            kb.m("parentFragment");
            throw null;
        }
        AudioPlayerActivity audioPlayerActivity = ii2Var3.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        jp jpVarD = audioPlayerService.d();
        zn znVar4 = this.b;
        if (znVar4 == null) {
            kb.m("bookFile");
            throw null;
        }
        this.d = new en0(audioPlayerFragmentViewModelE22, this, circularProgressBar, jpVarD, znVar4);
        ii2 ii2Var4 = this.c;
        if (ii2Var4 == null) {
            kb.m("parentFragment");
            throw null;
        }
        AudioPlayerFragmentViewModel audioPlayerFragmentViewModelE23 = ii2Var4.E2();
        en0 en0Var2 = this.d;
        if (en0Var2 == null) {
            kb.m("dlStateSwitcher");
            throw null;
        }
        audioPlayerFragmentViewModelE23.d(en0Var2);
        c();
    }

    @Override // sj2.a
    public final void d1() {
        ii2 ii2Var = this.c;
        if (ii2Var == null) {
            kb.m("parentFragment");
            throw null;
        }
        xl1 xl1Var = this.a;
        if (xl1Var == null) {
            kb.m("binding");
            throw null;
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) xl1Var.a.findViewById(R.id.imgIndexRowPlayPause);
        kb.e(appCompatImageView, "binding.root.imgIndexRowPlayPause");
        xl1 xl1Var2 = this.a;
        if (xl1Var2 == null) {
            kb.m("binding");
            throw null;
        }
        LProgressWheel lProgressWheel = (LProgressWheel) xl1Var2.a.findViewById(R.id.prgIndexRowLoading);
        kb.e(lProgressWheel, "binding.root.prgIndexRowLoading");
        ii2Var.Z2(appCompatImageView, lProgressWheel, false);
        ii2 ii2Var2 = this.c;
        if (ii2Var2 == null) {
            kb.m("parentFragment");
            throw null;
        }
        Integer numValueOf = Integer.valueOf(R.drawable.ic_pause_cl_taaghche);
        Integer numValueOf2 = Integer.valueOf(R.drawable.ic_play_cl_taaghche);
        ImageView[] imageViewArr = new ImageView[1];
        xl1 xl1Var3 = this.a;
        if (xl1Var3 == null) {
            kb.m("binding");
            throw null;
        }
        imageViewArr[0] = (AppCompatImageView) xl1Var3.a.findViewById(R.id.imgIndexRowPlayPause);
        ii2Var2.W2(numValueOf, numValueOf2, imageViewArr);
    }

    public final void e(zn znVar) {
        this.b = znVar;
        d();
    }

    @Override // sj2.a
    public final void g() {
        ii2 ii2Var = this.c;
        if (ii2Var == null) {
            kb.m("parentFragment");
            throw null;
        }
        xl1 xl1Var = this.a;
        if (xl1Var == null) {
            kb.m("binding");
            throw null;
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) xl1Var.a.findViewById(R.id.imgIndexRowPlayPause);
        kb.e(appCompatImageView, "binding.root.imgIndexRowPlayPause");
        xl1 xl1Var2 = this.a;
        if (xl1Var2 == null) {
            kb.m("binding");
            throw null;
        }
        LProgressWheel lProgressWheel = (LProgressWheel) xl1Var2.a.findViewById(R.id.prgIndexRowLoading);
        kb.e(lProgressWheel, "binding.root.prgIndexRowLoading");
        ii2Var.Z2(appCompatImageView, lProgressWheel, true);
    }

    @Override // dn0.a
    public final void j() {
        c();
    }

    @Override // sj2.a
    public final void l() {
        ii2 ii2Var = this.c;
        if (ii2Var == null) {
            kb.m("parentFragment");
            throw null;
        }
        xl1 xl1Var = this.a;
        if (xl1Var == null) {
            kb.m("binding");
            throw null;
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) xl1Var.a.findViewById(R.id.imgIndexRowPlayPause);
        kb.e(appCompatImageView, "binding.root.imgIndexRowPlayPause");
        xl1 xl1Var2 = this.a;
        if (xl1Var2 == null) {
            kb.m("binding");
            throw null;
        }
        LProgressWheel lProgressWheel = (LProgressWheel) xl1Var2.a.findViewById(R.id.prgIndexRowLoading);
        kb.e(lProgressWheel, "binding.root.prgIndexRowLoading");
        ii2Var.Z2(appCompatImageView, lProgressWheel, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xl1 xl1VarA = xl1.a(LayoutInflater.from(getContext()), null);
        this.a = xl1VarA;
        addView(xl1VarA.a);
        xl1 xl1Var = this.a;
        if (xl1Var == null) {
            kb.m("binding");
            throw null;
        }
        ((AppCompatImageView) xl1Var.a.findViewById(R.id.imgIndexRowPlayPause)).setVisibility(0);
        xl1 xl1Var2 = this.a;
        if (xl1Var2 == null) {
            kb.m("binding");
            throw null;
        }
        ((AppCompatTextView) xl1Var2.a.findViewById(R.id.txtIndexRowNum)).setVisibility(4);
        xl1 xl1Var3 = this.a;
        if (xl1Var3 == null) {
            kb.m("binding");
            throw null;
        }
        xl1Var3.a.findViewById(R.id.vIndexRowBottomLine).setVisibility(4);
        xl1 xl1Var4 = this.a;
        if (xl1Var4 == null) {
            kb.m("binding");
            throw null;
        }
        ((AppCompatTextView) xl1Var4.a.findViewById(R.id.txtIndexRowTitle)).setSelected(true);
        Context context = getContext();
        kb.e(context, "context");
        if (!context.getResources().getBoolean(R.bool.isTablet)) {
            xl1 xl1Var5 = this.a;
            if (xl1Var5 == null) {
                kb.m("binding");
                throw null;
            }
            ConstraintLayout constraintLayout = xl1Var5.a;
            Context context2 = getContext();
            kb.e(context2, "context");
            constraintLayout.setPadding(0, 0, 0, (int) ((8 * context2.getResources().getDisplayMetrics().density) + 0.5f));
        }
        xl1 xl1Var6 = this.a;
        if (xl1Var6 == null) {
            kb.m("binding");
            throw null;
        }
        ((LProgressWheel) xl1Var6.a.findViewById(R.id.prgIndexRowLoading)).setLayoutParams(getPlayPauseParams());
        xl1 xl1Var7 = this.a;
        if (xl1Var7 == null) {
            kb.m("binding");
            throw null;
        }
        ((AppCompatImageView) xl1Var7.a.findViewById(R.id.imgIndexRowPlayPause)).setLayoutParams(getPlayPauseParams());
        d();
        xl1 xl1Var8 = this.a;
        if (xl1Var8 == null) {
            kb.m("binding");
            throw null;
        }
        xl1Var8.a.setOnClickListener(new lg3(this, 10));
        xl1 xl1Var9 = this.a;
        if (xl1Var9 == null) {
            kb.m("binding");
            throw null;
        }
        ((FrameLayout) xl1Var9.a.findViewById(R.id.flIndexRowDownloadContainer)).setOnClickListener(new kg3(this, 12));
        ii2 ii2Var = this.c;
        if (ii2Var == null) {
            kb.m("parentFragment");
            throw null;
        }
        AudioPlayerActivity audioPlayerActivity = ii2Var.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        MutableLiveData<sj2> mutableLiveData = audioPlayerService.m().f;
        ii2 ii2Var2 = this.c;
        if (ii2Var2 == null) {
            kb.m("parentFragment");
            throw null;
        }
        mutableLiveData.observe(ii2Var2, new Observer() { // from class: vh1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                wh1 wh1Var = this.a;
                sj2 sj2Var = (sj2) obj;
                int i = wh1.e;
                kb.f(wh1Var, "this$0");
                kb.e(sj2Var, "state");
                if (sj2Var instanceof bj2) {
                    wh1Var.g();
                    return;
                }
                if (sj2Var instanceof wh2) {
                    wh1Var.l();
                    return;
                }
                if (sj2Var instanceof fh2) {
                    wh1Var.y();
                    return;
                }
                if (sj2Var instanceof qj2) {
                    wh1Var.W1();
                    return;
                }
                if (sj2Var instanceof mj2) {
                    ii2 ii2Var3 = wh1Var.c;
                    if (ii2Var3 == null) {
                        kb.m("parentFragment");
                        throw null;
                    }
                    xl1 xl1Var10 = wh1Var.a;
                    if (xl1Var10 == null) {
                        kb.m("binding");
                        throw null;
                    }
                    AppCompatImageView appCompatImageView = (AppCompatImageView) xl1Var10.a.findViewById(R.id.imgIndexRowPlayPause);
                    kb.e(appCompatImageView, "binding.root.imgIndexRowPlayPause");
                    xl1 xl1Var11 = wh1Var.a;
                    if (xl1Var11 == null) {
                        kb.m("binding");
                        throw null;
                    }
                    LProgressWheel lProgressWheel = (LProgressWheel) xl1Var11.a.findViewById(R.id.prgIndexRowLoading);
                    kb.e(lProgressWheel, "binding.root.prgIndexRowLoading");
                    ii2Var3.Z2(appCompatImageView, lProgressWheel, false);
                    ii2 ii2Var4 = wh1Var.c;
                    if (ii2Var4 == null) {
                        kb.m("parentFragment");
                        throw null;
                    }
                    if (ii2Var4.F2().b) {
                        Context context3 = wh1Var.getContext();
                        kb.e(context3, "context");
                        if (!context3.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getBoolean("VolumeDialogDisplay", false)) {
                            ii2 ii2Var5 = wh1Var.c;
                            if (ii2Var5 == null) {
                                kb.m("parentFragment");
                                throw null;
                            }
                            AudioPlayerActivity audioPlayerActivity2 = ii2Var5.i;
                            kb.c(audioPlayerActivity2);
                            String string = wh1Var.getContext().getResources().getString(R.string.player_zero_volume_warning);
                            kb.e(string, "context.resources.getStr…ayer_zero_volume_warning)");
                            audioPlayerActivity2.g0(string);
                            Context context4 = wh1Var.getContext();
                            kb.e(context4, "context");
                            context4.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putBoolean("VolumeDialogDisplay", true).apply();
                        }
                    }
                    ii2 ii2Var6 = wh1Var.c;
                    if (ii2Var6 == null) {
                        kb.m("parentFragment");
                        throw null;
                    }
                    Integer numValueOf = Integer.valueOf(R.drawable.ic_pause_cl_taaghche);
                    Integer numValueOf2 = Integer.valueOf(R.drawable.ic_play_cl_taaghche);
                    ImageView[] imageViewArr = new ImageView[1];
                    xl1 xl1Var12 = wh1Var.a;
                    if (xl1Var12 == null) {
                        kb.m("binding");
                        throw null;
                    }
                    imageViewArr[0] = (AppCompatImageView) xl1Var12.a.findViewById(R.id.imgIndexRowPlayPause);
                    ii2Var6.W2(numValueOf, numValueOf2, imageViewArr);
                    return;
                }
                if (sj2Var instanceof rj2) {
                    wh1Var.M0();
                    return;
                }
                if (sj2Var instanceof uj2) {
                    wh1Var.d1();
                    return;
                }
                if (!(sj2Var instanceof gi2)) {
                    if (sj2Var instanceof fi2) {
                        fi2.a aVar = ((fi2) sj2Var).b;
                        kb.f(aVar, "type");
                        ii2 ii2Var7 = wh1Var.c;
                        if (ii2Var7 == null) {
                            kb.m("parentFragment");
                            throw null;
                        }
                        ii2Var7.T2(false, aVar);
                        xl1 xl1Var13 = wh1Var.a;
                        if (xl1Var13 == null) {
                            kb.m("binding");
                            throw null;
                        }
                        ((AppCompatImageView) xl1Var13.a.findViewById(R.id.imgIndexRowPlayPause)).setImageResource(R.drawable.ic_play_cl_taaghche);
                        ii2 ii2Var8 = wh1Var.c;
                        if (ii2Var8 == null) {
                            kb.m("parentFragment");
                            throw null;
                        }
                        xl1 xl1Var14 = wh1Var.a;
                        if (xl1Var14 == null) {
                            kb.m("binding");
                            throw null;
                        }
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) xl1Var14.a.findViewById(R.id.imgIndexRowPlayPause);
                        kb.e(appCompatImageView2, "binding.root.imgIndexRowPlayPause");
                        xl1 xl1Var15 = wh1Var.a;
                        if (xl1Var15 == null) {
                            kb.m("binding");
                            throw null;
                        }
                        LProgressWheel lProgressWheel2 = (LProgressWheel) xl1Var15.a.findViewById(R.id.prgIndexRowLoading);
                        kb.e(lProgressWheel2, "binding.root.prgIndexRowLoading");
                        ii2Var8.Z2(appCompatImageView2, lProgressWheel2, false);
                        return;
                    }
                    return;
                }
                Context context5 = wh1Var.getContext();
                kb.e(context5, "context");
                if (!context5.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getBoolean("FinishDialogDisplay", false)) {
                    ii2 ii2Var9 = wh1Var.c;
                    if (ii2Var9 == null) {
                        kb.m("parentFragment");
                        throw null;
                    }
                    AudioPlayerActivity audioPlayerActivity3 = ii2Var9.i;
                    kb.c(audioPlayerActivity3);
                    String string2 = wh1Var.getContext().getString(R.string.end_audio_book_reached);
                    kb.e(string2, "context.getString(R.string.end_audio_book_reached)");
                    audioPlayerActivity3.g0(string2);
                    Context context6 = wh1Var.getContext();
                    kb.e(context6, "context");
                    context6.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putBoolean("FinishDialogDisplay", true).apply();
                }
                ii2 ii2Var10 = wh1Var.c;
                if (ii2Var10 == null) {
                    kb.m("parentFragment");
                    throw null;
                }
                xl1 xl1Var16 = wh1Var.a;
                if (xl1Var16 == null) {
                    kb.m("binding");
                    throw null;
                }
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) xl1Var16.a.findViewById(R.id.imgIndexRowPlayPause);
                kb.e(appCompatImageView3, "binding.root.imgIndexRowPlayPause");
                xl1 xl1Var17 = wh1Var.a;
                if (xl1Var17 == null) {
                    kb.m("binding");
                    throw null;
                }
                LProgressWheel lProgressWheel3 = (LProgressWheel) xl1Var17.a.findViewById(R.id.prgIndexRowLoading);
                kb.e(lProgressWheel3, "binding.root.prgIndexRowLoading");
                ii2Var10.Z2(appCompatImageView3, lProgressWheel3, false);
                ii2 ii2Var11 = wh1Var.c;
                if (ii2Var11 == null) {
                    kb.m("parentFragment");
                    throw null;
                }
                Integer numValueOf3 = Integer.valueOf(R.drawable.ic_pause_cl_taaghche);
                Integer numValueOf4 = Integer.valueOf(R.drawable.ic_play_cl_taaghche);
                ImageView[] imageViewArr2 = new ImageView[1];
                xl1 xl1Var18 = wh1Var.a;
                if (xl1Var18 == null) {
                    kb.m("binding");
                    throw null;
                }
                imageViewArr2[0] = (AppCompatImageView) xl1Var18.a.findViewById(R.id.imgIndexRowPlayPause);
                ii2Var11.W2(numValueOf3, numValueOf4, imageViewArr2);
            }
        });
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        xl1 xl1Var10 = this.a;
        if (xl1Var10 == null) {
            kb.m("binding");
            throw null;
        }
        xl1Var10.a.setBackgroundColor(mcVarB.l0(getContext()));
        xl1 xl1Var11 = this.a;
        if (xl1Var11 == null) {
            kb.m("binding");
            throw null;
        }
        xl1Var11.a.findViewById(R.id.vIndexRowBottomLine).setBackgroundColor(mcVarB.r1(getContext()));
        xl1 xl1Var12 = this.a;
        if (xl1Var12 == null) {
            kb.m("binding");
            throw null;
        }
        ((LProgressWheel) xl1Var12.a.findViewById(R.id.prgIndexRowLoading)).setBarColor(mcVarB.H1(getContext()));
        int iH1 = mcVarB.H1(getContext());
        TextView[] textViewArr = new TextView[1];
        xl1 xl1Var13 = this.a;
        if (xl1Var13 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr[0] = (AppCompatTextView) xl1Var13.a.findViewById(R.id.txtIndexRowTitle);
        for (TextView textView : textViewArr) {
            if (textView != null) {
                textView.setTextColor(iH1);
            }
        }
        int iY = mcVarB.Y(getContext());
        ImageView[] imageViewArr = new ImageView[1];
        xl1 xl1Var14 = this.a;
        if (xl1Var14 == null) {
            kb.m("binding");
            throw null;
        }
        imageViewArr[0] = (AppCompatImageView) xl1Var14.a.findViewById(R.id.imgIndexRowPlayPause);
        for (ImageView imageView : imageViewArr) {
            if (imageView != null) {
                imageView.setColorFilter(iY);
            }
        }
        int iO1 = mcVarB.o1(getContext());
        TextView[] textViewArr2 = new TextView[2];
        xl1 xl1Var15 = this.a;
        if (xl1Var15 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr2[0] = (AppCompatTextView) xl1Var15.a.findViewById(R.id.txtIndexRowDuration);
        xl1 xl1Var16 = this.a;
        if (xl1Var16 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr2[1] = (AppCompatTextView) xl1Var16.a.findViewById(R.id.txtIndexRowSize);
        for (TextView textView2 : textViewArr2) {
            if (textView2 != null) {
                textView2.setTextColor(iO1);
            }
        }
        int iO12 = mcVarB.o1(getContext());
        ImageView[] imageViewArr2 = new ImageView[2];
        xl1 xl1Var17 = this.a;
        if (xl1Var17 == null) {
            kb.m("binding");
            throw null;
        }
        imageViewArr2[0] = (AppCompatImageView) xl1Var17.a.findViewById(R.id.imgIndexRowTimeOutline);
        xl1 xl1Var18 = this.a;
        if (xl1Var18 == null) {
            kb.m("binding");
            throw null;
        }
        imageViewArr2[1] = (AppCompatImageView) xl1Var18.a.findViewById(R.id.imgIndexRowDownload);
        for (ImageView imageView2 : imageViewArr2) {
            if (imageView2 != null) {
                imageView2.setColorFilter(iO12);
            }
        }
        if (Build.VERSION.SDK_INT >= 21) {
            xl1 xl1Var19 = this.a;
            if (xl1Var19 == null) {
                kb.m("binding");
                throw null;
            }
            FrameLayout frameLayout = (FrameLayout) xl1Var19.a.findViewById(R.id.flIndexRowDownloadContainer);
            xl1 xl1Var20 = this.a;
            if (xl1Var20 == null) {
                kb.m("binding");
                throw null;
            }
            frameLayout.setBackground(mcVarB.P(xl1Var20.a.getContext()));
        }
    }

    @Override // dn0.a
    public final void p1() {
        c();
    }

    @Override // sj2.a
    public final void y() {
        ii2 ii2Var = this.c;
        if (ii2Var == null) {
            kb.m("parentFragment");
            throw null;
        }
        xl1 xl1Var = this.a;
        if (xl1Var == null) {
            kb.m("binding");
            throw null;
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) xl1Var.a.findViewById(R.id.imgIndexRowPlayPause);
        kb.e(appCompatImageView, "binding.root.imgIndexRowPlayPause");
        xl1 xl1Var2 = this.a;
        if (xl1Var2 == null) {
            kb.m("binding");
            throw null;
        }
        LProgressWheel lProgressWheel = (LProgressWheel) xl1Var2.a.findViewById(R.id.prgIndexRowLoading);
        kb.e(lProgressWheel, "binding.root.prgIndexRowLoading");
        ii2Var.Z2(appCompatImageView, lProgressWheel, true);
    }

    public wh1(Context context, AttributeSet attributeSet) {
        kb.f(context, "context");
        kb.f(attributeSet, "attrs");
        new LinkedHashMap();
        super(context, attributeSet);
    }

    public wh1(Context context, AttributeSet attributeSet, int i) {
        kb.f(context, "context");
        kb.f(attributeSet, "attrs");
        new LinkedHashMap();
        super(context, attributeSet, i);
    }
}
