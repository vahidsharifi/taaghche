package com.soundcloud.android.crop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.soundcloud.android.crop.g;
import defpackage.r91;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class CropImageView extends g {
    public ArrayList<r91> l;
    public r91 m;
    public CropImageActivity n;
    public float o;
    public float p;
    public int q;
    public int r;

    public CropImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = new ArrayList<>();
    }

    @Override // com.soundcloud.android.crop.g
    public final void c(float f, float f2) {
        super.c(f, f2);
        for (r91 r91Var : this.l) {
            r91Var.c.postTranslate(f, f2);
            r91Var.b();
        }
    }

    @Override // com.soundcloud.android.crop.g
    public final void f(float f, float f2, float f3) {
        super.f(f, f2, f3);
        for (r91 r91Var : this.l) {
            r91Var.c.set(getUnrotatedMatrix());
            r91Var.b();
        }
    }

    public final void g(r91 r91Var) {
        Rect rect = r91Var.b;
        float fMax = Math.max(1.0f, Math.min((getWidth() / rect.width()) * 0.6f, (getHeight() / rect.height()) * 0.6f) * getScale());
        if (Math.abs(fMax - getScale()) / fMax > 0.1d) {
            float[] fArr = {r91Var.a.centerX(), r91Var.a.centerY()};
            getUnrotatedMatrix().mapPoints(fArr);
            float f = fArr[0];
            float f2 = fArr[1];
            this.j.post(new h(this, System.currentTimeMillis(), getScale(), (fMax - getScale()) / 300.0f, f, f2));
        }
        Rect rect2 = r91Var.b;
        int iMax = Math.max(0, getLeft() - rect2.left);
        int iMin = Math.min(0, getRight() - rect2.right);
        int iMax2 = Math.max(0, getTop() - rect2.top);
        int iMin2 = Math.min(0, getBottom() - rect2.bottom);
        if (iMax == 0) {
            iMax = iMin;
        }
        if (iMax2 == 0) {
            iMax2 = iMin2;
        }
        if (iMax == 0 && iMax2 == 0) {
            return;
        }
        c(iMax, iMax2);
        setImageMatrix(getImageViewMatrix());
    }

    @Override // com.soundcloud.android.crop.g
    public /* bridge */ /* synthetic */ Matrix getUnrotatedMatrix() {
        return super.getUnrotatedMatrix();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        for (r91 r91Var : this.l) {
            r91Var.getClass();
            canvas.save();
            Path path = new Path();
            r91Var.f.setStrokeWidth(r91Var.q);
            if (r91Var.r) {
                Rect rect = new Rect();
                r91Var.h.getDrawingRect(rect);
                path.addRect(new RectF(r91Var.b), Path.Direction.CW);
                r91Var.f.setColor(r91Var.k);
                if (Build.VERSION.SDK_INT != 17) {
                    canvas.clipPath(path, Region.Op.DIFFERENCE);
                    canvas.drawRect(rect, r91Var.e);
                } else {
                    canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), r91Var.b.top, r91Var.e);
                    canvas.drawRect(0.0f, r91Var.b.bottom, canvas.getWidth(), canvas.getHeight(), r91Var.e);
                    Rect rect2 = r91Var.b;
                    canvas.drawRect(0.0f, rect2.top, rect2.left, rect2.bottom, r91Var.e);
                    Rect rect3 = r91Var.b;
                    canvas.drawRect(rect3.right, rect3.top, canvas.getWidth(), r91Var.b.bottom, r91Var.e);
                }
                canvas.restore();
                canvas.drawPath(path, r91Var.f);
                if (r91Var.i) {
                    r91Var.f.setStrokeWidth(1.0f);
                    Rect rect4 = r91Var.b;
                    int i = rect4.right;
                    int i2 = rect4.left;
                    float f = (i - i2) / 3;
                    int i3 = rect4.bottom;
                    int i4 = rect4.top;
                    float f2 = (i3 - i4) / 3;
                    float f3 = i2 + f;
                    canvas.drawLine(f3, i4, f3, i3, r91Var.f);
                    Rect rect5 = r91Var.b;
                    float f4 = (f * 2.0f) + rect5.left;
                    canvas.drawLine(f4, rect5.top, f4, rect5.bottom, r91Var.f);
                    float f5 = r0.top + f2;
                    canvas.drawLine(r91Var.b.left, f5, r0.right, f5, r91Var.f);
                    float f6 = (f2 * 2.0f) + r0.top;
                    canvas.drawLine(r91Var.b.left, f6, r0.right, f6, r91Var.f);
                }
                if (r91Var.j) {
                    r91Var.f.setStrokeWidth(1.0f);
                    canvas.drawOval(new RectF(r91Var.b), r91Var.f);
                }
                int i5 = r91Var.m;
                if (i5 == 2 || (i5 == 1 && r91Var.l == 3)) {
                    Rect rect6 = r91Var.b;
                    int i6 = rect6.left;
                    int iA = defpackage.d.a(rect6.right, i6, 2, i6);
                    int i7 = rect6.top;
                    float fA = defpackage.d.a(rect6.bottom, i7, 2, i7);
                    canvas.drawCircle(i6, fA, r91Var.p, r91Var.g);
                    float f7 = iA;
                    canvas.drawCircle(f7, r91Var.b.top, r91Var.p, r91Var.g);
                    canvas.drawCircle(r91Var.b.right, fA, r91Var.p, r91Var.g);
                    canvas.drawCircle(f7, r91Var.b.bottom, r91Var.p, r91Var.g);
                }
            } else {
                r91Var.f.setColor(ViewCompat.MEASURED_STATE_MASK);
                canvas.drawRect(r91Var.b, r91Var.f);
            }
        }
    }

    @Override // com.soundcloud.android.crop.g, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.e.a != null) {
            for (r91 r91Var : this.l) {
                r91Var.c.set(getUnrotatedMatrix());
                r91Var.b();
                if (r91Var.r) {
                    g(r91Var);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (this.n.j) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            Iterator<r91> it = this.l.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                r91 next = it.next();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                Rect rectA = next.a();
                boolean z = y >= ((float) rectA.top) - 20.0f && y < ((float) rectA.bottom) + 20.0f;
                float f = rectA.left;
                boolean z2 = x >= f - 20.0f && x < ((float) rectA.right) + 20.0f;
                int i = (Math.abs(f - x) >= 20.0f || !z) ? 1 : 3;
                if (Math.abs(rectA.right - x) < 20.0f && z) {
                    i |= 4;
                }
                if (Math.abs(rectA.top - y) < 20.0f && z2) {
                    i |= 8;
                }
                if (Math.abs(rectA.bottom - y) < 20.0f && z2) {
                    i |= 16;
                }
                if (i == 1 && rectA.contains((int) x, (int) y)) {
                    i = 32;
                }
                if (i != 1) {
                    this.q = i;
                    this.m = next;
                    this.o = motionEvent.getX();
                    this.p = motionEvent.getY();
                    this.r = motionEvent.getPointerId(motionEvent.getActionIndex());
                    r91 r91Var = this.m;
                    int i2 = i != 32 ? 3 : 2;
                    if (i2 != r91Var.l) {
                        r91Var.l = i2;
                        r91Var.h.invalidate();
                    }
                }
            }
        } else if (action == 1) {
            r91 r91Var2 = this.m;
            if (r91Var2 != null) {
                g(r91Var2);
                r91 r91Var3 = this.m;
                if (1 != r91Var3.l) {
                    r91Var3.l = 1;
                    r91Var3.h.invalidate();
                }
            }
            this.m = null;
            a();
        } else if (action == 2) {
            if (this.m != null && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.r) {
                r91 r91Var4 = this.m;
                int i3 = this.q;
                float x2 = motionEvent.getX() - this.o;
                float y2 = motionEvent.getY() - this.p;
                Rect rectA2 = r91Var4.a();
                if (i3 == 32) {
                    float fWidth = (r91Var4.a.width() / rectA2.width()) * x2;
                    float fHeight = (r91Var4.a.height() / rectA2.height()) * y2;
                    Rect rect = new Rect(r91Var4.b);
                    r91Var4.a.offset(fWidth, fHeight);
                    RectF rectF = r91Var4.a;
                    rectF.offset(Math.max(0.0f, r91Var4.d.left - rectF.left), Math.max(0.0f, r91Var4.d.top - r91Var4.a.top));
                    RectF rectF2 = r91Var4.a;
                    rectF2.offset(Math.min(0.0f, r91Var4.d.right - rectF2.right), Math.min(0.0f, r91Var4.d.bottom - r91Var4.a.bottom));
                    Rect rectA3 = r91Var4.a();
                    r91Var4.b = rectA3;
                    rect.union(rectA3);
                    int i4 = -((int) r91Var4.p);
                    rect.inset(i4, i4);
                    r91Var4.h.invalidate(rect);
                } else {
                    if ((i3 & 6) == 0) {
                        x2 = 0.0f;
                    }
                    if ((i3 & 24) == 0) {
                        y2 = 0.0f;
                    }
                    float fWidth2 = (r91Var4.a.width() / rectA2.width()) * x2;
                    float fHeight2 = (r91Var4.a.height() / rectA2.height()) * y2;
                    float fWidth3 = ((i3 & 2) != 0 ? -1 : 1) * fWidth2;
                    float fHeight3 = ((i3 & 8) == 0 ? 1 : -1) * fHeight2;
                    if (r91Var4.n) {
                        if (fWidth3 != 0.0f) {
                            fHeight3 = fWidth3 / r91Var4.o;
                        } else if (fHeight3 != 0.0f) {
                            fWidth3 = r91Var4.o * fHeight3;
                        }
                    }
                    RectF rectF3 = new RectF(r91Var4.a);
                    if (fWidth3 > 0.0f) {
                        if ((fWidth3 * 2.0f) + rectF3.width() > r91Var4.d.width()) {
                            fWidth3 = (r91Var4.d.width() - rectF3.width()) / 2.0f;
                            if (r91Var4.n) {
                                fHeight3 = fWidth3 / r91Var4.o;
                            }
                        }
                    }
                    if (fHeight3 > 0.0f) {
                        if ((fHeight3 * 2.0f) + rectF3.height() > r91Var4.d.height()) {
                            fHeight3 = (r91Var4.d.height() - rectF3.height()) / 2.0f;
                            if (r91Var4.n) {
                                fWidth3 = r91Var4.o * fHeight3;
                            }
                        }
                    }
                    rectF3.inset(-fWidth3, -fHeight3);
                    if (rectF3.width() < 25.0f) {
                        rectF3.inset((-(25.0f - rectF3.width())) / 2.0f, 0.0f);
                    }
                    float f2 = r91Var4.n ? 25.0f / r91Var4.o : 25.0f;
                    if (rectF3.height() < f2) {
                        rectF3.inset(0.0f, (-(f2 - rectF3.height())) / 2.0f);
                    }
                    float f3 = rectF3.left;
                    RectF rectF4 = r91Var4.d;
                    float f4 = rectF4.left;
                    if (f3 < f4) {
                        rectF3.offset(f4 - f3, 0.0f);
                    } else {
                        float f5 = rectF3.right;
                        float f6 = rectF4.right;
                        if (f5 > f6) {
                            rectF3.offset(-(f5 - f6), 0.0f);
                        }
                    }
                    float f7 = rectF3.top;
                    RectF rectF5 = r91Var4.d;
                    float f8 = rectF5.top;
                    if (f7 < f8) {
                        rectF3.offset(0.0f, f8 - f7);
                    } else {
                        float f9 = rectF3.bottom;
                        float f10 = rectF5.bottom;
                        if (f9 > f10) {
                            rectF3.offset(0.0f, -(f9 - f10));
                        }
                    }
                    r91Var4.a.set(rectF3);
                    r91Var4.b = r91Var4.a();
                    r91Var4.h.invalidate();
                }
                this.o = motionEvent.getX();
                this.p = motionEvent.getY();
            }
            if (getScale() == 1.0f) {
                a();
            }
        }
        return true;
    }

    @Override // com.soundcloud.android.crop.g, android.widget.ImageView
    public /* bridge */ /* synthetic */ void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
    }

    @Override // com.soundcloud.android.crop.g
    public /* bridge */ /* synthetic */ void setRecycler(g.b bVar) {
        super.setRecycler(bVar);
    }

    public CropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.l = new ArrayList<>();
    }
}
