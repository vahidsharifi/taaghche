package defpackage;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import defpackage.ii2;
import defpackage.oh2;
import defpackage.v0;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel;
import ir.taaghche.register.RegisterActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hw0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hw0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                iw0 iw0Var = (iw0) this.b;
                int i2 = 2;
                if (iw0Var.V) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                    valueAnimatorOfFloat.setDuration(200L);
                    valueAnimatorOfFloat.addUpdateListener(new gw0(iw0Var, i));
                    valueAnimatorOfFloat.start();
                    iw0Var.W.setVisibility(8);
                    iw0Var.V = false;
                    return;
                }
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
                valueAnimatorOfFloat2.setDuration(200L);
                valueAnimatorOfFloat2.addUpdateListener(new n6(iw0Var, i2));
                valueAnimatorOfFloat2.start();
                iw0Var.W.setVisibility(0);
                iw0Var.V = true;
                return;
            case 1:
                v0.b bVar = (v0.b) this.b;
                MainActivity mainActivity = (MainActivity) v0.this.getActivity();
                dl2 dl2Var = bl2.a;
                if (dl2Var != null) {
                    dl2Var.c("pf_confirm_logout", null);
                }
                mainActivity.t0();
                v0.this.g.e(new ht2(6));
                v0 v0Var = v0.this;
                v0Var.E = false;
                qk3.j(mainActivity, v0Var.B2(qk3.b()));
                AudioPlayerService.a aVar = AudioPlayerService.G;
                if (AudioPlayerService.H) {
                    mainActivity.j0();
                    mainActivity.i0();
                    return;
                }
                return;
            case 2:
                oh2 oh2Var = (oh2) this.b;
                oh2.a aVar2 = oh2.H;
                kb.f(oh2Var, "this$0");
                oh2Var.A2(false);
                return;
            case 3:
                ii2 ii2Var = (ii2) this.b;
                ii2.a aVar3 = ii2.K;
                kb.f(ii2Var, "this$0");
                AudioPlayerFragmentViewModel audioPlayerFragmentViewModelE2 = ii2Var.E2();
                AudioPlayerActivity audioPlayerActivity = ii2Var.i;
                kb.c(audioPlayerActivity);
                AudioPlayerService audioPlayerService = audioPlayerActivity.M;
                kb.c(audioPlayerService);
                if (audioPlayerFragmentViewModelE2.b(audioPlayerService.d())) {
                    AudioPlayerFragmentViewModel audioPlayerFragmentViewModelE22 = ii2Var.E2();
                    AudioPlayerActivity audioPlayerActivity2 = ii2Var.i;
                    kb.c(audioPlayerActivity2);
                    AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
                    kb.c(audioPlayerService2);
                    audioPlayerFragmentViewModelE22.f(audioPlayerService2.d());
                    wi2 wi2Var = ii2Var.D;
                    if (wi2Var == null) {
                        kb.m("indexRvAdapter");
                        throw null;
                    }
                    wi2Var.notifyDataSetChanged();
                } else {
                    AudioPlayerFragmentViewModel audioPlayerFragmentViewModelE23 = ii2Var.E2();
                    AudioPlayerActivity audioPlayerActivity3 = ii2Var.i;
                    kb.c(audioPlayerActivity3);
                    AudioPlayerService audioPlayerService3 = audioPlayerActivity3.M;
                    kb.c(audioPlayerService3);
                    if (audioPlayerFragmentViewModelE23.d.l(audioPlayerService3.d())) {
                        li2 li2Var = new li2(ii2Var);
                        jh2 jh2Var = new jh2();
                        Bundle bundle = new Bundle();
                        bundle.putSerializable("ArgsButtonActions", li2Var);
                        jh2Var.setArguments(bundle);
                        jh2Var.show(ii2Var.getParentFragmentManager(), ii2Var.getTag());
                    } else if (wv2.m()) {
                        AudioPlayerFragmentViewModel audioPlayerFragmentViewModelE24 = ii2Var.E2();
                        AudioPlayerActivity audioPlayerActivity4 = ii2Var.i;
                        kb.c(audioPlayerActivity4);
                        AudioPlayerService audioPlayerService4 = audioPlayerActivity4.M;
                        kb.c(audioPlayerService4);
                        jp jpVarD = audioPlayerService4.d();
                        audioPlayerFragmentViewModelE24.getClass();
                        rm0 rm0Var = audioPlayerFragmentViewModelE24.d;
                        rm0Var.b.b();
                        if (jpVarD.hasAudioFileOnLocal()) {
                            rm0Var.g = true;
                            ArrayList<zn> audioFilesOnLocal = jpVarD.getAudioFilesOnLocal();
                            for (int size = audioFilesOnLocal.size() - 1; size >= 0; size--) {
                                rm0Var.b(jpVarD, audioFilesOnLocal.get(size));
                            }
                        }
                        rm0Var.b.c();
                        rm0Var.f.d(new ne(jpVarD.getId()));
                        f5 f5VarA = f5.a(audioPlayerFragmentViewModelE24.a);
                        audioPlayerFragmentViewModelE24.a.getResources().getString(R.string.player_page);
                        audioPlayerFragmentViewModelE24.a.getResources().getString(R.string.player_click_on_download_all);
                        jpVarD.getTitle();
                        f5VarA.getClass();
                        ii2Var.j.postValue(Boolean.TRUE);
                        wi2 wi2Var2 = ii2Var.D;
                        if (wi2Var2 == null) {
                            kb.m("indexRvAdapter");
                            throw null;
                        }
                        wi2Var2.notifyDataSetChanged();
                    } else {
                        AudioPlayerActivity audioPlayerActivity5 = ii2Var.i;
                        kb.c(audioPlayerActivity5);
                        String string = ii2Var.getResources().getString(R.string.network_error);
                        kb.e(string, "resources.getString(R.string.network_error)");
                        audioPlayerActivity5.g0(string);
                    }
                }
                je0 je0VarC3 = ii2Var.c3();
                AudioPlayerActivity audioPlayerActivity6 = ii2Var.i;
                kb.c(audioPlayerActivity6);
                AudioPlayerService audioPlayerService5 = audioPlayerActivity6.M;
                kb.c(audioPlayerService5);
                jp jpVarD2 = audioPlayerService5.d();
                boolean zIsAdded = ii2Var.isAdded();
                e31 e31Var = ii2Var.C;
                kb.c(e31Var);
                je0VarC3.Q(jpVarD2, zIsAdded, e31Var, ii2Var.E2());
                wh1 wh1Var = ii2Var.I;
                if (wh1Var != null) {
                    wh1Var.c();
                }
                gh2 gh2Var = ug1.a;
                if (gh2Var != null) {
                    gh2Var.c("ply_dl_all", new Bundle());
                }
                e31 e31Var2 = ii2Var.C;
                kb.c(e31Var2);
                LinearLayout linearLayout = (LinearLayout) e31Var2.a.findViewById(R.id.llDownloadAll);
                if (linearLayout != null) {
                    linearLayout.setEnabled(false);
                }
                pi2 pi2Var = new pi2(ii2Var, null);
                fi0 fi0Var = ql0.a;
                m80.f(ic.b(lz1.a), null, 0, new gj0(1000L, pi2Var, null), 3);
                return;
            default:
                lt2 lt2Var = (lt2) this.b;
                int i3 = lt2.n;
                kb.f(lt2Var, "this$0");
                lt2Var.k = true;
                RegisterActivity.a aVar4 = RegisterActivity.z;
                FragmentActivity fragmentActivityRequireActivity = lt2Var.requireActivity();
                kb.e(fragmentActivityRequireActivity, "requireActivity()");
                RegisterActivity.z.a(fragmentActivityRequireActivity, false, true, false, null);
                lt2Var.dismissAllowingStateLoss();
                return;
        }
    }
}
