package androidx.core.text;

import android.text.Spanned;
import android.text.SpannedString;
import defpackage.kb;

/* JADX INFO: loaded from: classes.dex */
public final class SpannedStringKt {
    public static final /* synthetic */ <T> T[] getSpans(Spanned spanned, int i, int i2) {
        kb.f(spanned, "<this>");
        kb.j();
        throw null;
    }

    public static /* synthetic */ Object[] getSpans$default(Spanned spanned, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            spanned.length();
        }
        kb.f(spanned, "<this>");
        kb.j();
        throw null;
    }

    public static final Spanned toSpanned(CharSequence charSequence) {
        kb.f(charSequence, "<this>");
        SpannedString spannedStringValueOf = SpannedString.valueOf(charSequence);
        kb.e(spannedStringValueOf, "valueOf(this)");
        return spannedStringValueOf;
    }
}
