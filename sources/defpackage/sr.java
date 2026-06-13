package defpackage;

import android.view.View;
import butterknife.ButterKnife;

/* JADX INFO: loaded from: classes2.dex */
public final class sr extends eu3 {
    public View b;

    public sr(View view) {
        this.b = view;
        ButterKnife.inject(this, view);
        mc mcVarB = qk3.b();
        View view2 = this.b;
        view2.setBackgroundColor(mcVarB.u0(view2.getContext()));
        view.setClickable(true);
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.b;
    }
}
