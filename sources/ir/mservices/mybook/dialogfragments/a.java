package ir.mservices.mybook.dialogfragments;

import android.content.Intent;
import android.view.View;
import defpackage.ar1;
import defpackage.g63;
import defpackage.ht2;
import defpackage.kb;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements View.OnClickListener {
    public final /* synthetic */ GenreSuccessDialogFragment a;

    public a(GenreSuccessDialogFragment genreSuccessDialogFragment) {
        this.a = genreSuccessDialogFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g63 g63Var = (g63) ((ar1) this.a.g).a;
        int i = g63.y;
        kb.f(g63Var, "this$0");
        String str = g63Var.g;
        int iHashCode = str.hashCode();
        if (iHashCode != 299222270) {
            if (iHashCode != 308631411) {
                if (iHashCode == 1816889275 && str.equals("STATE_PROFILE")) {
                    g63Var.x2().e(new ht2(3));
                    g63Var.dismissAllowingStateLoss();
                }
            } else if (str.equals("STATE_STORE")) {
                g63Var.x2().e(new ht2(4));
                g63Var.dismissAllowingStateLoss();
            }
        } else if (str.equals("STATE_INTRO")) {
            g63Var.startActivity(new Intent(g63Var.a, (Class<?>) MainActivity.class));
            g63Var.a.finish();
        }
        this.a.dismissAllowingStateLoss();
    }
}
