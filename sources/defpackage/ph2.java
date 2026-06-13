package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import com.google.android.gms.analytics.ecommerce.Promotion;
import defpackage.jh2;
import ir.mservices.mybook.R;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class ph2 implements jh2.a {
    public final /* synthetic */ oh2 a;

    public ph2(oh2 oh2Var) {
        this.a = oh2Var;
    }

    @Override // jh2.a
    public final void k(View view, jh2 jh2Var) {
        kb.f(view, Promotion.ACTION_VIEW);
        jh2Var.dismissAllowingStateLoss();
    }

    @Override // jh2.a
    public final void y0(View view, jh2 jh2Var) {
        kb.f(view, Promotion.ACTION_VIEW);
        en0 en0Var = this.a.C;
        if (en0Var == null) {
            kb.m("downloadStateSwitcher");
            throw null;
        }
        en0Var.d();
        AudioPlayerActivity audioPlayerActivity = this.a.i;
        kb.c(audioPlayerActivity);
        Toast.makeText(audioPlayerActivity, this.a.getString(R.string.file_removed_successfully), 0).show();
        jh2Var.dismissAllowingStateLoss();
        gh2 gh2Var = ug1.a;
        if (gh2Var != null) {
            gh2Var.c("ply_del_one", new Bundle());
        }
    }
}
