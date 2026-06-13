package ir.mservices.presentation.actionbar;

import android.view.View;
import ir.mservices.presentation.actionbar.CheckInActionbar;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements View.OnClickListener {
    public final /* synthetic */ CheckInActionbar a;

    public a(CheckInActionbar checkInActionbar) {
        this.a = checkInActionbar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CheckInActionbar.a aVar = this.a.f0;
        if (aVar != null) {
            aVar.a();
        }
    }
}
