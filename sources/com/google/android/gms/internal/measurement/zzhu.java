package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import defpackage.pk4;
import defpackage.qj4;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzhu<T> {
    public static final Object f = new Object();
    public static volatile qj4 g;
    public static final AtomicInteger h;
    public static final /* synthetic */ int zzc = 0;
    public final zzhr a;
    public final String b;
    public final T c;
    public volatile int d = -1;
    public volatile T e;

    static {
        new AtomicReference();
        new zzhw(zzhl.zza, null);
        h = new AtomicInteger();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zzhu(zzhr zzhrVar, String str, Object obj) {
        if (zzhrVar.a == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.a = zzhrVar;
        this.b = str;
        this.c = obj;
    }

    @Deprecated
    public static void zzd(final Context context) {
        Context context2;
        synchronized (f) {
            try {
                qj4 qj4Var = g;
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                if (qj4Var == null || qj4Var.a != context) {
                    zzha.a();
                    zzhv.b();
                    synchronized (pk4.class) {
                        pk4 pk4Var = pk4.c;
                        if (pk4Var != null && (context2 = pk4Var.a) != null && pk4Var.b != null) {
                            context2.getContentResolver().unregisterContentObserver(pk4.c.b);
                        }
                        pk4.c = null;
                    }
                    g = new qj4(context, zzif.zza(new zzib() { // from class: com.google.android.gms.internal.measurement.zzhm
                        @Override // com.google.android.gms.internal.measurement.zzib
                        public final Object zza() {
                            zzhz zzhzVarZzc;
                            zzhz zzhzVarZzc2;
                            Context contextCreateDeviceProtectedStorageContext = context;
                            int i = zzhu.zzc;
                            String str = Build.TYPE;
                            String str2 = Build.TAGS;
                            if ((!str.equals("eng") && !str.equals("userdebug")) || (!str2.contains("dev-keys") && !str2.contains("test-keys"))) {
                                return zzhz.zzc();
                            }
                            if (zzgw.zza() && !contextCreateDeviceProtectedStorageContext.isDeviceProtectedStorage()) {
                                contextCreateDeviceProtectedStorageContext = contextCreateDeviceProtectedStorageContext.createDeviceProtectedStorageContext();
                            }
                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                            try {
                                StrictMode.allowThreadDiskWrites();
                                try {
                                    File file = new File(contextCreateDeviceProtectedStorageContext.getDir("phenotype_hermetic", 0), "overrides.txt");
                                    zzhzVarZzc = file.exists() ? zzhz.zzd(file) : zzhz.zzc();
                                } catch (RuntimeException unused) {
                                    zzhzVarZzc = zzhz.zzc();
                                }
                                if (zzhzVarZzc.zzb()) {
                                    File file2 = (File) zzhzVarZzc.zza();
                                    try {
                                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                                        try {
                                            HashMap map = new HashMap();
                                            HashMap map2 = new HashMap();
                                            while (true) {
                                                String line = bufferedReader.readLine();
                                                if (line == null) {
                                                    break;
                                                }
                                                String[] strArrSplit = line.split(" ", 3);
                                                if (strArrSplit.length == 3) {
                                                    String str3 = new String(strArrSplit[0]);
                                                    String strDecode = Uri.decode(new String(strArrSplit[1]));
                                                    String strDecode2 = (String) map2.get(strArrSplit[2]);
                                                    if (strDecode2 == null) {
                                                        String str4 = new String(strArrSplit[2]);
                                                        strDecode2 = Uri.decode(str4);
                                                        if (strDecode2.length() < 1024 || strDecode2 == str4) {
                                                            map2.put(str4, strDecode2);
                                                        }
                                                    }
                                                    if (!map.containsKey(str3)) {
                                                        map.put(str3, new HashMap());
                                                    }
                                                    ((Map) map.get(str3)).put(strDecode, strDecode2);
                                                } else if (line.length() != 0) {
                                                    "Invalid: ".concat(line);
                                                }
                                            }
                                            new StringBuilder(String.valueOf(file2).length() + 7);
                                            zzhi zzhiVar = new zzhi(map);
                                            bufferedReader.close();
                                            zzhzVarZzc2 = zzhz.zzd(zzhiVar);
                                        } catch (Throwable th) {
                                            try {
                                                bufferedReader.close();
                                            } catch (Throwable unused2) {
                                            }
                                            throw th;
                                        }
                                    } catch (IOException e) {
                                        throw new RuntimeException(e);
                                    }
                                } else {
                                    zzhzVarZzc2 = zzhz.zzc();
                                }
                                return zzhzVarZzc2;
                            } finally {
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            }
                        }
                    }));
                    h.incrementAndGet();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract T a(Object obj);

    /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008f A[Catch: all -> 0x00eb, TryCatch #0 {, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0015, B:11:0x0029, B:13:0x0035, B:15:0x003e, B:17:0x004e, B:44:0x00b5, B:46:0x00c3, B:48:0x00d7, B:49:0x00da, B:50:0x00de, B:32:0x008f, B:34:0x0095, B:38:0x00a5, B:40:0x00ab, B:43:0x00b3, B:37:0x00a3, B:18:0x0052, B:20:0x0058, B:22:0x0060, B:26:0x007c, B:28:0x0086, B:24:0x0076, B:51:0x00e3, B:52:0x00e8, B:53:0x00e9), top: B:60:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c3 A[Catch: all -> 0x00eb, TryCatch #0 {, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0015, B:11:0x0029, B:13:0x0035, B:15:0x003e, B:17:0x004e, B:44:0x00b5, B:46:0x00c3, B:48:0x00d7, B:49:0x00da, B:50:0x00de, B:32:0x008f, B:34:0x0095, B:38:0x00a5, B:40:0x00ab, B:43:0x00b3, B:37:0x00a3, B:18:0x0052, B:20:0x0058, B:22:0x0060, B:26:0x007c, B:28:0x0086, B:24:0x0076, B:51:0x00e3, B:52:0x00e8, B:53:0x00e9), top: B:60:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final T zzb() {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhu.zzb():java.lang.Object");
    }

    public final String zzc() {
        String str = this.a.c;
        return this.b;
    }
}
