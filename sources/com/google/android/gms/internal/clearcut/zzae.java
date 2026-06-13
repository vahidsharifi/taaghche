package com.google.android.gms.internal.clearcut;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Build;
import android.os.UserManager;
import androidx.core.content.PermissionChecker;
import defpackage.f54;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzae<T> {
    public static final Object g = new Object();

    @SuppressLint({"StaticFieldLeak"})
    public static Context h;
    public static volatile Boolean i;
    public static volatile Boolean j;
    public final zzao a;
    public final String b;
    public final String c;
    public final T d;
    public volatile zzab e = null;
    public volatile SharedPreferences f = null;

    /* JADX WARN: Multi-variable type inference failed */
    public zzae(zzao zzaoVar, String str, Object obj, f54 f54Var) {
        String str2 = zzaoVar.a;
        if (str2 == null && zzaoVar.b == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        if (str2 != null && zzaoVar.b != null) {
            throw new IllegalArgumentException("Must pass one of SharedPreferences file name or ContentProvider URI");
        }
        this.a = zzaoVar;
        String strValueOf = String.valueOf(zzaoVar.c);
        String strValueOf2 = String.valueOf(str);
        this.c = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        String strValueOf3 = String.valueOf(zzaoVar.d);
        String strValueOf4 = String.valueOf(str);
        this.b = strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3);
        this.d = obj;
    }

    public static boolean b(String str) {
        Boolean boolValueOf;
        if (!f()) {
            return false;
        }
        try {
            boolValueOf = Boolean.valueOf(zzy.zza(h.getContentResolver(), str, false));
        } catch (SecurityException unused) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                boolValueOf = Boolean.valueOf(zzy.zza(h.getContentResolver(), str, false));
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
        return boolValueOf.booleanValue();
    }

    public static boolean f() {
        if (i == null) {
            Context context = h;
            if (context == null) {
                return false;
            }
            i = Boolean.valueOf(PermissionChecker.checkCallingOrSelfPermission(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0);
        }
        return i.booleanValue();
    }

    public static void maybeInit(Context context) {
        Context applicationContext;
        if (h == null) {
            synchronized (g) {
                if ((Build.VERSION.SDK_INT < 24 || !context.isDeviceProtectedStorage()) && (applicationContext = context.getApplicationContext()) != null) {
                    context = applicationContext;
                }
                if (h != context) {
                    i = null;
                }
                h = context;
            }
        }
    }

    public abstract T a(SharedPreferences sharedPreferences);

    public abstract T c(String str);

    @TargetApi(24)
    public final T d() {
        boolean zBooleanValue;
        String str;
        if (b("gms:phenotype:phenotype_flag:debug_bypass_phenotype")) {
            String strValueOf = String.valueOf(this.b);
            if (strValueOf.length() != 0) {
                "Bypass reading Phenotype values for flag: ".concat(strValueOf);
            }
        } else {
            zzao zzaoVar = this.a;
            if (zzaoVar.b != null) {
                if (this.e == null) {
                    this.e = zzab.zza(h.getContentResolver(), this.a.b);
                }
                zzab zzabVar = this.e;
                try {
                    str = zzabVar.zzg().get(this.b);
                } catch (SecurityException unused) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        String str2 = zzabVar.zzg().get(this.b);
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        str = str2;
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        throw th;
                    }
                }
                if (str != null) {
                    return c(str);
                }
            } else if (zzaoVar.a != null) {
                if (Build.VERSION.SDK_INT < 24 || h.isDeviceProtectedStorage()) {
                    zBooleanValue = true;
                } else {
                    if (j == null || !j.booleanValue()) {
                        j = Boolean.valueOf(((UserManager) h.getSystemService(UserManager.class)).isUserUnlocked());
                    }
                    zBooleanValue = j.booleanValue();
                }
                if (!zBooleanValue) {
                    return null;
                }
                if (this.f == null) {
                    this.f = h.getSharedPreferences(this.a.a, 0);
                }
                SharedPreferences sharedPreferences = this.f;
                if (sharedPreferences.contains(this.b)) {
                    return a(sharedPreferences);
                }
            }
        }
        return null;
    }

    public final T e() {
        String strZza;
        if (!this.a.e && f()) {
            try {
                strZza = zzy.zza(h.getContentResolver(), this.c, (String) null);
            } catch (SecurityException unused) {
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    strZza = zzy.zza(h.getContentResolver(), this.c, (String) null);
                } finally {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                }
            }
            if (strZza != null) {
                return c(strZza);
            }
        }
        return null;
    }

    public final T get() {
        if (h == null) {
            throw new IllegalStateException("Must call PhenotypeFlag.init() first");
        }
        if (this.a.f) {
            T tE = e();
            if (tE != null) {
                return tE;
            }
            T tD = d();
            if (tD != null) {
                return tD;
            }
        } else {
            T tD2 = d();
            if (tD2 != null) {
                return tD2;
            }
            T tE2 = e();
            if (tE2 != null) {
                return tE2;
            }
        }
        return this.d;
    }
}
