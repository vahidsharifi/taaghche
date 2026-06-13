package ir.mservices.mybook.reader.epub.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import defpackage.g61;

/* JADX INFO: loaded from: classes2.dex */
public class OverlayImageFrame extends FrameLayout {
    public ImageView a;
    public ImageView b;

    public OverlayImageFrame(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context, attributeSet);
    }

    public final void a() {
        this.b.setVisibility(4);
    }

    public final void b(Context context, AttributeSet attributeSet) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.a = new ImageView(context);
        this.b = new ImageView(context);
        this.a.setLayoutParams(layoutParams);
        this.b.setLayoutParams(layoutParams);
        this.a.setScaleType(ImageView.ScaleType.FIT_XY);
        this.b.setScaleType(ImageView.ScaleType.FIT_XY);
        a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g61.c);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            if (resourceId != -1) {
                this.a.setImageResource(resourceId);
            }
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(0, -1);
            if (resourceId2 != -1) {
                this.b.setImageResource(resourceId2);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        addView(this.a);
        addView(this.b);
    }

    public OverlayImageFrame(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b(context, attributeSet);
    }
}
