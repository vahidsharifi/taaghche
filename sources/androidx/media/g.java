package androidx.media;

import androidx.media.MediaBrowserServiceCompat;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Runnable {
    public final /* synthetic */ MediaBrowserServiceCompat.ServiceCallbacks a;
    public final /* synthetic */ MediaBrowserServiceCompat.l b;

    public g(MediaBrowserServiceCompat.l lVar, MediaBrowserServiceCompat.ServiceCallbacks serviceCallbacks) {
        this.b = lVar;
        this.a = serviceCallbacks;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaBrowserServiceCompat.e eVarRemove = MediaBrowserServiceCompat.this.mConnections.remove(this.a.asBinder());
        if (eVarRemove != null) {
            eVarRemove.f.asBinder().unlinkToDeath(eVarRemove, 0);
        }
    }
}
