package io.realm.log;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class RealmLog {
    public static void a(int i, Throwable th, String str, Object... objArr) {
        if (i < nativeGetLogLevel()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (str != null && objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        if (th != null) {
            sb.append(Log.getStackTraceString(th));
        }
        if (str != null) {
            if (th != null) {
                sb.append("\n");
            }
            sb.append(str);
        }
        nativeLog(i, "REALM_JAVA", th, sb.toString());
    }

    public static void b(String str, Object... objArr) {
        a(5, null, str, objArr);
    }

    private static native void nativeAddLogger(RealmLogger realmLogger);

    private static native void nativeClearLoggers();

    public static native void nativeCloseCoreLoggerBridge(long j);

    public static native long nativeCreateCoreLoggerBridge(String str);

    private static native int nativeGetLogLevel();

    private static native void nativeLog(int i, String str, Throwable th, String str2);

    public static native void nativeLogToCoreLoggerBridge(long j, int i, String str);

    private static native void nativeRegisterDefaultLogger();

    private static native void nativeRemoveLogger(RealmLogger realmLogger);

    private static native void nativeSetLogLevel(int i);
}
