package defpackage;

import android.widget.CompoundButton;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class m42 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ String a = "GCM_MESSAGE_STATUS";
    public final /* synthetic */ MservicesActivity b;

    public m42(MservicesActivity mservicesActivity) {
        this.b = mservicesActivity;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (z) {
            this.b.f.k(this.a, 2);
        } else {
            this.b.f.k(this.a, 1);
        }
    }
}
