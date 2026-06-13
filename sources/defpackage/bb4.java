package defpackage;

import android.util.Base64;
import com.google.android.gms.internal.auth.zzcx;
import com.google.android.gms.internal.auth.zzcz;
import com.google.android.gms.internal.auth.zzhi;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class bb4 extends zzcz {
    public bb4(zzcx zzcxVar, Object obj) {
        super(zzcxVar, "getTokenRefactor__blocked_packages", obj);
    }

    @Override // com.google.android.gms.internal.auth.zzcz
    public final Object a(Object obj) {
        try {
            return zzhi.zzl(Base64.decode((String) obj, 3));
        } catch (IOException | IllegalArgumentException unused) {
            new StringBuilder(String.valueOf(super.zzc()).length() + 27 + ((String) obj).length());
            return null;
        }
    }
}
