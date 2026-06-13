package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.google.firebase.messaging.Constants;
import com.microsoft.appcenter.utils.DeviceInfoHelper;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class at0 {
    public static File a;
    public static File b;

    public static class a implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.endsWith(".json");
        }
    }

    public static class b implements FilenameFilter {
        public final /* synthetic */ UUID a;
        public final /* synthetic */ String b;

        public b(UUID uuid, String str) {
            this.a = uuid;
            this.b = str;
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith(this.a.toString()) && str.endsWith(this.b);
        }
    }

    @NonNull
    public static nz1 a(@NonNull Context context, @NonNull Thread thread, @NonNull hu0 hu0Var, @NonNull Map map, long j) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        nz1 nz1Var = new nz1();
        nz1Var.g = UUID.randomUUID();
        nz1Var.b = new Date();
        nz1Var.e = js3.a().b();
        try {
            nz1Var.f = DeviceInfoHelper.a(context);
        } catch (DeviceInfoHelper.DeviceInfoException unused) {
        }
        nz1Var.h = Integer.valueOf(Process.myPid());
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == Process.myPid()) {
                    nz1Var.i = runningAppProcessInfo.processName;
                }
            }
        }
        if (nz1Var.i == null) {
            nz1Var.i = "";
        }
        nz1Var.p = Build.VERSION.SDK_INT >= 21 ? Build.SUPPORTED_ABIS[0] : Build.CPU_ABI;
        nz1Var.l = Long.valueOf(thread.getId());
        nz1Var.m = thread.getName();
        nz1Var.n = Boolean.TRUE;
        nz1Var.o = new Date(j);
        nz1Var.q = hu0Var;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            rk3 rk3Var = new rk3();
            rk3Var.a = ((Thread) entry.getKey()).getId();
            rk3Var.b = ((Thread) entry.getKey()).getName();
            rk3Var.c = e((StackTraceElement[]) entry.getValue());
            arrayList.add(rk3Var);
        }
        nz1Var.r = arrayList;
        return nz1Var;
    }

    @NonNull
    public static synchronized File b() {
        if (a == null) {
            File file = new File(da.a, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
            a = file;
            new File(file.getAbsolutePath()).mkdirs();
        }
        return a;
    }

    @Nullable
    public static File c() {
        File fileB = b();
        a aVar = new a();
        File file = null;
        if (fileB.exists()) {
            File[] fileArrListFiles = fileB.listFiles(aVar);
            long jLastModified = 0;
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.lastModified() > jLastModified) {
                        jLastModified = file2.lastModified();
                        file = file2;
                    }
                }
            }
        }
        return file;
    }

    @NonNull
    public static hu0 d(@NonNull Throwable th) {
        LinkedList<Throwable> linkedList = new LinkedList();
        while (th != null) {
            linkedList.add(th);
            th = th.getCause();
        }
        if (linkedList.size() > 16) {
            linkedList.size();
            linkedList.subList(8, linkedList.size() - 8).clear();
        }
        hu0 hu0Var = null;
        hu0 hu0Var2 = null;
        for (Throwable th2 : linkedList) {
            hu0 hu0Var3 = new hu0();
            hu0Var3.a = th2.getClass().getName();
            hu0Var3.b = th2.getMessage();
            StackTraceElement[] stackTrace = th2.getStackTrace();
            if (stackTrace.length > 256) {
                StackTraceElement[] stackTraceElementArr = new StackTraceElement[256];
                System.arraycopy(stackTrace, 0, stackTraceElementArr, 0, 128);
                System.arraycopy(stackTrace, stackTrace.length - 128, stackTraceElementArr, 128, 128);
                th2.setStackTrace(stackTraceElementArr);
                stackTrace = stackTraceElementArr;
            }
            hu0Var3.d = e(stackTrace);
            if (hu0Var == null) {
                hu0Var = hu0Var3;
            } else {
                hu0Var2.e = Collections.singletonList(hu0Var3);
            }
            hu0Var2 = hu0Var3;
        }
        return hu0Var;
    }

    @NonNull
    public static List<he3> e(@NonNull StackTraceElement[] stackTraceElementArr) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            he3 he3Var = new he3();
            he3Var.a = stackTraceElement.getClassName();
            he3Var.b = stackTraceElement.getMethodName();
            he3Var.c = Integer.valueOf(stackTraceElement.getLineNumber());
            he3Var.d = stackTraceElement.getFileName();
            arrayList.add(he3Var);
        }
        return arrayList;
    }

    @NonNull
    public static synchronized File f() {
        return new File(new File(b().getAbsolutePath(), "minidump"), AppSettingsData.STATUS_NEW);
    }

    @NonNull
    public static synchronized File g() {
        if (b == null) {
            File file = new File(new File(b().getAbsolutePath(), "minidump"), "pending");
            b = file;
            new File(file.getPath()).mkdirs();
        }
        return b;
    }

    @Nullable
    public static File h(@NonNull UUID uuid, @NonNull String str) {
        File[] fileArrListFiles = b().listFiles(new b(uuid, str));
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return null;
        }
        return fileArrListFiles[0];
    }

    public static Map i(Map map) {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String strSubstring = (String) entry.getKey();
            String strSubstring2 = (String) entry.getValue();
            if (map2.size() >= 20) {
                String.format("%s : properties cannot contain more than %s items. Skipping other properties.", "HandledError", 20);
                break;
            }
            if (strSubstring == null || strSubstring.isEmpty()) {
                String.format("%s : a property key cannot be null or empty. Property will be skipped.", "HandledError");
            } else if (strSubstring2 == null) {
                String.format("%s : property '%s' : property value cannot be null. Property '%s' will be skipped.", "HandledError", strSubstring, strSubstring);
            } else {
                if (strSubstring.length() > 125) {
                    String.format("%s : property '%s' : property key length cannot be longer than %s characters. Property key will be truncated.", "HandledError", strSubstring, 125);
                    strSubstring = strSubstring.substring(0, 125);
                }
                if (strSubstring2.length() > 125) {
                    String.format("%s : property '%s' : property value cannot be longer than %s characters. Property value will be truncated.", "HandledError", strSubstring, 125);
                    strSubstring2 = strSubstring2.substring(0, 125);
                }
                map2.put(strSubstring, strSubstring2);
            }
        }
        return map2;
    }
}
