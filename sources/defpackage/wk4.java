package defpackage;

import com.google.android.gms.internal.measurement.zzhr;
import com.google.android.gms.internal.measurement.zzhu;

/* JADX INFO: loaded from: classes2.dex */
public final class wk4 extends zzhu<Double> {
    public wk4(zzhr zzhrVar, Double d) {
        super(zzhrVar, "measurement.test.double_flag", d);
    }

    @Override // com.google.android.gms.internal.measurement.zzhu
    public final /* bridge */ /* synthetic */ Double a(Object obj) {
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            new StringBuilder(String.valueOf(super.zzc()).length() + 27 + ((String) obj).length());
            return null;
        }
    }
}
