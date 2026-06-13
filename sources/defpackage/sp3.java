package defpackage;

import android.content.res.TypedArray;
import android.graphics.Typeface;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.StyleableRes;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(26)
public final class sp3 {
    @DoNotInline
    public static final Typeface a(TypedArray typedArray, @StyleableRes int i) {
        kb.f(typedArray, "typedArray");
        Typeface font = typedArray.getFont(i);
        kb.c(font);
        return font;
    }
}
