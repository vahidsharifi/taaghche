package defpackage;

import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zj0 extends nm {
    public final /* synthetic */ ck0 e0;

    public zj0(ck0 ck0Var, AudioPlayerActivity audioPlayerActivity) {
        this.e0 = ck0Var;
        new LinkedHashMap();
        super(audioPlayerActivity);
    }

    @Override // defpackage.nm
    public final void A() {
        p62<nm> p62Var = this.e0.m;
        if (p62Var != null) {
            p62Var.f();
        } else {
            kb.m("bookController");
            throw null;
        }
    }

    @Override // defpackage.nm
    public final void B() {
        p62<nm> p62Var = this.e0.m;
        if (p62Var != null) {
            p62Var.i();
        } else {
            kb.m("bookController");
            throw null;
        }
    }
}
