package com.google.firebase.perf.util;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.perf.logging.AndroidLogger;
import defpackage.p12;
import defpackage.tf1;

/* JADX INFO: loaded from: classes2.dex */
public class Utils {
    private static Boolean mIsDebugLoggingEnabled;

    public static int bufferToInt(@NonNull byte[] bArr) {
        int i = 0;
        for (int i2 = 0; i2 < 4 && i2 < bArr.length; i2++) {
            i |= (bArr[i2] & ExifInterface.MARKER) << (i2 * 8);
        }
        return i;
    }

    public static void checkArgument(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static boolean isDebugLoggingEnabled(@NonNull Context context) {
        Boolean bool = mIsDebugLoggingEnabled;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Boolean boolValueOf = Boolean.valueOf(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("firebase_performance_logcat_enabled", false));
            mIsDebugLoggingEnabled = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (PackageManager.NameNotFoundException | NullPointerException e) {
            AndroidLogger androidLogger = AndroidLogger.getInstance();
            StringBuilder sbA = p12.a("No perf logcat meta data found ");
            sbA.append(e.getMessage());
            androidLogger.debug(sbA.toString(), new Object[0]);
            return false;
        }
    }

    public static int saturatedIntCast(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    public static String stripSensitiveInfo(@NonNull String str) {
        tf1 tf1VarN = tf1.n(str);
        if (tf1VarN == null) {
            return str;
        }
        tf1.a aVarL = tf1VarN.l();
        aVarL.f();
        aVarL.e();
        aVarL.g = null;
        aVarL.h = null;
        return aVarL.toString();
    }

    public static String truncateURL(String str, int i) {
        int iLastIndexOf;
        if (str.length() <= i) {
            return str;
        }
        if (str.charAt(i) == '/') {
            return str.substring(0, i);
        }
        tf1 tf1VarN = tf1.n(str);
        return tf1VarN == null ? str.substring(0, i) : (tf1VarN.f().lastIndexOf(47) < 0 || (iLastIndexOf = str.lastIndexOf(47, i + (-1))) < 0) ? str.substring(0, i) : str.substring(0, iLastIndexOf);
    }
}
