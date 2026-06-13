package defpackage;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class cw0 extends RelativeLayout implements View.OnClickListener {
    public TextView a;
    public View b;
    public View c;
    public boolean d;
    public int e;
    public int f;
    public int g;
    public c h;
    public int i;
    public float j;
    public boolean k;
    public boolean l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean q;
    public e r;

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            cw0.this.clearAnimation();
            cw0 cw0Var = cw0.this;
            cw0Var.k = false;
            if (cw0Var.d) {
                cw0Var.a.setMaxLines(cw0Var.g);
                cw0 cw0Var2 = cw0.this;
                cw0Var2.a.setEllipsize(cw0Var2.l ? TextUtils.TruncateAt.END : null);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            cw0 cw0Var = cw0.this;
            cw0Var.a.setAlpha(cw0Var.j);
            e eVar = cw0.this.r;
            if (eVar != null) {
                eVar.a();
                cw0 cw0Var2 = cw0.this;
                if (cw0Var2.d) {
                    cw0Var2.c.setBackground(null);
                    return;
                }
                View view = cw0Var2.c;
                try {
                    view.setBackground(ContextCompat.getDrawable(view.getContext(), R.drawable.design_background_gradient_white));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public class b extends Animation {
        public final View a;
        public final int b;
        public final int c;

        public b(View view, int i, int i2) {
            this.a = view;
            this.b = i;
            this.c = i2;
            setDuration(cw0.this.i);
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f, Transformation transformation) {
            int i = this.c;
            int i2 = (int) (((i - r0) * f) + this.b);
            cw0.this.a.setMaxHeight(i2);
            if (Float.compare(cw0.this.j, 1.0f) != 0) {
                cw0 cw0Var = cw0.this;
                TextView textView = cw0Var.a;
                float f2 = cw0Var.j;
                textView.setAlpha(((1.0f - f2) * f) + f2);
            }
            this.a.getLayoutParams().height = i2;
        }

        @Override // android.view.animation.Animation
        public final void initialize(int i, int i2, int i3, int i4) {
            super.initialize(i, i2, i3, i4);
        }

        @Override // android.view.animation.Animation
        public final boolean willChangeBounds() {
            return true;
        }
    }

    public interface c {
        void a(boolean z);

        void b(View view);
    }

    public static class d implements c {
        public final Drawable a;
        public final Drawable b;
        public ImageButton c;

        public d(Drawable drawable, Drawable drawable2) {
            this.a = drawable;
            this.b = drawable2;
        }

        @Override // cw0.c
        public final void a(boolean z) {
            ImageButton imageButton = this.c;
            if (imageButton != null) {
                imageButton.setImageDrawable(z ? this.a : this.b);
            }
        }

        @Override // cw0.c
        public final void b(View view) {
            this.c = (ImageButton) view;
        }
    }

    public interface e {
        void a();
    }

    public static class f implements c {
        public final String a;
        public final String b;
        public TextView c;

        public f(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // cw0.c
        public final void a(boolean z) {
            this.c.setText(z ? this.a : this.b);
        }

        @Override // cw0.c
        public final void b(View view) {
            this.c = (TextView) view;
        }
    }

    public cw0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = true;
        c(attributeSet);
    }

    @TargetApi(21)
    public static Drawable a(@NonNull Context context) {
        Resources resources = context.getResources();
        return Build.VERSION.SDK_INT >= 21 ? resources.getDrawable(R.drawable.ic_arrow_down, context.getTheme()) : resources.getDrawable(R.drawable.ic_arrow_down);
    }

    public static int b(@NonNull TextView textView, int i) {
        return textView.getCompoundPaddingBottom() + textView.getCompoundPaddingTop() + textView.getLayout().getLineTop(i);
    }

    public final void c(AttributeSet attributeSet) {
        c dVar;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, g61.b);
        this.g = typedArrayObtainStyledAttributes.getInt(10, 8);
        this.i = typedArrayObtainStyledAttributes.getInt(1, 400);
        this.j = typedArrayObtainStyledAttributes.getFloat(0, 1.0f);
        this.m = typedArrayObtainStyledAttributes.getResourceId(9, 0);
        this.n = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.o = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.p = typedArrayObtainStyledAttributes.getBoolean(7, true);
        this.l = typedArrayObtainStyledAttributes.getBoolean(3, false);
        Context context = getContext();
        int i = typedArrayObtainStyledAttributes.getInt(8, 0);
        if (i == 0) {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(2);
            if (drawable == null) {
                drawable = a(context);
            }
            if (drawable2 == null) {
                drawable2 = a(context);
            }
            dVar = new d(drawable, drawable2);
        } else {
            if (i != 1) {
                throw new IllegalStateException("Must be of enum: ExpandableTextView_expandToggleType, one of EXPAND_INDICATOR_IMAGE_BUTTON or EXPAND_INDICATOR_TEXT_VIEW.");
            }
            dVar = new f(typedArrayObtainStyledAttributes.getString(6), typedArrayObtainStyledAttributes.getString(2));
        }
        this.h = dVar;
        typedArrayObtainStyledAttributes.recycle();
        setVisibility(8);
    }

    @Nullable
    public CharSequence getText() {
        TextView textView = this.a;
        return textView == null ? "" : textView.getText();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View view2 = this.b;
        if ((view2 == null || view2.getVisibility() == 0) && this.q) {
            boolean z = !this.d;
            this.d = z;
            this.h.a(z);
            this.k = true;
            b bVar = this.d ? new b(this.a, this.f, this.e) : new b(this.a, this.e, this.f);
            bVar.setFillAfter(true);
            bVar.setAnimationListener(new a());
            clearAnimation();
            startAnimation(bVar);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        TextView textView = (TextView) findViewById(this.m);
        this.a = textView;
        textView.setEllipsize(this.l ? TextUtils.TruncateAt.END : null);
        if (this.p) {
            this.a.setOnClickListener(this);
        } else {
            this.a.setOnClickListener(null);
        }
        this.b = findViewById(this.n);
        this.c = findViewById(this.o);
        this.h.b(this.b);
        this.h.a(this.d);
        View view = this.b;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.k;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (getVisibility() == 8) {
            super.onMeasure(i, i2);
            return;
        }
        this.a.measure(i, 0);
        TextView textView = this.a;
        this.f = b(textView, textView.getLineCount());
        int lineCount = this.a.getLineCount();
        int i3 = this.g;
        if (lineCount <= i3) {
            this.q = false;
            TextView textView2 = this.a;
            this.e = b(textView2, textView2.getLineCount());
            View view = this.b;
            if (view != null) {
                view.setVisibility(8);
            }
            if (!this.k) {
                this.a.getLayoutParams().height = this.e;
                this.c.setBackground(null);
            }
        } else {
            this.q = true;
            if (this.d) {
                this.a.setMaxLines(i3);
                if (!this.k) {
                    this.a.getLayoutParams().height = this.e;
                    View view2 = this.c;
                    try {
                        view2.setBackground(ContextCompat.getDrawable(view2.getContext(), R.drawable.design_background_gradient_white));
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            } else {
                this.a.setMaxLines(Integer.MAX_VALUE);
                if (!this.k) {
                    this.a.getLayoutParams().height = this.f;
                    this.c.setBackground(null);
                }
            }
            this.e = b(this.a, this.g);
            View view3 = this.b;
            if (view3 != null) {
                view3.setVisibility(0);
            }
        }
        super.onMeasure(i, i2);
    }

    public void setOnExpandStateChangeListener(@Nullable e eVar) {
        this.r = eVar;
    }

    public void setText(@Nullable CharSequence charSequence) {
        this.a.setText(charSequence);
        setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        clearAnimation();
        getLayoutParams().height = -2;
        requestLayout();
    }

    @TargetApi(11)
    public cw0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = true;
        c(attributeSet);
    }
}
