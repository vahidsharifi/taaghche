package dagger.android;

import android.app.Service;
import defpackage.ic;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DaggerService extends Service {
    @Override // android.app.Service
    public final void onCreate() {
        ic.j(this);
        super.onCreate();
    }
}
