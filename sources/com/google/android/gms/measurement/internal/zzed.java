package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.fj4;
import defpackage.p12;
import defpackage.ze;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzed extends fj4 {
    public static final AtomicReference<String[]> c = new AtomicReference<>();
    public static final AtomicReference<String[]> d = new AtomicReference<>();
    public static final AtomicReference<String[]> e = new AtomicReference<>();

    public zzed(zzfs zzfsVar) {
        super(zzfsVar);
    }

    public static final String k(String str, String[] strArr, String[] strArr2, AtomicReference<String[]> atomicReference) {
        String str2;
        Preconditions.checkNotNull(strArr);
        Preconditions.checkNotNull(strArr2);
        Preconditions.checkNotNull(atomicReference);
        Preconditions.checkArgument(strArr.length == strArr2.length);
        for (int i = 0; i < strArr.length; i++) {
            if (zzku.E(str, strArr[i])) {
                synchronized (atomicReference) {
                    String[] strArr3 = atomicReference.get();
                    if (strArr3 == null) {
                        strArr3 = new String[strArr2.length];
                        atomicReference.set(strArr3);
                    }
                    str2 = strArr3[i];
                    if (str2 == null) {
                        str2 = strArr2[i] + "(" + strArr[i] + ")";
                        strArr3[i] = str2;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    @Override // defpackage.fj4
    public final boolean b() {
        return false;
    }

    public final String e(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sbA = p12.a("[");
        for (Object obj : objArr) {
            String strF = obj instanceof Bundle ? f((Bundle) obj) : String.valueOf(obj);
            if (strF != null) {
                if (sbA.length() != 1) {
                    sbA.append(", ");
                }
                sbA.append(strF);
            }
        }
        sbA.append("]");
        return sbA.toString();
    }

    public final String f(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        if (!j()) {
            return bundle.toString();
        }
        StringBuilder sbA = p12.a("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sbA.length() != 8) {
                sbA.append(", ");
            }
            sbA.append(h(str));
            sbA.append("=");
            Object obj = bundle.get(str);
            sbA.append(obj instanceof Bundle ? e(new Object[]{obj}) : obj instanceof Object[] ? e((Object[]) obj) : obj instanceof ArrayList ? e(((ArrayList) obj).toArray()) : String.valueOf(obj));
        }
        sbA.append("}]");
        return sbA.toString();
    }

    public final String g(String str) {
        if (str == null) {
            return null;
        }
        return !j() ? str : k(str, zzgp.zzc, zzgp.zza, c);
    }

    public final String h(String str) {
        if (str == null) {
            return null;
        }
        return !j() ? str : k(str, zzgq.zzb, zzgq.zza, d);
    }

    public final String i(String str) {
        if (str == null) {
            return null;
        }
        return !j() ? str : str.startsWith("_exp_") ? ze.d("experiment_id(", str, ")") : k(str, zzgr.zzb, zzgr.zza, e);
    }

    public final boolean j() {
        this.a.zzaw();
        return this.a.zzL() && Log.isLoggable(this.a.zzay().zzq(), 3);
    }
}
