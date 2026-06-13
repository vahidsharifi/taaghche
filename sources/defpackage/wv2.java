package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;
import io.adtrace.sdk.AdTrace;
import io.adtrace.sdk.AdTraceAttribution;
import io.adtrace.sdk.Constants;
import ir.mservices.mybook.R;
import ir.taaghche.apiprovider.di.ApiUrl;
import ir.taaghche.dataprovider.data.response.CoreUrlResponse;
import ir.taaghche.repository.StorageNotFoundException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class wv2 {
    public static Context a;
    public static oi3 b;

    public static String a(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(Constants.SHA1);
            messageDigest.update(str.getBytes("iso-8859-1"), 0, str.length());
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArrDigest) {
                int i = (b2 >>> 4) & 15;
                int i2 = 0;
                while (true) {
                    if (i < 0 || i > 9) {
                        sb.append((char) ((i - 10) + 97));
                    } else {
                        sb.append((char) (i + 48));
                    }
                    i = b2 & 15;
                    int i3 = i2 + 1;
                    if (i2 >= 1) {
                        break;
                    }
                    i2 = i3;
                }
            }
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String b(boolean z, String str, String str2) {
        String str3 = z ? "1" : ExifInterface.GPS_MEASUREMENT_2D;
        if (l()) {
            return Uri.parse(str).buildUpon().appendQueryParameter("ref", str3).appendQueryParameter("appTheme", qk3.d()).appendQueryParameter("appTime", (System.currentTimeMillis() / 1000) + "").appendQueryParameter(SettingsJsonConstants.SESSION_KEY, str2).build().toString();
        }
        return Uri.parse(str).buildUpon().appendQueryParameter("ref", str3).appendQueryParameter("appTheme", qk3.d()).appendQueryParameter("appTime", (System.currentTimeMillis() / 1000) + "").build().toString();
    }

    public static String c(String str, int i, int i2) {
        if (i2 <= 0 && i <= 0) {
            i2 = 298;
            i = 202;
        }
        return d(str, i, i2);
    }

    public static String d(String str, int i, int i2) {
        if (str == null || str.trim().equals("")) {
            return null;
        }
        return Uri.parse(str).buildUpon().appendQueryParameter("width", i + "").appendQueryParameter("height", i2 + "").build().toString();
    }

    public static tk0 e(Context context) {
        String str = "";
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        tk0 tk0Var = new tk0();
        tk0Var.appName = context.getResources().getString(R.string.keep_update_app_name);
        tk0Var.inAppPurchase = context.getResources().getString(R.string.keep_update_iab);
        tk0Var.tokenId = c51.a(b.a);
        try {
            tk0Var.networkOperatorCode = telephonyManager.getNetworkOperator();
            tk0Var.networkOperatorName = telephonyManager.getNetworkOperatorName();
            tk0Var.deviceId = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            tk0Var.serial = Build.SERIAL;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            tk0Var.apiLevel = Build.VERSION.SDK_INT + "";
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
        try {
            tk0Var.deviceModel = Build.MODEL;
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
        try {
            tk0Var.playServicesVersion = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode + "";
        } catch (PackageManager.NameNotFoundException unused) {
            tk0Var.playServicesVersion = "0";
        }
        try {
            String str2 = Build.BRAND;
            tk0Var.brand = str2;
            if (str2.trim().toLowerCase().startsWith("apple")) {
                tk0Var.brand = "invalidBrand";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            tk0Var.cpuArchitecture = System.getProperty("os.arch");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            tk0Var.mybookVersion = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode + "";
        } catch (PackageManager.NameNotFoundException e3) {
            e3.printStackTrace();
            tk0Var.mybookVersion = "0";
        }
        try {
            tk0Var.mybookVersionName = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName + "";
        } catch (PackageManager.NameNotFoundException e4) {
            e4.printStackTrace();
            tk0Var.mybookVersionName = "0";
        }
        try {
            AdTraceAttribution attribution = AdTrace.getAttribution();
            if (attribution != null) {
                an3 an3Var = new an3();
                an3Var.campaign = attribution.campaign;
                an3Var.network = attribution.network;
                an3Var.trackerName = attribution.trackerName;
                an3Var.trackerToken = attribution.trackerToken;
                tk0Var.tracker = an3Var;
            }
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open("invitor");
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            str = new String(bArr);
        } catch (IOException e6) {
            e6.printStackTrace();
        }
        if (ma0.m(str)) {
            tk0Var.invitor = context.getResources().getString(R.string.inviter);
        } else {
            tk0Var.invitor = str;
        }
        return tk0Var;
    }

    public static String f(Context context) throws StorageNotFoundException {
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            return externalFilesDir.toString();
        }
        context.getResources().getString(R.string.storage_not_found_message);
        throw new StorageNotFoundException();
    }

    public static String g(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(f(context));
        return h0.a(sb, File.separator, "dumps");
    }

    public static String h(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        return h0.a(sb, File.separator, "index_file3");
    }

    public static String i(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        return h0.a(sb, File.separator, "index_file");
    }

    public static String j(Context context, int i) throws StorageNotFoundException {
        return new File(f(context), i + "_6").toString();
    }

    public static void k(Context context, oi3 oi3Var) {
        a = context;
        b = oi3Var;
    }

    public static boolean l() {
        g1 g1VarD = b.g.d();
        String str = g1VarD.email;
        if (!(str == null || str.isEmpty())) {
            return true;
        }
        String str2 = g1VarD.phone;
        return !(str2 == null || str2.isEmpty());
    }

    public static boolean m() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public static void n(Context context) {
        g60 g60Var = b.g;
        if (g60Var == null) {
            return;
        }
        String strI = g60Var.i();
        if (strI != null) {
            w8 w8Var = b.d;
            String str = e(context).mybookVersion;
            String str2 = e(context).mybookVersionName;
            StringBuilder sbA = p12.a("android-");
            sbA.append(e(context).appName);
            w8Var.k(str, str2, sbA.toString(), strI);
        }
        CoreUrlResponse coreUrlResponseG = b.g.g();
        if (coreUrlResponseG != null) {
            ApiUrl apiUrl = (ApiUrl) new y71().c(new y71().h(coreUrlResponseG), ApiUrl.class);
            apiUrl.setHasValue(true);
            w8 w8Var2 = b.d;
            w8Var2.getClass();
            c72 c72Var = w8Var2.a;
            c72Var.getClass();
            c72Var.a = apiUrl;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x002f -> B:27:0x0035). Please report as a decompilation issue!!! */
    public static void o(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(new File(str));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e) {
                e = e;
            }
            try {
                fileOutputStream.write(str2.getBytes());
                fileOutputStream.close();
            } catch (IOException e2) {
                e = e2;
                fileOutputStream2 = fileOutputStream;
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e3) {
                        pa.d(e3);
                        pa.i(e3);
                    }
                }
                throw th;
            }
        } catch (IOException e4) {
            pa.d(e4);
            pa.i(e4);
        }
    }
}
