package com.google.android.gms.dynamite;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DynamiteApi;
import defpackage.lb4;
import defpackage.uq4;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class DynamiteModule {

    @Nullable
    public static Boolean b = null;

    @Nullable
    public static String c = null;
    public static boolean d = false;
    public static int e = -1;

    @Nullable
    public static zzq i;

    @Nullable
    public static zzr j;
    public final Context a;
    public static final ThreadLocal<uq4> f = new ThreadLocal<>();
    public static final ThreadLocal<Long> g = new lb4();
    public static final a h = new a();

    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_REMOTE = new b();

    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_LOCAL = new c();

    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_REMOTE_VERSION_NO_FORCE_STAGING = new d();

    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION = new e();

    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new f();

    @NonNull
    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION = new g();

    @NonNull
    public static final VersionPolicy zza = new h();

    @DynamiteApi
    public static class DynamiteLoaderClassLoader {

        @Nullable
        public static ClassLoader sClassLoader;
    }

    @KeepForSdk
    public static class LoadingException extends Exception {
        public /* synthetic */ LoadingException(String str) {
            super(str);
        }

        public /* synthetic */ LoadingException(String str, Throwable th) {
            super(str, th);
        }
    }

    public interface VersionPolicy {

        public interface IVersions {
            int zza(@NonNull Context context, @NonNull String str);

            int zzb(@NonNull Context context, @NonNull String str, boolean z);
        }

        public static class SelectionResult {

            @KeepForSdk
            public int localVersion = 0;

            @KeepForSdk
            public int remoteVersion = 0;

            @KeepForSdk
            public int selection = 0;
        }

        @NonNull
        @KeepForSdk
        SelectionResult selectModule(@NonNull Context context, @NonNull String str, @NonNull IVersions iVersions);
    }

    public DynamiteModule(Context context) {
        Preconditions.checkNotNull(context);
        this.a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(android.content.Context r10, java.lang.String r11, boolean r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.a(android.content.Context, java.lang.String, boolean):int");
    }

    public static DynamiteModule b(Context context, String str) {
        String strValueOf = String.valueOf(str);
        if (strValueOf.length() != 0) {
            "Selected local version of ".concat(strValueOf);
        }
        return new DynamiteModule(context.getApplicationContext());
    }

    public static void c(ClassLoader classLoader) throws LoadingException {
        zzr zzrVar;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                zzrVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                zzrVar = iInterfaceQueryLocalInterface instanceof zzr ? (zzr) iInterfaceQueryLocalInterface : new zzr(iBinder);
            }
            j = zzrVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new LoadingException("Failed to instantiate dynamite loader", e2);
        }
    }

    @Nullable
    public static zzq d(Context context) {
        zzq zzqVar;
        synchronized (DynamiteModule.class) {
            zzq zzqVar2 = i;
            if (zzqVar2 != null) {
                return zzqVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    zzqVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    zzqVar = iInterfaceQueryLocalInterface instanceof zzq ? (zzq) iInterfaceQueryLocalInterface : new zzq(iBinder);
                }
                if (zzqVar != null) {
                    i = zzqVar;
                    return zzqVar;
                }
            } catch (Exception e2) {
                String strValueOf = String.valueOf(e2.getMessage());
                if (strValueOf.length() != 0) {
                    "Failed to load IDynamiteLoader from GmsCore: ".concat(strValueOf);
                }
            }
            return null;
        }
    }

    @KeepForSdk
    public static int getLocalVersion(@NonNull Context context, @NonNull String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".");
            sb.append("ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (Objects.equal(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            new StringBuilder(String.valueOf(declaredField.get(null)).length() + 51 + String.valueOf(str).length());
            return 0;
        } catch (ClassNotFoundException unused) {
            new StringBuilder(String.valueOf(str).length() + 45);
            return 0;
        } catch (Exception e2) {
            String strValueOf = String.valueOf(e2.getMessage());
            if (strValueOf.length() != 0) {
                "Failed to load module descriptor class: ".concat(strValueOf);
            }
            return 0;
        }
    }

    @KeepForSdk
    public static int getRemoteVersion(@NonNull Context context, @NonNull String str) {
        return zza(context, str, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0067 A[Catch: all -> 0x0272, TRY_LEAVE, TryCatch #3 {all -> 0x0272, blocks: (B:3:0x0027, B:7:0x0059, B:12:0x0061, B:15:0x0067, B:27:0x0088, B:104:0x01b3, B:105:0x01bd, B:107:0x01bf, B:109:0x01c1, B:110:0x01c8, B:131:0x021f, B:132:0x0237, B:112:0x01ca, B:114:0x01da, B:115:0x01dd, B:117:0x01e1, B:119:0x01f1, B:129:0x0217, B:130:0x021e, B:133:0x0238, B:134:0x0271), top: B:145:0x0027, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    @androidx.annotation.NonNull
    @com.google.android.gms.common.annotation.KeepForSdk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.dynamite.DynamiteModule load(@androidx.annotation.NonNull android.content.Context r18, @androidx.annotation.NonNull com.google.android.gms.dynamite.DynamiteModule.VersionPolicy r19, @androidx.annotation.NonNull java.lang.String r20) {
        /*
            Method dump skipped, instruction units count: 661
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.load(android.content.Context, com.google.android.gms.dynamite.DynamiteModule$VersionPolicy, java.lang.String):com.google.android.gms.dynamite.DynamiteModule");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0152 A[Catch: all -> 0x0193, TRY_LEAVE, TryCatch #7 {all -> 0x0193, blocks: (B:3:0x0002, B:56:0x00c2, B:59:0x00c9, B:66:0x00e3, B:93:0x0146, B:100:0x0152, B:119:0x018c, B:120:0x018f, B:115:0x0184, B:62:0x00cf, B:64:0x00df, B:123:0x0192, B:4:0x0003, B:7:0x0008, B:8:0x0024, B:54:0x00bf, B:36:0x008c, B:39:0x008f, B:47:0x00a8, B:55:0x00c1, B:53:0x00ae), top: B:135:0x0002, inners: #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009b A[Catch: all -> 0x00a6, TryCatch #1 {, blocks: (B:9:0x0025, B:11:0x002d, B:13:0x0033, B:43:0x00a4, B:15:0x0037, B:16:0x003a, B:17:0x003d, B:19:0x0041, B:22:0x004a, B:24:0x0052, B:27:0x0059, B:34:0x0083, B:35:0x008b, B:30:0x0060, B:32:0x0066, B:33:0x0075, B:38:0x008e, B:41:0x0091, B:42:0x009b), top: B:128:0x0025, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0146 A[Catch: all -> 0x0193, TRY_ENTER, TryCatch #7 {all -> 0x0193, blocks: (B:3:0x0002, B:56:0x00c2, B:59:0x00c9, B:66:0x00e3, B:93:0x0146, B:100:0x0152, B:119:0x018c, B:120:0x018f, B:115:0x0184, B:62:0x00cf, B:64:0x00df, B:123:0x0192, B:4:0x0003, B:7:0x0008, B:8:0x0024, B:54:0x00bf, B:36:0x008c, B:39:0x008f, B:47:0x00a8, B:55:0x00c1, B:53:0x00ae), top: B:135:0x0002, inners: #5, #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int zza(@androidx.annotation.NonNull android.content.Context r9, @androidx.annotation.NonNull java.lang.String r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.zza(android.content.Context, java.lang.String, boolean):int");
    }

    @NonNull
    @KeepForSdk
    public Context getModuleContext() {
        return this.a;
    }

    @NonNull
    @KeepForSdk
    public IBinder instantiate(@NonNull String str) throws LoadingException {
        try {
            return (IBinder) this.a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            String strValueOf = String.valueOf(str);
            throw new LoadingException(strValueOf.length() != 0 ? "Failed to instantiate module class: ".concat(strValueOf) : new String("Failed to instantiate module class: "), e2);
        }
    }
}
