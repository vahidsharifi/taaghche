package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.internal.clearcut.zzae;
import com.google.android.gms.internal.clearcut.zzao;
import com.google.android.gms.internal.clearcut.zzy;

/* JADX INFO: loaded from: classes2.dex */
public final class i54 extends zzae<Boolean> {
    public i54(zzao zzaoVar, String str, Boolean bool) {
        super(zzaoVar, str, bool, null);
    }

    @Override // com.google.android.gms.internal.clearcut.zzae
    public final Boolean a(SharedPreferences sharedPreferences) {
        try {
            return Boolean.valueOf(sharedPreferences.getBoolean(this.b, false));
        } catch (ClassCastException unused) {
            String strValueOf = String.valueOf(this.b);
            if (strValueOf.length() != 0) {
                "Invalid boolean value in SharedPreferences for ".concat(strValueOf);
            }
            return null;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzae
    public final /* synthetic */ Boolean c(String str) {
        if (zzy.zzcr.matcher(str).matches()) {
            return Boolean.TRUE;
        }
        if (zzy.zzcs.matcher(str).matches()) {
            return Boolean.FALSE;
        }
        new StringBuilder(str.length() + ze.b(this.b, 28));
        return null;
    }
}
