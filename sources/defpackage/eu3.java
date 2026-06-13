package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public abstract class eu3 {
    public LayoutInflater a;

    public eu3() {
    }

    public abstract View a();

    public eu3(Context context) {
        this.a = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
