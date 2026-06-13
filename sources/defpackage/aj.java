package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes2.dex */
public class aj {
    public Paint A;
    public Paint B;
    public Paint C;
    public float D;
    public float E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public float U;
    public int V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public int a;
    public boolean a0;
    public int b;
    public boolean b0;
    public int c;
    public float c0;
    public int d;
    public int d0;
    public int e;
    public float e0;
    public boolean f;
    public boolean f0;
    public boolean g;
    public int g0;
    public boolean h;
    public float h0;
    public boolean i;
    public boolean i0;
    public boolean j;
    public float j0;
    public boolean k;
    public float k0;
    public boolean l;
    public float l0;
    public boolean m;
    public float m0;
    public Context n;
    public float n0;
    public String o;
    public float o0;
    public String p;
    public float p0;
    public String q;
    public float q0;
    public String r;
    public float r0;
    public String s;
    public float s0;
    public String t;
    public float t0;
    public float u;
    public float u0;
    public float v;
    public String v0;
    public float w;
    public String w0;
    public float x;
    public float y;
    public boolean z;

    public int a() {
        return (int) this.T;
    }

    public int b() {
        float fWidth;
        float fC = c(this.S);
        if (!this.k && this.f) {
            if (this.z) {
                Rect rect = new Rect();
                String strValueOf = String.valueOf(this.a);
                this.A.getTextBounds(strValueOf, 0, strValueOf.length(), rect);
                fWidth = rect.width();
                this.j0 = fWidth;
            } else {
                fWidth = this.S;
                this.j0 = fWidth;
            }
            fC += fWidth;
        }
        return (int) Math.ceil(fC);
    }

    public final float c(float f) {
        float f2 = this.E + this.F + this.I + this.J + this.K + this.L + this.G + this.H + this.M + this.u + this.v + this.w + this.x + this.y;
        if (this.k) {
            Rect rect = new Rect();
            float f3 = 0.0f;
            if (this.f) {
                String strK = l80.k(this.a);
                this.A.getTextBounds(strK, 0, strK.length(), rect);
                float fWidth = rect.width();
                this.j0 = fWidth;
                f3 = 0.0f + fWidth;
            }
            if (this.g) {
                String strK2 = l80.k(this.b);
                this.C.getTextBounds(strK2, 0, strK2.length(), rect);
                float fWidth2 = rect.width();
                this.k0 = fWidth2;
                f3 += fWidth2;
            }
            f2 += f3;
        } else if (this.g) {
            f2 += f;
        }
        if (this.h) {
            f2 += f;
        }
        if (this.i) {
            f2 += f;
        }
        return this.j ? f2 + f : f2;
    }

    public final float d(String str) {
        float f;
        int i;
        Rect rect = new Rect();
        this.B.getTextBounds(str, 0, str.length(), rect);
        int i2 = this.V;
        if (i2 == 0) {
            f = this.l0 - this.T;
            i = rect.top;
        } else {
            if (i2 != 2) {
                return (this.l0 - (this.T / 2.0f)) + (rect.height() / 2);
            }
            f = this.l0;
            i = rect.bottom;
        }
        return f - i;
    }

    public void e() {
        Paint paint = new Paint(1);
        this.A = paint;
        paint.setColor(this.d0);
        this.A.setTextAlign(Paint.Align.CENTER);
        this.A.setTextSize(this.e0);
        this.A.setTypeface(Typeface.createFromAsset(this.n.getAssets(), "fonts/Nazanintar.ttf"));
        if (this.f0) {
            this.A.setFakeBoldText(false);
        }
        Paint paint2 = new Paint(1);
        this.B = paint2;
        paint2.setColor(this.g0);
        this.B.setTextSize(this.h0);
        if (this.i0) {
            this.B.setFakeBoldText(true);
        }
        Paint paint3 = new Paint();
        this.C = paint3;
        paint3.setTextSize(this.e0);
        if (this.f0) {
            this.C.setFakeBoldText(true);
        }
    }

