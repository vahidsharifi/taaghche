package ir.mservices.presentation.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import defpackage.fm1;
import defpackage.qk2;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class ButtonWithLoading extends FrameLayout {
    public Context a;
    public LProgressWheel b;
    public TextView c;
    public String d;
    public int e;
    public Drawable f;
    public float g;
    public int h;
    public int i;
    public boolean j;
    public float k;
    public View l;

    public class a implements Runnable {
        public final /* synthetic */ boolean a;

        public a(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TransitionDrawable transitionDrawable = (TransitionDrawable) ButtonWithLoading.this.l.getBackground();
            if (this.a) {
                transitionDrawable.startTransition(50);
            } else {
                transitionDrawable.reverseTransition(50);
            }
            ButtonWithLoading.this.setEnabled(this.a);
        }
    }

    public ButtonWithLoading(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fm1.c, 0, 0);
        typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.d = typedArrayObtainStyledAttributes.getString(10);
        this.e = typedArrayObtainStyledAttributes.getColor(11, ContextCompat.getColor(context, R.color.white));
        typedArrayObtainStyledAttributes.getColor(9, ContextCompat.getColor(context, R.color.green_dark));
        this.f = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.getColor(2, ContextCompat.getColor(context, R.color.green_light));
        this.g = typedArrayObtainStyledAttributes.getDimension(12, context.getResources().getDimensionPixelOffset(R.dimen.text_size_medium));
        this.k = typedArrayObtainStyledAttributes.getDimension(3, context.getResources().getDimensionPixelOffset(R.dimen.height_btn));
        this.h = typedArrayObtainStyledAttributes.getColor(5, ContextCompat.getColor(context, R.color.white));
        this.i = typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, qk2.c(1.0f, context));
        this.j = typedArrayObtainStyledAttributes.getBoolean(7, true);
        typedArrayObtainStyledAttributes.getDimension(8, context.getResources().getDimension(R.dimen.radius));
        typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        this.a = context;
        LProgressWheel lProgressWheel = new LProgressWheel(context);
        this.b = lProgressWheel;
        lProgressWheel.setBarColor(this.h);
        this.b.setBarWidth(this.i);
        this.b.setIndeterminate(this.j);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(this.d);
        this.c.setTextColor(this.e);
        this.c.setTextSize(0, this.g);
        this.c.setGravity(17);
        if (getBackground() == null) {
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.design_bookdetails);
            Drawable drawable2 = this.f;
            TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawable2 != null ? (LayerDrawable) drawable2 : (LayerDrawable) ContextCompat.getDrawable(context, R.drawable.design_btn_disable_remove), drawable});
            View view = new View(context);
            this.l = view;
            view.setBackground(transitionDrawable);
            addView(this.l, new ViewGroup.LayoutParams(-1, (int) this.k));
        }
        addView(this.b, new FrameLayout.LayoutParams(qk2.c(18.0f, context), qk2.c(18.0f, context), 17));
        addView(this.c, new FrameLayout.LayoutParams(-1, -2, 17));
        a();
    }

    public final void a() {
        this.b.setVisibility(8);
        this.c.setVisibility(0);
        setEnabled(true);
    }

    public final void b(boolean z) {
        try {
            new Handler(Looper.myLooper()).post(new a(z));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void c() {
        this.c.setVisibility(4);
        this.b.setVisibility(0);
        setEnabled(false);
    }

    public void setProgressBarColor(int i) {
        LProgressWheel lProgressWheel = this.b;
        if (lProgressWheel != null) {
            lProgressWheel.setBarColor(i);
        }
    }

    public void setText(String str) {
        this.d = str;
        this.c.setText(str);
    }

    public void setTextColor(int i) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public void setTextColorStateList(int i) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(ContextCompat.getColorStateList(this.a, i));
        }
    }
}
