package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.IdRes;
import androidx.core.content.res.ResourcesCompat;
import androidx.exifinterface.media.ExifInterface;
import com.airbnb.lottie.parser.moshi.a;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zp3 implements ct3 {
    public static final zp3 a = new zp3();
    public static final zp3 b = new zp3();

    public static final SharedPreferences.Editor a(Context context) {
        return context.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit();
    }

    public static final String b(int i) {
        String str = String.format("%d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        kb.e(str, "format(format, *args)");
        return j(str);
    }

    public static final String d(int i) {
        String str = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        kb.e(str, "format(format, *args)");
        return j(str);
    }

    public static final String e(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        String strD = "";
        while (it.hasNext()) {
            String str = (String) it.next();
            strD = !kb.a(j50.z(arrayList), str) ? ze.d(strD, str, "\n\n") : th3.a(strD, str);
        }
        return strD;
    }

    public static final boolean g(Context context) {
        return context.getResources().getConfiguration().orientation != 2;
    }

    public static final boolean h(Context context) {
        return context.getResources().getBoolean(R.bool.isTablet);
    }

    public static final String i(int i) {
        return bg3.w(bg3.w(bg3.w(bg3.w(bg3.w(bg3.w(bg3.w(bg3.w(bg3.w(bg3.w(bg3.w(bg3.w(String.valueOf(i), "0", "۰"), "1", "۱"), ExifInterface.GPS_MEASUREMENT_2D, "۲"), ExifInterface.GPS_MEASUREMENT_3D, "۳"), "4", "۴"), "5", "۵"), "6", "۶"), "7", "۷"), "8", "۸"), "9", "۹"), "%", "٪"), ".", "٫");
    }

    public static final String j(String str) {
        kb.f(str, "str");
        return bg3.w(bg3.w(bg3.w(bg3.w(bg3.w(bg3.w(bg3.w(bg3.w(bg3.w(bg3.w(bg3.w(bg3.w(str, "0", "۰"), "1", "۱"), ExifInterface.GPS_MEASUREMENT_2D, "۲"), ExifInterface.GPS_MEASUREMENT_3D, "۳"), "4", "۴"), "5", "۵"), "6", "۶"), "7", "۷"), "8", "۸"), "9", "۹"), "%", "٪"), ".", "٫");
    }

    public static final void k(int i, ImageView... imageViewArr) {
        for (ImageView imageView : imageViewArr) {
            if (imageView != null) {
                imageView.setColorFilter(i);
            }
        }
    }

    public static final void l(ViewGroup viewGroup, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        kb.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(i, 0, i2, 0);
        viewGroup.setLayoutParams(marginLayoutParams);
    }

    public static final void m(@IdRes int i, TextView... textViewArr) {
        for (TextView textView : textViewArr) {
            if (textView != null) {
                textView.setTextColor(i);
            }
        }
    }

    public static final void n(Context context) {
        kb.f(context, "context");
        a(context).putBoolean("ErrorDialogDisplay", false).apply();
    }

    public static final void o(Context context) {
        kb.f(context, "context");
        a(context).putBoolean("FinishDialogDisplay", false).apply();
    }

    public static final void p(Context context) {
        kb.f(context, "context");
        a(context).putBoolean("VolumeDialogDisplay", false).apply();
    }

    public static final int q(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // defpackage.ct3
    public Object c(a aVar, float f) {
        boolean z = aVar.X() == 1;
        if (z) {
            aVar.a();
        }
        double dI = aVar.I();
        double dI2 = aVar.I();
        double dI3 = aVar.I();
        double dI4 = aVar.I();
        if (z) {
            aVar.g();
        }
        if (dI <= 1.0d && dI2 <= 1.0d && dI3 <= 1.0d) {
            dI *= 255.0d;
            dI2 *= 255.0d;
            dI3 *= 255.0d;
            if (dI4 <= 1.0d) {
                dI4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dI4, (int) dI, (int) dI2, (int) dI3));
    }

    public jj3 f(View view, String str) {
        Typeface font = ResourcesCompat.getFont(view.getContext(), R.font.iran_yekan_mobile_bold);
        ev3 ev3Var = new ev3(view, "", str);
        ev3Var.i = R.color.cl_discovery_dark;
        ev3Var.c();
        ev3Var.j = R.color.white;
        ev3Var.n = 20;
        ev3Var.o = 14;
        ev3Var.l = R.color.white;
        ev3Var.m = R.color.white;
        ev3Var.d(font);
        ev3Var.k = R.color.black;
        ev3Var.p = true;
        ev3Var.q = true;
        ev3Var.r = true;
        ev3Var.s = false;
        ev3Var.d = 32;
        return ev3Var;
    }
}
