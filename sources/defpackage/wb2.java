package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class wb2 implements View.OnClickListener {
    public final a a;
    public final int b;

    public interface a {
        void _internalCallbackOnClick(int i, View view);
    }

    public wb2(a aVar, int i) {
        this.a = aVar;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.a._internalCallbackOnClick(this.b, view);
    }
}
