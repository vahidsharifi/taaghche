package com.webengage.sdk.android.utils.htmlspanner;

import android.graphics.Color;
import android.text.Spannable;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class WEHtmlParserInterface {
    private String a(String str) {
        StringBuilder sbA = p12.a("");
        for (String strB : str.split(">")) {
            if (strB.contains("<") && strB.contains(" ") && !strB.contains("</")) {
                strB = b(strB);
            } else {
                if ((!strB.contains("<") || strB.contains("</")) && !strB.contains("</")) {
                    sbA.append(strB);
                }
            }
            sbA.append(strB);
            sbA.append(">");
        }
        return sbA.toString();
    }

    private String b(String str) {
        StringBuilder sbA = p12.a("");
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == ' ') {
                if (z) {
                }
            } else if (str.charAt(i) == '=') {
                z = true;
            } else {
                str.charAt(i);
            }
            sbA.append(cCharAt);
        }
        return sbA.toString();
    }

    public Spannable fromHtml(String str) {
        return fromHtml(str, Color.parseColor("#000000"), Color.parseColor("#00000000"), 12.0f);
    }

    public Spannable fromHtml(String str, float f) {
        return fromHtml(str, Color.parseColor("#000000"), Color.parseColor("#00000000"), f);
    }

    public Spannable fromHtml(String str, int i, int i2, float f) {
        c cVar = new c(i, f);
        cVar.a(i2);
        return cVar.a(a(str));
    }
}
