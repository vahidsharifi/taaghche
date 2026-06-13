package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import carbon.widget.FrameLayout;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class at extends FrameLayout {
    public LProgressWheel U;
    public TextView V;
    public a W;
    public GradientDrawable a0;

    public static class a {
        public LinearLayout.LayoutParams a;
        public Drawable b;
        public String c;
        public int d;
        public float e;
        public boolean f;
        public int g;
        public int h;
        public int i;
        public float j;
    }

    public at(@NonNull Context context, a aVar) {
        super(context);
        this.W = aVar;
        setElevation(qk2.c(4.0f, context));
        this.W.g = context.getResources().getColor(R.color.white);
        this.W.h = qk2.c(1.0f, context);
        a aVar2 = this.W;
        aVar2.f = true;
        aVar2.i = qk2.c(12.0f, context);
        this.W.e = context.getResources().getDimension(R.dimen.text_size_small);
        this.W.d = context.getResources().getColor(R.color.white);
        LProgressWheel lProgressWheel = new LProgressWheel(context);
        this.U = lProgressWheel;
        lProgressWheel.setBarColor(this.W.g);
        int i = this.W.i;
        FrameLayout.d dVar = new FrameLayout.d(i, i);
        ((FrameLayout.LayoutParams) dVar).gravity = 17;
        this.U.setLayoutParams(dVar);
        this.U.setBarWidth(this.W.h);
        this.U.setIndeterminate(this.W.f);
        this.V = new TextView(context);
        FrameLayout.d dVar2 = new FrameLayout.d(-2, -2);
        ((FrameLayout.LayoutParams) dVar2).gravity = 17;
        this.V.setLayoutParams(dVar2);
        this.V.setText(this.W.c);
        this.V.setTextColor(this.W.d);
        this.V.setTextSize(0, this.W.e);
        this.V.setGravity(17);
        setLayoutParams(this.W.a);
        setCornerRadius(this.W.a.height / 2);
        Drawable drawable = this.W.b;
        if (drawable == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            this.a0 = gradientDrawable;
            gradientDrawable.setOrientation(GradientDrawable.Orientation.RIGHT_LEFT);
            this.W.getClass();
            this.W.getClass();
            this.a0.setColors(new int[]{0, 0});
            this.a0.setCornerRadii(new float[]{qk2.c(this.W.j, context), qk2.c(this.W.j, context), qk2.c(this.W.j, context), qk2.c(this.W.j, context), qk2.c(this.W.j, context), qk2.c(this.W.j, context), qk2.c(this.W.j, context), qk2.c(this.W.j, context)});
            setBackground(this.a0);
        } else {
            setBackground(drawable);
        }
        addView(this.V);
        addView(this.U);
        this.V.setVisibility(0);
        this.U.setVisibility(8);
        setEnabled(true);
    }

    public at(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public at(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
