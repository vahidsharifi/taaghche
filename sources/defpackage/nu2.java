package defpackage;

import android.view.View;
import defpackage.dk;

/* JADX INFO: loaded from: classes2.dex */
public final class nu2 implements dk.a {
    public final /* synthetic */ ju2 a;

    public nu2(ju2 ju2Var) {
        this.a = ju2Var;
    }

    @Override // dk.a
    public final void i1(int i, View view) {
        ju2 ju2Var = this.a;
        uu2 uu2Var = ju2Var.l;
        if (uu2Var != null) {
            if (i == 0) {
                if (uu2Var.getRepeatingDays().contains(7)) {
                    uu2Var.getRepeatingDays().remove((Object) 7);
                    ju2Var.k.get(i).c = false;
                } else {
                    uu2Var.getRepeatingDays().add(7);
                    ju2Var.k.get(i).c = true;
                }
            } else if (uu2Var.getRepeatingDays().contains(Integer.valueOf(i))) {
                uu2Var.getRepeatingDays().remove(Integer.valueOf(i));
                ju2Var.k.get(i).c = false;
            } else {
                uu2Var.getRepeatingDays().add(Integer.valueOf(i));
                ju2Var.k.get(i).c = true;
            }
            if (uu2Var.getRepeatingDays().size() > 0) {
                uu2Var.setRepeating(true);
            } else {
                uu2Var.setRepeating(false);
            }
        }
    }
}
