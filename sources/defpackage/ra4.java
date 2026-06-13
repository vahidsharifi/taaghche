package defpackage;

import com.google.android.gms.internal.auth.zzcx;
import com.google.android.gms.internal.auth.zzcz;

/* JADX INFO: loaded from: classes2.dex */
public final class ra4 extends zzcz<Long> {
    public ra4(zzcx zzcxVar, String str, Long l) {
        super(zzcxVar, str, l);
    }

    @Override // com.google.android.gms.internal.auth.zzcz
    public final /* bridge */ /* synthetic */ Long a(Object obj) {
        try {
            return Long.valueOf(Long.parseLong((String) obj));
        } catch (NumberFormatException unused) {
            new StringBuilder(String.valueOf(super.zzc()).length() + 25 + ((String) obj).length());
            return null;
        }
    }
}
