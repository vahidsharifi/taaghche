package ir.mservices.presentation.views;

import android.content.Context;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import carbon.widget.FrameLayout;
import defpackage.f8;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public class OverlayCircleView extends FrameLayout implements f8 {
    public CircleImageView U;

    public OverlayCircleView(Context context) {
        super(context);
        this.U = new CircleImageView(context);
        q();
    }

    @Override // defpackage.f8
    public final void J0() {
        this.U.setVisibility(0);
    }

    @Override // defpackage.f8
    public final void a0() {
        this.U.setVisibility(4);
    }

    public CircleImageView getCurrentImage() {
        return this.U;
    }

    public final void q() {
        this.U.setLayoutParams(new FrameLayout.d(-1, -1));
        setForeground(ContextCompat.getDrawable(getContext(), R.drawable.design_circle_overlay_foreground_light));
        addView(this.U);
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag(obj);
        this.U.setTag(obj);
    }

    public OverlayCircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.U = new CircleImageView(context, attributeSet);
        q();
    }

    public OverlayCircleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.U = new CircleImageView(context, attributeSet, i);
        q();
    }
}
