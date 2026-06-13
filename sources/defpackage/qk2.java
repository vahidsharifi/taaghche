package defpackage;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ImageSpan;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import ir.mservices.mybook.R;
import ir.mservices.presentation.CustomTypefaceSpan;

/* JADX INFO: loaded from: classes2.dex */
public final class qk2 {
    public static DisplayMetrics a;
    public static Display b;

    public class a implements View.OnLongClickListener {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;

        public a(Context context, String str) {
            this.a = context;
            this.b = str;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            Toast.makeText(this.a, this.b, 0).show();
            return true;
        }
    }

    public class b implements View.OnLongClickListener {
        public final /* synthetic */ View a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ String c;

        public b(View view, Context context, String str) {
            this.a = view;
            this.b = context;
            this.c = str;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            Rect rect = new Rect();
            ha0 ha0VarP = qk2.p(this.a);
            this.a.getWindowVisibleDisplayFrame(rect);
            int width = this.a.getWidth();
            int height = (this.a.getHeight() + ha0VarP.b) - qk2.n(this.b);
            ha0VarP.d = height;
            int i = (height / 2) + ha0VarP.b;
            int i2 = this.b.getResources().getDisplayMetrics().widthPixels;
            Context context = this.b;
            String str = this.c;
            int i3 = tg1.a;
            Toast toastMakeText = Toast.makeText(context, str, 0);
            if (i < rect.height()) {
                toastMakeText.setGravity(53, (i2 - ha0VarP.a) - (width / 2), ha0VarP.d);
            } else {
                toastMakeText.setGravity(81, 0, ha0VarP.d);
            }
            toastMakeText.show();
            return true;
        }
    }

    public static void A(View view, String str, Context context) {
        if (str == null) {
            return;
        }
        view.setOnLongClickListener(new b(view, context, str));
    }

    public static void B(View view, String str, Context context) {
        view.setOnLongClickListener(new a(context, str));
    }

    public static boolean a(String str) {
        return !str.equals("") && str.matches(".*[a-zA-z]+.*");
    }

    public static int b(float f) {
        return Math.round((Resources.getSystem().getDisplayMetrics().densityDpi / 160.0f) * f);
    }

    public static int c(float f, Context context) {
        return Math.round((e(context).densityDpi / 160.0f) * f);
    }

    public static int d(float f, Context context) {
        return (int) (f / (e(context).densityDpi / 160.0f));
    }

    public static DisplayMetrics e(Context context) {
        if (Build.VERSION.SDK_INT > 23) {
            return context.getResources().getDisplayMetrics();
        }
        if (a == null) {
            a = context.getResources().getDisplayMetrics();
        }
        return a;
    }

