package defpackage;

import android.content.Context;
import androidx.annotation.GuardedBy;
import androidx.core.content.PermissionChecker;
import com.google.android.gms.internal.measurement.zzgv;
import com.google.android.gms.internal.measurement.zzhc;
import com.google.android.gms.internal.measurement.zzhd;
import defpackage.pk4;

/* JADX INFO: loaded from: classes2.dex */
public final class pk4 implements lk4 {

    @GuardedBy("GservicesLoader.class")
    public static pk4 c;
    public final Context a;
    public final nk4 b;

    public pk4() {
        this.a = null;
        this.b = null;
    }

    public pk4(Context context) {
        this.a = context;
        nk4 nk4Var = new nk4();
        this.b = nk4Var;
        context.getContentResolver().registerContentObserver(zzgv.zza, true, nk4Var);
    }

    public static pk4 a(Context context) {
        pk4 pk4Var;
        synchronized (pk4.class) {
            if (c == null) {
                c = PermissionChecker.checkSelfPermission(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new pk4(context) : new pk4();
            }
            pk4Var = c;
        }
        return pk4Var;
    }

    @Override // defpackage.lk4
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String zzb(final String str) {
        if (this.a == null) {
            return null;
        }
        try {
            return (String) zzhc.zza(new zzhd() { // from class: com.google.android.gms.internal.measurement.zzhf
                @Override // com.google.android.gms.internal.measurement.zzhd
                public final Object zza() {
                    pk4 pk4Var = this.zza;
                    return zzgv.zza(pk4Var.a.getContentResolver(), str, null);
                }
            });
        } catch (IllegalStateException | SecurityException unused) {
            String strValueOf = String.valueOf(str);
            if (strValueOf.length() != 0) {
                "Unable to read GServices for: ".concat(strValueOf);
            }
            return null;
        }
    }
}
