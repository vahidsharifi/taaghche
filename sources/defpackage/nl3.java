package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface nl3 {
    public static final PorterDuff.Mode[] x = {PorterDuff.Mode.SRC_OVER, PorterDuff.Mode.SRC_IN, PorterDuff.Mode.SRC_ATOP, PorterDuff.Mode.MULTIPLY, PorterDuff.Mode.SCREEN};

    ColorStateList getBackgroundTint();

    void setAnimateColorChangesEnabled(boolean z);

    void setBackgroundTintList(ColorStateList colorStateList);

    void setBackgroundTintMode(@Nullable PorterDuff.Mode mode);

    void setTintList(ColorStateList colorStateList);

    void setTintMode(@NonNull PorterDuff.Mode mode);
}
