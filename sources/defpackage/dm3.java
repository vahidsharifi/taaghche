package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public class dm3 extends AppCompatImageView {
    public int a;

    public dm3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.style.ToolTipOverlayDefaultStyle);
    }

    public final void a(Context context, int i) {
        setImageDrawable(new em3(context, i));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(i, g61.e);
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getLayoutMargins() {
        return this.a;
    }

    public dm3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context, R.style.ToolTipLayoutDefaultStyle);
    }

    public dm3(Context context, int i) {
        super(context, null, 0);
        a(context, i);
    }
}
