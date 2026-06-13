package androidx.media;

import android.support.v4.os.ResultReceiver;
import androidx.media.MediaBrowserServiceCompat;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Runnable {
    public final /* synthetic */ MediaBrowserServiceCompat.ServiceCallbacks a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ResultReceiver c;
    public final /* synthetic */ MediaBrowserServiceCompat.l d;

    public j(MediaBrowserServiceCompat.l lVar, MediaBrowserServiceCompat.ServiceCallbacks serviceCallbacks, String str, ResultReceiver resultReceiver) {
        this.d = lVar;
        this.a = serviceCallbacks;
        this.b = str;
        this.c = resultReceiver;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaBrowserServiceCompat.e eVar = MediaBrowserServiceCompat.this.mConnections.get(this.a.asBinder());
        if (eVar == null) {
            return;
        }
        MediaBrowserServiceCompat.this.performLoadItem(this.b, eVar, this.c);
    }
}
