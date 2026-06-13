package defpackage;

import defpackage.zx2;
import ir.mservices.mybook.invitation.history.InvitationHistoryViewModel;

/* JADX INFO: loaded from: classes2.dex */
public final class tk1 implements dk2 {
    public final /* synthetic */ InvitationHistoryViewModel a;

    public tk1(InvitationHistoryViewModel invitationHistoryViewModel) {
        this.a = invitationHistoryViewModel;
    }

    @Override // defpackage.dk2
    public final void b(String str) {
        this.a.l.setValue(new zx2.a(false));
        if ((str == null || str.isEmpty()) || str == null) {
            return;
        }
        this.a.l.setValue(new zx2.c(str));
    }

    @Override // defpackage.dk2
    public final void c(String str) {
        this.a.l.setValue(new zx2.a(false));
    }
}
