package defpackage;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zzae;
import com.google.android.gms.common.internal.zzaf;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.common.zzs;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import defpackage.aq4;
import defpackage.de4;
import defpackage.gl4;
import io.adtrace.sdk.Constants;
import java.security.MessageDigest;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class aq4 {
    public static volatile zzaf e;
    public static Context g;
    public static final de4 a = new de4(gl4.r0("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
    public static final jg4 b = new jg4(gl4.r0("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
    public static final di4 c = new di4(gl4.r0("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
    public static final zj4 d = new zj4(gl4.r0("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
    public static final Object f = new Object();

    public static gt4 a(final String str, final gl4 gl4Var, final boolean z, boolean z2) {
        try {
            b();
            Preconditions.checkNotNull(g);
            try {
                return e.zzf(new zzs(str, gl4Var, z, z2), ObjectWrapper.wrap(g.getPackageManager())) ? gt4.d : new ys4(new Callable() { // from class: com.google.android.gms.common.zzd
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        boolean z3 = z;
                        String str2 = str;
                        gl4 gl4Var2 = gl4Var;
                        de4 de4Var = aq4.a;
                        String str3 = true != (!z3 && aq4.a(str2, gl4Var2, true, false).a) ? "not allowed" : "debug cert rejected";
                        MessageDigest messageDigestZza = AndroidUtilsLight.zza(Constants.SHA1);
                        Preconditions.checkNotNull(messageDigestZza);
                        return String.format("%s: pkg=%s, sha1=%s, atk=%s, ver=%s", str3, str2, Hex.bytesToStringLowercase(messageDigestZza.digest(gl4Var2.s0())), Boolean.valueOf(z3), "12451000.false");
                    }
                });
            } catch (RemoteException e2) {
                return gt4.c("module call", e2);
            }
        } catch (DynamiteModule.LoadingException e3) {
            String strValueOf = String.valueOf(e3.getMessage());
            return gt4.c(strValueOf.length() != 0 ? "module init: ".concat(strValueOf) : new String("module init: "), e3);
        }
    }

    public static void b() {
        if (e != null) {
            return;
        }
        Preconditions.checkNotNull(g);
        synchronized (f) {
            if (e == null) {
                e = zzae.zzb(DynamiteModule.load(g, DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING, "com.google.android.gms.googlecertificates").instantiate("com.google.android.gms.common.GoogleCertificatesImpl"));
            }
        }
    }
}
