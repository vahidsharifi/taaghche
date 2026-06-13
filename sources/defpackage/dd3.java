package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class dd3 extends FrameLayout {
    public String a;
    public boolean b;
    public boolean c;
    public boolean d;
    public ImageView e;
    public Drawable f;
    public Drawable g;
    public Drawable h;

    public dd3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = "[field name]";
        this.b = false;
        this.c = false;
        this.d = false;
        a(context, attributeSet);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        float dimension;
        TypedArray typedArrayObtainStyledAttributes = attributeSet != null ? context.obtainStyledAttributes(attributeSet, fm1.p) : null;
        float dimension2 = context.getResources().getDimension(R.dimen.endless_spinner_item_text_size);
        int dimension3 = (int) context.getResources().getDimension(R.dimen.height_btn);
        int color = ViewCompat.MEASURED_STATE_MASK;
        if (typedArrayObtainStyledAttributes != null) {
            this.a = typedArrayObtainStyledAttributes.getString(5);
            this.b = typedArrayObtainStyledAttributes.getBoolean(4, false);
            this.c = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.d = typedArrayObtainStyledAttributes.getBoolean(3, true);
            dimension = (int) (typedArrayObtainStyledAttributes.getDimension(2, dimension2) / qk2.e(context).scaledDensity);
            dimension3 = (int) typedArrayObtainStyledAttributes.getDimension(1, dimension3);
            color = typedArrayObtainStyledAttributes.getColor(6, ViewCompat.MEASURED_STATE_MASK);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            dimension = (int) (dimension2 / qk2.e(context).scaledDensity);
        }
        this.f = ContextCompat.getDrawable(context, R.drawable.ic_check);
        this.g = ContextCompat.getDrawable(context, R.drawable.descending);
        this.h = ContextCompat.getDrawable(context, R.drawable.ascending);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        textView.setBackgroundColor(0);
        textView.setGravity(21);
        textView.setPadding(0, 0, (int) getResources().getDimension(R.dimen.large_padding), 0);
        textView.setText(this.a);
        textView.setTextColor(color);
        textView.setTextSize(dimension);
        this.e = new ImageView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimension3, -1);
        layoutParams.gravity = 3;
        this.e.setLayoutParams(layoutParams);
        this.e.setContentDescription(null);
        this.e.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        if (this.b) {
            boolean z = this.c;
            this.b = true;
            this.c = z;
            if (!this.d) {
                this.e.setImageDrawable(this.f);
            } else if (z) {
                this.e.setImageDrawable(this.g);
            } else {
                this.e.setImageDrawable(this.h);
            }
            this.e.setVisibility(0);
        } else {
            this.b = false;
            this.e.setVisibility(4);
        }
        addView(textView);
        addView(this.e);
    }

    public dd3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = "[field name]";
        this.b = false;
        this.c = false;
        this.d = false;
        a(context, attributeSet);
    }
}
