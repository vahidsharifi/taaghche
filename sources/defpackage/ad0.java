package defpackage;

import android.view.View;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ad0 {
    public static /* synthetic */ byte a(int i) {
        if (i == 1) {
            return (byte) 0;
        }
        if (i == 2) {
            return (byte) 1;
        }
        if (i == 3) {
            return (byte) 2;
        }
        if (i == 4) {
            return (byte) 3;
        }
        if (i == 5) {
            return (byte) 4;
        }
        if (i == 6) {
            return (byte) 5;
        }
        throw null;
    }

    public static float b(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static View c(xp2 xp2Var, int i) {
        return xp2Var.b().getRoot().findViewById(i);
    }

    public static String d(String str, int i) {
        return str + i;
    }

    public static void e(int i, HashMap map, String str, int i2, String str2, int i3, String str3, int i4, String str4) {
        map.put(str, Integer.valueOf(i));
        map.put(str2, Integer.valueOf(i2));
        map.put(str3, Integer.valueOf(i3));
        map.put(str4, Integer.valueOf(i4));
    }

    public static /* synthetic */ int f(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("LEFT")) {
            return 1;
        }
        if (str.equals("CENTER")) {
            return 2;
        }
        if (str.equals("RIGHT")) {
            return 3;
        }
        throw new IllegalArgumentException("No enum constant ir.taaghche.partial_reader.style.Style.TextAlignment.".concat(str));
    }
}
