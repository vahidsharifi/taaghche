package defpackage;

import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.Observer;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ff implements Observer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ff(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                gf gfVar = (gf) this.b;
                sj2 sj2Var = (sj2) obj;
                int i = gf.o;
                kb.f(gfVar, "this$0");
                kb.e(sj2Var, "state");
                gfVar.y2(sj2Var);
                return;
            default:
                eh2 eh2Var = (eh2) this.b;
                sj2 sj2Var2 = (sj2) obj;
                int i2 = eh2.e;
                kb.f(eh2Var, "this$0");
                kb.e(sj2Var2, "state");
                if (sj2Var2 instanceof bj2) {
                    eh2Var.c(true);
                    eh2Var.h();
                    eh2Var.b(true);
                    return;
                }
                if (sj2Var2 instanceof wh2) {
                    eh2Var.c(true);
                    eh2Var.b(true);
                    return;
                }
                if (sj2Var2 instanceof fh2) {
                    eh2Var.c(true);
                    eh2Var.b(true);
                    return;
                }
                if (sj2Var2 instanceof qj2) {
                    eh2Var.W1();
                    return;
                }
                if (sj2Var2 instanceof mj2) {
                    eh2Var.c(false);
                    gf gfVar2 = eh2Var.b;
                    if (gfVar2 == null) {
                        kb.m("parentFragment");
                        throw null;
                    }
                    gfVar2.W2(Integer.valueOf(R.drawable.ic_player_pause), Integer.valueOf(R.drawable.ic_player_play), (AppCompatImageView) eh2Var.a.a.findViewById(R.id.imgBtmPanelPlayPause));
                    eh2Var.b(true);
                    return;
                }
                if (sj2Var2 instanceof rj2) {
                    eh2Var.h();
                    return;
                }
                if (sj2Var2 instanceof uj2) {
                    eh2Var.d(false);
                    eh2Var.b(false);
                    return;
                }
                if (!(sj2Var2 instanceof gi2)) {
                    if (sj2Var2 instanceof fi2) {
                        kb.f(((fi2) sj2Var2).b, "type");
                        ((AppCompatImageView) eh2Var.a.a.findViewById(R.id.imgBtmPanelPlayPause)).setImageResource(R.drawable.ic_player_play);
                        eh2Var.b(true);
                        eh2Var.c(false);
                        return;
                    }
                    return;
                }
                eh2Var.c(false);
                gf gfVar3 = eh2Var.b;
                if (gfVar3 == null) {
                    kb.m("parentFragment");
                    throw null;
                }
                gfVar3.W2(Integer.valueOf(R.drawable.ic_player_pause), Integer.valueOf(R.drawable.ic_player_play), (AppCompatImageView) eh2Var.a.a.findViewById(R.id.imgBtmPanelPlayPause));
                eh2Var.b(true);
                return;
        }
    }
}
