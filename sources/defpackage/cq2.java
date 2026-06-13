package defpackage;

import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: classes2.dex */
public final class cq2 extends fp1 implements y31<pq0, jq3> {
    public final /* synthetic */ yp2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq2(yp2 yp2Var) {
        super(1);
        this.a = yp2Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(pq0 pq0Var) {
        kb.f(pq0Var, "it");
        this.a.e();
        bq2 bq2Var = new bq2(this.a, null);
        fi0 fi0Var = ql0.a;
        m80.f(ic.b(lz1.a), null, 0, new gj0(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, bq2Var, null), 3);
        return jq3.a;
    }
}
