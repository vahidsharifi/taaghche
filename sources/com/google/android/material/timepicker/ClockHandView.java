package com.google.android.material.timepicker;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.view.ViewCompat;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.b50;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class ClockHandView extends View {
    public ValueAnimator a;
    public float b;
    public float c;
    public int d;
    public final List<a> e;
    public final int f;
    public final float g;
    public final Paint h;
    public final RectF i;

    @Px
    public final int j;
    public float k;
    public boolean l;
    public double m;
    public int n;

    public interface a {
        void a(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 360.0d) float f);
    }

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialClockStyle);
    }

    public final int a(float f, float f2) {
        int degrees = ((int) Math.toDegrees(Math.atan2(f2 - (getHeight() / 2), f - (getWidth() / 2)))) + 90;
        return degrees < 0 ? degrees + 360 : degrees;
    }

    public final void b(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 360.0d) float f) {
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        c(f, false);
    }

    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.ArrayList, java.util.List<com.google.android.material.timepicker.ClockHandView$a>] */
    public final void c(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 360.0d) float f, boolean z) {
        float f2 = f % 360.0f;
        this.k = f2;
        this.m = Math.toRadians(f2 - 90.0f);
        int height = getHeight() / 2;
        float fCos = (this.n * ((float) Math.cos(this.m))) + (getWidth() / 2);
        float fSin = (this.n * ((float) Math.sin(this.m))) + height;
        RectF rectF = this.i;
        float f3 = this.f;
        rectF.set(fCos - f3, fSin - f3, fCos + f3, fSin + f3);
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(f2);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        float width = getWidth() / 2;
        float fCos = (this.n * ((float) Math.cos(this.m))) + width;
        float f = height;
        float fSin = (this.n * ((float) Math.sin(this.m))) + f;
        this.h.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f, this.h);
        double dSin = Math.sin(this.m);
        double dCos = Math.cos(this.m);
        Double.isNaN(d);
        Double.isNaN(d);
        Double.isNaN(d);
        Double.isNaN(d);
        this.h.setStrokeWidth(this.j);
        canvas.drawLine(width, f, r1 + ((int) (dCos * d)), height + ((int) (d * dSin)), this.h);
        canvas.drawCircle(width, f, this.g, this.h);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b(this.k);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean z3 = false;
        if (actionMasked != 0) {
            z = (actionMasked == 1 || actionMasked == 2) ? this.l : false;
            z2 = false;
        } else {
            this.b = x;
            this.c = y;
            this.l = false;
            z = false;
            z2 = true;
        }
        boolean z4 = this.l;
        float fA = a(x, y);
        boolean z5 = this.k != fA;
        if (z2 && z5) {
            z3 = true;
        } else if (z5 || z) {
            b(fA);
            z3 = true;
        }
        this.l = z4 | z3;
        return true;
    }

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = new ArrayList();
        Paint paint = new Paint();
        this.h = paint;
        this.i = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b50.p, i, R.style.Widget_MaterialComponents_TimePicker_Clock);
        this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.j = getResources().getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.g = r3.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(0.0f);
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
        ViewCompat.setImportantForAccessibility(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }
}
