package defpackage;

import android.view.View;
import com.google.android.material.datepicker.d;

/* JADX INFO: loaded from: classes2.dex */
public final class t02 implements View.OnClickListener {
    public final /* synthetic */ d a;

    public t02(d dVar) {
        this.a = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        d dVar = this.a;
        dVar.q.setEnabled(dVar.u2().o0());
        this.a.o.toggle();
        d dVar2 = this.a;
        dVar2.A2(dVar2.o);
        this.a.y2();
    }
}
