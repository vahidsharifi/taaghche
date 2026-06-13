package com.webengage.sdk.android.utils.htmlspanner.n;

import com.webengage.sdk.android.Logger;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private Integer a;
    private Float b;
    private a c;

    public enum a {
        PX,
        EM,
        PERCENTAGE,
        PT
    }

    public c(float f, a aVar) {
        this.b = Float.valueOf(f);
        this.c = aVar;
    }

    public c(int i) {
        this.c = a.PX;
        this.a = Integer.valueOf(i);
    }

    public c(int i, a aVar) {
        this.c = aVar;
        this.a = Integer.valueOf(i);
    }

    public static c a(String str) {
        StringBuilder sb;
        if (str.equals("0")) {
            return new c(0.0f, a.EM);
        }
        String strReplaceAll = str.replaceAll("\\s+", "");
        String str2 = "Can't parse value: ";
        if (strReplaceAll.endsWith("px")) {
            try {
                return new c(Integer.parseInt(strReplaceAll.substring(0, strReplaceAll.length() - 2)));
            } catch (NumberFormatException unused) {
                sb = new StringBuilder();
            }
        } else if (strReplaceAll.endsWith("pt")) {
            try {
                return new c(Integer.parseInt(strReplaceAll.substring(0, strReplaceAll.length() - 2)), a.PT);
            } catch (NumberFormatException unused2) {
                sb = new StringBuilder();
            }
        } else if (strReplaceAll.endsWith("%")) {
            try {
                return new c(Integer.parseInt(strReplaceAll.substring(0, strReplaceAll.length() - 1)) / 100.0f, a.PERCENTAGE);
            } catch (NumberFormatException unused3) {
                sb = new StringBuilder();
                str2 = "Can't parse font-size: ";
            }
        } else {
            if (!strReplaceAll.endsWith("em")) {
                return null;
            }
            try {
                return new c(Float.valueOf(Float.parseFloat(strReplaceAll.substring(0, strReplaceAll.length() - 2))).floatValue(), a.EM);
            } catch (NumberFormatException unused4) {
                sb = new StringBuilder();
            }
        }
        sb.append(str2);
        sb.append(strReplaceAll);
        Logger.e("WebEngage", sb.toString());
        return null;
    }

    public float a() {
        return this.b.floatValue();
    }

    public void a(Integer num) {
        this.a = num;
    }

    public int b() {
        return this.a.intValue();
    }

    public a c() {
        return this.c;
    }

    public String toString() {
        StringBuilder sbA;
        Object obj;
        if (this.a != null) {
            sbA = p12.a("");
            obj = this.a;
        } else {
            sbA = p12.a("");
            obj = this.b;
        }
        sbA.append(obj);
        sbA.append(this.c);
        return sbA.toString();
    }
}
