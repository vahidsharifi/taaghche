package com.microsoft.appcenter.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.google.firebase.messaging.Constants;
import defpackage.rk0;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public final class DeviceInfoHelper {

    public static class DeviceInfoException extends Exception {
        public DeviceInfoException(Throwable th) {
            super("Cannot retrieve package info", th);
        }
    }

    public static synchronized rk0 a(Context context) {
        rk0 rk0Var;
        rk0Var = new rk0();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            rk0Var.r = packageInfo.versionName;
            rk0Var.u = String.valueOf(packageInfo.versionCode);
            rk0Var.v = context.getPackageName();
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                String networkCountryIso = telephonyManager.getNetworkCountryIso();
                if (!TextUtils.isEmpty(networkCountryIso)) {
                    rk0Var.t = networkCountryIso;
                }
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                if (!TextUtils.isEmpty(networkOperatorName)) {
                    rk0Var.s = networkOperatorName;
                }
            } catch (Exception unused) {
            }
            rk0Var.o = Locale.getDefault().toString();
            rk0Var.i = Build.MODEL;
            rk0Var.j = Build.MANUFACTURER;
            rk0Var.n = Integer.valueOf(Build.VERSION.SDK_INT);
            rk0Var.k = "Android";
            rk0Var.l = Build.VERSION.RELEASE;
            rk0Var.m = Build.ID;
            try {
                rk0Var.q = b(context);
            } catch (Exception unused2) {
            }
            rk0Var.g = "appcenter.android";
            rk0Var.h = "3.3.1";
            rk0Var.p = Integer.valueOf((TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 60) / 1000);
        } catch (Exception e) {
            throw new DeviceInfoException(e);
        }
        return rk0Var;
    }

    @SuppressLint({"SwitchIntDef"})
    public static String b(Context context) {
        Display defaultDisplay;
        int i;
        int i2;
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay = ((DisplayManager) context.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION)).getDisplay(0);
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            point.x = displayMetrics.widthPixels;
            point.y = displayMetrics.heightPixels;
        } else {
            defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            defaultDisplay.getSize(point);
        }
        int rotation = defaultDisplay.getRotation();
        if (rotation == 1 || rotation == 3) {
            int i3 = point.x;
            int i4 = point.y;
            i = i3;
            i2 = i4;
        } else {
            i2 = point.x;
            i = point.y;
        }
        return i2 + "x" + i;
    }
}
