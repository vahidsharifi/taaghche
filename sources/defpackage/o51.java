package defpackage;

import ir.mservices.mybook.databinding.ItemInvitationGenericsBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class o51 extends ql<jl1, fk1> {
    public static final /* synthetic */ int c = 0;
    public final ItemInvitationGenericsBinding a;
    public mc b;

    public o51(ItemInvitationGenericsBinding itemInvitationGenericsBinding) {
        super(itemInvitationGenericsBinding);
        this.a = itemInvitationGenericsBinding;
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        this.b = mcVarB;
        itemInvitationGenericsBinding.carbonLayout.setBackgroundColor(mcVarB.e0(itemInvitationGenericsBinding.getRoot().getContext()));
        itemInvitationGenericsBinding.txtDescription.setTextColor(mcVarB.Q1(itemInvitationGenericsBinding.getRoot().getContext()));
    }
}
