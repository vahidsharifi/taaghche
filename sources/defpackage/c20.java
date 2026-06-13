package defpackage;

import android.content.Context;
import android.widget.Checkable;

/* JADX INFO: loaded from: classes3.dex */
public final class c20 extends qx3 implements Checkable {
    public c20(Context context) {
        super(context);
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return ((Checkable) this.a).isChecked();
    }

    @Override // android.widget.Checkable
    public final void setChecked(boolean z) {
        ((Checkable) this.a).setChecked(z);
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }
}
