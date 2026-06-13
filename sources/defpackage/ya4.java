package defpackage;

import com.google.android.gms.internal.auth.zzcx;
import com.google.android.gms.internal.auth.zzcz;

/* JADX INFO: loaded from: classes2.dex */
public final class ya4 extends zzcz<Double> {
    public ya4(zzcx zzcxVar, String str, Double d) {
        super(zzcxVar, str, d);
    }

    @Override // com.google.android.gms.internal.auth.zzcz
    public final /* bridge */ /* synthetic */ Double a(Object obj) {
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            new StringBuilder(String.valueOf(super.zzc()).length() + 27 + ((String) obj).length());
            return null;
        }
    }
}
