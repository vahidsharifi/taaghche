package defpackage;

import android.content.SharedPreferences;
import android.util.Base64;
import com.google.android.gms.internal.clearcut.zzae;
import com.google.android.gms.internal.clearcut.zzan;
import com.google.android.gms.internal.clearcut.zzao;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class s54 extends zzae {
    public final Object k;
    public String l;
    public Object m;
    public final /* synthetic */ zzan n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s54(zzao zzaoVar, String str, Object obj, zzan zzanVar) {
        super(zzaoVar, str, obj, null);
        this.n = zzanVar;
        this.k = new Object();
    }

    @Override // com.google.android.gms.internal.clearcut.zzae
    public final Object a(SharedPreferences sharedPreferences) {
        try {
            return c(sharedPreferences.getString(this.b, ""));
        } catch (ClassCastException unused) {
            String strValueOf = String.valueOf(this.b);
            if (strValueOf.length() == 0) {
                return null;
            }
            "Invalid byte[] value in SharedPreferences for ".concat(strValueOf);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzae
    public final Object c(String str) {
        Object obj;
        try {
            synchronized (this.k) {
                if (!str.equals(this.l)) {
                    Object objZzb = this.n.zzb(Base64.decode(str, 3));
                    this.l = str;
                    this.m = objZzb;
                }
                obj = this.m;
            }
            return obj;
        } catch (IOException | IllegalArgumentException unused) {
            new StringBuilder(ze.b(str, ze.b(this.b, 27)));
            return null;
        }
    }
}
