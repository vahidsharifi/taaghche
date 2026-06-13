package androidx.media;

import android.os.IBinder;
import androidx.media.MediaBrowserServiceCompat;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Runnable {
    public final /* synthetic */ MediaBrowserServiceCompat.ServiceCallbacks a;
    public final /* synthetic */ MediaBrowserServiceCompat.l b;

    public l(MediaBrowserServiceCompat.l lVar, MediaBrowserServiceCompat.ServiceCallbacks serviceCallbacks) {
        this.b = lVar;
        this.a = serviceCallbacks;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder iBinderAsBinder = this.a.asBinder();
        MediaBrowserServiceCompat.e eVarRemove = MediaBrowserServiceCompat.this.mConnections.remove(iBinderAsBinder);
        if (eVarRemove != null) {
            iBinderAsBinder.unlinkToDeath(eVarRemove, 0);
        }
    }
}
