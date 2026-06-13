package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class h33 extends fp1 implements y31<Integer, jq3> {
    public final /* synthetic */ o33 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h33(o33 o33Var) {
        super(1);
        this.a = o33Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(Integer num) {
        int iIntValue = num.intValue();
        o33 o33Var = this.a;
        int i = o33.B;
        o33Var.U2().getClass();
        y23 y23Var = ic.a;
        if (y23Var != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("position", iIntValue);
            y23Var.c("sch_click_filtertag", bundle);
        }
        return jq3.a;
    }
}
