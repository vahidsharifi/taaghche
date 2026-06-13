package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.GuardedBy;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import defpackage.fj4;
import defpackage.ue4;
import defpackage.ze4;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes.dex */
public final class zzei extends fj4 {
    public char c;
    public long d;

    @GuardedBy("this")
    public String e;
    public final zzeg f;
    public final zzeg g;
    public final zzeg h;
    public final zzeg i;
    public final zzeg j;
    public final zzeg k;
    public final zzeg l;
    public final zzeg m;
    public final zzeg n;

    public zzei(zzfs zzfsVar) {
        super(zzfsVar);
        this.c = (char) 0;
        this.d = -1L;
        this.f = new zzeg(this, 6, false, false);
        this.g = new zzeg(this, 6, true, false);
        this.h = new zzeg(this, 6, false, true);
        this.i = new zzeg(this, 5, false, false);
        this.j = new zzeg(this, 5, true, false);
        this.k = new zzeg(this, 5, false, true);
        this.l = new zzeg(this, 4, false, false);
        this.m = new zzeg(this, 3, false, false);
        this.n = new zzeg(this, 2, false, false);
    }

    public static Object e(String str) {
        if (str == null) {
            return null;
        }
        return new ze4(str);
    }

    public static String f(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strG = g(z, obj);
        String strG2 = g(z, obj2);
        String strG3 = g(z, obj3);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strG)) {
            sb.append(str2);
            sb.append(strG);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strG2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strG2);
        }
        if (!TextUtils.isEmpty(strG3)) {
            sb.append(str3);
            sb.append(strG3);
        }
        return sb.toString();
    }

    @VisibleForTesting
    public static String g(boolean z, Object obj) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        int i = 0;
        if (obj instanceof Long) {
            if (!z) {
                return String.valueOf(obj);
            }
            Long l = (Long) obj;
            if (Math.abs(l.longValue()) < 100) {
                return String.valueOf(obj);
            }
            String str = String.valueOf(obj).charAt(0) == '-' ? "-" : "";
            String strValueOf = String.valueOf(Math.abs(l.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            StringBuilder sb = new StringBuilder(str.length() + 43 + str.length());
            sb.append(str);
            sb.append(jRound);
            sb.append("...");
            sb.append(str);
            sb.append(jRound2);
            return sb.toString();
        }
        if (obj instanceof Boolean) {
            return String.valueOf(obj);
        }
        if (!(obj instanceof Throwable)) {
            return obj instanceof ze4 ? ((ze4) obj).a : z ? "-" : String.valueOf(obj);
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb2 = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String strI = i(zzfs.class.getCanonicalName());
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        while (true) {
            if (i >= length) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i];
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && i(className).equals(strI)) {
                sb2.append(": ");
                sb2.append(stackTraceElement);
                break;
            }
            i++;
        }
        return sb2.toString();
    }

    public static String i(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf == -1 ? str : str.substring(0, iLastIndexOf);
    }

    @Override // defpackage.fj4
    public final boolean b() {
        return false;
    }

    public final void h(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && Log.isLoggable(zzq(), i)) {
            Log.println(i, zzq(), f(false, str, obj, obj2, obj3));
        }
        if (z2 || i < 5) {
            return;
        }
        Preconditions.checkNotNull(str);
        zzfp zzfpVar = this.a.j;
        if (zzfpVar == null) {
            Log.println(6, zzq(), "Scheduler not set. Not logging error/warn");
        } else if (zzfpVar.d()) {
            zzfpVar.zzp(new ue4(this, i >= 9 ? 8 : i, str, obj, obj2, obj3));
        } else {
            Log.println(6, zzq(), "Scheduler not initialized. Not logging error/warn");
        }
    }

    public final zzeg zzc() {
        return this.m;
    }

    public final zzeg zzd() {
        return this.f;
    }

    public final zzeg zze() {
        return this.h;
    }

    public final zzeg zzh() {
        return this.g;
    }

    public final zzeg zzi() {
        return this.l;
    }

    public final zzeg zzj() {
        return this.n;
    }

    public final zzeg zzk() {
        return this.i;
    }

    public final zzeg zzl() {
        return this.k;
    }

    public final zzeg zzm() {
        return this.j;
    }

    @VisibleForTesting
    @EnsuresNonNull({"logTagDoNotUseDirectly"})
    public final String zzq() {
        String str;
        synchronized (this) {
            try {
                if (this.e == null) {
                    if (this.a.zzy() != null) {
                        this.e = this.a.zzy();
                    } else {
                        this.a.zzf().a.zzaw();
                        this.e = "FA";
                    }
                }
                Preconditions.checkNotNull(this.e);
                str = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
