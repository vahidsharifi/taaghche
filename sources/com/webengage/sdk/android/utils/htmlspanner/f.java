package com.webengage.sdk.android.utils.htmlspanner;

import android.graphics.Typeface;
import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: classes2.dex */
public class f implements b {
    private a a = new a(null, null);
    private a b = new a(C.SERIF_NAME, Typeface.SERIF);
    private a c = new a(C.SANS_SERIF_NAME, Typeface.SANS_SERIF);
    private a d = new a("monospace", Typeface.MONOSPACE);

    @Override // com.webengage.sdk.android.utils.htmlspanner.b
    public a a() {
        return this.d;
    }

    @Override // com.webengage.sdk.android.utils.htmlspanner.b
    public a a(String str) {
        if (str != null && str.length() > 0) {
            String[] strArrSplit = str.split(",(\\s)*");
            for (int i = 0; i < strArrSplit.length; i++) {
                String strSubstring = strArrSplit[i];
                if (strSubstring.startsWith("\"") && strSubstring.endsWith("\"")) {
                    strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                }
                if (strSubstring.startsWith("'") && strSubstring.endsWith("'")) {
                    strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                }
                a aVarB = b(strSubstring);
                if (aVarB != null) {
                    return aVarB;
                }
            }
        }
        return b();
    }

    @Override // com.webengage.sdk.android.utils.htmlspanner.b
    public a b() {
        return this.a;
    }

    public a b(String str) {
        if (str.equalsIgnoreCase(C.SERIF_NAME)) {
            return d();
        }
        if (str.equalsIgnoreCase(C.SANS_SERIF_NAME)) {
            return c();
        }
        if (str.equalsIgnoreCase("monospace")) {
            return this.d;
        }
        return null;
    }

    public a c() {
        return this.c;
    }

    public a d() {
        return this.b;
    }
}
