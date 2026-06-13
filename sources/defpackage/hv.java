package defpackage;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Html;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.core.view.ViewCompat;
import carbon.animation.AnimatedColorStateList;
import carbon.drawable.DefaultAccentColorStateList;
import carbon.drawable.DefaultColorStateList;
import carbon.drawable.DefaultIconColorAccentInverseStateList;
import carbon.drawable.DefaultIconColorAccentStateList;
import carbon.drawable.DefaultIconColorInverseStateList;
import carbon.drawable.DefaultIconColorPrimaryInverseStateList;
import carbon.drawable.DefaultIconColorPrimaryStateList;
import carbon.drawable.DefaultIconColorStateList;
import carbon.drawable.DefaultPrimaryColorStateList;
import carbon.drawable.DefaultTextColorAccentStateList;
import carbon.drawable.DefaultTextColorPrimaryStateList;
import carbon.drawable.DefaultTextPrimaryColorInverseStateList;
import carbon.drawable.DefaultTextPrimaryColorStateList;
import carbon.drawable.DefaultTextSecondaryColorInverseStateList;
import carbon.drawable.DefaultTextSecondaryColorStateList;
import defpackage.q6;
import defpackage.wy2;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public final class hv {
    public static final boolean a;
    public static final boolean b;
    public static PorterDuffXfermode c;

    static {
        int i = Build.VERSION.SDK_INT;
        a = i >= 21;
        b = i >= 28;
        c = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static float a(View view) {
        ColorStateList backgroundTint;
        if ((view instanceof nl3) && (backgroundTint = ((nl3) view).getBackgroundTint()) != null) {
            return (backgroundTint.getColorForState(view.getDrawableState(), backgroundTint.getDefaultColor()) >> 24) & 255;
        }
        return 255.0f;
    }

    public static ColorStateList b(View view, TypedArray typedArray, int i) {
        if (!typedArray.hasValue(i)) {
            return null;
        }
        if (typedArray.getColor(i, 0) != view.getResources().getColor(R.color.carbon_defaultColor)) {
            return null;
        }
        Context context = view.getContext();
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId == R.color.carbon_defaultColor) {
            return new DefaultColorStateList(context);
        }
        if (resourceId == R.color.carbon_defaultColorPrimary) {
            return new DefaultPrimaryColorStateList(context);
        }
        if (resourceId == R.color.carbon_defaultColorAccent) {
            return new DefaultAccentColorStateList(context);
        }
        if (resourceId == R.color.carbon_defaultIconColor) {
            return new DefaultIconColorStateList(context);
        }
        if (resourceId == R.color.carbon_defaultIconColorInverse) {
            return new DefaultIconColorInverseStateList(context);
        }
        if (resourceId == R.color.carbon_defaultIconColorAccent) {
            return new DefaultIconColorAccentStateList(context);
        }
        if (resourceId == R.color.carbon_defaultIconColorAccentInverse) {
            return new DefaultIconColorAccentInverseStateList(context);
        }
        if (resourceId == R.color.carbon_defaultIconColorPrimary) {
            return new DefaultIconColorPrimaryStateList(context);
        }
        if (resourceId == R.color.carbon_defaultIconColorPrimaryInverse) {
            return new DefaultIconColorPrimaryInverseStateList(context);
        }
        if (resourceId == R.color.carbon_defaultTextPrimaryColor) {
            return new DefaultTextPrimaryColorStateList(context);
        }
        if (resourceId == R.color.carbon_defaultTextSecondaryColor) {
            return new DefaultTextSecondaryColorStateList(context);
        }
        if (resourceId == R.color.carbon_defaultTextPrimaryColorInverse) {
            return new DefaultTextPrimaryColorInverseStateList(context);
        }
        if (resourceId == R.color.carbon_defaultTextSecondaryColorInverse) {
            return new DefaultTextSecondaryColorInverseStateList(context);
        }
        if (resourceId == R.color.carbon_defaultTextColorPrimary) {
            return new DefaultTextColorPrimaryStateList(context);
        }
        if (resourceId == R.color.carbon_defaultTextColorAccent) {
            return new DefaultTextColorAccentStateList(context);
        }
        if (resourceId == R.color.carbon_defaultRippleColor) {
            return ColorStateList.valueOf((g(context, R.attr.carbon_rippleColor) & ViewCompat.MEASURED_SIZE_MASK) | 301989888);
        }
        if (resourceId == R.color.carbon_defaultRippleColorPrimary) {
            return ColorStateList.valueOf((g(context, R.attr.colorPrimary) & ViewCompat.MEASURED_SIZE_MASK) | 301989888);
        }
        if (resourceId == R.color.carbon_defaultRippleColorAccent) {
            return ColorStateList.valueOf((g(context, R.attr.colorAccent) & ViewCompat.MEASURED_SIZE_MASK) | 301989888);
        }
        return null;
    }

    public static float c(Context context) {
        return TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
    }

    public static int d(Drawable drawable) {
        if (drawable == null) {
            return 255;
        }
        Object current = drawable.getCurrent();
        if (current instanceof ColorDrawable) {
            return ((ColorDrawable) current).getAlpha();
        }
        if (current instanceof e5) {
            return ((e5) current).getAlpha();
        }
        return 255;
    }

    public static k22 e(Context context, int i) {
        Context contextA = nv.a(context);
        k22 k22Var = new k22(contextA);
        new MenuInflater(contextA).inflate(i, k22Var);
        return k22Var;
    }

    public static k22 f(Context context, Menu menu) {
        k22 k22Var = new k22(nv.a(context));
        for (int i = 0; i < menu.size(); i++) {
            MenuItem item = menu.getItem(i);
            n22 n22Var = (n22) k22Var.a(item.getGroupId(), item.getItemId(), item.getOrder(), item.getTitle());
            n22Var.d = item.getIcon();
            n22Var.b = item.isVisible();
            n22Var.a = item.isEnabled();
        }
        return k22Var;
    }

    public static int g(Context context, int i) {
        Resources.Theme theme = context.getTheme();
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(i, typedValue, true);
        return typedValue.resourceId != 0 ? context.getResources().getColor(typedValue.resourceId) : typedValue.data;
    }

    public static Context h(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        if (!typedArrayObtainStyledAttributes.hasValue(i2)) {
            return context;
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(i2, 0);
        typedArrayObtainStyledAttributes.recycle();
        return new mv(context, resourceId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void i(e8 e8Var, TypedArray typedArray, int[] iArr) {
        View view = (View) e8Var;
        if (view.isInEditMode()) {
            return;
        }
        int i = iArr[0];
        if (typedArray.hasValue(i)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            if (typedValue.resourceId != 0) {
                e8Var.setInAnimator(AnimatorInflater.loadAnimator(view.getContext(), typedValue.resourceId));
            } else {
                e8Var.setInAnimator(q6.f.values()[typedValue.data].a.getAnimator());
            }
        }
        int i2 = iArr[1];
        if (typedArray.hasValue(i2)) {
            TypedValue typedValue2 = new TypedValue();
            typedArray.getValue(i2, typedValue2);
            if (typedValue2.resourceId != 0) {
                e8Var.setOutAnimator(AnimatorInflater.loadAnimator(view.getContext(), typedValue2.resourceId));
            } else {
                e8Var.setOutAnimator(q6.f.values()[typedValue2.data].b.getAnimator());
            }
        }
    }

    public static void j(ig igVar, TypedArray typedArray, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        igVar.setAutoSizeText(hg.values()[typedArray.getInt(i, 0)]);
        igVar.setMinTextSize(typedArray.getDimension(i2, 0.0f));
        igVar.setMaxTextSize(typedArray.getDimension(i3, 0.0f));
        igVar.setAutoSizeStepGranularity(typedArray.getDimension(i4, 1.0f));
    }

    public static void k(t93 t93Var, TypedArray typedArray, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        int i9 = iArr[8];
        int i10 = iArr[9];
        h93 shapeModel = t93Var.getShapeModel();
        float fMax = Math.max(typedArray.getDimension(i5, 0.0f), 0.1f);
        float dimension = typedArray.getDimension(i, fMax);
        float dimension2 = typedArray.getDimension(i2, fMax);
        float dimension3 = typedArray.getDimension(i3, fMax);
        float dimension4 = typedArray.getDimension(i4, fMax);
        float dimension5 = typedArray.getDimension(i10, 0.0f);
        float dimension6 = typedArray.getDimension(i6, dimension5);
        float dimension7 = typedArray.getDimension(i7, dimension5);
        float dimension8 = typedArray.getDimension(i8, dimension5);
        float dimension9 = typedArray.getDimension(i9, dimension5);
        shapeModel.a = dimension6 >= dimension ? new rc0(dimension6) : new mz2(dimension);
        shapeModel.b = dimension7 >= dimension2 ? new rc0(dimension7) : new mz2(dimension2);
        shapeModel.d = dimension8 >= dimension3 ? new rc0(dimension8) : new mz2(dimension3);
        shapeModel.c = dimension9 >= dimension4 ? new rc0(dimension9) : new mz2(dimension4);
        t93Var.setShapeModel(shapeModel);
    }

    public static void l(View view, TypedArray typedArray, int i) {
        ColorStateList colorStateListB = b(view, typedArray, i);
        if (colorStateListB != null) {
            view.setBackgroundDrawable(new m50(AnimatedColorStateList.a(colorStateListB, new dv(view, 0))));
        }
    }

    public static void m(TextView textView, TypedArray typedArray, int i) {
        ColorStateList colorStateListB = b(textView, typedArray, i);
        if (colorStateListB != null) {
            textView.setTextColor(AnimatedColorStateList.a(colorStateListB, new ev(textView, 0)));
        }
    }

    public static void n(e93 e93Var, TypedArray typedArray, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        float dimension = typedArray.getDimension(i, 0.0f);
        e93Var.setElevation(dimension);
        if (dimension > 0.0f) {
            q6.d(((te3) e93Var).getStateAnimator(), e93Var);
        }
        e93Var.setElevationShadowColor(typedArray.getColorStateList(i2));
        if (typedArray.hasValue(i3)) {
            e93Var.setOutlineAmbientShadowColor(typedArray.getColorStateList(i3));
        }
        if (typedArray.hasValue(i4)) {
            e93Var.setOutlineSpotShadowColor(typedArray.getColorStateList(i4));
        }
    }

    public static void o(TextView textView, TypedArray typedArray, int i) {
        String string = typedArray.getString(i);
        if (string != null) {
            textView.setText(Html.fromHtml(string));
        }
    }

    public static void p(ti1 ti1Var, TypedArray typedArray, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        float dimension = (int) typedArray.getDimension(i, -1.0f);
        ti1Var.f((int) typedArray.getDimension(i2, dimension), (int) typedArray.getDimension(i3, dimension), (int) typedArray.getDimension(i4, dimension), (int) typedArray.getDimension(i5, dimension));
        ti1Var.setInsetColor(typedArray.getColor(i6, 0));
    }

    public static void q(j12 j12Var, TypedArray typedArray, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int dimension = (int) typedArray.getDimension(i, 2.1474836E9f);
        int dimension2 = (int) typedArray.getDimension(i2, 2.1474836E9f);
        j12Var.setMaximumWidth(dimension);
        j12Var.setMaximumHeight(dimension2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void r(bz2 bz2Var, TypedArray typedArray, int[] iArr) {
        uy2 xy2Var;
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        View view = (View) bz2Var;
        if (view.isInEditMode()) {
            return;
        }
        ColorStateList colorStateListB = b(view, typedArray, i);
        if (colorStateListB == null) {
            colorStateListB = typedArray.getColorStateList(i);
        }
        if (colorStateListB != null) {
            int i5 = t6.c(3)[typedArray.getInt(i2, 1)];
            typedArray.getBoolean(i3, true);
            int dimension = (int) typedArray.getDimension(i4, -1.0f);
            if (Build.VERSION.SDK_INT >= 23) {
                xy2Var = new yy2(colorStateListB, i5 == 2 ? view.getBackground() : null, i5);
            } else if (a) {
                xy2Var = new xy2(colorStateListB, i5 == 2 ? view.getBackground() : null, i5);
            } else {
                Drawable background = i5 == 2 ? view.getBackground() : null;
                ColorDrawable colorDrawable = i5 == 3 ? null : new ColorDrawable(-1);
                wy2 wy2Var = new wy2(new wy2.a(null, null, null), null);
                if (background != null) {
                    wy2Var.d(background, 0);
                }
                if (colorDrawable != null) {
                    wy2Var.d(colorDrawable, R.id.carbon_mask);
                }
                wy2Var.N = background;
                wy2Var.o.t = colorStateListB;
                wy2Var.n(false);
                wy2Var.f();
                wy2Var.j();
                wy2Var.r();
                wy2Var.O = i5;
                xy2Var = wy2Var;
            }
            xy2Var.setCallback(view);
            xy2Var.a();
            xy2Var.setRadius(dimension);
            bz2Var.setRippleDrawable(xy2Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void s(gg3 gg3Var, TypedArray typedArray, int[] iArr) {
        int i = 0;
        int i2 = iArr[0];
        int i3 = iArr[1];
        View view = (View) gg3Var;
        ColorStateList colorStateListB = b(view, typedArray, i2);
        if (colorStateListB == null) {
            colorStateListB = typedArray.getColorStateList(i2);
        }
        if (colorStateListB != null) {
            gg3Var.setStroke(AnimatedColorStateList.a(colorStateListB, new cv(view, i)));
        }
        gg3Var.setStrokeWidth(typedArray.getDimension(i3, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void t(nl3 nl3Var, TypedArray typedArray, int[] iArr) {
        int i = 0;
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = iArr[4];
        if (typedArray.hasValue(i2)) {
            ColorStateList colorStateListB = b((View) nl3Var, typedArray, i2);
            if (colorStateListB == null) {
                colorStateListB = typedArray.getColorStateList(i2);
            }
            if (colorStateListB != null) {
                nl3Var.setTintList(AnimatedColorStateList.a(colorStateListB, new fv(nl3Var, i)));
            }
        }
        PorterDuff.Mode[] modeArr = nl3.x;
        nl3Var.setTintMode(modeArr[typedArray.getInt(i3, 1)]);
        if (typedArray.hasValue(i4)) {
            ColorStateList colorStateListB2 = b((View) nl3Var, typedArray, i4);
            if (colorStateListB2 == null) {
                colorStateListB2 = typedArray.getColorStateList(i4);
            }
            if (colorStateListB2 != null) {
                nl3Var.setBackgroundTintList(AnimatedColorStateList.a(colorStateListB2, new gv(nl3Var, i)));
            }
        }
        nl3Var.setBackgroundTintMode(modeArr[typedArray.getInt(i5, 1)]);
        if (typedArray.hasValue(i6)) {
            nl3Var.setAnimateColorChangesEnabled(typedArray.getBoolean(i6, false));
        }
    }

    public static void u(nm3 nm3Var, TypedArray typedArray, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        float dimension = (int) typedArray.getDimension(i, 0.0f);
        nm3Var.g((int) typedArray.getDimension(i2, dimension), (int) typedArray.getDimension(i3, dimension), (int) typedArray.getDimension(i4, dimension), (int) typedArray.getDimension(i5, dimension));
    }

    public static boolean v(h93 h93Var) {
        return h93Var.a.a <= 0.2f && h93Var.b.a <= 0.2f && h93Var.d.a <= 0.2f && h93Var.c.a <= 0.2f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void w(Drawable drawable, ColorStateList colorStateList) {
        drawable.mutate();
        if (a) {
            drawable.setTintList(colorStateList);
        } else if (drawable instanceof TintAwareDrawable) {
            ((TintAwareDrawable) drawable).setTintList(colorStateList);
        } else {
            drawable.setColorFilter(colorStateList == null ? null : new PorterDuffColorFilter(colorStateList.getColorForState(drawable.getState(), colorStateList.getDefaultColor()), PorterDuff.Mode.MULTIPLY));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void x(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        drawable.mutate();
        if (a) {
            drawable.setTintList(colorStateList);
            drawable.setTintMode(mode);
        } else {
            if (!(drawable instanceof TintAwareDrawable)) {
                drawable.setColorFilter(colorStateList == null ? null : new PorterDuffColorFilter(colorStateList.getColorForState(drawable.getState(), colorStateList.getDefaultColor()), mode));
                return;
            }
            TintAwareDrawable tintAwareDrawable = (TintAwareDrawable) drawable;
            tintAwareDrawable.setTintList(colorStateList);
            tintAwareDrawable.setTintMode(mode);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void y(Drawable drawable, PorterDuff.Mode mode) {
        drawable.mutate();
        if (a) {
            drawable.setTintMode(mode);
        } else if (drawable instanceof TintAwareDrawable) {
            ((TintAwareDrawable) drawable).setTintMode(mode);
        }
    }
}
