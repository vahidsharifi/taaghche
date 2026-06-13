package defpackage;

import android.widget.PopupWindow;
import carbon.beta.MarshmallowEditText;

/* JADX INFO: loaded from: classes.dex */
public final class g02 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ MarshmallowEditText a;

    public g02(MarshmallowEditText marshmallowEditText) {
        this.a = marshmallowEditText;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.z0 = false;
    }
}
