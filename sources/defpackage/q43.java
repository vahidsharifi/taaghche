package defpackage;

import android.os.Handler;
import android.os.Looper;
import ir.taaghche.features.search.ui.SearchQuickLinksView;

/* JADX INFO: loaded from: classes3.dex */
public final class q43 extends fp1 implements w31<jq3> {
    public final /* synthetic */ xs2 a;
    public final /* synthetic */ SearchQuickLinksView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q43(xs2 xs2Var, SearchQuickLinksView searchQuickLinksView) {
        super(0);
        this.a = xs2Var;
        this.b = searchQuickLinksView;
    }

    @Override // defpackage.w31
    public final jq3 invoke() {
        new Handler(Looper.getMainLooper()).post(new tu1(this.a, this.b, 4));
        return jq3.a;
    }
}
