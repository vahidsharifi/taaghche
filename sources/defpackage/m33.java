package defpackage;

import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import ir.mservices.mybook.R;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class m33 extends fp1 implements m41<View, jp, jq3> {
    public final /* synthetic */ o33 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m33(o33 o33Var) {
        super(2);
        this.a = o33Var;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final jq3 mo4invoke(View view, jp jpVar) {
        jp jpVar2 = jpVar;
        kb.f(view, "<anonymous parameter 0>");
        kb.f(jpVar2, "book");
        if (wv2.m()) {
            m80.f(LifecycleOwnerKt.getLifecycleScope(this.a), null, 0, new l33(this.a, jpVar2, null), 3);
        } else {
            o33 o33Var = this.a;
            int i = o33.B;
            MservicesActivity mservicesActivity = o33Var.h;
            mservicesActivity.a(mservicesActivity.getResources().getString(R.string.network_error), null);
        }
        return jq3.a;
    }
}
