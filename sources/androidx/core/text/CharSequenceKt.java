package androidx.core.text;

import android.text.TextUtils;
import defpackage.kb;

/* JADX INFO: loaded from: classes.dex */
public final class CharSequenceKt {
    public static final boolean isDigitsOnly(CharSequence charSequence) {
        kb.f(charSequence, "<this>");
        return TextUtils.isDigitsOnly(charSequence);
    }

    public static final int trimmedLength(CharSequence charSequence) {
        kb.f(charSequence, "<this>");
        return TextUtils.getTrimmedLength(charSequence);
    }
}
