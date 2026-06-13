package androidx.media;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.media.MediaBrowserServiceCompat;
import androidx.media.MediaBrowserServiceCompat.e;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {
    public final /* synthetic */ MediaBrowserServiceCompat.ServiceCallbacks a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Bundle e;
    public final /* synthetic */ MediaBrowserServiceCompat.l f;

    public f(MediaBrowserServiceCompat.l lVar, MediaBrowserServiceCompat.ServiceCallbacks serviceCallbacks, String str, int i, int i2, Bundle bundle) {
        this.f = lVar;
        this.a = serviceCallbacks;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder iBinderAsBinder = this.a.asBinder();
        MediaBrowserServiceCompat.this.mConnections.remove(iBinderAsBinder);
        MediaBrowserServiceCompat.e eVar = MediaBrowserServiceCompat.this.new e(this.b, this.c, this.d, this.e, this.a);
        MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
        mediaBrowserServiceCompat.mCurConnection = eVar;
        MediaBrowserServiceCompat.BrowserRoot browserRootOnGetRoot = mediaBrowserServiceCompat.onGetRoot(this.b, this.d, this.e);
        eVar.h = browserRootOnGetRoot;
        MediaBrowserServiceCompat mediaBrowserServiceCompat2 = MediaBrowserServiceCompat.this;
        mediaBrowserServiceCompat2.mCurConnection = null;
        if (browserRootOnGetRoot == null) {
            try {
                this.a.onConnectFailed();
                return;
            } catch (RemoteException unused) {
                return;
            }
        }
        try {
            mediaBrowserServiceCompat2.mConnections.put(iBinderAsBinder, eVar);
            iBinderAsBinder.linkToDeath(eVar, 0);
            if (MediaBrowserServiceCompat.this.mSession != null) {
                this.a.onConnect(eVar.h.getRootId(), MediaBrowserServiceCompat.this.mSession, eVar.h.getExtras());
            }
        } catch (RemoteException unused2) {
            MediaBrowserServiceCompat.this.mConnections.remove(iBinderAsBinder);
        }
    }
}
