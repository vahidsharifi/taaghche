package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class zh1 extends View {
    public static final /* synthetic */ int K0 = 0;
    public boolean A;
    public Bitmap A0;
    public int B;
    public int B0;
    public boolean C;
    public int C0;
    public boolean D;
    public Drawable D0;
    public boolean E;
    public Bitmap E0;
    public float[] F;
    public int F0;
    public boolean G;
    public boolean G0;
    public boolean H;
    public float H0;
    public int I;
    public int I0;
    public String[] J;
    public boolean J0;
    public float[] K;
    public float[] L;
    public float M;
    public int N;
    public Typeface O;
    public int P;
    public int Q;
    public int R;
    public CharSequence[] S;
    public yh1 T;
    public int U;
    public int V;
    public boolean W;
    public Context a;
    public int a0;
    public Paint b;
    public View b0;
    public TextPaint c;
    public View c0;
    public bc2 d;
    public int d0;
    public Rect e;
    public String e0;
    public float f;
    public float[] f0;
    public float g;
    public int g0;
    public float h;
    public int h0;
    public float i;
    public int i0;
    public boolean j;
    public float j0;
    public b50 k;
    public Bitmap k0;
    public int l;
    public Bitmap l0;
    public int m;
    public Drawable m0;
    public int n;
    public int n0;
    public int o;
    public boolean o0;
    public float p;
    public boolean p0;
    public float q;
    public int q0;
    public boolean r;
    public boolean r0;
    public float s;
    public RectF s0;
    public RectF t0;
    public int u0;
    public int v0;
    public int w0;
    public int x0;
    public float y;
    public float y0;
    public float z;
    public float z0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            zh1.this.requestLayout();
        }
    }

    public zh1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = -1.0f;
        this.i = -1.0f;
        this.B = 1;
        this.a = context;
        k(context, attributeSet);
        l();
    }

    private float getAmplitude() {
        float f = this.s;
        float f2 = this.y;
        if (f - f2 > 0.0f) {
            return f - f2;
        }
        return 1.0f;
    }

    private int getClosestIndex() {
        float fAbs = Math.abs(this.s - this.y);
        int i = 0;
        int i2 = 0;
        while (true) {
            float[] fArr = this.F;
            if (i >= fArr.length) {
                return i2;
            }
            float fAbs2 = Math.abs(fArr[i] - this.z);
            if (fAbs2 <= fAbs) {
                i2 = i;
                fAbs = fAbs2;
            }
            i++;
        }
    }

    private int getLeftSideTickColor() {
        return this.G ? this.h0 : this.i0;
    }

    private int getLeftSideTickTextsColor() {
        return this.G ? this.Q : this.P;
    }

    private int getLeftSideTrackSize() {
        return this.G ? this.u0 : this.v0;
    }

    private int getRightSideTickColor() {
        return this.G ? this.i0 : this.h0;
    }

    private int getRightSideTickTextsColor() {
        return this.G ? this.P : this.Q;
    }

    private int getRightSideTrackSize() {
        return this.G ? this.v0 : this.u0;
    }

    private float getThumbCenterX() {
        return this.G ? this.t0.right : this.s0.right;
    }

    private int getThumbPosOnTick() {
        if (this.g0 != 0) {
            return Math.round((getThumbCenterX() - this.l) / this.q);
        }
        return 0;
    }

    private float getThumbPosOnTickFloat() {
        if (this.g0 != 0) {
            return (getThumbCenterX() - this.l) / this.q;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSeekListener(boolean z) {
        String[] strArr;
        if (this.d == null) {
            return;
        }
        boolean z2 = true;
        if (!this.A ? Math.round(this.g) == Math.round(this.z) : this.g == this.z) {
            z2 = false;
        }
        if (z2) {
            bc2 bc2Var = this.d;
            if (this.k == null) {
                this.k = new b50();
            }
            b50 b50Var = this.k;
            getProgress();
            b50Var.getClass();
            b50 b50Var2 = this.k;
            getProgressFloat();
            b50Var2.getClass();
            this.k.getClass();
            if (this.g0 > 2) {
                int thumbPosOnTick = getThumbPosOnTick();
                if (this.H && (strArr = this.J) != null) {
                    b50 b50Var3 = this.k;
                    String str = strArr[thumbPosOnTick];
                    b50Var3.getClass();
                }
                if (this.G) {
                    this.k.getClass();
                } else {
                    this.k.getClass();
                }
            }
            bc2Var.getClass();
        }
    }

    public final void b(ks ksVar) {
        this.s = 100.0f;
        this.y = 0.0f;
        this.z = ksVar.b;
        this.A = false;
        this.g0 = ksVar.t;
        this.E = false;
        this.G = ksVar.c;
        this.C = ksVar.d;
        this.j = ksVar.e;
        this.D = false;
        this.d0 = ksVar.f;
        this.U = ksVar.g;
        this.V = ksVar.h;
        this.a0 = ksVar.i;
        this.b0 = null;
        this.c0 = null;
        this.u0 = ksVar.j;
        this.w0 = ksVar.k;
        this.v0 = ksVar.l;
        this.x0 = ksVar.m;
        this.r0 = false;
        this.C0 = ksVar.o;
        this.D0 = null;
        this.I0 = ksVar.n;
        q(null, ksVar.p);
        this.G0 = false;
        this.n0 = ksVar.u;
        this.q0 = ksVar.w;
        this.m0 = null;
        this.o0 = false;
        this.p0 = false;
        s(null, ksVar.v);
        this.H = false;
        this.N = ksVar.r;
        this.S = null;
        this.O = ksVar.s;
        t(null, ksVar.q);
    }

    public final void c() {
        int i = this.g0;
        if (i < 0 || i > 50) {
            StringBuilder sbA = p12.a("the Argument: TICK COUNT must be limited between (0-50), Now is ");
            sbA.append(this.g0);
            throw new IllegalArgumentException(sbA.toString());
        }
        if (i == 0) {
            return;
        }
        this.f0 = new float[i];
        if (this.H) {
            this.L = new float[i];
            this.K = new float[i];
        }
        this.F = new float[i];
        int i2 = 0;
        while (true) {
            float[] fArr = this.F;
            if (i2 >= fArr.length) {
                return;
            }
            float f = this.y;
            fArr[i2] = (((this.s - f) * i2) / (this.g0 + (-1) > 0 ? r3 - 1 : 1)) + f;
            i2++;
        }
    }

    public final void d(Canvas canvas) {
        float thumbCenterX = getThumbCenterX();
        if (this.D0 == null) {
            if (this.r) {
                this.b.setColor(this.F0);
            } else {
                this.b.setColor(this.B0);
            }
            canvas.drawCircle(thumbCenterX, this.s0.top, this.r ? this.z0 : this.y0, this.b);
            return;
        }
        if (this.A0 == null || this.E0 == null) {
            p();
        }
        if (this.A0 == null || this.E0 == null) {
            throw new IllegalArgumentException("the format of the selector thumb drawable is wrong!");
        }
        this.b.setAlpha(255);
        if (this.r) {
            canvas.drawBitmap(this.E0, thumbCenterX - (r1.getWidth() / 2.0f), this.s0.top - (this.E0.getHeight() / 2.0f), this.b);
        } else {
            canvas.drawBitmap(this.A0, thumbCenterX - (r1.getWidth() / 2.0f), this.s0.top - (this.A0.getHeight() / 2.0f), this.b);
        }
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ViewParent parent = getParent();
        if (parent == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            parent.requestDisallowInterceptTouchEvent(true);
        } else if (action == 1 || action == 3) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(Canvas canvas) {
        Bitmap bitmap;
        if (this.g0 != 0) {
            if (this.n0 == 0 && this.m0 == null) {
                return;
            }
            float thumbCenterX = getThumbCenterX();
            for (int i = 0; i < this.f0.length; i++) {
                float thumbPosOnTickFloat = getThumbPosOnTickFloat();
                if ((!this.p0 || thumbCenterX < this.f0[i]) && ((!this.o0 || (i != 0 && i != this.f0.length - 1)) && (i != getThumbPosOnTick() || this.g0 <= 2 || this.E))) {
                    float f = i;
                    if (f <= thumbPosOnTickFloat) {
                        this.b.setColor(getLeftSideTickColor());
                    } else {
                        this.b.setColor(getRightSideTickColor());
                    }
                    if (this.m0 != null) {
                        if (this.l0 == null || this.k0 == null) {
                            r();
                        }
                        Bitmap bitmap2 = this.l0;
                        if (bitmap2 == null || (bitmap = this.k0) == null) {
                            throw new IllegalArgumentException("the format of the selector TickMarks drawable is wrong!");
                        }
                        if (f <= thumbPosOnTickFloat) {
                            canvas.drawBitmap(bitmap2, this.f0[i] - (bitmap.getWidth() / 2.0f), this.s0.top - (this.k0.getHeight() / 2.0f), this.b);
                        } else {
                            canvas.drawBitmap(bitmap, this.f0[i] - (bitmap.getWidth() / 2.0f), this.s0.top - (this.k0.getHeight() / 2.0f), this.b);
                        }
                    } else {
                        int i2 = this.n0;
                        if (i2 == 1) {
                            canvas.drawCircle(this.f0[i], this.s0.top, this.j0, this.b);
                        } else if (i2 == 3) {
                            int iD = l.d(this.a, 1.0f);
                            int leftSideTrackSize = thumbCenterX >= this.f0[i] ? getLeftSideTrackSize() : getRightSideTrackSize();
                            float[] fArr = this.f0;
                            float f2 = iD;
                            float f3 = fArr[i] - f2;
                            float f4 = this.s0.top;
                            float f5 = leftSideTrackSize / 2.0f;
                            canvas.drawRect(f3, f4 - f5, fArr[i] + f2, f4 + f5, this.b);
                        } else if (i2 == 2) {
                            float[] fArr2 = this.f0;
                            float f6 = fArr2[i];
                            int i3 = this.q0;
                            float f7 = f6 - (i3 / 2.0f);
                            float f8 = this.s0.top;
                            canvas.drawRect(f7, f8 - (i3 / 2.0f), (i3 / 2.0f) + fArr2[i], (i3 / 2.0f) + f8, this.b);
                        }
                    }
                }
            }
        }
    }

    public final void f(Canvas canvas) {
        if (this.J == null) {
            return;
        }
        float thumbPosOnTickFloat = getThumbPosOnTickFloat();
        for (int i = 0; i < this.J.length; i++) {
            if (i == getThumbPosOnTick() && i == thumbPosOnTickFloat) {
                this.c.setColor(this.R);
            } else if (i < thumbPosOnTickFloat) {
                this.c.setColor(getLeftSideTickTextsColor());
            } else {
                this.c.setColor(getRightSideTickTextsColor());
            }
            int length = this.G ? (this.J.length - i) - 1 : i;
            if (i == 0) {
                canvas.drawText(this.J[length], (this.K[length] / 2.0f) + this.L[i], this.M, this.c);
            } else {
                String[] strArr = this.J;
                if (i == strArr.length - 1) {
                    canvas.drawText(strArr[length], this.L[i] - (this.K[length] / 2.0f), this.M, this.c);
                } else {
                    canvas.drawText(strArr[length], this.L[i], this.M, this.c);
                }
            }
        }
    }

    public final void g(Canvas canvas) {
        this.b.setColor(this.x0);
        this.b.setStrokeWidth(this.v0);
        RectF rectF = this.s0;
        canvas.drawLine(rectF.left, rectF.top, rectF.right, rectF.bottom, this.b);
        this.b.setColor(this.w0);
        this.b.setStrokeWidth(this.u0);
        RectF rectF2 = this.t0;
        canvas.drawLine(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, this.b);
    }

    public yh1 getIndicator() {
        return this.T;
    }

    public View getIndicatorContentView() {
        return this.b0;
    }

    public String getIndicatorTextString() {
        String[] strArr;
        String str = this.e0;
        if (str == null || !str.contains("${TICK_TEXT}")) {
            String str2 = this.e0;
            if (str2 != null && str2.contains("${PROGRESS}")) {
                return this.e0.replace("${PROGRESS}", j(this.z));
            }
        } else if (this.g0 > 2 && (strArr = this.J) != null) {
            return this.e0.replace("${TICK_TEXT}", strArr[getThumbPosOnTick()]);
        }
        return j(this.z);
    }

    public float getMax() {
        return this.s;
    }

    public float getMin() {
        return this.y;
    }

    public bc2 getOnSeekChangeListener() {
        return this.d;
    }

    public int getProgress() {
        return Math.round(this.z);
    }

    public synchronized float getProgressFloat() {
        return BigDecimal.valueOf(this.z).setScale(this.B, 4).floatValue();
    }

    public int getTickCount() {
        return this.g0;
    }

    public final Bitmap h(Drawable drawable, boolean z) {
        int intrinsicHeight;
        if (drawable == null) {
            return null;
        }
        int iD = l.d(this.a, 30.0f);
        if (drawable.getIntrinsicWidth() > iD) {
            int i = z ? this.C0 : this.q0;
            intrinsicHeight = i(drawable, i);
            if (i > iD) {
                intrinsicHeight = i(drawable, iD);
            } else {
                iD = i;
            }
        } else {
            iD = drawable.getIntrinsicWidth();
            intrinsicHeight = drawable.getIntrinsicHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iD, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final int i(Drawable drawable, int i) {
        return Math.round(((i * 1.0f) * drawable.getIntrinsicHeight()) / drawable.getIntrinsicWidth());
    }

    public final String j(float f) {
        String string;
        char[] cArr;
        if (!this.A) {
            return String.valueOf(Math.round(f));
        }
        double d = f;
        int i = this.B;
        char[][] cArr2 = f21.a;
        int iAbs = Math.abs(i);
        double dPow = (Math.pow(10.0d, iAbs) * Math.abs(d)) + 0.5d;
        if (dPow > 9.99999999999999E14d || iAbs > 16) {
            string = new BigDecimal(Double.toString(d)).setScale(Math.abs(iAbs), RoundingMode.HALF_UP).toString();
            if (iAbs != 0) {
                int length = string.length();
                do {
                    length--;
                    if (length < 0) {
                        break;
                    }
                } while (string.charAt(length) == '0');
                String strSubstring = string.substring(0, length + 1);
                return strSubstring.charAt(strSubstring.length() + (-1)) == '.' ? strSubstring.substring(0, strSubstring.length() - 1) : strSubstring;
            }
        } else {
            long jNextUp = (long) Math.nextUp(dPow);
            if (jNextUp < 1) {
                return "0";
            }
            char[] charArray = Long.toString(jNextUp).toCharArray();
            if (charArray.length > iAbs) {
                int length2 = charArray.length - 1;
                int length3 = charArray.length - iAbs;
                while (length2 >= length3 && charArray[length2] == '0') {
                    length2--;
                }
                if (length2 >= length3) {
                    cArr = new char[length2 + 2];
                    System.arraycopy(charArray, 0, cArr, 0, length3);
                    cArr[length3] = '.';
                    System.arraycopy(charArray, length3, cArr, length3 + 1, (length2 - length3) + 1);
                } else {
                    cArr = new char[length3];
                    System.arraycopy(charArray, 0, cArr, 0, length3);
                }
            } else {
                int length4 = charArray.length;
                do {
                    length4--;
                    if (length4 < 0) {
                        break;
                    }
                } while (charArray[length4] == '0');
                char[] cArr3 = f21.a[iAbs - charArray.length];
                char[] cArrCopyOf = Arrays.copyOf(cArr3, cArr3.length + length4 + 1);
                System.arraycopy(charArray, 0, cArrCopyOf, cArr3.length, length4 + 1);
                cArr = cArrCopyOf;
            }
            if (Math.signum(d) <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                StringBuilder sbA = p12.a("-");
                sbA.append(new String(cArr));
                return sbA.toString();
            }
            string = new String(cArr);
        }
        return string;
    }

    public final void k(Context context, AttributeSet attributeSet) {
        ks ksVar = new ks(context);
        if (attributeSet == null) {
            b(ksVar);
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a90.k);
        this.s = typedArrayObtainStyledAttributes.getFloat(6, 100.0f);
        this.y = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.z = typedArrayObtainStyledAttributes.getFloat(9, ksVar.b);
        this.A = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.C = typedArrayObtainStyledAttributes.getBoolean(38, ksVar.d);
        this.j = typedArrayObtainStyledAttributes.getBoolean(0, ksVar.e);
        this.D = typedArrayObtainStyledAttributes.getBoolean(8, false);
        this.E = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.G = typedArrayObtainStyledAttributes.getBoolean(11, ksVar.c);
        this.u0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(34, ksVar.j);
        this.v0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(36, ksVar.l);
        this.w0 = typedArrayObtainStyledAttributes.getColor(33, ksVar.k);
        this.x0 = typedArrayObtainStyledAttributes.getColor(35, ksVar.m);
        this.r0 = typedArrayObtainStyledAttributes.getBoolean(37, false);
        this.C0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(21, ksVar.o);
        this.D0 = typedArrayObtainStyledAttributes.getDrawable(19);
        this.J0 = typedArrayObtainStyledAttributes.getBoolean(17, true);
        q(typedArrayObtainStyledAttributes.getColorStateList(18), ksVar.p);
        this.G0 = typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.I0 = typedArrayObtainStyledAttributes.getColor(22, ksVar.n);
        this.g0 = typedArrayObtainStyledAttributes.getInt(32, ksVar.t);
        this.n0 = typedArrayObtainStyledAttributes.getInt(15, ksVar.u);
        this.q0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(26, ksVar.w);
        s(typedArrayObtainStyledAttributes.getColorStateList(23), ksVar.v);
        this.m0 = typedArrayObtainStyledAttributes.getDrawable(24);
        this.p0 = typedArrayObtainStyledAttributes.getBoolean(27, false);
        this.o0 = typedArrayObtainStyledAttributes.getBoolean(25, false);
        this.H = typedArrayObtainStyledAttributes.getBoolean(16, false);
        this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(30, ksVar.r);
        t(typedArrayObtainStyledAttributes.getColorStateList(29), ksVar.q);
        this.S = typedArrayObtainStyledAttributes.getTextArray(28);
        int i = typedArrayObtainStyledAttributes.getInt(31, -1);
        Typeface typeface = ksVar.s;
        if (i == 0) {
            this.O = Typeface.DEFAULT;
        } else if (i == 1) {
            this.O = Typeface.MONOSPACE;
        } else if (i == 2) {
            this.O = Typeface.SANS_SERIF;
        } else if (i == 3) {
            this.O = Typeface.SERIF;
        } else if (typeface == null) {
            this.O = Typeface.DEFAULT;
        } else {
            this.O = typeface;
        }
        this.d0 = typedArrayObtainStyledAttributes.getInt(13, ksVar.f);
        this.U = typedArrayObtainStyledAttributes.getColor(1, ksVar.g);
        this.a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, ksVar.i);
        this.V = typedArrayObtainStyledAttributes.getColor(3, ksVar.h);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        if (resourceId > 0) {
            this.b0 = View.inflate(this.a, resourceId, null);
        }
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        if (resourceId2 > 0) {
            this.c0 = View.inflate(this.a, resourceId2, null);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void l() {
        m();
        int i = this.u0;
        int i2 = this.v0;
        if (i > i2) {
            this.u0 = i2;
        }
        if (this.D0 == null) {
            float f = this.C0 / 2.0f;
            this.y0 = f;
            this.z0 = f * 1.2f;
        } else {
            float fMin = Math.min(l.d(this.a, 30.0f), this.C0) / 2.0f;
            this.y0 = fMin;
            this.z0 = fMin;
        }
        if (this.m0 == null) {
            this.j0 = this.q0 / 2.0f;
        } else {
            this.j0 = Math.min(l.d(this.a, 30.0f), this.q0) / 2.0f;
        }
        this.f = Math.max(this.z0, this.j0) * 2.0f;
        if (this.b == null) {
            this.b = new Paint();
        }
        if (this.r0) {
            this.b.setStrokeCap(Paint.Cap.ROUND);
        }
        this.b.setAntiAlias(true);
        int i3 = this.u0;
        if (i3 > this.v0) {
            this.v0 = i3;
        }
        if (this.G0 || (this.g0 != 0 && this.H)) {
            if (this.c == null) {
                TextPaint textPaint = new TextPaint();
                this.c = textPaint;
                textPaint.setAntiAlias(true);
                this.c.setTextAlign(Paint.Align.CENTER);
                this.c.setTextSize(this.N);
            }
            if (this.e == null) {
                this.e = new Rect();
            }
            this.c.setTypeface(this.O);
            this.c.getTextBounds("j", 0, 1, this.e);
            this.I = l.d(this.a, 3.0f) + this.e.height();
        }
        this.g = this.z;
        c();
        this.s0 = new RectF();
        this.t0 = new RectF();
        if (!this.j) {
            int iD = l.d(this.a, 16.0f);
            if (getPaddingLeft() == 0) {
                setPadding(iD, getPaddingTop(), getPaddingRight(), getPaddingBottom());
            }
            if (getPaddingRight() == 0) {
                setPadding(getPaddingLeft(), getPaddingTop(), iD, getPaddingBottom());
            }
        }
        int i4 = this.d0;
        if (i4 != 0 && this.T == null) {
            yh1 yh1Var = new yh1(this.a, this, this.U, i4, this.a0, this.V, this.b0, this.c0);
            this.T = yh1Var;
            this.b0 = yh1Var.l;
        }
    }

    public final void m() {
        float f = this.s;
        float f2 = this.y;
        if (f < f2) {
            throw new IllegalArgumentException("the Argument: MAX's value must be larger than MIN's.");
        }
        if (this.z < f2) {
            this.z = f2;
        }
        if (this.z > f) {
            this.z = f;
        }
    }

    public final void n() {
        this.n = getMeasuredWidth();
        if (Build.VERSION.SDK_INT < 17) {
            this.l = getPaddingLeft();
            this.m = getPaddingRight();
        } else {
            this.l = getPaddingStart();
            this.m = getPaddingEnd();
        }
        this.o = getPaddingTop();
        float f = (this.n - this.l) - this.m;
        this.p = f;
        this.q = f / (this.g0 + (-1) > 0 ? r1 - 1 : 1);
    }

    public final void o() {
        int i = this.g0;
        if (i == 0) {
            return;
        }
        if (this.H) {
            this.J = new String[i];
        }
        int i2 = 0;
        while (i2 < this.f0.length) {
            if (this.H) {
                String[] strArr = this.J;
                CharSequence[] charSequenceArr = this.S;
                strArr[i2] = charSequenceArr == null ? j(this.F[i2]) : i2 < charSequenceArr.length ? String.valueOf(charSequenceArr[i2]) : "";
                TextPaint textPaint = this.c;
                String[] strArr2 = this.J;
                textPaint.getTextBounds(strArr2[i2], 0, strArr2[i2].length(), this.e);
                this.K[i2] = this.e.width();
                this.L[i2] = (this.q * i2) + this.l;
            }
            this.f0[i2] = (this.q * i2) + this.l;
            i2++;
        }
    }

    @Override // android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        g(canvas);
        e(canvas);
        f(canvas);
        d(canvas);
        if (this.G0 && (!this.H || this.g0 <= 2)) {
            this.c.setColor(this.I0);
            canvas.drawText(j(this.z), getThumbCenterX(), this.H0, this.c);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(View.resolveSize(l.d(this.a, 170.0f), i), Math.round(this.f + getPaddingTop() + getPaddingBottom()) + this.I);
        n();
        v();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        setProgress(bundle.getFloat("isb_progress"));
        super.onRestoreInstanceState(bundle.getParcelable("isb_instance_state"));
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("isb_instance_state", super.onSaveInstanceState());
        bundle.putFloat("isb_progress", this.z);
        return bundle;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        post(new a());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0023  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zh1.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        Drawable drawable = this.D0;
        if (drawable == null) {
            return;
        }
        if (!(drawable instanceof StateListDrawable)) {
            Bitmap bitmapH = h(drawable, true);
            this.A0 = bitmapH;
            this.E0 = bitmapH;
            return;
        }
        try {
            StateListDrawable stateListDrawable = (StateListDrawable) drawable;
            Class<?> cls = stateListDrawable.getClass();
            int iIntValue = ((Integer) cls.getMethod("getStateCount", new Class[0]).invoke(stateListDrawable, new Object[0])).intValue();
            if (iIntValue != 2) {
                throw new IllegalArgumentException("the format of the selector thumb drawable is wrong!");
            }
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("getStateSet", cls2);
            Method method2 = cls.getMethod("getStateDrawable", cls2);
            for (int i = 0; i < iIntValue; i++) {
                int[] iArr = (int[]) method.invoke(stateListDrawable, Integer.valueOf(i));
                if (iArr.length <= 0) {
                    this.A0 = h((Drawable) method2.invoke(stateListDrawable, Integer.valueOf(i)), true);
                } else {
                    if (iArr[0] != 16842919) {
                        throw new IllegalArgumentException("the state of the selector thumb drawable is wrong!");
                    }
                    this.E0 = h((Drawable) method2.invoke(stateListDrawable, Integer.valueOf(i)), true);
                }
            }
        } catch (Exception unused) {
            Bitmap bitmapH2 = h(this.D0, true);
            this.A0 = bitmapH2;
            this.E0 = bitmapH2;
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        return super.performClick();
    }

    public final void q(ColorStateList colorStateList, int i) {
        if (colorStateList == null) {
            this.B0 = i;
            this.F0 = i;
            return;
        }
        try {
            int[][] iArr = null;
            int[] iArr2 = null;
            for (Field field : colorStateList.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                if ("mStateSpecs".equals(field.getName())) {
                    iArr = (int[][]) field.get(colorStateList);
                }
                if ("mColors".equals(field.getName())) {
                    iArr2 = (int[]) field.get(colorStateList);
                }
            }
            if (iArr == null || iArr2 == null) {
                return;
            }
            if (iArr.length == 1) {
                int i2 = iArr2[0];
                this.B0 = i2;
                this.F0 = i2;
            } else {
                if (iArr.length != 2) {
                    throw new IllegalArgumentException("the selector color file you set for the argument: isb_thumb_color is in wrong format.");
                }
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    int[] iArr3 = iArr[i3];
                    if (iArr3.length == 0) {
                        this.F0 = iArr2[i3];
                    } else {
                        if (iArr3[0] != 16842919) {
                            throw new IllegalArgumentException("the selector color file you set for the argument: isb_thumb_color is in wrong format.");
                        }
                        this.B0 = iArr2[i3];
                    }
                }
            }
        } catch (Exception unused) {
            throw new RuntimeException("Something wrong happened when parseing thumb selector color.");
        }
    }

    public final void r() {
        Drawable drawable = this.m0;
        if (!(drawable instanceof StateListDrawable)) {
            Bitmap bitmapH = h(drawable, false);
            this.k0 = bitmapH;
            this.l0 = bitmapH;
            return;
        }
        StateListDrawable stateListDrawable = (StateListDrawable) drawable;
        try {
            Class<?> cls = stateListDrawable.getClass();
            int iIntValue = ((Integer) cls.getMethod("getStateCount", new Class[0]).invoke(stateListDrawable, new Object[0])).intValue();
            if (iIntValue != 2) {
                throw new IllegalArgumentException("the format of the selector TickMarks drawable is wrong!");
            }
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("getStateSet", cls2);
            Method method2 = cls.getMethod("getStateDrawable", cls2);
            for (int i = 0; i < iIntValue; i++) {
                int[] iArr = (int[]) method.invoke(stateListDrawable, Integer.valueOf(i));
                if (iArr.length <= 0) {
                    this.k0 = h((Drawable) method2.invoke(stateListDrawable, Integer.valueOf(i)), false);
                } else {
                    if (iArr[0] != 16842913) {
                        throw new IllegalArgumentException("the state of the selector TickMarks drawable is wrong!");
                    }
                    this.l0 = h((Drawable) method2.invoke(stateListDrawable, Integer.valueOf(i)), false);
                }
            }
        } catch (Exception unused) {
            Bitmap bitmapH2 = h(this.m0, false);
            this.k0 = bitmapH2;
            this.l0 = bitmapH2;
        }
    }

    public final void s(ColorStateList colorStateList, int i) {
        if (colorStateList == null) {
            this.i0 = i;
            this.h0 = i;
            return;
        }
        try {
            int[][] iArr = null;
            int[] iArr2 = null;
            for (Field field : colorStateList.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                if ("mStateSpecs".equals(field.getName())) {
                    iArr = (int[][]) field.get(colorStateList);
                }
                if ("mColors".equals(field.getName())) {
                    iArr2 = (int[]) field.get(colorStateList);
                }
            }
            if (iArr == null || iArr2 == null) {
                return;
            }
            if (iArr.length == 1) {
                int i2 = iArr2[0];
                this.i0 = i2;
                this.h0 = i2;
            } else {
                if (iArr.length != 2) {
                    throw new IllegalArgumentException("the selector color file you set for the argument: isb_tick_marks_color is in wrong format.");
                }
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    int[] iArr3 = iArr[i3];
                    if (iArr3.length == 0) {
                        this.h0 = iArr2[i3];
                    } else {
                        if (iArr3[0] != 16842913) {
                            throw new IllegalArgumentException("the selector color file you set for the argument: isb_tick_marks_color is in wrong format.");
                        }
                        this.i0 = iArr2[i3];
                    }
                }
            }
        } catch (Exception e) {
            StringBuilder sbA = p12.a("Something wrong happened when parsing thumb selector color.");
            sbA.append(e.getMessage());
            throw new RuntimeException(sbA.toString());
        }
    }

    public void setDecimalScale(int i) {
        this.B = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (z == isEnabled()) {
            return;
        }
        super.setEnabled(z);
        if (isEnabled()) {
            setAlpha(1.0f);
            if (this.W) {
                this.b0.setAlpha(1.0f);
                return;
            }
            return;
        }
        setAlpha(0.3f);
        if (this.W) {
            this.b0.setAlpha(0.3f);
        }
    }

    public void setIndicatorStayAlways(boolean z) {
        this.W = z;
    }

    public void setIndicatorTextFormat(String str) {
        this.e0 = str;
        o();
        y();
    }

    public synchronized void setMax(float f) {
        this.s = Math.max(this.y, f);
        m();
        c();
        v();
        invalidate();
        y();
    }

    public synchronized void setMin(float f) {
        this.y = Math.min(this.s, f);
        m();
        c();
        v();
        invalidate();
        y();
    }

    public void setOnSeekChangeListener(@NonNull bc2 bc2Var) {
        this.d = bc2Var;
    }

    public synchronized void setProgress(float f) {
        this.g = this.z;
        float f2 = this.y;
        if (f < f2) {
            f = f2;
            this.z = f;
            if (!this.E && this.g0 > 2) {
                this.z = this.F[getClosestIndex()];
            }
            setSeekListener(false);
            w(this.z);
            postInvalidate();
            y();
        } else {
            f2 = this.s;
            if (f > f2) {
                f = f2;
            }
            this.z = f;
            if (!this.E) {
                this.z = this.F[getClosestIndex()];
            }
            setSeekListener(false);
            w(this.z);
            postInvalidate();
            y();
        }
    }

    public void setR2L(boolean z) {
        this.G = z;
        requestLayout();
        invalidate();
        y();
    }

    public void setThumbAdjustAuto(boolean z) {
        this.J0 = z;
    }

    public void setThumbDrawable(Drawable drawable) {
        if (drawable == null) {
            this.D0 = null;
            this.A0 = null;
            this.E0 = null;
        } else {
            this.D0 = drawable;
            float fMin = Math.min(l.d(this.a, 30.0f), this.C0) / 2.0f;
            this.y0 = fMin;
            this.z0 = fMin;
            this.f = Math.max(fMin, this.j0) * 2.0f;
            p();
        }
        requestLayout();
        invalidate();
    }

    public synchronized void setTickCount(int i) {
        int i2 = this.g0;
        if (i2 < 0 || i2 > 50) {
            throw new IllegalArgumentException("the Argument: TICK COUNT must be limited between (0-50), Now is " + this.g0);
        }
        this.g0 = i;
        c();
        o();
        n();
        v();
        invalidate();
        y();
    }

    public void setTickMarksDrawable(Drawable drawable) {
        if (drawable == null) {
            this.m0 = null;
            this.k0 = null;
            this.l0 = null;
        } else {
            this.m0 = drawable;
            float fMin = Math.min(l.d(this.a, 30.0f), this.q0) / 2.0f;
            this.j0 = fMin;
            this.f = Math.max(this.z0, fMin) * 2.0f;
            r();
        }
        invalidate();
    }

    public void setUserSeekAble(boolean z) {
        this.C = z;
    }

    public final void t(ColorStateList colorStateList, int i) {
        if (colorStateList == null) {
            this.Q = i;
            this.P = i;
            this.R = i;
            return;
        }
        try {
            int[][] iArr = null;
            int[] iArr2 = null;
            for (Field field : colorStateList.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                if ("mStateSpecs".equals(field.getName())) {
                    iArr = (int[][]) field.get(colorStateList);
                }
                if ("mColors".equals(field.getName())) {
                    iArr2 = (int[]) field.get(colorStateList);
                }
            }
            if (iArr == null || iArr2 == null) {
                return;
            }
            if (iArr.length == 1) {
                int i2 = iArr2[0];
                this.Q = i2;
                this.P = i2;
                this.R = i2;
                return;
            }
            if (iArr.length != 3) {
                throw new IllegalArgumentException("the selector color file you set for the argument: isb_tick_texts_color is in wrong format.");
            }
            for (int i3 = 0; i3 < iArr.length; i3++) {
                int[] iArr3 = iArr[i3];
                if (iArr3.length == 0) {
                    this.Q = iArr2[i3];
                } else {
                    int i4 = iArr3[0];
                    if (i4 == 16842913) {
                        this.P = iArr2[i3];
                    } else {
                        if (i4 != 16843623) {
                            throw new IllegalArgumentException("the selector color file you set for the argument: isb_tick_texts_color is in wrong format.");
                        }
                        this.R = iArr2[i3];
                    }
                }
            }
        } catch (Exception unused) {
            throw new RuntimeException("Something wrong happened when parseing thumb selector color.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a A[PHI: r1
      0x001a: PHI (r1v1 int) = (r1v0 int), (r1v18 int) binds: [B:3:0x0009, B:6:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instruction units count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zh1.u(android.view.MotionEvent):void");
    }

    public final void v() {
        if (this.G) {
            RectF rectF = this.t0;
            float f = this.l;
            rectF.left = f;
            rectF.top = this.o + this.z0;
            rectF.right = ((1.0f - ((this.z - this.y) / getAmplitude())) * this.p) + f;
            RectF rectF2 = this.t0;
            float f2 = rectF2.top;
            rectF2.bottom = f2;
            RectF rectF3 = this.s0;
            rectF3.left = rectF2.right;
            rectF3.top = f2;
            rectF3.right = this.n - this.m;
            rectF3.bottom = f2;
        } else {
            RectF rectF4 = this.s0;
            rectF4.left = this.l;
            rectF4.top = this.o + this.z0;
            rectF4.right = (((this.z - this.y) * this.p) / getAmplitude()) + this.l;
            RectF rectF5 = this.s0;
            float f3 = rectF5.top;
            rectF5.bottom = f3;
            RectF rectF6 = this.t0;
            rectF6.left = rectF5.right;
            rectF6.top = f3;
            rectF6.right = this.n - this.m;
            rectF6.bottom = f3;
        }
        if (this.G0 || (this.g0 != 0 && this.H)) {
            this.c.getTextBounds("j", 0, 1, this.e);
            float fRound = this.o + this.f + Math.round(this.e.height() - this.c.descent()) + l.d(this.a, 3.0f);
            this.M = fRound;
            this.H0 = fRound;
        }
        if (this.f0 == null) {
            return;
        }
        o();
        if (this.g0 > 2) {
            float f4 = this.F[getClosestIndex()];
            this.z = f4;
            this.g = f4;
        }
        w(this.z);
    }

    public final void w(float f) {
        if (!this.G) {
            this.s0.right = (((f - this.y) * this.p) / getAmplitude()) + this.l;
            this.t0.left = this.s0.right;
            return;
        }
        this.t0.right = ((1.0f - ((f - this.y) / getAmplitude())) * this.p) + this.l;
        this.s0.left = this.t0.right;
    }

    public final void x(@ColorInt int i) {
        this.B0 = i;
        this.F0 = i;
        invalidate();
    }

    public final void y() {
        yh1 yh1Var;
        int thumbCenterX;
        int i;
        if (!this.W || (yh1Var = this.T) == null) {
            return;
        }
        String indicatorTextString = getIndicatorTextString();
        View view = yh1Var.l;
        if (view instanceof a30) {
            ((a30) view).setProgress(indicatorTextString);
        } else {
            TextView textView = yh1Var.d;
            if (textView != null) {
                textView.setText(indicatorTextString);
            }
        }
        this.b0.measure(0, 0);
        int measuredWidth = this.b0.getMeasuredWidth();
        float thumbCenterX2 = getThumbCenterX();
        if (this.i == -1.0f) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            WindowManager windowManager = (WindowManager) this.a.getSystemService("window");
            if (windowManager != null) {
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                this.i = displayMetrics.widthPixels;
            }
        }
        float f = measuredWidth / 2;
        float f2 = f + thumbCenterX2;
        int i2 = this.n;
        if (f2 > i2) {
            int i3 = i2 - measuredWidth;
            i = (int) ((thumbCenterX2 - i3) - f);
            thumbCenterX = i3;
        } else if (thumbCenterX2 - f < 0.0f) {
            i = -((int) (f - thumbCenterX2));
            thumbCenterX = 0;
        } else {
            thumbCenterX = (int) (getThumbCenterX() - f);
            i = 0;
        }
        yh1 yh1Var2 = this.T;
        yh1Var2.d(yh1Var2.l, thumbCenterX, -1, -1, -1);
        yh1 yh1Var3 = this.T;
        yh1Var3.d(yh1Var3.c, i, -1, -1, -1);
    }

    @RequiresApi(api = 21)
    public zh1(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = -1.0f;
        this.i = -1.0f;
        this.B = 1;
        this.a = context;
        k(context, attributeSet);
        l();
    }

    public zh1(ks ksVar) {
        super(ksVar.a);
        this.h = -1.0f;
        this.i = -1.0f;
        this.B = 1;
        Context context = ksVar.a;
        this.a = context;
        int iD = l.d(context, 16.0f);
        setPadding(iD, getPaddingTop(), iD, getPaddingBottom());
        b(ksVar);
        l();
    }
}
