package defpackage;

import android.widget.Toast;
import defpackage.v0;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.viewholder.ProfileViewHolder;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class iy1 implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iy1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                bi biVar = (bi) obj;
                if (!mainActivity.c0 && !ma0.m(biVar.a)) {
                    Toast.makeText(mainActivity, biVar.a, 1).show();
                }
                break;
            case 1:
                v0 v0Var = (v0) this.b;
                v0.c cVar = v0.H;
                v0Var.getClass();
                if (v0Var.isAdded()) {
                    v0Var.Q2(false);
                    ProfileViewHolder profileViewHolder = v0Var.z;
                    if (profileViewHolder != null) {
                        profileViewHolder.b();
                    }
                }
                break;
            case 2:
                g10 g10Var = (g10) this.b;
                cg2 cg2Var = (cg2) obj;
                int i = g10.y;
                g10Var.getClass();
                if (cg2Var.a == 1115) {
                    g10Var.P2(cg2Var.b == 0);
                }
                break;
            default:
                es1 es1Var = (es1) this.b;
                int i2 = es1Var.r0;
                int i3 = ((pq0) obj).a;
                if (i2 != i3) {
                    es1Var.r0 = i3;
                    if (es1Var.o0.id != 2) {
                        es1Var.q3(((he0) es1Var.s0.c).p(i3));
                        es1Var.g3();
                    } else if (!es1Var.V) {
                        es1Var.o3();
                    } else {
                        es1Var.U = true;
                    }
                }
                break;
        }
        return null;
    }
}
