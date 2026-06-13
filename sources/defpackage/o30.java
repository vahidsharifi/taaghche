package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class o30 extends bk {

    @Px
    public int g;

    @Px
    public int h;
    public int i;

    public o30(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.circularProgressIndicatorStyle);
    }

    @Override // defpackage.bk
    public final void a() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o30(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        int i2 = n30.m;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_size_medium);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_inset_medium);
        TypedArray typedArrayD = ok3.d(context, attributeSet, b50.n, i, R.style.Widget_MaterialComponents_CircularProgressIndicator, new int[0]);
        this.g = Math.max(y02.c(context, typedArrayD, 2, dimensionPixelSize), this.a * 2);
        this.h = y02.c(context, typedArrayD, 1, dimensionPixelSize2);
        this.i = typedArrayD.getInt(0, 0);
        typedArrayD.recycle();
    }
}
