package androidx.media;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.media.MediaSessionManager;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(21)
public class o extends q {
    public o(Context context) {
        super(context);
        this.a = context;
    }

    @Override // androidx.media.q, androidx.media.MediaSessionManager.MediaSessionManagerImpl
    public boolean isTrustedForMediaControl(@NonNull MediaSessionManager.RemoteUserInfoImpl remoteUserInfoImpl) {
        return (this.a.checkPermission("android.permission.MEDIA_CONTENT_CONTROL", remoteUserInfoImpl.getPid(), remoteUserInfoImpl.getUid()) == 0) || super.isTrustedForMediaControl(remoteUserInfoImpl);
    }
}
