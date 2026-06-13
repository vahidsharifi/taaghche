package defpackage;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.perf.util.Constants;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class p81 {
    public static final File f = new File("/proc/self/fd");
    public static volatile p81 g;
    public final boolean a;
    public final int b;
    public final int c;

    @GuardedBy("this")
    public int d;

    @GuardedBy("this")
    public boolean e = true;

    @VisibleForTesting
    public p81() {
        boolean z = true;
        String str = Build.MODEL;
        if (str != null && str.length() >= 7) {
            String strSubstring = str.substring(0, 7);
            strSubstring.getClass();
            switch (strSubstring) {
                case "SM-A520":
                case "SM-G930":
                case "SM-G935":
                case "SM-G960":
                case "SM-G965":
                case "SM-J720":
                case "SM-N935":
                    if (Build.VERSION.SDK_INT == 26) {
                        z = false;
                        break;
                    }
                    break;
            }
        }
        this.a = z;
        if (Build.VERSION.SDK_INT >= 28) {
            this.b = 20000;
            this.c = 0;
        } else {
            this.b = Constants.FROZEN_FRAME_TIME;
            this.c = 128;
        }
    }

    public static p81 a() {
        if (g == null) {
            synchronized (p81.class) {
                if (g == null) {
                    g = new p81();
                }
            }
        }
        return g;
    }

    public final boolean b(int i, int i2, boolean z, boolean z2) {
        int i3;
        boolean z3;
        if (!z || !this.a || Build.VERSION.SDK_INT < 26 || z2 || i < (i3 = this.c) || i2 < i3) {
            return false;
        }
        synchronized (this) {
            int i4 = this.d + 1;
            this.d = i4;
            if (i4 >= 50) {
                this.d = 0;
                this.e = f.list().length < this.b;
            }
            z3 = this.e;
        }
        return z3;
    }

    @TargetApi(26)
    public final boolean c(int i, int i2, BitmapFactory.Options options, boolean z, boolean z2) {
        boolean zB = b(i, i2, z, z2);
        if (zB) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zB;
    }
}
