package defpackage;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentManager;
import defpackage.ii2;
import defpackage.jh2;
import defpackage.ju2;
import defpackage.ke2;
import defpackage.oh2;
import ir.mservices.mybook.fragments.QuoteCommentsListFragment;
import ir.mservices.mybook.fragments.b;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class im3 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ im3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ((km3) this.b).d();
                return;
            case 1:
                xq1 xq1Var = (xq1) this.b;
                int i = xq1.K;
                xq1Var.E2();
                return;
            case 2:
                QuoteCommentsListFragment quoteCommentsListFragment = (QuoteCommentsListFragment) this.b;
                if (ma0.m(quoteCommentsListFragment.txtComment.getText().toString())) {
                    return;
                }
                quoteCommentsListFragment.s = true;
                quoteCommentsListFragment.btnReply.setEnabled(true);
                quoteCommentsListFragment.btnReply.setVisibility(4);
                quoteCommentsListFragment.progressReply.setVisibility(0);
                quoteCommentsListFragment.txtComment.setEnabled(false);
                quoteCommentsListFragment.a.b.i0(new r73("", quoteCommentsListFragment.r.id, quoteCommentsListFragment.txtComment.getText().toString().trim()), new b(quoteCommentsListFragment));
                return;
            case 3:
                ju2 ju2Var = (ju2) this.b;
                ju2.a aVar = ju2.q;
                kb.f(ju2Var, "this$0");
                iu2 iu2Var = ju2Var.o;
                if (iu2Var != null) {
                    iu2Var.b();
                }
                ju2Var.dismissAllowingStateLoss();
                return;
            case 4:
                yp2 yp2Var = (yp2) this.b;
                kb.f(yp2Var, "this$0");
                yp2Var.c();
                return;
            case 5:
                ke2.a aVar2 = (ke2.a) this.b;
                ke2.a.C0156a c0156a = ke2.a.c;
                kb.f(aVar2, "this$0");
                aVar2.b.invoke();
                return;
            case 6:
                jh2 jh2Var = (jh2) this.b;
                int i2 = jh2.k;
                kb.f(jh2Var, "this$0");
                jh2.a aVar3 = jh2Var.i;
                if (aVar3 == null) {
                    kb.m("mCallback");
                    throw null;
                }
                kb.e(view, "it");
                aVar3.y0(view, jh2Var);
                return;
            case 7:
                oh2 oh2Var = (oh2) this.b;
                oh2.a aVar4 = oh2.H;
                kb.f(oh2Var, "this$0");
                AudioPlayerActivity audioPlayerActivity = oh2Var.i;
                kb.c(audioPlayerActivity);
                AudioPlayerService audioPlayerService = audioPlayerActivity.M;
                kb.c(audioPlayerService);
                zn znVarE = audioPlayerService.e();
                jg jgVar = new jg();
                Bundle bundle = new Bundle();
                bundle.putSerializable("ArgsActiveTrack", znVarE);
                jgVar.setArguments(bundle);
                jgVar.show(oh2Var.getParentFragmentManager(), "AutoTurnOffContainer");
                FragmentKt.setFragmentResultListener(jgVar, "TurnOffDialogListenerKey", new sh2(oh2Var));
                gh2 gh2Var = ug1.a;
                if (gh2Var != null) {
                    gh2Var.c("ply_auto_turn_off_select", new Bundle());
                    return;
                }
                return;
            default:
                ii2 ii2Var = (ii2) this.b;
                ii2.a aVar5 = ii2.K;
                kb.f(ii2Var, "this$0");
                FragmentManager parentFragmentManager = ii2Var.getParentFragmentManager();
                jp jpVarB3 = ii2Var.b3();
                hh2 hh2Var = new hh2();
                Bundle bundle2 = new Bundle();
                bundle2.putSerializable("ArgsActiveBookKey", jpVarB3);
                hh2Var.setArguments(bundle2);
                hh2Var.show(parentFragmentManager, hh2Var.getTag());
                return;
        }
    }
}
