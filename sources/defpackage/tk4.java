package defpackage;

import com.google.android.gms.internal.measurement.zzhr;
import com.google.android.gms.internal.measurement.zzhu;

/* JADX INFO: loaded from: classes2.dex */
public final class tk4 extends zzhu<Long> {
    public tk4(zzhr zzhrVar, String str, Long l) {
        super(zzhrVar, str, l);
    }

    @Override // com.google.android.gms.internal.measurement.zzhu
    public final /* bridge */ /* synthetic */ Long a(Object obj) {
        try {
            return Long.valueOf(Long.parseLong((String) obj));
        } catch (NumberFormatException unused) {
            new StringBuilder(String.valueOf(super.zzc()).length() + 25 + ((String) obj).length());
            return null;
        }
    }
}
