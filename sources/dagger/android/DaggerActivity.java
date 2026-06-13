package dagger.android;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.Nullable;
import defpackage.ic;
import defpackage.r5;
import defpackage.r81;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DaggerActivity extends Activity implements r81 {
    @Override // defpackage.r81
    public final r5<Object> e() {
        return null;
    }

    @Override // android.app.Activity
    public final void onCreate(@Nullable Bundle bundle) {
        ic.i(this);
        super.onCreate(bundle);
    }
}
