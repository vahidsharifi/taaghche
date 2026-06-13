package defpackage;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import carbon.widget.TextView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class fb0 extends LinearLayout {
    public ValueAnimator a;
    public TextView b;
    public ir.mservices.presentation.TextView c;
    public ir.mservices.presentation.TextView d;

    public fb0(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public final void a(Context context) {
        if (ap.q()) {
            setLayoutParams(new LinearLayout.LayoutParams(qk2.c(500.0f, context), -2));
        } else {
            setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        }
        setPadding(context.getResources().getDimensionPixelSize(R.dimen.new_large_padding), 0, context.getResources().getDimensionPixelSize(R.dimen.new_large_padding), 0);
        setGravity(17);
        ir.mservices.presentation.TextView textView = new ir.mservices.presentation.TextView(context);
        this.c = textView;
        textView.setText(getResources().getString(R.string.access));
        this.c.setTextColor(qk3.b().S(context));
        this.c.setTextSize(0, context.getResources().getDimension(R.dimen.text_size_small));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, qk2.c(100.0f, context));
        layoutParams.weight = 1.0f;
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setLayoutParams(layoutParams);
        this.b.setMinTextSize(context.getResources().getDimensionPixelSize(R.dimen.text_size_mini));
        this.b.setMaxTextSize(qk2.c(100.0f, context));
        this.b.setAutoSizeText(hg.Uniform);
        this.b.setTypeface(b21.a(getContext(), "Nazanintar"));
        this.b.setGravity(17);
        this.b.setTextColor(context.getResources().getColor(R.color.green));
        ir.mservices.presentation.TextView textView3 = new ir.mservices.presentation.TextView(context);
        this.d = textView3;
        textView3.setText(getResources().getString(R.string.digital));
        this.d.setTextColor(qk3.b().S(context));
        this.d.setTextSize(0, context.getResources().getDimension(R.dimen.text_size_small));
        addView(this.d, 0);
        addView(this.b, 1);
        addView(this.c, 2);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.a = valueAnimator;
        valueAnimator.addUpdateListener(new db0(this));
        this.a.addListener(new eb0(this));
        this.a.setDuration(1000L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public fb0(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }
}
