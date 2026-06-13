package defpackage;

import android.view.View;
import com.google.android.material.datepicker.b;
import com.google.android.material.datepicker.g;

/* JADX INFO: loaded from: classes2.dex */
public final class q02 implements View.OnClickListener {
    public final /* synthetic */ g a;
    public final /* synthetic */ b b;

    public q02(b bVar, g gVar) {
        this.b = bVar;
        this.a = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iFindLastVisibleItemPosition = this.b.v2().findLastVisibleItemPosition() - 1;
        if (iFindLastVisibleItemPosition >= 0) {
            this.b.x2(this.a.b(iFindLastVisibleItemPosition));
        }
    }
}
