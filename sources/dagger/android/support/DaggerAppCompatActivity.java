package dagger.android.support;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import defpackage.ic;
import defpackage.r5;
import defpackage.r81;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DaggerAppCompatActivity extends AppCompatActivity implements r81 {
    @Override // defpackage.r81
    public final r5<Object> e() {
        return null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(@Nullable Bundle bundle) {
        ic.i(this);
        super.onCreate(bundle);
    }
}
