package com.google.android.gms.phenotype;

import android.content.SharedPreferences;
import com.google.android.gms.phenotype.PhenotypeFlag;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends PhenotypeFlag<String> {
    public b(PhenotypeFlag.Factory factory, String str, String str2) {
        super(factory, str, str2, null);
    }

    @Override // com.google.android.gms.phenotype.PhenotypeFlag
    public final String zza(SharedPreferences sharedPreferences) {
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

    @Override // com.google.android.gms.phenotype.PhenotypeFlag
    public final /* synthetic */ String zza(String str) {
        return str;
    }
}
