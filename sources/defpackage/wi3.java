package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.TintTypedArray;

/* JADX INFO: loaded from: classes2.dex */
public class wi3 extends View {
    public final CharSequence a;
    public final Drawable b;
    public final int c;

    public wi3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, b50.f0);
        this.a = tintTypedArrayObtainStyledAttributes.getText(2);
        this.b = tintTypedArrayObtainStyledAttributes.getDrawable(0);
        this.c = tintTypedArrayObtainStyledAttributes.getResourceId(1, 0);
        tintTypedArrayObtainStyledAttributes.recycle();
    }
}