    public static ow2 f(Context context) {
        if (Build.VERSION.SDK_INT >= 17) {
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (activity.isDestroyed() || activity.isFinishing()) {
                    return com.bumptech.glide.a.e(context.getApplicationContext());
                }
            }
            if (context instanceof FragmentActivity) {
                FragmentActivity fragmentActivity = (FragmentActivity) context;
                if (fragmentActivity.isDestroyed() || fragmentActivity.isFinishing()) {
                    return com.bumptech.glide.a.e(context.getApplicationContext());
                }
            }
        }
        return com.bumptech.glide.a.e(context);
    }

    public static int g(Context context) {
        return (i(context) - ((int) context.getResources().getDimension(R.dimen.action_bar_height))) - n(context);
    }

    @SuppressLint({"NewApi"})
    public static int h(Activity activity) {
        if (b == null) {
            b = activity.getWindowManager().getDefaultDisplay();
        }
        if (Build.VERSION.SDK_INT < 17) {
            return b.getHeight();
        }
        Point point = new Point();
        b.getRealSize(point);
        return point.y;
    }

    public static int i(Context context) {
        return e(context).heightPixels;
    }

    public static int j(Context context) {
        return e(context).widthPixels;
    }

    public static SpannableString k(Context context, String str) {
        SpannableString spannableString = new SpannableString(th3.a(str, " "));
        spannableString.setSpan(new CustomTypefaceSpan(b21.a(context, "Nazanintar")), 0, spannableString.length(), 33);
        Drawable drawableWrap = DrawableCompat.wrap(!str.equals("") && str.matches("^[a-zA-Z0-9 ]*$") ? ContextCompat.getDrawable(context, R.drawable.ic_arrow_right_black) : ContextCompat.getDrawable(context, R.drawable.ic_arrow_left_black));
        DrawableCompat.setTint(drawableWrap, qk3.b().f2(context));
        drawableWrap.setBounds(0, c(0.0f, context), c(9.0f, context), c(9.0f, context));
        spannableString.setSpan(new ImageSpan(drawableWrap, 1), spannableString.length() - 1, spannableString.length(), 17);
        return spannableString;
    }

    public static SpannableString l(Context context, String str, Drawable drawable) {
        SpannableString spannableString = new SpannableString(th3.a(str, " "));
        spannableString.setSpan(new CustomTypefaceSpan(b21.a(context, "Nazanintar")), 0, spannableString.length(), 33);
        drawable.setBounds(0, c(0.0f, context), c(9.0f, context), c(9.0f, context));
        spannableString.setSpan(new ImageSpan(drawable, 1), spannableString.length() - 1, spannableString.length(), 17);
        return spannableString;
    }

    public static Spannable m(Context context, String str, String str2, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str + " (" + str2 + ") ");
        spannableStringBuilder.setSpan(new CustomTypefaceSpan(b21.a(context, "Nazanintar")), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i), spannableStringBuilder.length() - ("(" + str2 + ") ").length(), spannableStringBuilder.length(), 33);
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.ic_arrow_left_black);
        drawable.setBounds(0, c(0.0f, context), c(9.0f, context), c(9.0f, context));
        spannableStringBuilder.setSpan(new ImageSpan(drawable, 1), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public static int n(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", AbstractSpiCall.ANDROID_CLIENT_TYPE);
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static TextView o(Context context, String str) {
        TextView textView = new TextView(context);
        textView.setText(k(context, str));
        return textView;
    }

    public static ha0 p(View view) {
        if (view == null) {
            return null;
        }
        ha0 ha0Var = new ha0();
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        ha0Var.a = iArr[0];
        ha0Var.b = iArr[1];
        ha0Var.c = view.getWidth();
        ha0Var.d = view.getHeight();
        return ha0Var;
    }

    public static boolean q(Activity activity) {
        int identifier = activity.getResources().getIdentifier("status_bar_height", "dimen", AbstractSpiCall.ANDROID_CLIENT_TYPE);
        return (identifier > 0 ? activity.getResources().getDimensionPixelSize(identifier) : 0) > b(24.0f);
    }

    public static void r(View view) {
        if (view == null) {
            return;
        }
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
            if (inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void s(View view) {
        if (view == null) {
            return;
        }
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
            if (inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean t(int i) {
        int iRed = Color.red(i);
        int iGreen = Color.green(i);
        int iBlue = Color.blue(i);
        double d = iRed;
        Double.isNaN(d);
        Double.isNaN(d);
        double d2 = iGreen;
        Double.isNaN(d2);
        Double.isNaN(d2);
        double d3 = (d2 * 0.587d) + (d * 0.299d);
        double d4 = iBlue;
        Double.isNaN(d4);
        Double.isNaN(d4);
        return 1.0d - (((d4 * 0.114d) + d3) / 255.0d) >= 0.5d;
    }

    public static boolean u(View view) {
        if (view == null) {
            return false;
        }
        try {
            return ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive(view);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean v(Context context) {
        return j(context) > i(context);
    }

    public static int w(int i, float f) {
        return Color.argb(Color.alpha(i), Math.min(Math.round(Color.red(i) * f), 255), Math.min(Math.round(Color.green(i) * f), 255), Math.min(Math.round(Color.blue(i) * f), 255));
    }

    public static void x(int i, Context context) {
        ((NotificationManager) context.getSystemService("notification")).cancel(i);
    }

    public static void y(View view) {
        try {
            View.class.getMethod("setAssistBlocked", Boolean.TYPE).invoke(view, Boolean.TRUE);
        } catch (Exception unused) {
        }
    }

    public static void z(View view) {
        if (view == null) {
            return;
        }
        try {
            view.requestFocus();
            ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
