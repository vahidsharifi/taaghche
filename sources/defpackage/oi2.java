package defpackage;

import android.view.View;
import com.google.android.gms.analytics.ecommerce.Promotion;
import defpackage.ii2;
import defpackage.jh2;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class oi2 implements jh2.a {
    public final /* synthetic */ en0 a;
    public final /* synthetic */ ii2 b;
    public final /* synthetic */ int c;

    public oi2(en0 en0Var, ii2 ii2Var, int i) {
        this.a = en0Var;
        this.b = ii2Var;
        this.c = i;
    }

    @Override // jh2.a
    public final void k(View view, jh2 jh2Var) {
        kb.f(view, Promotion.ACTION_VIEW);
        jh2Var.dismissAllowingStateLoss();
    }

    @Override // jh2.a
    public final void y0(View view, jh2 jh2Var) {
        kb.f(view, Promotion.ACTION_VIEW);
        this.a.d();
        ii2 ii2Var = this.b;
        int i = this.c;
        ii2.a aVar = ii2.K;
        ii2Var.e3(i);
        int i2 = this.c;
        AudioPlayerActivity audioPlayerActivity = this.b.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        if (i2 == audioPlayerService.h()) {
            AudioPlayerActivity audioPlayerActivity2 = this.b.i;
            kb.c(audioPlayerActivity2);
            AudioPlayerService audioPlayerService2 = audioPlayerActivity2.M;
            kb.c(audioPlayerService2);
            audioPlayerService2.m().h();
        }
        je0 je0VarC3 = this.b.c3();
        AudioPlayerActivity audioPlayerActivity3 = this.b.i;
        kb.c(audioPlayerActivity3);
        AudioPlayerService audioPlayerService3 = audioPlayerActivity3.M;
        kb.c(audioPlayerService3);
        jp jpVarD = audioPlayerService3.d();
        boolean zIsAdded = this.b.isAdded();
        e31 e31Var = this.b.C;
        kb.c(e31Var);
        je0VarC3.Q(jpVarD, zIsAdded, e31Var, this.b.E2());
        jh2Var.dismissAllowingStateLoss();
    }
}
