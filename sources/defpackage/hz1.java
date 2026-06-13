package defpackage;

import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class hz1 extends b72<b61> {
    public final /* synthetic */ MainActivity a;

    public hz1(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    @Override // defpackage.b72
    public final void a(String str) {
    }

    @Override // defpackage.b72
    public final void b(b61 b61Var) {
        b61 b61Var2 = b61Var;
        if (b61Var2 == null || ma0.m(b61Var2.currency)) {
            return;
        }
        xx2 xx2Var = this.a.g;
        String str = b61Var2.currency;
        xx2Var.getClass();
        if (xx2.b == null) {
            xx2.b = xx2Var.a.getSharedPreferences("kfdsiljgndsfh36437jbfj343", 0);
        }
        xx2.b.edit().putString("PREF_CURRENCY_UNIT", str).apply();
        xx2 xx2Var2 = this.a.g;
        String str2 = b61Var2.currencyTitle;
        xx2Var2.getClass();
        if (xx2.b == null) {
            xx2.b = xx2Var2.a.getSharedPreferences("kfdsiljgndsfh36437jbfj343", 0);
        }
        xx2.b.edit().putString("PREF_CURRENCY_TITLE", str2).apply();
        xx2 xx2Var3 = this.a.g;
        xx2Var3.getClass();
        if (xx2.b == null) {
            xx2.b = xx2Var3.a.getSharedPreferences("kfdsiljgndsfh36437jbfj343", 0);
        }
        z6.b(xx2.b, "PREF_IS_RESTRICTED_RESPONSE_RECEIVED", true);
        boolean z = b61Var2.foreign;
        if (!z) {
            this.a.g.h(z);
            this.a.g0.setVisibility(8);
        } else if (this.a.g.f()) {
            this.a.g0.setVisibility(8);
        } else {
            this.a.g.h(b61Var2.foreign);
            MainActivity mainActivity = this.a;
            mainActivity.g0.setVisibility(0);
            mainActivity.h0.setText(mainActivity.g.d());
        }
        this.a.i.d(new wy());
    }
}
