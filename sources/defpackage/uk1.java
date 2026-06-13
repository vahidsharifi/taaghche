package defpackage;

import ir.mservices.mybook.invitation.history.InvitationHistoryViewModel;

/* JADX INFO: loaded from: classes2.dex */
public final class uk1 extends fp1 implements y31<Throwable, jq3> {
    public final /* synthetic */ InvitationHistoryViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk1(InvitationHistoryViewModel invitationHistoryViewModel) {
        super(1);
        this.a = invitationHistoryViewModel;
    }

    @Override // defpackage.y31
    public final jq3 invoke(Throwable th) {
        String message;
        Throwable th2 = th;
        InvitationHistoryViewModel invitationHistoryViewModel = this.a;
        if (th2 == null || (message = th2.getMessage()) == null) {
            message = "";
        }
        invitationHistoryViewModel.getClass();
        invitationHistoryViewModel.g.setValue(message);
        return jq3.a;
    }
}
