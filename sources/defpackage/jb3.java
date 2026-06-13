package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import androidx.annotation.ColorInt;

/* JADX INFO: loaded from: classes.dex */
public final class jb3 extends PorterDuffColorFilter {
    public jb3(@ColorInt int i) {
        super(i, PorterDuff.Mode.SRC_ATOP);
    }
}
