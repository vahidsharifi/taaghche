package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class js4 extends ur4<Bundle> {
    public js4(int i, Bundle bundle) {
        super(i, 1, bundle);
    }

    @Override // defpackage.ur4
    public final void a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        c(bundle2);
    }

    @Override // defpackage.ur4
    public final boolean d() {
        return false;
    }
}
