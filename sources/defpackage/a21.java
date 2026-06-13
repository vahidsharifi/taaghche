package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class a21 {
    public static HashMap<String, Typeface> a = new HashMap<>();

    public static Typeface a(Context context, String str) {
        if (!a.containsKey(str)) {
            a.put(str, Typeface.createFromAsset(context.getAssets(), "fonts/" + str + ".ttf"));
        }
        return a.get(str);
    }
}
