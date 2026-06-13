package defpackage;

import android.content.Context;
import androidx.activity.contextaware.OnContextAvailableListener;
import ir.taaghche.register.Hilt_RegisterActivity;
import ir.taaghche.register.RegisterActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class xc1 implements OnContextAvailableListener {
    public final /* synthetic */ Hilt_RegisterActivity a;

    public xc1(Hilt_RegisterActivity hilt_RegisterActivity) {
        this.a = hilt_RegisterActivity;
    }

    @Override // androidx.activity.contextaware.OnContextAvailableListener
    public final void onContextAvailable(Context context) {
        Hilt_RegisterActivity hilt_RegisterActivity = this.a;
        if (hilt_RegisterActivity.y) {
            return;
        }
        hilt_RegisterActivity.y = true;
        ((jt2) hilt_RegisterActivity.i()).b((RegisterActivity) hilt_RegisterActivity);
    }
}
