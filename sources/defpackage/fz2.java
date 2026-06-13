package defpackage;

import ir.mservices.mybook.databinding.ItemInvitationRooyeshBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class fz2 extends ql<jl1, fk1> {
    public final ItemInvitationRooyeshBinding a;
    public mc b;

    public fz2(ItemInvitationRooyeshBinding itemInvitationRooyeshBinding) {
        super(itemInvitationRooyeshBinding);
        this.a = itemInvitationRooyeshBinding;
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        this.b = mcVarB;
        itemInvitationRooyeshBinding.carbonLayout.setBackgroundColor(mcVarB.e0(itemInvitationRooyeshBinding.getRoot().getContext()));
        itemInvitationRooyeshBinding.txtDescription.setTextColor(mcVarB.Q1(itemInvitationRooyeshBinding.getRoot().getContext()));
        itemInvitationRooyeshBinding.txtPrizeTitle.setTextColor(mcVarB.S(itemInvitationRooyeshBinding.getRoot().getContext()));
        itemInvitationRooyeshBinding.txtAddLeaf.setTextColor(mcVarB.S(itemInvitationRooyeshBinding.getRoot().getContext()));
    }
}
