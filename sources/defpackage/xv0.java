package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.LinearLayout;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class xv0 extends LinearLayout {
    public final int a;
    public final int b;
    public View c;
    public TextView d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public int i;
    public boolean j;
    public d k;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            xv0 xv0Var = xv0.this;
            xv0Var.f = xv0Var.d.getHeight();
            xv0 xv0Var2 = xv0.this;
            if (xv0Var2.f == 0) {
                xv0.this.d.measure(View.MeasureSpec.makeMeasureSpec((qk2.j(xv0Var2.getContext()) - xv0.this.d.getPaddingLeft()) - xv0.this.d.getPaddingRight(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
                xv0 xv0Var3 = xv0.this;
                xv0Var3.f = xv0Var3.d.getMeasuredHeight();
            }
            ViewGroup.LayoutParams layoutParams = xv0.this.d.getLayoutParams();
            xv0 xv0Var4 = xv0.this;
            layoutParams.height = xv0Var4.f;
            xv0Var4.d.setLayoutParams(layoutParams);
            xv0.this.d.setMaxLines(100);
        }
    }

    public class b implements d {
    }

    public class c extends Animation {
        public final int a;
        public final int b;

        public c(int i, int i2) {
            this.a = i;
            this.b = i2 - i;
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f, Transformation transformation) {
            ViewGroup.LayoutParams layoutParams = xv0.this.d.getLayoutParams();
            layoutParams.height = (int) ((this.b * f) + this.a);
            xv0.this.d.setLayoutParams(layoutParams);
        }

        @Override // android.view.animation.Animation
        public final boolean willChangeBounds() {
            return true;
        }
    }

    public interface d {
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            c cVar;
            if (xv0.this.e) {
                xv0 xv0Var = xv0.this;
                cVar = xv0Var.new c(xv0Var.h, xv0Var.f);
                xv0.this.k.getClass();
            } else {
                xv0 xv0Var2 = xv0.this;
                cVar = xv0Var2.new c(xv0Var2.f, xv0Var2.h);
                xv0.this.k.getClass();
            }
            cVar.setDuration(xv0.this.i);
            xv0.this.d.startAnimation(cVar);
            xv0.this.e = !r4.e;
        }
    }

    public xv0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = false;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = true;
        this.k = new b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fm1.j, 0, 0);
        this.g = typedArrayObtainStyledAttributes.getInteger(2, 5);
        this.i = typedArrayObtainStyledAttributes.getInteger(0, 500);
        this.j = typedArrayObtainStyledAttributes.getBoolean(1, true);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        if (resourceId == 0) {
            throw new IllegalArgumentException("The handle attribute is required and must refer to a valid child.");
        }
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        if (resourceId2 == 0) {
            throw new IllegalArgumentException("The content attribute is required and must refer to a valid child.");
        }
        this.a = resourceId;
        this.b = resourceId2;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(this.a);
        this.c = viewFindViewById;
        if (viewFindViewById == null) {
            throw new IllegalArgumentException("The handle attribute is must refer to an existing child.");
        }
        TextView textView = (TextView) findViewById(this.b);
        this.d = textView;
        if (textView == null) {
            throw new IllegalArgumentException("The content attribute must refer to an existing child.");
        }
        this.c.setOnClickListener(new e());
        this.d.setOnClickListener(new e());
        this.d.setMaxLines(this.g);
        this.d.post(new a());
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, 0);
        this.h = this.d.getMeasuredHeight();
        if (this.d.getLineCount() <= this.g) {
            if (this.j) {
                this.c.setVisibility(4);
            }
            this.d.setClickable(false);
            this.c.setClickable(false);
        } else {
            this.c.setVisibility(0);
            this.d.setClickable(true);
            this.c.setClickable(true);
        }
        super.onMeasure(i, i2);
    }

    public void setAnimationDuration(int i) {
        this.i = i;
    }

    public void setCollapsedHeight(int i) {
        this.f = i;
    }

    public void setExpanded(boolean z) {
        this.e = z;
        int i = z ? this.h : this.f;
        ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
        layoutParams.height = i;
        this.d.setLayoutParams(layoutParams);
    }

    public void setOnExpandListener(d dVar) {
        this.k = dVar;
    }
}
