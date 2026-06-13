package defpackage;

import android.content.Intent;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import com.google.android.gms.common.internal.zag;

/* JADX INFO: loaded from: classes.dex */
public final class l14 extends zag {
    public final /* synthetic */ Intent a;
    public final /* synthetic */ LifecycleFragment b;

    public l14(Intent intent, LifecycleFragment lifecycleFragment) {
        this.a = intent;
        this.b = lifecycleFragment;
    }

    @Override // com.google.android.gms.common.internal.zag
    public final void a() {
        Intent intent = this.a;
        if (intent != null) {
            this.b.startActivityForResult(intent, 2);
        }
    }
}
