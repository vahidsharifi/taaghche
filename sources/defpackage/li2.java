package defpackage;

import android.os.Bundle;
import android.view.View;
import com.google.android.gms.analytics.ecommerce.Promotion;
import defpackage.ii2;
import defpackage.jh2;
import ir.mservices.mybook.R;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class li2 implements jh2.a {
    public final /* synthetic */ ii2 a;

    public li2(ii2 ii2Var) {
        this.a = ii2Var;
    }

    @Override // jh2.a
    public final void k(View view, jh2 jh2Var) {
        kb.f(view, Promotion.ACTION_VIEW);
        jh2Var.dismissAllowingStateLoss();
    }

    @Override // jh2.a
    public final void y0(View view, jh2 jh2Var) {
        kb.f(view, Promotion.ACTION_VIEW);
        ii2 ii2Var = this.a;
        ii2.a aVar = ii2.K;
        AudioPlayerFragmentViewModel audioPlayerFragmentViewModelE2 = ii2Var.E2();
        AudioPlayerActivity audioPlayerActivity = ii2Var.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        jp jpVarD = audioPlayerService.d();
        audioPlayerFragmentViewModelE2.getClass();
        jpVarD.deleteAudioFiles(audioPlayerFragmentViewModelE2.g, new x1(audioPlayerFragmentViewModelE2), true);
        audioPlayerFragmentViewModelE2.g.d(new oe(jpVarD.getId()));
        f5 f5VarA = f5.a(audioPlayerFragmentViewModelE2.a);
        audioPlayerFragmentViewModelE2.a.getResources().getString(R.string.player_page);
        audioPlayerFragmentViewModelE2.a.getResources().getString(R.string.player_click_on_delete_all);
        jpVarD.getTitle();
        f5VarA.getClass();
        wi2 wi2Var = ii2Var.D;
        if (wi2Var == null) {
            kb.m("indexRvAdapter");
            throw null;
        }
        wi2Var.notifyDataSetChanged();
        je0 je0VarC3 = ii2Var.c3();
        AudioPlayerActivity audioPlayerActivity2 = ii2Var.i;
        kb.c(audioPlayerActivity2);
        AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
        kb.c(audioPlayerService2);
        jp jpVarD2 = audioPlayerService2.d();
        boolean zIsAdded = ii2Var.isAdded();
        e31 e31Var = ii2Var.C;
        kb.c(e31Var);
        je0VarC3.Q(jpVarD2, zIsAdded, e31Var, ii2Var.E2());
        gh2 gh2Var = ug1.a;
        if (gh2Var != null) {
            gh2Var.c("ply_del_all", new Bundle());
        }
        wh1 wh1Var = this.a.I;
        if (wh1Var != null) {
            wh1Var.c();
        }
        AudioPlayerActivity audioPlayerActivity3 = this.a.i;
        kb.c(audioPlayerActivity3);
        AudioPlayerService audioPlayerService3 = audioPlayerActivity3.M;
        kb.c(audioPlayerService3);
        audioPlayerService3.m().h();
        jh2Var.dismissAllowingStateLoss();
    }
}
