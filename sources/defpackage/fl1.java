package defpackage;

import ir.mservices.mybook.invitation.link.InvitationLinkViewModel;

/* JADX INFO: loaded from: classes2.dex */
public final class fl1 extends fp1 implements y31<Throwable, jq3> {
    public final /* synthetic */ InvitationLinkViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl1(InvitationLinkViewModel invitationLinkViewModel) {
        super(1);
        this.a = invitationLinkViewModel;
    }

    @Override // defpackage.y31
    public final jq3 invoke(Throwable th) {
        kb.f(th, "it");
        this.a.d.setValue(Boolean.FALSE);
        this.a.e.setValue(Boolean.TRUE);
        return jq3.a;
    }
}
