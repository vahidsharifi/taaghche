package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.MutableLiveData;
import androidx.preference.PreferenceManager;
import ir.mservices.presentation.theme.ThemeActivity;

/* JADX INFO: loaded from: classes.dex */
public final class qk3 {
    public static MutableLiveData<mc> a;

    public static MutableLiveData<mc> a() {
        if (a == null) {
            MutableLiveData<mc> mutableLiveData = new MutableLiveData<>();
            a = mutableLiveData;
            mutableLiveData.setValue(new ib());
        }
        return a;
    }

    public static mc b() {
        return a().getValue();
    }

    public static String c() {
        mc mcVarB = b();
        if (mcVarB == null) {
            return "";
        }
        int iId = mcVarB.id();
        return iId != 1 ? iId != 2 ? iId != 3 ? "" : "Classic" : "Night" : "Light";
    }

    public static String d() {
        mc mcVarB = b();
        if (mcVarB == null) {
            return "";
        }
        int iId = mcVarB.id();
        return iId != 1 ? iId != 2 ? iId != 3 ? "" : "sepia" : "dark" : "light";
    }

    public static int e(Activity activity) {
        if (Build.VERSION.SDK_INT < 23) {
            return -1;
        }
        Window window = activity.getWindow();
        window.addFlags(Integer.MIN_VALUE);
        return window.getStatusBarColor();
    }

    public static void f(ThemeActivity themeActivity) {
        l(themeActivity, PreferenceManager.getDefaultSharedPreferences(themeActivity).getInt("LAST_THEME_ID", 1), null);
    }

    public static boolean g(int i) {
        double dRed = Color.red(i);
        Double.isNaN(dRed);
        double dGreen = Color.green(i);
        Double.isNaN(dGreen);
        double d = (dGreen * 0.587d) + (dRed * 0.299d);
        double dBlue = Color.blue(i);
        Double.isNaN(dBlue);
        return 1.0d - (((dBlue * 0.114d) + d) / 255.0d) < 0.5d;
    }

    public static void h(Activity activity, mc mcVar) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            int iQ0 = mcVar.Q0(activity);
            activity.getWindow().setNavigationBarColor(iQ0);
            if (i >= 26) {
                View decorView = activity.getWindow().getDecorView();
                int systemUiVisibility = decorView.getSystemUiVisibility();
                decorView.setSystemUiVisibility(g(iQ0) ? systemUiVisibility | 16 : systemUiVisibility & (-17));
            }
        }
    }

    public static void i(Dialog dialog, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 21) {
            dialog.getWindow().setNavigationBarColor(i);
            if (i2 >= 26) {
                View decorView = dialog.getWindow().getDecorView();
                int systemUiVisibility = decorView.getSystemUiVisibility();
                decorView.setSystemUiVisibility(g(i) ? systemUiVisibility | 16 : systemUiVisibility & (-17));
            }
        }
    }

    public static void j(Activity activity, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            Window window = activity.getWindow();
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(i);
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            if (g(i)) {
                if ((systemUiVisibility & 8192) == 0) {
                    decorView.setSystemUiVisibility(systemUiVisibility | 8192);
                }
            } else if ((systemUiVisibility & 8192) != 0) {
                decorView.setSystemUiVisibility(systemUiVisibility & (-8193));
            }
        }
    }

    public static void k(Dialog dialog, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            Window window = dialog.getWindow();
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(i);
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            if (g(i)) {
                if ((systemUiVisibility & 8192) == 0) {
                    decorView.setSystemUiVisibility(systemUiVisibility | 8192);
                }
            } else if ((systemUiVisibility & 8192) != 0) {
                decorView.setSystemUiVisibility(systemUiVisibility & (-8193));
            }
        }
    }

    public static void l(ThemeActivity themeActivity, int i, ha0 ha0Var) {
        PreferenceManager.getDefaultSharedPreferences(themeActivity).edit().putInt("LAST_THEME_ID", i).apply();
        mc ibVar = new ib();
        if (i == 1) {
            ibVar = new ib();
        } else if (i == 2) {
            ibVar = new kc();
        } else if (i == 3) {
            ibVar = new lc();
        }
        if (ha0Var != null) {
            themeActivity.F(ha0Var);
        } else {
            j(themeActivity, ibVar.Q0(themeActivity));
        }
        themeActivity.G(ibVar);
        h(themeActivity, ibVar);
        a().setValue(ibVar);
    }
}