    public void f(Context context, TypedArray typedArray) {
        this.n = context;
        this.f0 = typedArray.getBoolean(10, false);
        this.e0 = typedArray.getDimension(39, this.n.getResources().getDisplayMetrics().scaledDensity * 12.0f);
        this.d0 = typedArray.getColor(38, ViewCompat.MEASURED_STATE_MASK);
        this.f = typedArray.getBoolean(2, false);
        this.g = typedArray.getBoolean(3, false);
        this.h = typedArray.getBoolean(5, true);
        this.i = typedArray.getBoolean(6, true);
        this.j = typedArray.getBoolean(4, false);
        if (typedArray.getBoolean(1, true)) {
            this.k = typedArray.getBoolean(0, false);
        }
        this.i0 = typedArray.getBoolean(9, false);
        this.h0 = typedArray.getDimension(29, 12.0f * this.n.getResources().getDisplayMetrics().scaledDensity);
        this.g0 = typedArray.getColor(28, ViewCompat.MEASURED_STATE_MASK);
        this.o = typedArray.getString(11);
        this.p = typedArray.getString(12);
        this.q = typedArray.getString(16);
        this.r = typedArray.getString(22);
        this.s = typedArray.getString(25);
        this.t = typedArray.getString(20);
        this.V = typedArray.getInt(15, 1);
        this.c0 = typedArray.getDimension(19, -1.0f);
        this.E = typedArray.getDimension(13, -1.0f);
        this.F = typedArray.getDimension(14, -1.0f);
        this.I = typedArray.getDimension(17, -1.0f);
        this.J = typedArray.getDimension(18, -1.0f);
        this.K = typedArray.getDimension(23, -1.0f);
        this.L = typedArray.getDimension(24, -1.0f);
        this.G = typedArray.getDimension(26, -1.0f);
        this.H = typedArray.getDimension(27, -1.0f);
        this.M = typedArray.getDimension(21, -1.0f);
        this.l = typedArray.hasValue(2);
        this.m = typedArray.hasValue(3);
        this.m0 = this.E;
        this.n0 = this.F;
        this.o0 = this.I;
        this.p0 = this.J;
        this.q0 = this.K;
        this.r0 = this.L;
        this.s0 = this.G;
        this.t0 = this.H;
        this.u0 = this.M;
        if (!this.f && !this.g && !this.h) {
            this.i = true;
        }
        if (this.i) {
            return;
        }
        this.j = false;
    }

    public final void g() {
        float fMeasureText;
        boolean z;
        float fMeasureText2 = this.B.measureText(":");
        if (TextUtils.isEmpty(this.o)) {
            fMeasureText = 0.0f;
            z = true;
        } else {
            fMeasureText = this.B.measureText(this.o);
            z = false;
        }
        if (!this.f) {
            this.u = 0.0f;
        } else if (this.W) {
            this.u = this.B.measureText(this.p);
        } else if (!z) {
            this.p = this.o;
            this.u = fMeasureText;
        } else if (!this.b0) {
            this.p = ":";
            this.u = fMeasureText2;
        }
        if (!this.g) {
            this.v = 0.0f;
        } else if (this.X) {
            this.v = this.B.measureText(this.q);
        } else if (!z) {
            this.q = this.o;
            this.v = fMeasureText;
        } else if (!this.b0) {
            this.q = ":";
            this.v = fMeasureText2;
        }
        if (!this.h) {
            this.w = 0.0f;
        } else if (this.Y) {
            this.w = this.B.measureText(this.r);
        } else if (!this.i) {
            this.w = 0.0f;
        } else if (!z) {
            this.r = this.o;
            this.w = fMeasureText;
        } else if (!this.b0) {
            this.r = ":";
            this.w = fMeasureText2;
        }
        if (!this.i) {
            this.x = 0.0f;
        } else if (this.Z) {
            this.x = this.B.measureText(this.s);
        } else if (!this.j) {
            this.x = 0.0f;
        } else if (!z) {
            this.s = this.o;
            this.x = fMeasureText;
        } else if (!this.b0) {
            this.s = ":";
            this.x = fMeasureText2;
        }
        if (this.j && this.b0 && this.a0) {
            this.y = this.B.measureText(this.t);
        } else {
            this.y = 0.0f;
        }
        int i = l80.i(this.n, 3.0f);
        float f = this.c0;
        boolean z2 = f < 0.0f;
        if (!this.f || this.u <= 0.0f) {
            this.E = 0.0f;
            this.F = 0.0f;
        } else {
            if (this.E < 0.0f) {
                if (z2) {
                    this.E = i;
                } else {
                    this.E = f;
                }
            }
            if (this.F < 0.0f) {
                if (z2) {
                    this.F = i;
                } else {
                    this.F = f;
                }
            }
        }
        if (!this.g || this.v <= 0.0f) {
            this.I = 0.0f;
            this.J = 0.0f;
        } else {
            if (this.I < 0.0f) {
                if (z2) {
                    this.I = i;
                } else {
                    this.I = f;
                }
            }
            if (this.J < 0.0f) {
                if (z2) {
                    this.J = i;
                } else {
                    this.J = f;
                }
            }
        }
        if (!this.h || this.w <= 0.0f) {
            this.K = 0.0f;
            this.L = 0.0f;
        } else {
            if (this.K < 0.0f) {
                if (z2) {
                    this.K = i;
                } else {
                    this.K = f;
                }
            }
            if (!this.i) {
                this.L = 0.0f;
            } else if (this.L < 0.0f) {
                if (z2) {
                    this.L = i;
                } else {
                    this.L = f;
                }
            }
        }
        if (!this.i) {
            this.G = 0.0f;
            this.H = 0.0f;
            this.M = 0.0f;
            return;
        }
        if (this.x > 0.0f) {
            if (this.G < 0.0f) {
                if (z2) {
                    this.G = i;
                } else {
                    this.G = f;
                }
            }
            if (!this.j) {
                this.H = 0.0f;
            } else if (this.H < 0.0f) {
                if (z2) {
                    this.H = i;
                } else {
                    this.H = f;
                }
            }
        } else {
            this.G = 0.0f;
            this.H = 0.0f;
        }
        if (!this.j || this.y <= 0.0f) {
            this.M = 0.0f;
        } else if (this.M < 0.0f) {
            if (z2) {
                this.M = i;
            } else {
                this.M = f;
            }
        }
    }

