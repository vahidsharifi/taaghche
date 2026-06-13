package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class wp3 {
    public static HashMap<String, Typeface> a = new HashMap<>();
    public static HashMap<String, Typeface>[] b;

    static {
        HashMap<String, Typeface>[] mapArr = new HashMap[4];
        b = mapArr;
        mapArr[0] = new HashMap<>();
        b[2] = new HashMap<>();
        b[1] = new HashMap<>();
        b[3] = new HashMap<>();
    }

    public static Typeface a(Context context, String str) {
        Typeface typeface = a.get(str);
        if (typeface != null) {
            return typeface;
        }
        int[] iArrA = m21.a();
        int length = iArrA.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            int i2 = iArrA[i];
            if (m21.c(i2).equals(str)) {
                Typeface typefaceC = c(context, i2);
                if (typefaceC != null) {
                    return typefaceC;
                }
            } else {
                i++;
            }
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), str);
        if (typefaceCreateFromAsset == null) {
            return Typeface.DEFAULT;
        }
        a.put(str, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    public static Typeface b(Context context, String str, int i) {
        Typeface typefaceC;
        Typeface typeface = b[i].get(str);
        if (typeface != null) {
            return typeface;
        }
        for (int i2 : m21.a()) {
            if (m21.b(i2).equals(str) && m21.d(i2) == i && (typefaceC = c(context, i2)) != null) {
                return typefaceC;
            }
        }
        Typeface typefaceCreate = Typeface.create(str, i);
        if (typefaceCreate == null) {
            return Typeface.DEFAULT;
        }
        b[i].put(str, typefaceCreate);
        return typefaceCreate;
    }

    public static Typeface c(Context context, int i) {
        try {
            Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), m21.c(i));
            a.put(m21.c(i), typefaceCreateFromAsset);
            b[m21.d(i)].put(m21.b(i), typefaceCreateFromAsset);
            return typefaceCreateFromAsset;
        } catch (Exception unused) {
            Typeface typefaceCreate = Typeface.create(m21.b(i), m21.d(i));
            if (typefaceCreate == null) {
                return null;
            }
            a.put(m21.c(i), typefaceCreate);
            b[m21.d(i)].put(m21.b(i), typefaceCreate);
            return typefaceCreate;
        }
    }
}
