package defpackage;

import ir.mservices.mybook.databinding.ItemInvitationBookOffBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class gp extends ql<jl1, fk1> {
    public static final /* synthetic */ int b = 0;
    public final ItemInvitationBookOffBinding a;

    public gp(ItemInvitationBookOffBinding itemInvitationBookOffBinding) {
        super(itemInvitationBookOffBinding);
        this.a = itemInvitationBookOffBinding;
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        itemInvitationBookOffBinding.carbonLayout.setBackgroundColor(mcVarB.e0(itemInvitationBookOffBinding.getRoot().getContext()));
        itemInvitationBookOffBinding.txtDescription.setTextColor(mcVarB.Q1(itemInvitationBookOffBinding.getRoot().getContext()));
        itemInvitationBookOffBinding.txtCopoun.setTextColor(mcVarB.Q1(itemInvitationBookOffBinding.getRoot().getContext()));
    }
}
