package com.google.android.gms.phenotype;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.UserManager;
import androidx.core.content.PermissionChecker;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.phenotype.zzf;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
@Deprecated
public abstract class PhenotypeFlag<T> {
    public static final Object e = new Object();

    @SuppressLint({"StaticFieldLeak"})
    public static Context f;
    public static Boolean g;
    public final Factory a;
    public final String b;
    public final String c;
    public final T d;

    @KeepForSdk
    public static class Factory {
        public final String a;
        public final Uri b;
        public final String c;
        public final String d;
        public final boolean e;
        public final boolean f;

        @KeepForSdk
        public Factory(Uri uri) {
            this(null, uri, "", "", false, false);
        }

        public Factory(String str, Uri uri, String str2, String str3, boolean z, boolean z2) {
            this.a = str;
            this.b = uri;
            this.c = str2;
            this.d = str3;
            this.e = z;
            this.f = z2;
        }

        @KeepForSdk
        public PhenotypeFlag<String> createFlag(String str, String str2) {
            Object obj = PhenotypeFlag.e;
            return new b(this, str, str2);
        }

        @KeepForSdk
        public Factory withGservicePrefix(String str) {
            boolean z = this.e;
            if (z) {
                throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
            }
            return new Factory(this.a, this.b, str, this.d, z, this.f);
        }

        @KeepForSdk
        public Factory withPhenotypePrefix(String str) {
            return new Factory(this.a, this.b, this.c, str, this.e, this.f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhenotypeFlag(Factory factory, String str, Object obj, a aVar) {
        String str2 = factory.a;
        if (str2 == null && factory.b == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        if (str2 != null && factory.b != null) {
            throw new IllegalArgumentException("Must pass one of SharedPreferences file name or ContentProvider URI");
        }
        this.a = factory;
        String strValueOf = String.valueOf(factory.c);
        String strValueOf2 = String.valueOf(str);
        this.c = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        String strValueOf3 = String.valueOf(factory.d);
        String strValueOf4 = String.valueOf(str);
        this.b = strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3);
        this.d = obj;
    }

    public static boolean a(String str) {
        Boolean boolValueOf;
        if (!d()) {
            return false;
        }
        try {
            boolValueOf = Boolean.valueOf(zzf.zza(f.getContentResolver(), str, false));
        } catch (SecurityException unused) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                boolValueOf = Boolean.valueOf(zzf.zza(f.getContentResolver(), str, false));
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
        return boolValueOf.booleanValue();
    }

    public static boolean d() {
        if (g == null) {
            Context context = f;
            if (context == null) {
                return false;
            }
            g = Boolean.valueOf(PermissionChecker.checkCallingOrSelfPermission(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0);
        }
        return g.booleanValue();
    }

    @KeepForSdk
    public static void maybeInit(Context context) {
        Context applicationContext;
        com.google.android.gms.internal.phenotype.zzh.maybeInit(context);
        if (f == null) {
            com.google.android.gms.internal.phenotype.zzh.init(context);
            synchronized (e) {
                if ((Build.VERSION.SDK_INT < 24 || !context.isDeviceProtectedStorage()) && (applicationContext = context.getApplicationContext()) != null) {
                    context = applicationContext;
                }
                if (f != context) {
                    g = null;
                }
                f = context;
            }
        }
    }

    @TargetApi(24)
    public final T b() {
        String str;
        if (a("gms:phenotype:phenotype_flag:debug_bypass_phenotype")) {
            String strValueOf = String.valueOf(this.b);
            if (strValueOf.length() != 0) {
                "Bypass reading Phenotype values for flag: ".concat(strValueOf);
            }
        } else {
            Factory factory = this.a;
            if (factory.b != null) {
                zza zzaVarZza = zza.zza(f.getContentResolver(), this.a.b);
                try {
                    str = zzaVarZza.zza().get(this.b);
                } catch (SecurityException unused) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        String str2 = zzaVarZza.zza().get(this.b);
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        str = str2;
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        throw th;
                    }
                }
                if (str != null) {
                    return zza(str);
                }
            } else {
                if (factory.a == null || !(Build.VERSION.SDK_INT < 24 || f.isDeviceProtectedStorage() || ((UserManager) f.getSystemService(UserManager.class)).isUserUnlocked())) {
                    return null;
                }
                SharedPreferences sharedPreferences = f.getSharedPreferences(this.a.a, 0);
                if (sharedPreferences.contains(this.b)) {
                    return zza(sharedPreferences);
                }
            }
        }
        return null;
    }

    public final T c() {
        String strZza;
        if (!this.a.e && d()) {
            try {
                strZza = zzf.zza(f.getContentResolver(), this.c, (String) null);
            } catch (SecurityException unused) {
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    strZza = zzf.zza(f.getContentResolver(), this.c, (String) null);
                } finally {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                }
            }
            if (strZza != null) {
                return zza(strZza);
            }
        }
        return null;
    }

    @KeepForSdk
    public T get() {
        if (f == null) {
            throw new IllegalStateException("Must call PhenotypeFlag.init() first");
        }
        if (this.a.f) {
            T tC = c();
            if (tC != null) {
                return tC;
            }
            T tB = b();
            if (tB != null) {
                return tB;
            }
        } else {
            T tB2 = b();
            if (tB2 != null) {
                return tB2;
            }
            T tC2 = c();
            if (tC2 != null) {
                return tC2;
            }
        }
        return this.d;
    }

    public abstract T zza(SharedPreferences sharedPreferences);

    public abstract T zza(String str);
}
