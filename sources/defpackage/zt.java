package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import com.google.android.material.datepicker.b;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class zt {

    @NonNull
    public final yt a;

    @NonNull
    public final yt b;

    @NonNull
    public final yt c;

    @NonNull
    public final yt d;

    @NonNull
    public final yt e;

    @NonNull
    public final yt f;

    @NonNull
    public final yt g;

    @NonNull
    public final Paint h;

    public zt(@NonNull Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(j02.b(context, R.attr.materialCalendarStyle, b.class.getCanonicalName()), b50.I);
        this.a = yt.a(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        this.g = yt.a(context, typedArrayObtainStyledAttributes.getResourceId(1, 0));
        this.b = yt.a(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        this.c = yt.a(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        ColorStateList colorStateListA = y02.a(context, typedArrayObtainStyledAttributes, 6);
        this.d = yt.a(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        this.e = yt.a(context, typedArrayObtainStyledAttributes.getResourceId(7, 0));
        this.f = yt.a(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        Paint paint = new Paint();
        this.h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
