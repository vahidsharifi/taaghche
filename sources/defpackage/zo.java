package defpackage;

import android.view.View;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class zo implements MainActivity.o {
    public final /* synthetic */ View a;

    public zo(View view) {
        this.a = view;
    }

    public final void a() {
        View view = this.a;
        if (view instanceof at) {
            at atVar = (at) view;
            atVar.V.setVisibility(0);
            atVar.U.setVisibility(8);
            atVar.setEnabled(true);
        }
    }

    public final void b() {
        View view = this.a;
        if (view instanceof at) {
            at atVar = (at) view;
            atVar.V.setVisibility(4);
            atVar.U.setVisibility(0);
            atVar.setEnabled(false);
        }
    }
}
