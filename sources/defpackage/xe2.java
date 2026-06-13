package defpackage;

import android.view.View;
import defpackage.jx;
import ir.mservices.presentation.components.carousel.manager.CarouselLayoutManager;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xe2 implements jx.f {
    public float a = 0.0f;
    public float b = 0.0f;
    public float c = Float.NaN;
    public float d = Float.NaN;

    public static boolean c(float f) {
        return f > 0.001f || f < -0.001f;
    }

    @Override // jx.f
    public final void a(CarouselLayoutManager carouselLayoutManager) {
    }

    @Override // jx.f
    public final void b(View view, float f) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (!Float.isNaN(Float.NaN)) {
            float fMin = f * Float.NaN;
            if (!Float.isNaN(Float.NaN)) {
                fMin += Float.NaN;
            }
            if (!Float.isNaN(Float.NaN)) {
                fMin = Math.max(Float.NaN, fMin);
            }
            if (!Float.isNaN(Float.NaN)) {
                fMin = Math.min(Float.NaN, fMin);
            }
            view.setPivotX(measuredWidth / 2.0f);
            view.setPivotY(measuredHeight / 2.0f);
            view.setScaleX(fMin);
        }
        if (!Float.isNaN(Float.NaN)) {
            float fMin2 = f * Float.NaN;
            if (!Float.isNaN(Float.NaN)) {
                fMin2 += Float.NaN;
            }
            if (!Float.isNaN(Float.NaN)) {
                fMin2 = Math.max(Float.NaN, fMin2);
            }
            if (!Float.isNaN(Float.NaN)) {
                fMin2 = Math.min(Float.NaN, fMin2);
            }
            view.setPivotX(measuredWidth / 2.0f);
            view.setPivotY(measuredHeight / 2.0f);
            view.setScaleY(fMin2);
        }
        if (c(this.c)) {
            float f2 = measuredWidth;
            view.setPivotX(f2 / 2.0f);
            view.setPivotY((f2 * this.d) + measuredHeight);
            view.setRotation(this.c * f);
        }
        if (c(this.a)) {
            view.setTranslationX(measuredWidth * f * this.a);
        }
        if (c(this.b)) {
            view.setTranslationY(f * measuredHeight * this.b);
        }
    }
}
