package ir.mservices.presentation.components.countDown;

import defpackage.aj;
import defpackage.g6;
import defpackage.jc0;
import defpackage.t00;
import defpackage.w00;
import defpackage.w10;
import ir.mservices.mybook.adapters.checkInBox.CheckInTimerViewHolder;
import ir.mservices.presentation.components.countDown.CountdownView;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends jc0 {
    public final /* synthetic */ CountdownView f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(CountdownView countdownView, long j, long j2) {
        super(j, j2);
        this.f = countdownView;
    }

    @Override // defpackage.jc0
    public final void a() {
        CountdownView countdownView = this.f;
        aj ajVar = countdownView.a;
        ajVar.a = 0;
        ajVar.b = 0;
        ajVar.c = 0;
        ajVar.d = 0;
        ajVar.e = 0;
        countdownView.invalidate();
        CountdownView.a aVar = this.f.c;
        if (aVar != null) {
            w10.a aVar2 = (w10.a) ((g6) aVar).a;
            int i = CheckInTimerViewHolder.f;
            if (aVar2 != null) {
                w00 w00Var = t00.this.b;
                w00Var.y = true;
                w00Var.s = false;
                w00Var.V2();
            }
        }
    }
}
