package defpackage;

import com.google.android.gms.internal.auth.zzcb;
import com.google.android.gms.internal.auth.zzcx;
import com.google.android.gms.internal.auth.zzcz;

/* JADX INFO: loaded from: classes2.dex */
public final class va4 extends zzcz<Boolean> {
    public va4(zzcx zzcxVar, String str, Boolean bool) {
        super(zzcxVar, str, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.zzcz
    public final /* bridge */ /* synthetic */ Boolean a(Object obj) {
        if (zzcb.zzc.matcher(obj).matches()) {
            return Boolean.TRUE;
        }
        if (zzcb.zzd.matcher(obj).matches()) {
            return Boolean.FALSE;
        }
        new StringBuilder(String.valueOf(super.zzc()).length() + 28 + ((String) obj).length());
        return null;
    }
}
