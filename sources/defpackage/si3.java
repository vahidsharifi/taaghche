package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.microsoft.appcenter.crashes.Crashes;
import ir.mservices.presentation.utils.CrashReportActivity;
import ir.taaghche.core.app.TaaghcheBaseApplication;
import ir.taaghche.core.utils.StorageNotFoundException;
import java.io.File;
import java.io.IOException;
import java.lang.Thread;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class si3 implements Thread.UncaughtExceptionHandler {
    public static g60 c;
    public final Context a;
    public final Thread.UncaughtExceptionHandler b;

    public si3(Context context, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.a = context;
        this.b = uncaughtExceptionHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(android.content.Context r4, java.lang.String r5) throws java.lang.Throwable {
        /*
            r0 = 0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            r1.<init>()     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            java.lang.String r2 = defpackage.my0.d(r4)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            r1.append(r2)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            java.lang.String r2 = java.io.File.separator     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            r1.append(r2)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            r1.append(r5)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            java.lang.String r5 = ".txt"
            r1.append(r5)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            java.lang.String r5 = r1.toString()     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            boolean r1 = r1.exists()     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            if (r1 != 0) goto L42
            java.io.BufferedWriter r1 = new java.io.BufferedWriter     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            java.io.FileWriter r2 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            int r2 = ir.taaghche.core.app.TaaghcheBaseApplication.b     // Catch: java.lang.Exception -> L40 java.lang.Throwable -> L91
            boolean r3 = ir.taaghche.core.app.TaaghcheBaseApplication.c     // Catch: java.lang.Exception -> L40 java.lang.Throwable -> L91
            java.lang.String r4 = defpackage.mj0.a(r4, r2, r3)     // Catch: java.lang.Exception -> L40 java.lang.Throwable -> L91
            r1.write(r4)     // Catch: java.lang.Exception -> L40 java.lang.Throwable -> L91
            r0 = r1
            goto L42
        L40:
            r4 = move-exception
            goto L67
        L42:
            if (r0 == 0) goto L52
            r0.flush()     // Catch: java.io.IOException -> L48
            goto L52
        L48:
            r4 = move-exception
            defpackage.pa.d(r4)
            defpackage.pa.i(r4)
            r4.printStackTrace()
        L52:
            if (r0 == 0) goto L62
            r0.close()     // Catch: java.io.IOException -> L58
            goto L62
        L58:
            r4 = move-exception
            defpackage.pa.d(r4)
            defpackage.pa.i(r4)
            r4.printStackTrace()
        L62:
            return r5
        L63:
            r4 = move-exception
            goto L93
        L65:
            r4 = move-exception
            r1 = r0
        L67:
            defpackage.pa.d(r4)     // Catch: java.lang.Throwable -> L91
            defpackage.pa.i(r4)     // Catch: java.lang.Throwable -> L91
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L91
            if (r1 == 0) goto L80
            r1.flush()     // Catch: java.io.IOException -> L76
            goto L80
        L76:
            r4 = move-exception
            defpackage.pa.d(r4)
            defpackage.pa.i(r4)
            r4.printStackTrace()
        L80:
            if (r1 == 0) goto L90
            r1.close()     // Catch: java.io.IOException -> L86
            goto L90
        L86:
            r4 = move-exception
            defpackage.pa.d(r4)
            defpackage.pa.i(r4)
            r4.printStackTrace()
        L90:
            return r0
        L91:
            r4 = move-exception
            r0 = r1
        L93:
            if (r0 == 0) goto La3
            r0.flush()     // Catch: java.io.IOException -> L99
            goto La3
        L99:
            r5 = move-exception
            defpackage.pa.d(r5)
            defpackage.pa.i(r5)
            r5.printStackTrace()
        La3:
            if (r0 == 0) goto Lb3
            r0.close()     // Catch: java.io.IOException -> La9
            goto Lb3
        La9:
            r5 = move-exception
            defpackage.pa.d(r5)
            defpackage.pa.i(r5)
            r5.printStackTrace()
        Lb3:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.si3.a(android.content.Context, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x017f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x016f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String b(android.content.Context r5, java.lang.String r6) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.si3.b(android.content.Context, java.lang.String):java.lang.String");
    }

    public static void c(Context context) {
        String[] list;
        try {
            try {
                File[] fileArrListFiles = new File(my0.d(context)).listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        if (new Date().getTime() - file.lastModified() > 604800000) {
                            file.delete();
                        }
                    }
                }
            } catch (StorageNotFoundException e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
            }
            try {
                File file2 = new File(my0.d(context));
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                list = file2.list(new ri3());
            } catch (StorageNotFoundException e2) {
                pa.d(e2);
                pa.i(e2);
                e2.printStackTrace();
                list = new String[0];
            }
            for (String str : list) {
                if (!ma0.m(str)) {
                    File file3 = new File(my0.d(context), str);
                    String strB = b(context, file3.getName());
                    String strA = a(context, file3.getName());
                    if (strB != null && strA != null) {
                        c.f();
                        e(file3.getAbsolutePath(), strB, strA, wv2.l() ? !ma0.m(c.d().email) ? c.d().email : c.d().phone : "-1", TaaghcheBaseApplication.a);
                    }
                }
            }
        } catch (Exception e3) {
            pa.d(e3);
            pa.i(e3);
            e3.printStackTrace();
        }
    }

    public static void d(g60 g60Var) {
        c = g60Var;
    }

    public static void e(String str, String str2, String str3, String str4, String str5) {
        try {
            vs0 vs0VarF = vs0.f(my0.n(str), "attachment0");
            vs0 vs0VarF2 = vs0.f(my0.n(str2), "log");
            vs0 vs0VarF3 = vs0.f(my0.n(str3), "description");
            HashMap map = new HashMap();
            map.put("contact", str4);
            map.put(d92.COL_USER_ID, str5);
            List listAsList = Arrays.asList(vs0VarF, vs0VarF2, vs0VarF3);
            pa.a.getClass();
            Crashes.x(null, map, listAsList);
            new File(str).delete();
            new File(str3).delete();
        } catch (IOException e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        try {
            pa.c("TaaghcheUncaughtExceptionHandler:stack_traces:" + th.getMessage());
            Intent intent = new Intent(this.a, (Class<?>) CrashReportActivity.class);
            if (th.getMessage().contains("net.jhoobin.jhub.billing.InAppBillingService2")) {
                intent.putExtra("AIB_PROVIDER_NOT_INSTALLED", true);
            }
            intent.putExtra("APP_THEME", qk3.b());
            intent.setFlags(268468224);
            this.a.startActivity(intent);
            Process.killProcess(Process.myPid());
            System.exit(10);
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            this.b.uncaughtException(thread, th);
        }
    }
}
