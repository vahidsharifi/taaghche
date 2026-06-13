package defpackage;

import android.os.Bundle;
import com.google.android.gms.cloudmessaging.zzp;

/* JADX INFO: loaded from: classes.dex */
public final class tq4 extends ur4<Void> {
    public tq4(int i, Bundle bundle) {
        super(i, 2, bundle);
    }

    @Override // defpackage.ur4
    public final void a(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            c(null);
        } else {
            b(new zzp(4, "Invalid response to one way request"));
        }
    }

    @Override // defpackage.ur4
    public final boolean d() {
        return true;
    }
}
