package defpackage;

import ir.mservices.mybook.databinding.ItemInvitationIsUsedBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class sl1 extends ql<jl1, fk1> {
    public final ItemInvitationIsUsedBinding a;
    public mc b;

    public sl1(ItemInvitationIsUsedBinding itemInvitationIsUsedBinding) {
        super(itemInvitationIsUsedBinding);
        this.a = itemInvitationIsUsedBinding;
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        this.b = mcVarB;
        itemInvitationIsUsedBinding.carbonLayout.setBackgroundColor(mcVarB.e0(itemInvitationIsUsedBinding.getRoot().getContext()));
        itemInvitationIsUsedBinding.txtDescription.setTextColor(mcVarB.Q1(itemInvitationIsUsedBinding.getRoot().getContext()));
        itemInvitationIsUsedBinding.txtUsed.setTextColor(mcVarB.S(itemInvitationIsUsedBinding.getRoot().getContext()));
    }
}
