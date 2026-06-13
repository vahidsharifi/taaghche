package defpackage;

import com.google.android.material.card.MaterialCardView;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.LayoutReadingTimeBinding;

/* JADX INFO: loaded from: classes2.dex */
@ie0(c = "ir.mservices.mybook.readingtime.ui.view.ReadingTimeLayout$bringDeskLayoutToFront$1", f = "ReadingTimeLayout.kt", l = {}, m = "invokeSuspend")
public final class jq2 extends xh3 implements y31<x90<? super jq3>, Object> {
    public final /* synthetic */ mq2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jq2(mq2 mq2Var, x90<? super jq2> x90Var) {
        super(1, x90Var);
        this.a = mq2Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(x90<?> x90Var) {
        return new jq2(this.a, x90Var);
    }

    @Override // defpackage.y31
    public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
        jq2 jq2Var = (jq2) create(x90Var);
        jq3 jq3Var = jq3.a;
        jq2Var.invokeSuspend(jq3Var);
        return jq3Var;
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        MaterialCardView root;
        MaterialCardView materialCardView;
        jk2.r(obj);
        int iL0 = qk3.b().l0(this.a.getContext());
        LayoutReadingTimeBinding readingTimeBinding = this.a.getReadingTimeBinding();
        if (readingTimeBinding != null && (root = readingTimeBinding.getRoot()) != null && (materialCardView = (MaterialCardView) root.findViewById(R.id.cvReadingTimeRoot)) != null) {
            materialCardView.setCardBackgroundColor(iL0);
        }
        return jq3.a;
    }
}
