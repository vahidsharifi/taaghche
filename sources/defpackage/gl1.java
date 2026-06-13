package defpackage;

import androidx.lifecycle.MutableLiveData;
import ir.mservices.mybook.invitation.link.InvitationLinkViewModel;

/* JADX INFO: loaded from: classes2.dex */
public final class gl1 extends fp1 implements y31<ox2<dl1>, jq3> {
    public final /* synthetic */ InvitationLinkViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl1(InvitationLinkViewModel invitationLinkViewModel) {
        super(1);
        this.a = invitationLinkViewModel;
    }

    @Override // defpackage.y31
    public final jq3 invoke(ox2<dl1> ox2Var) {
        ox2<dl1> ox2Var2 = ox2Var;
        InvitationLinkViewModel invitationLinkViewModel = this.a;
        MutableLiveData<Boolean> mutableLiveData = invitationLinkViewModel.d;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(bool);
        invitationLinkViewModel.f.setValue(Boolean.TRUE);
        this.a.e.setValue(bool);
        if (ox2Var2 != null) {
            ox2Var2.b();
        }
        this.a.g.setValue(ox2Var2 != null ? ox2Var2.b : null);
        return jq3.a;
    }
}
