package dagger.android;

import android.app.IntentService;
import defpackage.ic;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DaggerIntentService extends IntentService {
    @Override // android.app.IntentService, android.app.Service
    public final void onCreate() {
        ic.j(this);
        super.onCreate();
    }
}
