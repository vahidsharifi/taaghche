package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StyleRes;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bk {

    @Px
    public int a;

    @Px
    public int b;

    @NonNull
    public int[] c;

    @ColorInt
    public int d;
    public int e;
    public int f;

    public bk(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        this.c = new int[0];
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_track_thickness);
        TypedArray typedArrayD = ok3.d(context, attributeSet, b50.g, i, i2, new int[0]);
        this.a = y02.c(context, typedArrayD, 8, dimensionPixelSize);
        this.b = Math.min(y02.c(context, typedArrayD, 7, 0), this.a / 2);
        this.e = typedArrayD.getInt(4, 0);
        this.f = typedArrayD.getInt(1, 0);
        if (!typedArrayD.hasValue(2)) {
            this.c = new int[]{et.c(context, R.attr.colorPrimary, -1)};
        } else if (typedArrayD.peekValue(2).type != 1) {
            this.c = new int[]{typedArrayD.getColor(2, -1)};
        } else {
            int[] intArray = context.getResources().getIntArray(typedArrayD.getResourceId(2, -1));
            this.c = intArray;
            if (intArray.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
        if (typedArrayD.hasValue(6)) {
            this.d = typedArrayD.getColor(6, -1);
        } else {
            this.d = this.c[0];
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{android.R.attr.disabledAlpha});
            float f = typedArrayObtainStyledAttributes.getFloat(0, 0.2f);
            typedArrayObtainStyledAttributes.recycle();
            this.d = et.a(this.d, (int) (f * 255.0f));
        }
        typedArrayD.recycle();
    }

    public abstract void a();
}
