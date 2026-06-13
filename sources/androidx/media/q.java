package androidx.media;

import android.content.ContentResolver;
import android.content.Context;
import android.text.TextUtils;
import androidx.core.util.ObjectsCompat;
import androidx.media.MediaSessionManager;

/* JADX INFO: loaded from: classes.dex */
public class q implements MediaSessionManager.MediaSessionManagerImpl {
    public static final boolean c = MediaSessionManager.DEBUG;
    public Context a;
    public ContentResolver b;

    public static class a implements MediaSessionManager.RemoteUserInfoImpl {
        public String a;
        public int b;
        public int c;

        public a(String str, int i, int i2) {
            this.a = str;
            this.b = i;
            this.c = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return (this.b < 0 || aVar.b < 0) ? TextUtils.equals(this.a, aVar.a) && this.c == aVar.c : TextUtils.equals(this.a, aVar.a) && this.b == aVar.b && this.c == aVar.c;
        }

        @Override // androidx.media.MediaSessionManager.RemoteUserInfoImpl
        public final String getPackageName() {
            return this.a;
        }

        @Override // androidx.media.MediaSessionManager.RemoteUserInfoImpl
        public final int getPid() {
            return this.b;
        }

        @Override // androidx.media.MediaSessionManager.RemoteUserInfoImpl
        public final int getUid() {
            return this.c;
        }

        public final int hashCode() {
            return ObjectsCompat.hash(this.a, Integer.valueOf(this.c));
        }
    }

    public q(Context context) {
        this.a = context;
        this.b = context.getContentResolver();
    }

    public final boolean a(MediaSessionManager.RemoteUserInfoImpl remoteUserInfoImpl, String str) {
        return remoteUserInfoImpl.getPid() < 0 ? this.a.getPackageManager().checkPermission(str, remoteUserInfoImpl.getPackageName()) == 0 : this.a.checkPermission(str, remoteUserInfoImpl.getPid(), remoteUserInfoImpl.getUid()) == 0;
    }

    @Override // androidx.media.MediaSessionManager.MediaSessionManagerImpl
    public final Context getContext() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    @Override // androidx.media.MediaSessionManager.MediaSessionManagerImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean isTrustedForMediaControl(@androidx.annotation.NonNull androidx.media.MediaSessionManager.RemoteUserInfoImpl r7) {
        /*
            r6 = this;
            r0 = 0
            android.content.Context r1 = r6.a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5f
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5f
            java.lang.String r2 = r7.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5f
            android.content.pm.ApplicationInfo r1 = r1.getApplicationInfo(r2, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5f
            if (r1 != 0) goto L12
            return r0
        L12:
            java.lang.String r1 = "android.permission.STATUS_BAR_SERVICE"
            boolean r1 = r6.a(r7, r1)
            r2 = 1
            if (r1 != 0) goto L5d
            java.lang.String r1 = "android.permission.MEDIA_CONTENT_CONTROL"
            boolean r1 = r6.a(r7, r1)
            if (r1 != 0) goto L5d
            int r1 = r7.getUid()
            r3 = 1000(0x3e8, float:1.401E-42)
            if (r1 == r3) goto L5d
            android.content.ContentResolver r1 = r6.b
            java.lang.String r3 = "enabled_notification_listeners"
            java.lang.String r1 = android.provider.Settings.Secure.getString(r1, r3)
            if (r1 == 0) goto L5a
            java.lang.String r3 = ":"
            java.lang.String[] r1 = r1.split(r3)
            r3 = 0
        L3c:
            int r4 = r1.length
            if (r3 >= r4) goto L5a
            r4 = r1[r3]
            android.content.ComponentName r4 = android.content.ComponentName.unflattenFromString(r4)
            if (r4 == 0) goto L57
            java.lang.String r4 = r4.getPackageName()
            java.lang.String r5 = r7.getPackageName()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L57
            r7 = 1
            goto L5b
        L57:
            int r3 = r3 + 1
            goto L3c
        L5a:
            r7 = 0
        L5b:
            if (r7 == 0) goto L5e
        L5d:
            r0 = 1
        L5e:
            return r0
        L5f:
            boolean r1 = androidx.media.q.c
            if (r1 == 0) goto L67
            r7.getPackageName()
        L67:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media.q.isTrustedForMediaControl(androidx.media.MediaSessionManager$RemoteUserInfoImpl):boolean");
    }
}
