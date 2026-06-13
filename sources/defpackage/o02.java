package defpackage;

import android.view.View;
import com.google.android.material.datepicker.b;

/* JADX INFO: loaded from: classes2.dex */
public final class o02 implements View.OnClickListener {
    public final /* synthetic */ b a;

    public o02(b bVar) {
        this.a = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b bVar = this.a;
        int i = bVar.f;
        if (i == 2) {
            bVar.y2(1);
        } else if (i == 1) {
            bVar.y2(2);
        }
    }
}
