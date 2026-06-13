package defpackage;

import android.view.View;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class ez1 extends m62<fo> {
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;
    public final /* synthetic */ MainActivity e;

    public ez1(MainActivity mainActivity, int i, View view) {
        this.e = mainActivity;
        this.c = i;
        this.d = view;
    }

    @Override // defpackage.m62
    public final void e(String str) {
        this.e.Y();
        d.c(this.e, R.string.server_error, null, null, null);
    }

    @Override // defpackage.m62
    public final void f(fo foVar) {
        jp jpVar;
        fo foVar2 = foVar;
        this.e.Y();
        if (foVar2 == null || (jpVar = foVar2.book) == null) {
            d.c(this.e, R.string.server_error, null, null, null);
        } else {
            jpVar.setDefaultTab(this.c);
            this.e.I0(foVar2.book, this.d);
        }
    }
}
