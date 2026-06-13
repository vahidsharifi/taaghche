package androidx.media;

import android.os.Bundle;
import androidx.media.MediaBrowserServiceCompat;
import androidx.media.MediaSessionManager;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {
    public final /* synthetic */ MediaSessionManager.RemoteUserInfo a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ MediaBrowserServiceCompat.f d;

    public c(MediaBrowserServiceCompat.f fVar, MediaSessionManager.RemoteUserInfo remoteUserInfo, String str, Bundle bundle) {
        this.d = fVar;
        this.a = remoteUserInfo;
        this.b = str;
        this.c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i = 0; i < MediaBrowserServiceCompat.this.mConnections.size(); i++) {
            MediaBrowserServiceCompat.e eVarValueAt = MediaBrowserServiceCompat.this.mConnections.valueAt(i);
            if (eVarValueAt.d.equals(this.a)) {
                this.d.a(eVarValueAt, this.b, this.c);
            }
        }
    }
}
