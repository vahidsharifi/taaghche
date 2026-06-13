package defpackage;

import android.content.Context;
import androidx.annotation.GuardedBy;
import androidx.core.content.PermissionChecker;
import com.google.android.gms.internal.auth.zzcb;
import com.google.android.gms.internal.auth.zzci;
import com.google.android.gms.internal.auth.zzcj;
import defpackage.ha4;

/* JADX INFO: loaded from: classes2.dex */
public final class ha4 implements ea4 {

    @GuardedBy("GservicesLoader.class")
    public static ha4 c;
    public final Context a;
    public final fa4 b;

    public ha4() {
        this.a = null;
        this.b = null;
    }

    public ha4(Context context) {
        this.a = context;
        fa4 fa4Var = new fa4();
        this.b = fa4Var;
        context.getContentResolver().registerContentObserver(zzcb.zza, true, fa4Var);
    }

    public static ha4 a(Context context) {
        ha4 ha4Var;
        synchronized (ha4.class) {
            if (c == null) {
                c = PermissionChecker.checkSelfPermission(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new ha4(context) : new ha4();
            }
            ha4Var = c;
        }
        return ha4Var;
    }

    @Override // defpackage.ea4
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String zzb(final String str) {
        if (this.a == null) {
            return null;
        }
        try {
            return (String) zzci.zza(new zzcj() { // from class: com.google.android.gms.internal.auth.zzcl
                @Override // com.google.android.gms.internal.auth.zzcj
                public final Object zza() {
                    ha4 ha4Var = this.zza;
                    return zzcb.zza(ha4Var.a.getContentResolver(), str, null);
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
