package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.internal.clearcut.zzae;
import com.google.android.gms.internal.clearcut.zzao;

/* JADX INFO: loaded from: classes2.dex */
public final class m54 extends zzae<String> {
    public m54(zzao zzaoVar, String str) {
        super(zzaoVar, str, null, null);
    }

    @Override // com.google.android.gms.internal.clearcut.zzae
    public final String a(SharedPreferences sharedPreferences) {
        try {
            return sharedPreferences.getString(this.b, null);
        } catch (ClassCastException unused) {
            String strValueOf = String.valueOf(this.b);
            if (strValueOf.length() == 0) {
                return null;
            }
            "Invalid string value in SharedPreferences for ".concat(strValueOf);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzae
    public final /* synthetic */ String c(String str) {
        return str;
    }
}
