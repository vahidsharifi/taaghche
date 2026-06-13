package androidx.media;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.media.MediaBrowserServiceCompat;
import androidx.media.MediaBrowserServiceCompat.e;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Runnable {
    public final /* synthetic */ MediaBrowserServiceCompat.ServiceCallbacks a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Bundle e;
    public final /* synthetic */ MediaBrowserServiceCompat.l f;

    public k(MediaBrowserServiceCompat.l lVar, MediaBrowserServiceCompat.ServiceCallbacks serviceCallbacks, int i, String str, int i2, Bundle bundle) {
        this.f = lVar;
        this.a = serviceCallbacks;
        this.b = i;
        this.c = str;
        this.d = i2;
        this.e = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaBrowserServiceCompat.e eVar;
        IBinder iBinderAsBinder = this.a.asBinder();
        MediaBrowserServiceCompat.this.mConnections.remove(iBinderAsBinder);
        Iterator<MediaBrowserServiceCompat.e> it = MediaBrowserServiceCompat.this.mPendingConnections.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            MediaBrowserServiceCompat.e next = it.next();
            if (next.c == this.b) {
                eVar = (TextUtils.isEmpty(this.c) || this.d <= 0) ? MediaBrowserServiceCompat.this.new e(next.a, next.b, next.c, this.e, this.a) : null;
                it.remove();
            }
        }
        if (eVar == null) {
            eVar = MediaBrowserServiceCompat.this.new e(this.c, this.d, this.b, this.e, this.a);
        }
        MediaBrowserServiceCompat.this.mConnections.put(iBinderAsBinder, eVar);
        try {
            iBinderAsBinder.linkToDeath(eVar, 0);
        } catch (RemoteException unused) {
        }
    }
}
