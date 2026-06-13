package defpackage;

import androidx.paging.PagingSource;

/* JADX INFO: loaded from: classes3.dex */
public final class ai0 extends fp1 implements w31<PagingSource<Integer, cn3>> {
    public final /* synthetic */ bi0 a;
    public final /* synthetic */ int b = 5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai0(bi0 bi0Var) {
        super(0);
        this.a = bi0Var;
    }

    @Override // defpackage.w31
    public final PagingSource<Integer, cn3> invoke() {
        return new on3(this.a.a, this.b);
    }
}
