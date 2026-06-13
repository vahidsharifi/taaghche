package com.yandex.metrica.impl.ob;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.YandexMetrica;
import com.yandex.metrica.plugins.PluginErrorDetails;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class B2 {
    private static final Pattern a = Pattern.compile(".*at com\\.yandex\\.metrica\\.push\\.*");
    private static final Pattern b = Pattern.compile(".*at com\\.yandex\\.metrica\\.(?!push)");

    @VisibleForTesting
    public static class a {

        @NonNull
        public static final String a;

        static {
            a = B2.a("com.unity3d.player.UnityPlayer") ? PluginErrorDetails.Platform.UNITY : B2.a("mono.MonoPackageManager") ? PluginErrorDetails.Platform.XAMARIN : B2.a("org.apache.cordova.CordovaPlugin") ? PluginErrorDetails.Platform.CORDOVA : B2.a("com.facebook.react.ReactRootView") ? "react" : B2.a("io.flutter.embedding.engine.FlutterEngine") ? PluginErrorDetails.Platform.FLUTTER : PluginErrorDetails.Platform.NATIVE;
        }
    }

    public static void a(@NonNull String str, Object... objArr) {
        String.format(str, objArr);
    }

    public static void b() {
        O2.a("release");
        YandexMetrica.getLibraryApiLevel();
    }

    public static String c(String str) {
        String strA;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("/");
        sb.append("5.0.1");
        sb.append(".");
        sb.append("45001730");
        sb.append(" (");
        String str2 = Build.MODEL;
        String str3 = Build.MANUFACTURER;
        if (str2.startsWith(str3)) {
            strA = O2.a(str2);
        } else {
            strA = O2.a(str3) + " " + str2;
        }
        sb.append(strA);
        sb.append("; Android ");
        return defpackage.h0.a(sb, Build.VERSION.RELEASE, ")");
    }

    public static void a(@NonNull Throwable th, @NonNull String str, Object... objArr) {
        String.format(str, objArr);
    }

    @NonNull
    public static String a() {
        return a.a;
    }

    public static void b(@NonNull String str, Object... objArr) {
        String.format(str, objArr);
    }

    public static boolean a(@Nullable Throwable th) {
        String string;
        if (th != null) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            string = stringWriter.toString();
            printWriter.close();
        } else {
            string = "";
        }
        return !TextUtils.isEmpty(string) && b.matcher(string).find();
    }

    public static boolean b(@Nullable Throwable th) {
        String string;
        if (th != null) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            string = stringWriter.toString();
            printWriter.close();
        } else {
            string = "";
        }
        return !TextUtils.isEmpty(string) && a.matcher(string).find();
    }

    public static boolean a(String str) {
        return b(str) != null;
    }

    @Nullable
    public static Class b(@NonNull String str) {
        try {
            return Class.forName(str, false, B2.class.getClassLoader());
        } catch (Throwable unused) {
            return null;
        }
    }
}
