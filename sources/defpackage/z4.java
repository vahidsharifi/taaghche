package defpackage;

import android.view.View;
import androidx.appcompat.app.AlertController;

/* JADX INFO: loaded from: classes.dex */
public final class z4 implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ View b;
    public final /* synthetic */ AlertController c;

    public z4(AlertController alertController, View view, View view2) {
        this.c = alertController;
        this.a = view;
        this.b = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AlertController.c(this.c.g, this.a, this.b);
    }
}
