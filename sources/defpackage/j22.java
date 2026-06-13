package defpackage;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class j22 {
    public final int a;
    public final int b;
    public final Context c;
    public final int d;

    public static final class a {
        public static final int e;
        public final Context a;
        public ActivityManager b;
        public b c;
        public float d;

        static {
            e = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.d = e;
            this.a = context;
            this.b = (ActivityManager) context.getSystemService("activity");
            this.c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !j22.a(this.b)) {
                return;
            }
            this.d = 0.0f;
        }
    }

    public static final class b {
        public final DisplayMetrics a;

        public b(DisplayMetrics displayMetrics) {
            this.a = displayMetrics;
        }
    }

    public j22(a aVar) {
        this.c = aVar.a;
        int i = a(aVar.b) ? 2097152 : 4194304;
        this.d = i;
        int iRound = Math.round(r1.getMemoryClass() * 1024 * 1024 * (a(aVar.b) ? 0.33f : 0.4f));
        DisplayMetrics displayMetrics = aVar.c.a;
        float f = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
        int iRound2 = Math.round(aVar.d * f);
        int iRound3 = Math.round(f * 2.0f);
        int i2 = iRound - i;
        if (iRound3 + iRound2 <= i2) {
            this.b = iRound3;
            this.a = iRound2;
        } else {
            float f2 = i2 / (aVar.d + 2.0f);
            this.b = Math.round(2.0f * f2);
            this.a = Math.round(f2 * aVar.d);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            b(this.b);
            b(this.a);
            b(i);
            b(iRound);
            aVar.b.getMemoryClass();
            a(aVar.b);
        }
    }

    @TargetApi(19)
    public static boolean a(ActivityManager activityManager) {
        if (Build.VERSION.SDK_INT >= 19) {
            return activityManager.isLowRamDevice();
        }
        return true;
    }

    public final String b(int i) {
        return Formatter.formatFileSize(this.c, i);
    }
}
