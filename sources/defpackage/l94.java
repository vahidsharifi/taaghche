package defpackage;

import android.os.Bundle;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.api.internal.zzd;

/* JADX INFO: loaded from: classes.dex */
public final class l94 implements Runnable {
    public final /* synthetic */ LifecycleCallback a;
    public final /* synthetic */ String b;
    public final /* synthetic */ zzd c;

    public l94(zzd zzdVar, LifecycleCallback lifecycleCallback, String str) {
        this.c = zzdVar;
        this.a = lifecycleCallback;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzd zzdVar = this.c;
        if (zzdVar.b > 0) {
            LifecycleCallback lifecycleCallback = this.a;
            Bundle bundle = zzdVar.c;
            lifecycleCallback.onCreate(bundle != null ? bundle.getBundle(this.b) : null);
        }
        if (this.c.b >= 2) {
            this.a.onStart();
        }
        if (this.c.b >= 3) {
            this.a.onResume();
        }
        if (this.c.b >= 4) {
            this.a.onStop();
        }
        if (this.c.b >= 5) {
            this.a.onDestroy();
        }
    }
}
