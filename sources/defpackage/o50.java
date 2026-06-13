package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class o50 extends fp1 implements y31<Integer, jq3> {
    public final /* synthetic */ n50 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o50(n50 n50Var) {
        super(1);
        this.a = n50Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(Integer num) {
        int iIntValue = num.intValue();
        Iterator<p50> it = this.a.getCurrentList().iterator();
        while (it.hasNext()) {
            it.next().d = false;
        }
        this.a.getCurrentList().get(iIntValue).d = true;
        this.a.notifyDataSetChanged();
        n50 n50Var = this.a;
        y31<p50, jq3> y31Var = n50Var.a;
        p50 p50Var = n50Var.getCurrentList().get(iIntValue);
        kb.e(p50Var, "currentList[it]");
        y31Var.invoke(p50Var);
        return jq3.a;
    }
}
