package defpackage;

import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mo implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mo(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                to toVar = (to) this.b;
                boolean z = to.l0;
                if (toVar.isAdded()) {
                    toVar.g3();
                }
                break;
            case 1:
                MainActivity mainActivity = (MainActivity) this.b;
                int i = MainActivity.s0;
                mainActivity.d.b(((ft2) obj).a);
                break;
            case 2:
                bz0 bz0Var = (bz0) this.b;
                int i2 = bz0.A0;
                bz0Var.getClass();
                int i3 = ((gt2) obj).a;
                if (i3 == 2) {
                    bz0Var.n3();
                } else if (i3 == 8) {
                    mq2 mq2Var = bz0Var.v0;
                    if (mq2Var != null) {
                        mq2Var.i();
                    }
                    bz0Var.n3();
                }
                break;
            default:
                sm smVar = (sm) this.b;
                smVar.getClass();
                if (((yn) obj).a == smVar.i.getId()) {
                    smVar.a();
                }
                break;
        }
        return null;
    }
}
