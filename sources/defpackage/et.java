package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import ir.mservices.mybook.R;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: loaded from: classes.dex */
public final class et implements lq0, ta2 {
    public static final int[] a = {R.attr.civ_border, R.attr.civ_border_color, R.attr.civ_border_color_direction, R.attr.civ_border_color_end, R.attr.civ_border_color_start, R.attr.civ_border_width, R.attr.civ_circle_color, R.attr.civ_circle_color_direction, R.attr.civ_circle_color_end, R.attr.civ_circle_color_start, R.attr.civ_shadow, R.attr.civ_shadow_color, R.attr.civ_shadow_gravity, R.attr.civ_shadow_radius};

    @ColorInt
    public static int a(@ColorInt int i, @IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG, to = 255) int i2) {
        return ColorUtils.setAlphaComponent(i, (Color.alpha(i) * i2) / 255);
    }

    @ColorInt
    public static int c(@NonNull Context context, @AttrRes int i, @ColorInt int i2) {
        TypedValue typedValueA = j02.a(context, i);
        return typedValueA != null ? typedValueA.data : i2;
    }

    @ColorInt
    public static int f(@NonNull View view, @AttrRes int i) {
        return j02.b(view.getContext(), i, view.getClass().getCanonicalName());
    }

    @ColorInt
    public static int g(@ColorInt int i, @ColorInt int i2, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        return ColorUtils.compositeColors(ColorUtils.setAlphaComponent(i2, Math.round(Color.alpha(i2) * f)), i);
    }

    @Override // defpackage.lq0
    public boolean b(@NonNull Object obj, @NonNull File file, @NonNull sc2 sc2Var) throws Throwable {
        try {
            it.b((ByteBuffer) obj, file);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // defpackage.ta2
    public Object e() {
        return new ConcurrentSkipListMap();
    }
}