    public void h() {
        this.A.getTextBounds("00", 0, 2, new Rect());
        this.S = r0.width();
        this.T = r0.height();
        this.U = r0.bottom;
    }

    public void i(Canvas canvas) {
        float f;
        if (this.f) {
            canvas.drawText(l80.k(this.a), (this.j0 / 2.0f) + this.D, this.l0, this.A);
            if (this.u > 0.0f) {
                canvas.drawText(this.p, this.D + this.j0 + this.E, this.N, this.B);
            }
            f = this.D + this.j0 + this.u + this.E + this.F;
        } else {
            f = this.D;
        }
        if (this.g) {
            float f2 = this.k ? this.k0 : this.S;
            canvas.drawText(l80.k(this.b), (f2 / 2.0f) + f, this.l0, this.A);
            if (this.v > 0.0f) {
                canvas.drawText(this.q, f + f2 + this.I, this.O, this.B);
            }
            f = f + f2 + this.v + this.I + this.J;
        }
        if (this.h) {
            canvas.drawText(l80.k(this.c), (this.S / 2.0f) + f, this.l0, this.A);
            if (this.w > 0.0f) {
                canvas.drawText(this.r, this.S + f + this.K, this.P, this.B);
            }
            f = f + this.S + this.w + this.K + this.L;
        }
        if (this.i) {
            canvas.drawText(l80.k(this.d), (this.S / 2.0f) + f, this.l0, this.A);
            if (this.x > 0.0f) {
                canvas.drawText(this.s, this.S + f + this.G, this.Q, this.B);
            }
            if (this.j) {
                float f3 = f + this.S + this.x + this.G + this.H;
                canvas.drawText(l80.j(this.e), (this.S / 2.0f) + f3, this.l0, this.A);
                if (this.y > 0.0f) {
                    canvas.drawText(this.t, f3 + this.S + this.M, this.R, this.B);
                }
            }
        }
    }

    public void j(View view, int i, int i2, int i3, int i4) {
        if (view.getPaddingTop() == view.getPaddingBottom()) {
            this.l0 = ((this.T / 2.0f) + (i2 / 2)) - this.U;
        } else {
            this.l0 = ((i2 - (i2 - r6)) + this.T) - this.U;
        }
        if (this.f && this.u > 0.0f) {
            this.N = d(this.p);
        }
        if (this.g && this.v > 0.0f) {
            this.O = d(this.q);
        }
        if (this.h && this.w > 0.0f) {
            this.P = d(this.r);
        }
        if (this.x > 0.0f) {
            this.Q = d(this.s);
        }
        if (this.j && this.y > 0.0f) {
            this.R = d(this.t);
        }
        this.D = view.getPaddingLeft() == view.getPaddingRight() ? (i - i3) / 2 : view.getPaddingLeft();
    }

    public final boolean k(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6 = false;
        if (!z4) {
            z5 = false;
        }
        if (this.f != z) {
            this.f = z;
            if (z) {
                this.E = this.m0;
                this.F = this.n0;
            }
        }
        if (this.g != z2) {
            this.g = z2;
            if (z2) {
                this.I = this.o0;
                this.J = this.p0;
            }
        }
        if (this.h != z3) {
            this.h = z3;
            if (z3) {
                this.K = this.q0;
                this.L = this.r0;
                this.r = this.v0;
            }
        }
        if (this.i != z4) {
            this.i = z4;
            if (z4) {
                this.G = this.s0;
                this.H = this.t0;
                this.s = this.w0;
            } else {
                this.r = this.v0;
            }
            this.K = this.q0;
            this.L = this.r0;
            z6 = true;
        }
        if (this.j == z5) {
            return z6;
        }
        this.j = z5;
        if (z5) {
            this.M = this.u0;
        } else {
            this.s = this.w0;
        }
        this.G = this.s0;
        this.H = this.t0;
        return true;
    }
}
