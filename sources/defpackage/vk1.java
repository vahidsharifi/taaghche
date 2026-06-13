package defpackage;

import ir.mservices.mybook.invitation.history.InvitationHistoryViewModel;

/* JADX INFO: loaded from: classes2.dex */
public final class vk1 extends fp1 implements y31<u82, jq3> {
    public final /* synthetic */ InvitationHistoryViewModel a;
    public final /* synthetic */ jl1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk1(InvitationHistoryViewModel invitationHistoryViewModel, jl1 jl1Var) {
        super(1);
        this.a = invitationHistoryViewModel;
        this.b = jl1Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(u82 u82Var) {
        u82 u82Var2 = u82Var;
        boolean z = false;
        if (u82Var2 != null && u82Var2.getStatus() == 0) {
            z = true;
        }
        if (z) {
            this.a.k.setValue(Integer.valueOf(this.b.getId()));
        } else {
            this.a.k.setValue(-1);
        }
        return jq3.a;
    }
}
