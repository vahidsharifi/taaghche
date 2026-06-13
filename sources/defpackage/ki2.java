package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.presentation.recyclerview.layoutmanager.BaseLinearLayoutManager;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class ki2 extends RecyclerView.OnScrollListener {
    public final /* synthetic */ ys2 a;
    public final /* synthetic */ ii2 b;

    public ki2(ys2 ys2Var, ii2 ii2Var) {
        this.a = ys2Var;
        this.b = ii2Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        kb.f(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ys2 ys2Var = this.a;
        BaseLinearLayoutManager baseLinearLayoutManager = this.b.E;
        if (baseLinearLayoutManager == null) {
            kb.m("indexRvLayoutManager");
            throw null;
        }
        ys2Var.a = baseLinearLayoutManager.findLastCompletelyVisibleItemPosition();
        if (i2 <= 0) {
            ys2 ys2Var2 = this.a;
            BaseLinearLayoutManager baseLinearLayoutManager2 = this.b.E;
            if (baseLinearLayoutManager2 == null) {
                kb.m("indexRvLayoutManager");
                throw null;
            }
            ys2Var2.a = baseLinearLayoutManager2.findLastVisibleItemPosition();
            AudioPlayerActivity audioPlayerActivity = this.b.i;
            kb.c(audioPlayerActivity);
            AudioPlayerService audioPlayerService = audioPlayerActivity.M;
            kb.c(audioPlayerService);
            if (audioPlayerService.h() == this.a.a) {
                wh1 wh1Var = this.b.I;
                if (wh1Var != null) {
                    wh1Var.b(true);
                }
                wh1 wh1Var2 = this.b.I;
                if (wh1Var2 != null) {
                    wh1Var2.c();
                    return;
                }
                return;
            }
            return;
        }
        ys2 ys2Var3 = this.a;
        BaseLinearLayoutManager baseLinearLayoutManager3 = this.b.E;
        if (baseLinearLayoutManager3 == null) {
            kb.m("indexRvLayoutManager");
            throw null;
        }
        ys2Var3.a = baseLinearLayoutManager3.findLastCompletelyVisibleItemPosition();
        AudioPlayerActivity audioPlayerActivity2 = this.b.i;
        kb.c(audioPlayerActivity2);
        AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
        kb.c(audioPlayerService2);
        if (audioPlayerService2.h() == this.a.a) {
            wh1 wh1Var3 = this.b.I;
            if (wh1Var3 != null) {
                wh1Var3.b(false);
            }
            AudioPlayerFragmentViewModel audioPlayerFragmentViewModelE2 = this.b.E2();
            AudioPlayerActivity audioPlayerActivity3 = this.b.i;
            kb.c(audioPlayerActivity3);
            AudioPlayerService audioPlayerService3 = audioPlayerActivity3.M;
            kb.c(audioPlayerService3);
            if (audioPlayerFragmentViewModelE2.c(audioPlayerService3.e())) {
                ii2 ii2Var = this.b;
                AudioPlayerActivity audioPlayerActivity4 = ii2Var.i;
                kb.c(audioPlayerActivity4);
                AudioPlayerService audioPlayerService4 = audioPlayerActivity4.M;
                kb.c(audioPlayerService4);
                ii2Var.e3(audioPlayerService4.h());
            }
        }
    }
}
