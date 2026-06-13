package defpackage;

import ir.mservices.mybook.databinding.ItemInvitationSubscriptionBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class hh3 extends ql<jl1, fk1> {
    public static final /* synthetic */ int b = 0;
    public final ItemInvitationSubscriptionBinding a;

    public hh3(ItemInvitationSubscriptionBinding itemInvitationSubscriptionBinding) {
        super(itemInvitationSubscriptionBinding);
        this.a = itemInvitationSubscriptionBinding;
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        itemInvitationSubscriptionBinding.carbonLayout.setBackgroundColor(mcVarB.e0(itemInvitationSubscriptionBinding.getRoot().getContext()));
        itemInvitationSubscriptionBinding.txtDescription.setTextColor(mcVarB.Q1(itemInvitationSubscriptionBinding.getRoot().getContext()));
    }
}
