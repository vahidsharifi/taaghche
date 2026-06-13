package defpackage;

import android.view.View;
import androidx.appcompat.app.AlertController;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: loaded from: classes.dex */
public final class w4 implements NestedScrollView.OnScrollChangeListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ View b;

    public w4(View view, View view2) {
        this.a = view;
        this.b = view2;
    }

    @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
    public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        AlertController.c(nestedScrollView, this.a, this.b);
    }
}
