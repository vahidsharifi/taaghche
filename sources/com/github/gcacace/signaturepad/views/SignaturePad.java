package com.github.gcacace.signaturepad.views;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.ViewCompat;
import com.radaee.util.CaptureSignature;
import defpackage.a8;
import defpackage.ai3;
import defpackage.bn1;
import defpackage.el;
import defpackage.i0;
import defpackage.kl3;
import defpackage.yh3;
import defpackage.zh3;
import defpackage.zt3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SignaturePad extends View {
    public List<kl3> a;
    public float b;
    public float c;
    public float d;
    public float e;
    public RectF f;
    public final yh3 g;
    public List<kl3> h;
    public bn1 i;
    public el j;
    public int k;
    public int l;
    public float m;
    public b n;
    public boolean o;
    public long p;
    public int q;
    public Paint r;
    public Bitmap s;
    public Canvas y;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ Bitmap a;

        public a(Bitmap bitmap) {
            this.a = bitmap;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            SignaturePad.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            SignaturePad.this.setSignatureBitmap(this.a);
        }
    }

    public interface b {
    }

    public SignaturePad(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = new yh3();
        this.h = new ArrayList();
        this.i = new bn1(1);
        this.j = new el();
        this.r = new Paint();
        this.s = null;
        this.y = null;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, a8.c, 0, 0);
        try {
            this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, d(3.0f));
            this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, d(7.0f));
            this.r.setColor(typedArrayObtainStyledAttributes.getColor(1, ViewCompat.MEASURED_STATE_MASK));
            this.m = typedArrayObtainStyledAttributes.getFloat(4, 0.9f);
            this.o = typedArrayObtainStyledAttributes.getBoolean(0, false);
            typedArrayObtainStyledAttributes.recycle();
            this.r.setAntiAlias(true);
            this.r.setStyle(Paint.Style.STROKE);
            this.r.setStrokeCap(Paint.Cap.ROUND);
            this.r.setStrokeJoin(Paint.Join.ROUND);
            this.f = new RectF();
            c();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    private void setIsEmpty(boolean z) {
        b bVar = this.n;
        if (bVar != null) {
            if (z) {
                CaptureSignature.a aVar = (CaptureSignature.a) bVar;
                CaptureSignature.this.mSaveButton.setEnabled(false);
                CaptureSignature.this.mClearButton.setEnabled(false);
            } else {
                CaptureSignature.a aVar2 = (CaptureSignature.a) bVar;
                if (CaptureSignature.CaptureSignatureListener.getSignature() != null) {
                    CaptureSignature.CaptureSignatureListener.getSignature().recycle();
                    CaptureSignature.CaptureSignatureListener.setSignature(null);
                }
                CaptureSignature.this.mSaveButton.setEnabled(true);
                CaptureSignature.this.mClearButton.setEnabled(true);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<kl3>] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<kl3>] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.ArrayList, java.util.List<kl3>] */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.util.ArrayList, java.util.List<kl3>] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList, java.util.List<kl3>] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.ArrayList, java.util.List<kl3>] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList, java.util.List<kl3>] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.ArrayList, java.util.List<kl3>] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.ArrayList, java.util.List<kl3>] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList, java.util.List<kl3>] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.ArrayList, java.util.List<kl3>] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.ArrayList, java.util.List<kl3>] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.ArrayList, java.util.List<kl3>] */
    public final void a(kl3 kl3Var) {
        kl3 kl3Var2;
        double d;
        this.a.add(kl3Var);
        int size = this.a.size();
        if (size <= 3) {
            if (size == 1) {
                kl3 kl3Var3 = (kl3) this.a.get(0);
                this.a.add(f(kl3Var3.a, kl3Var3.b));
                return;
            }
            return;
        }
        bn1 bn1VarB = b((kl3) this.a.get(0), (kl3) this.a.get(1), (kl3) this.a.get(2));
        kl3 kl3Var4 = (kl3) bn1VarB.b;
        g((kl3) bn1VarB.a);
        bn1 bn1VarB2 = b((kl3) this.a.get(1), (kl3) this.a.get(2), (kl3) this.a.get(3));
        kl3 kl3Var5 = (kl3) bn1VarB2.a;
        g((kl3) bn1VarB2.b);
        el elVar = this.j;
        kl3 kl3Var6 = (kl3) this.a.get(1);
        kl3 kl3Var7 = (kl3) this.a.get(2);
        elVar.a = kl3Var6;
        elVar.b = kl3Var4;
        elVar.c = kl3Var5;
        elVar.d = kl3Var7;
        kl3Var7.getClass();
        float fSqrt = ((float) Math.sqrt(Math.pow(kl3Var6.b - kl3Var7.b, 2.0d) + Math.pow(kl3Var6.a - kl3Var7.a, 2.0d))) / (kl3Var7.c - kl3Var6.c);
        if (fSqrt != fSqrt) {
            fSqrt = 0.0f;
        }
        if (Float.isNaN(fSqrt)) {
            fSqrt = 0.0f;
        }
        float f = this.m;
        float f2 = ((1.0f - f) * this.d) + (fSqrt * f);
        float fMax = Math.max(this.l / (f2 + 1.0f), this.k);
        float f3 = this.e;
        yh3 yh3Var = this.g;
        yh3Var.getClass();
        Integer numValueOf = Integer.valueOf(Math.round((f3 + fMax) / 2.0f));
        ai3 ai3Var = new ai3(elVar.a);
        kl3 kl3Var8 = elVar.b;
        Integer numValueOf2 = Integer.valueOf(Math.round(kl3Var8.a));
        Integer numValueOf3 = Integer.valueOf(Math.round(kl3Var8.b));
        kl3 kl3Var9 = elVar.c;
        Integer numValueOf4 = Integer.valueOf(Math.round(kl3Var9.a));
        Integer numValueOf5 = Integer.valueOf(Math.round(kl3Var9.b));
        ai3 ai3Var2 = new ai3(elVar.d);
        if (!(yh3Var.b != null)) {
            yh3Var.b = new zh3(ai3Var, numValueOf);
        }
        if (ai3Var.equals(yh3Var.b.d) && numValueOf.equals(yh3Var.b.b)) {
            kl3Var2 = kl3Var5;
        } else {
            kl3Var2 = kl3Var5;
            yh3Var.a.append(yh3Var.b);
            yh3Var.b = new zh3(ai3Var, numValueOf);
        }
        zh3 zh3Var = yh3Var.b;
        StringBuilder sb = zh3Var.a;
        ai3 ai3Var3 = zh3Var.d;
        int iIntValue = numValueOf2.intValue() - ai3Var3.a.intValue();
        int iIntValue2 = numValueOf3.intValue() - ai3Var3.b.intValue();
        String str = Integer.valueOf(iIntValue) + "," + Integer.valueOf(iIntValue2);
        ai3 ai3Var4 = zh3Var.d;
        int iIntValue3 = numValueOf4.intValue() - ai3Var4.a.intValue();
        int iIntValue4 = numValueOf5.intValue() - ai3Var4.b.intValue();
        String str2 = str + " " + (Integer.valueOf(iIntValue3) + "," + Integer.valueOf(iIntValue4)) + " " + ai3Var2.a(zh3Var.d) + " ";
        if ("c0 0 0 0 0 0".equals(str2)) {
            str2 = "";
        }
        sb.append(str2);
        zh3Var.d = ai3Var2;
        e();
        float strokeWidth = this.r.getStrokeWidth();
        float f4 = fMax - f3;
        double d2 = 0.0d;
        double d3 = 0.0d;
        int i = 0;
        float f5 = 0.0f;
        while (i <= 10) {
            float f6 = i / 10;
            float f7 = f3;
            double dA = elVar.a(f6, elVar.a.a, elVar.b.a, elVar.c.a, elVar.d.a);
            double dA2 = elVar.a(f6, elVar.a.b, elVar.b.b, elVar.c.b, elVar.d.b);
            if (i > 0) {
                double d4 = dA - d2;
                double d5 = dA2 - d3;
                d = dA2;
                double d6 = f5;
                double dSqrt = Math.sqrt((d5 * d5) + (d4 * d4));
                Double.isNaN(d6);
                Double.isNaN(d6);
                Double.isNaN(d6);
                Double.isNaN(d6);
                f5 = (float) (dSqrt + d6);
            } else {
                d = dA2;
            }
            i++;
            d3 = d;
            f3 = f7;
            d2 = dA;
        }
        float f8 = f3;
        float fFloor = (float) Math.floor(f5);
        int i2 = 0;
        while (true) {
            float f9 = i2;
            if (f9 >= fFloor) {
                this.r.setStrokeWidth(strokeWidth);
                this.d = f2;
                this.e = fMax;
                g((kl3) this.a.remove(0));
                g(kl3Var4);
                g(kl3Var2);
                return;
            }
            float f10 = f9 / fFloor;
            float f11 = f10 * f10;
            float f12 = f11 * f10;
            float f13 = 1.0f - f10;
            float f14 = f13 * f13;
            float f15 = f14 * f13;
            kl3 kl3Var10 = elVar.a;
            float f16 = fFloor;
            float f17 = kl3Var10.a * f15;
            float f18 = f14 * 3.0f * f10;
            kl3 kl3Var11 = elVar.b;
            kl3 kl3Var12 = kl3Var4;
            float f19 = (kl3Var11.a * f18) + f17;
            float f20 = f13 * 3.0f * f11;
            kl3 kl3Var13 = elVar.c;
            float f21 = (kl3Var13.a * f20) + f19;
            kl3 kl3Var14 = elVar.d;
            el elVar2 = elVar;
            float f22 = (kl3Var14.a * f12) + f21;
            float f23 = (kl3Var14.b * f12) + (f20 * kl3Var13.b) + (f18 * kl3Var11.b) + (f15 * kl3Var10.b);
            this.r.setStrokeWidth((f12 * f4) + f8);
            this.y.drawPoint(f22, f23, this.r);
            RectF rectF = this.f;
            if (f22 < rectF.left) {
                rectF.left = f22;
            } else if (f22 > rectF.right) {
                rectF.right = f22;
            }
            if (f23 < rectF.top) {
                rectF.top = f23;
            } else if (f23 > rectF.bottom) {
                rectF.bottom = f23;
            }
            i2++;
            kl3Var4 = kl3Var12;
            fFloor = f16;
            elVar = elVar2;
        }
    }

    public final bn1 b(kl3 kl3Var, kl3 kl3Var2, kl3 kl3Var3) {
        float f = kl3Var.a;
        float f2 = kl3Var2.a;
        float f3 = f - f2;
        float f4 = kl3Var.b;
        float f5 = kl3Var2.b;
        float f6 = f4 - f5;
        float f7 = kl3Var3.a;
        float f8 = f2 - f7;
        float f9 = kl3Var3.b;
        float f10 = f5 - f9;
        float f11 = (f + f2) / 2.0f;
        float f12 = (f4 + f5) / 2.0f;
        float f13 = (f2 + f7) / 2.0f;
        float f14 = (f5 + f9) / 2.0f;
        float fSqrt = (float) Math.sqrt((f6 * f6) + (f3 * f3));
        float fSqrt2 = (float) Math.sqrt((f10 * f10) + (f8 * f8));
        float f15 = f11 - f13;
        float f16 = f12 - f14;
        float f17 = fSqrt2 / (fSqrt + fSqrt2);
        if (Float.isNaN(f17)) {
            f17 = 0.0f;
        }
        float f18 = kl3Var2.a - ((f15 * f17) + f13);
        float f19 = kl3Var2.b - ((f16 * f17) + f14);
        bn1 bn1Var = this.i;
        kl3 kl3VarF = f(f11 + f18, f12 + f19);
        kl3 kl3VarF2 = f(f13 + f18, f14 + f19);
        bn1Var.a = kl3VarF;
        bn1Var.b = kl3VarF2;
        return bn1Var;
    }

    public final void c() {
        this.g.a();
        this.a = new ArrayList();
        this.d = 0.0f;
        this.e = (this.k + this.l) / 2;
        if (this.s != null) {
            this.s = null;
            e();
        }
        setIsEmpty(true);
        invalidate();
    }

    public final int d(float f) {
        return Math.round(getContext().getResources().getDisplayMetrics().density * f);
    }

    public final void e() {
        if (this.s == null) {
            this.s = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            this.y = new Canvas(this.s);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<kl3>] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<kl3>] */
    public final kl3 f(float f, float f2) {
        int size = this.h.size();
        kl3 kl3Var = size == 0 ? new kl3() : (kl3) this.h.remove(size - 1);
        kl3Var.a = f;
        kl3Var.b = f2;
        kl3Var.c = System.currentTimeMillis();
        return kl3Var;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<kl3>] */
    public final void g(kl3 kl3Var) {
        this.h.add(kl3Var);
    }

    public Bitmap getSignatureBitmap() {
        Bitmap transparentSignatureBitmap = getTransparentSignatureBitmap();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(transparentSignatureBitmap.getWidth(), transparentSignatureBitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        canvas.drawBitmap(transparentSignatureBitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapCreateBitmap;
    }

    public String getSignatureSvg() {
        int width = getTransparentSignatureBitmap().getWidth();
        int height = getTransparentSignatureBitmap().getHeight();
        yh3 yh3Var = this.g;
        zh3 zh3Var = yh3Var.b;
        if (zh3Var != null) {
            yh3Var.a.append(zh3Var);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"no\"?>\n");
        sb.append("<svg xmlns=\"http://www.w3.org/2000/svg\" version=\"1.2\" baseProfile=\"tiny\" ");
        sb.append("height=\"");
        sb.append(height);
        sb.append("\" ");
        sb.append("width=\"");
        sb.append(width);
        sb.append("\">");
        sb.append("<g ");
        i0.d(sb, "stroke-linejoin=\"round\" ", "stroke-linecap=\"round\" ", "fill=\"none\" ", "stroke=\"black\"");
        sb.append(">");
        sb.append((CharSequence) yh3Var.a);
        sb.append("</g>");
        sb.append("</svg>");
        return sb.toString();
    }

    public Bitmap getTransparentSignatureBitmap() {
        e();
        return this.s;
    }

    public final void h(float f, float f2) {
        this.f.left = Math.min(this.b, f);
        this.f.right = Math.max(this.b, f);
        this.f.top = Math.min(this.c, f2);
        this.f.bottom = Math.max(this.c, f2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap = this.s;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.r);
        }
    }

    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.ArrayList, java.util.List<kl3>] */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!isEnabled()) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
            this.a.clear();
            if (this.o) {
                if (this.p != 0 && System.currentTimeMillis() - this.p > 200) {
                    this.q = 0;
                }
                int i = this.q + 1;
                this.q = i;
                if (i == 1) {
                    this.p = System.currentTimeMillis();
                } else if (i == 2 && System.currentTimeMillis() - this.p < 200) {
                    c();
                    z = true;
                }
            }
            if (!z) {
                this.b = x;
                this.c = y;
                a(f(x, y));
                h(x, y);
                a(f(x, y));
            }
        } else if (action != 1) {
            if (action != 2) {
                return false;
            }
            h(x, y);
            a(f(x, y));
        } else {
            h(x, y);
            a(f(x, y));
            getParent().requestDisallowInterceptTouchEvent(true);
            setIsEmpty(false);
        }
        RectF rectF = this.f;
        float f = rectF.left;
        float f2 = this.l;
        invalidate((int) (f - f2), (int) (rectF.top - f2), (int) (rectF.right + f2), (int) (rectF.bottom + f2));
        return true;
    }

    public void setMaxWidth(float f) {
        this.l = d(f);
    }

    public void setMinWidth(float f) {
        this.k = d(f);
    }

    public void setOnSignedListener(b bVar) {
        this.n = bVar;
    }

    public void setPenColor(int i) {
        this.r.setColor(i);
    }

    public void setPenColorRes(int i) {
        try {
            setPenColor(getResources().getColor(i));
        } catch (Resources.NotFoundException unused) {
            setPenColor(Color.parseColor("#000000"));
        }
    }

    public void setSignatureBitmap(Bitmap bitmap) {
        if (!zt3.a(this)) {
            getViewTreeObserver().addOnGlobalLayoutListener(new a(bitmap));
            return;
        }
        c();
        e();
        RectF rectF = new RectF();
        RectF rectF2 = new RectF();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int width2 = getWidth();
        int height2 = getHeight();
        rectF.set(0.0f, 0.0f, width, height);
        rectF2.set(0.0f, 0.0f, width2, height2);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        new Canvas(this.s).drawBitmap(bitmap, matrix, null);
        setIsEmpty(false);
        invalidate();
    }

    public void setVelocityFilterWeight(float f) {
        this.m = f;
    }
}
