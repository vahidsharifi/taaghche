package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Canvas;

/* JADX INFO: loaded from: classes.dex */
public interface e93 {
    void b(Canvas canvas);

    float getElevation();

    ColorStateList getElevationShadowColor();

    float getTranslationZ();

    void setElevation(float f);

    void setElevationShadowColor(ColorStateList colorStateList);

    void setOutlineAmbientShadowColor(ColorStateList colorStateList);

    void setOutlineSpotShadowColor(ColorStateList colorStateList);

    void setTranslationZ(float f);
}
