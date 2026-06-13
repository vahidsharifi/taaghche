package ir.taaghche.player.ui.bottomsheet;

import android.app.Application;
import defpackage.kb;
import defpackage.om;
import ir.taaghche.player.base.fragment.PlayerBaseFragmentViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class PlayerDialogFragmentViewModel extends PlayerBaseFragmentViewModel {
    public final om a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerDialogFragmentViewModel(Application application, om omVar) {
        super(application);
        kb.f(omVar, "bookCoverRepository");
        this.a = omVar;
    }
}
