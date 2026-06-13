package defpackage;

import android.view.View;
import android.widget.AbsListView;
import android.widget.ImageView;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class u31 extends eu3 {
    public ImageView b;
    public MainActivity c;

    public u31(MainActivity mainActivity) {
        this.c = mainActivity;
        this.b = new ImageView(mainActivity);
        this.b.setLayoutParams(new AbsListView.LayoutParams(-1, ap.g == null ? 0 : (int) ((r0.b * 9) / 16.0f)));
        qk3.b();
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.b;
    }
}
