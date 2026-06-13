package ir.mservices.presentation.views;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import defpackage.fm1;
import defpackage.qk2;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"HandlerLeak"})
public class TGSwitchButton extends AppCompatCheckBox {
    public float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public float F;
    public int G;

    @SuppressLint({"HandlerLeak"})
    public b H;
    public Paint a;
    public float b;
    public float c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public c i;
    public CompoundButton.OnCheckedChangeListener j;
    public CompoundButton.OnCheckedChangeListener k;
    public boolean l;
    public float m;
    public float n;
    public float o;
    public Bitmap p;
    public Bitmap q;
    public Bitmap r;
    public Bitmap s;
    public Bitmap y;
    public Bitmap z;

    public class a implements Runnable {
        public final /* synthetic */ boolean a;

        public a(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TGSwitchButton.this.setChecked(this.a);
        }
    }

    public class b extends Handler {
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object obj;
            if (message.what == 1000 && (obj = message.obj) != null) {
                ((Runnable) obj).run();
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TGSwitchButton.this.performClick();
        }
    }

    public final class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TGSwitchButton tGSwitchButton = TGSwitchButton.this;
            if (tGSwitchButton.l) {
                TGSwitchButton.b(tGSwitchButton);
                TGSwitchButton tGSwitchButton2 = TGSwitchButton.this;
                tGSwitchButton2.getClass();
                Message message = new Message();
                message.what = 1000;
                message.obj = this;
                tGSwitchButton2.H.sendMessageDelayed(message, 16L);
            }
        }
    }

    public TGSwitchButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    public static void b(TGSwitchButton tGSwitchButton) {
        float f = ((tGSwitchButton.o * 16.0f) / 1000.0f) + tGSwitchButton.n;
        tGSwitchButton.n = f;
        if (f <= 0.0f) {
            tGSwitchButton.l = false;
            tGSwitchButton.n = 0.0f;
            tGSwitchButton.setCheckedDelayed(false);
        } else {
            float f2 = tGSwitchButton.D;
            if (f >= f2) {
                tGSwitchButton.l = false;
                tGSwitchButton.n = f2;
                tGSwitchButton.setCheckedDelayed(true);
            }
        }
        tGSwitchButton.E = tGSwitchButton.n;
        tGSwitchButton.invalidate();
    }

    private void setCheckedDelayed(boolean z) {
        postDelayed(new a(z), 10L);
    }

    public final void c(boolean z) {
        this.l = true;
        this.o = z ? this.m : -this.m;
        this.n = this.E;
        new d().run();
    }

    public float getDefaultBtmHeight() {
        return 24.0f;
    }

    public float getDefaultBtmWidth() {
        return 42.0f;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.f;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawBitmap(this.z, 0.0f, 0.0f, this.a);
        canvas.drawBitmap(this.y, this.E, 0.0f, this.a);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension((int) this.A, (int) this.B);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float fAbs = Math.abs(x - this.c);
        float fAbs2 = Math.abs(y - this.b);
        if (action == 0) {
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            this.c = x;
            this.b = y;
            this.y = this.s;
            this.F = this.f ? this.D : 0.0f;
        } else if (action == 1) {
            this.y = this.r;
            float eventTime = motionEvent.getEventTime() - motionEvent.getDownTime();
            float f = this.e;
            if (fAbs2 >= f || fAbs >= f || eventTime >= this.d) {
                c(this.h);
            } else {
                if (this.i == null) {
                    this.i = new c();
                }
                if (!post(this.i)) {
                    performClick();
                }
            }
        } else if (action == 2) {
            motionEvent.getEventTime();
            motionEvent.getDownTime();
            float x2 = (motionEvent.getX() + this.F) - this.c;
            this.E = x2;
            float f2 = this.D;
            if (x2 >= f2) {
                this.E = f2;
            }
            if (this.E <= 0.0f) {
                this.E = 0.0f;
            }
            this.h = this.E > (this.A / 2.0f) - (this.C / 2.0f);
        }
        invalidate();
        return isEnabled();
    }

    @Override // android.widget.CompoundButton, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean performClick() {
        c(!this.f);
        return true;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.f != z) {
            this.f = z;
            this.E = z ? this.D : 0.0f;
            this.z = z ? this.p : this.q;
            invalidate();
            if (this.g) {
                return;
            }
            this.g = true;
            CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.j;
            if (onCheckedChangeListener != null) {
                onCheckedChangeListener.onCheckedChanged(this, this.f);
            }
            CompoundButton.OnCheckedChangeListener onCheckedChangeListener2 = this.k;
            if (onCheckedChangeListener2 != null) {
                onCheckedChangeListener2.onCheckedChanged(this, this.f);
            }
            this.g = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.j = onCheckedChangeListener;
    }

    public void setOnCheckedChangeWidgetListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.k = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f);
    }

    public TGSwitchButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f = true;
        this.G = 140;
        this.H = new b();
        Paint paint = new Paint();
        this.a = paint;
        paint.setColor(-1);
        Resources resources = context.getResources();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fm1.z);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.G = qk2.c(getDefaultBtmWidth(), context);
        int iC = qk2.c(getDefaultBtmHeight(), context);
        if (dimensionPixelSize <= 0 || dimensionPixelSize2 <= 0) {
            dimensionPixelSize = this.G;
            dimensionPixelSize2 = iC;
        } else {
            float f = this.G / iC;
            float f2 = dimensionPixelSize;
            float f3 = dimensionPixelSize2;
            float f4 = f2 / f3;
            if (f4 > f) {
                dimensionPixelSize = (int) (f3 * f);
            } else if (f4 < f) {
                dimensionPixelSize2 = (int) (f2 / f);
            }
        }
        this.d = ViewConfiguration.getTapTimeout() + ViewConfiguration.getPressedStateDuration();
        this.e = ViewConfiguration.get(context).getScaledTouchSlop();
        this.p = BitmapFactory.decodeResource(resources, ir.mservices.mybook.R.drawable.switch_btn_bg_green);
        this.q = BitmapFactory.decodeResource(resources, ir.mservices.mybook.R.drawable.switch_btn_bg_white);
        this.r = BitmapFactory.decodeResource(resources, ir.mservices.mybook.R.drawable.switch_btn_normal);
        this.s = BitmapFactory.decodeResource(resources, ir.mservices.mybook.R.drawable.switch_btn_pressed);
        this.p = Bitmap.createScaledBitmap(this.p, dimensionPixelSize, dimensionPixelSize2, true);
        this.q = Bitmap.createScaledBitmap(this.q, dimensionPixelSize, dimensionPixelSize2, true);
        this.r = Bitmap.createScaledBitmap(this.r, dimensionPixelSize2, dimensionPixelSize2, true);
        this.s = Bitmap.createScaledBitmap(this.s, dimensionPixelSize2, dimensionPixelSize2, true);
        this.y = this.r;
        this.z = this.f ? this.p : this.q;
        this.A = this.p.getWidth();
        this.B = this.p.getHeight();
        float width = this.r.getWidth();
        this.C = width;
        float f5 = this.A - width;
        this.D = f5;
        this.E = this.f ? f5 : 0.0f;
        this.m = (int) ((resources.getDisplayMetrics().density * 350.0f) + 0.5f);
        new RectF(0.0f, 0.0f, this.A, this.B);
    }
}
