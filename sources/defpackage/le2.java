package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public final class le2 extends fp1 implements w31<jq3> {
    public final /* synthetic */ ke2<Object, RecyclerView.ViewHolder> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le2(ke2<Object, RecyclerView.ViewHolder> ke2Var) {
        super(0);
        this.a = ke2Var;
    }

    @Override // defpackage.w31
    public final jq3 invoke() {
        this.a.a.retry();
        return jq3.a;
    }
}
