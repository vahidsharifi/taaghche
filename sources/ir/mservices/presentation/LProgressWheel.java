package ir.mservices.presentation;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.d;
import defpackage.fm1;

/* JADX INFO: loaded from: classes2.dex */
public class LProgressWheel extends View {
    public int a;
    public int b;
    public int c;
    public boolean d;
    public double e;
    public double f;
    public float g;
    public boolean h;
    public long i;
    public int j;
    public int k;
    public Paint l;
    public Paint m;
    public RectF n;
    public float o;
    public long p;
    public boolean q;
    public float r;
    public float s;
    public boolean y;
    public a z;

    public static class WheelSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<WheelSavedState> CREATOR = new a();
        public float a;
        public float b;
        public boolean c;
        public float d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;
        public boolean j;
        public boolean k;

        public class a implements Parcelable.Creator<WheelSavedState> {
            @Override // android.os.Parcelable.Creator
            public final WheelSavedState createFromParcel(Parcel parcel) {
                return new WheelSavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final WheelSavedState[] newArray(int i) {
                return new WheelSavedState[i];
            }
        }

        public WheelSavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.a);
            parcel.writeFloat(this.b);
            parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
            parcel.writeFloat(this.d);
            parcel.writeInt(this.e);
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
            parcel.writeInt(this.h);
            parcel.writeInt(this.i);
            parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
        }

        public WheelSavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readFloat();
            this.b = parcel.readFloat();
            this.c = parcel.readByte() != 0;
            this.d = parcel.readFloat();
            this.e = parcel.readInt();
            this.f = parcel.readInt();
            this.g = parcel.readInt();
            this.h = parcel.readInt();
            this.i = parcel.readInt();
            this.j = parcel.readByte() != 0;
            this.k = parcel.readByte() != 0;
        }
    }

    public interface a {
        void a();
    }

    public LProgressWheel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 28;
        this.b = 4;
        this.c = 4;
        this.d = false;
        this.e = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f = 460.0d;
        this.g = 0.0f;
        this.h = true;
        this.i = 0L;
        this.j = -1442840576;
        this.k = ViewCompat.MEASURED_SIZE_MASK;
        this.l = new Paint();
        this.m = new Paint();
        this.n = new RectF();
        this.o = 230.0f;
        this.p = 0L;
        this.r = 0.0f;
        this.s = 0.0f;
        this.y = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fm1.n);
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.b = (int) TypedValue.applyDimension(1, this.b, displayMetrics);
        this.c = (int) TypedValue.applyDimension(1, this.c, displayMetrics);
        int iApplyDimension = (int) TypedValue.applyDimension(1, this.a, displayMetrics);
        this.a = iApplyDimension;
        this.a = (int) typedArrayObtainStyledAttributes.getDimension(3, iApplyDimension);
        this.d = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.b = (int) typedArrayObtainStyledAttributes.getDimension(2, this.b);
        this.c = (int) typedArrayObtainStyledAttributes.getDimension(8, this.c);
        this.o = typedArrayObtainStyledAttributes.getFloat(9, this.o / 360.0f) * 360.0f;
        this.f = typedArrayObtainStyledAttributes.getInt(1, (int) this.f);
        this.j = typedArrayObtainStyledAttributes.getColor(0, this.j);
        this.k = typedArrayObtainStyledAttributes.getColor(7, this.k);
        this.q = typedArrayObtainStyledAttributes.getBoolean(5, false);
        if (typedArrayObtainStyledAttributes.getBoolean(6, true)) {
            this.p = SystemClock.uptimeMillis();
            this.y = true;
            invalidate();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a() {
        if (this.z != null) {
            Math.round((this.r * 100.0f) / 360.0f);
            this.z.a();
        }
    }

    public final void b() {
        this.l.setColor(this.j);
        this.l.setAntiAlias(true);
        this.l.setStyle(Paint.Style.STROKE);
        this.l.setStrokeWidth(this.b);
        this.m.setColor(this.k);
        this.m.setAntiAlias(true);
        this.m.setStyle(Paint.Style.STROKE);
        this.m.setStrokeWidth(this.c);
    }

    public int getBarColor() {
        return this.j;
    }

    public int getBarWidth() {
        return this.b;
    }

    public int getCircleRadius() {
        return this.a;
    }

    public float getProgress() {
        if (this.y) {
            return -1.0f;
        }
        return this.r / 360.0f;
    }

    public int getRimColor() {
        return this.k;
    }

    public int getRimWidth() {
        return this.c;
    }

    public float getSpinSpeed() {
        return this.o / 360.0f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        super.onDraw(canvas);
        canvas.drawArc(this.n, 360.0f, 360.0f, false, this.m);
        float fPow = 0.0f;
        boolean z = true;
        if (this.y) {
            long jUptimeMillis = SystemClock.uptimeMillis() - this.p;
            float f3 = (jUptimeMillis * this.o) / 1000.0f;
            long j = this.i;
            if (j >= 200) {
                double d = this.e;
                double d2 = jUptimeMillis;
                Double.isNaN(d2);
                Double.isNaN(d2);
                Double.isNaN(d2);
                double d3 = d + d2;
                this.e = d3;
                double d4 = this.f;
                if (d3 > d4) {
                    this.e = d3 - d4;
                    this.i = 0L;
                    this.h = !this.h;
                }
                float fCos = (((float) Math.cos(((this.e / d4) + 1.0d) * 3.141592653589793d)) / 2.0f) + 0.5f;
                if (this.h) {
                    this.g = fCos * 254.0f;
                } else {
                    float f4 = (1.0f - fCos) * 254.0f;
                    this.r = (this.g - f4) + this.r;
                    this.g = f4;
                }
            } else {
                this.i = j + jUptimeMillis;
            }
            float f5 = this.r + f3;
            this.r = f5;
            if (f5 > 360.0f) {
                this.r = f5 - 360.0f;
                a aVar = this.z;
                if (aVar != null) {
                    aVar.a();
                }
            }
            this.p = SystemClock.uptimeMillis();
            float f6 = this.r - 90.0f;
            float f7 = this.g + 16.0f;
            if (isInEditMode()) {
                f = 0.0f;
                f2 = 135.0f;
            } else {
                f = f6;
                f2 = f7;
            }
            canvas.drawArc(this.n, f, f2, false, this.l);
        } else {
            float f8 = this.r;
            if (f8 != this.s) {
                this.r = Math.min(this.r + (((SystemClock.uptimeMillis() - this.p) / 1000.0f) * this.o), this.s);
                this.p = SystemClock.uptimeMillis();
            } else {
                z = false;
            }
            if (f8 != this.r) {
                a();
            }
            float fPow2 = this.r;
            if (!this.q) {
                fPow = ((float) (1.0d - Math.pow(1.0f - (fPow2 / 360.0f), 4.0f))) * 360.0f;
                fPow2 = ((float) (1.0d - Math.pow(1.0f - (this.r / 360.0f), 2.0f))) * 360.0f;
            }
            canvas.drawArc(this.n, fPow - 90.0f, isInEditMode() ? 360.0f : fPow2, false, this.l);
        }
        if (z) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int paddingRight = getPaddingRight() + getPaddingLeft() + this.a;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + this.a;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            paddingRight = size;
        } else if (mode == Integer.MIN_VALUE) {
            paddingRight = Math.min(paddingRight, size);
        }
        if (mode2 == 1073741824 || mode == 1073741824) {
            paddingBottom = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            paddingBottom = Math.min(paddingBottom, size2);
        }
        setMeasuredDimension(paddingRight, paddingBottom);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof WheelSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        WheelSavedState wheelSavedState = (WheelSavedState) parcelable;
        super.onRestoreInstanceState(wheelSavedState.getSuperState());
        this.r = wheelSavedState.a;
        this.s = wheelSavedState.b;
        this.y = wheelSavedState.c;
        this.o = wheelSavedState.d;
        this.b = wheelSavedState.e;
        this.j = wheelSavedState.f;
        this.c = wheelSavedState.g;
        this.k = wheelSavedState.h;
        this.a = wheelSavedState.i;
        this.q = wheelSavedState.j;
        this.d = wheelSavedState.k;
        this.p = SystemClock.uptimeMillis();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        WheelSavedState wheelSavedState = new WheelSavedState(super.onSaveInstanceState());
        wheelSavedState.a = this.r;
        wheelSavedState.b = this.s;
        wheelSavedState.c = this.y;
        wheelSavedState.d = this.o;
        wheelSavedState.e = this.b;
        wheelSavedState.f = this.j;
        wheelSavedState.g = this.c;
        wheelSavedState.h = this.k;
        wheelSavedState.i = this.a;
        wheelSavedState.j = this.q;
        wheelSavedState.k = this.d;
        return wheelSavedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        if (this.d) {
            int i5 = this.b;
            this.n = new RectF(paddingLeft + i5, paddingTop + i5, (i - paddingRight) - i5, (i2 - paddingBottom) - i5);
        } else {
            int i6 = (i - paddingLeft) - paddingRight;
            int iMin = Math.min(Math.min(i6, (i2 - paddingBottom) - paddingTop), (this.a * 2) - (this.b * 2));
            int iA = d.a(i6, iMin, 2, paddingLeft);
            int i7 = ((((i2 - paddingTop) - paddingBottom) - iMin) / 2) + paddingTop;
            int i8 = this.b;
            this.n = new RectF(iA + i8, i7 + i8, (iA + iMin) - i8, (i7 + iMin) - i8);
        }
        b();
        invalidate();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            this.p = SystemClock.uptimeMillis();
        }
    }

    public void setBarColor(int i) {
        this.j = i;
        b();
        if (this.y) {
            return;
        }
        invalidate();
    }

    public void setBarWidth(int i) {
        this.b = i;
        if (this.y) {
            return;
        }
        invalidate();
    }

    public void setCallback(a aVar) {
        this.z = aVar;
        if (this.y) {
            return;
        }
        a();
    }

    public void setCircleRadius(int i) {
        this.a = i;
        if (this.y) {
            return;
        }
        invalidate();
    }

    public void setIndeterminate(boolean z) {
        if (!z) {
            this.y = false;
            invalidate();
        } else {
            this.p = SystemClock.uptimeMillis();
            this.y = true;
            invalidate();
        }
    }

    public void setInstantProgress(float f) {
        if (this.y) {
            this.r = 0.0f;
            this.y = false;
        }
        if (f > 1.0f) {
            f -= 1.0f;
        } else if (f < 0.0f) {
            f = 0.0f;
        }
        if (f == this.s) {
            return;
        }
        float fMin = Math.min(f * 360.0f, 360.0f);
        this.s = fMin;
        this.r = fMin;
        this.p = SystemClock.uptimeMillis();
        invalidate();
    }

    public void setLinearProgress(boolean z) {
        this.q = z;
        if (this.y) {
            return;
        }
        invalidate();
    }

    public void setProgress(float f) {
        if (this.y) {
            this.r = 0.0f;
            this.y = false;
            a();
        }
        if (f > 1.0f) {
            f -= 1.0f;
        } else if (f < 0.0f) {
            f = 0.0f;
        }
        float f2 = this.s;
        if (f == f2) {
            return;
        }
        if (this.r == f2) {
            this.p = SystemClock.uptimeMillis();
        }
        this.s = Math.min(f * 360.0f, 360.0f);
        invalidate();
    }

    public void setRimColor(int i) {
        this.k = i;
        b();
        if (this.y) {
            return;
        }
        invalidate();
    }

    public void setRimWidth(int i) {
        this.c = i;
        if (this.y) {
            return;
        }
        invalidate();
    }

    public void setSpinSpeed(float f) {
        this.o = f * 360.0f;
    }

    public LProgressWheel(Context context) {
        super(context);
        this.a = 28;
        this.b = 4;
        this.c = 4;
        this.d = false;
        this.e = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f = 460.0d;
        this.g = 0.0f;
        this.h = true;
        this.i = 0L;
        this.j = -1442840576;
        this.k = ViewCompat.MEASURED_SIZE_MASK;
        this.l = new Paint();
        this.m = new Paint();
        this.n = new RectF();
        this.o = 230.0f;
        this.p = 0L;
        this.r = 0.0f;
        this.s = 0.0f;
        this.y = false;
    }
}
