package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.View;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class r91 {
    public RectF a;
    public Rect b;
    public Matrix c;
    public RectF d;
    public View h;
    public boolean i;
    public boolean j;
    public int k;
    public int m;
    public boolean n;
    public float o;
    public float p;
    public float q;
    public boolean r;
    public final Paint e = new Paint();
    public final Paint f = new Paint();
    public final Paint g = new Paint();
    public int l = 1;

    public r91(View view) {
        this.m = 1;
        this.h = view;
        Context context = view.getContext();
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.cropImageStyle, typedValue, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(typedValue.resourceId, d50.b);
        try {
            this.i = typedArrayObtainStyledAttributes.getBoolean(3, false);
            this.j = typedArrayObtainStyledAttributes.getBoolean(1, false);
            this.k = typedArrayObtainStyledAttributes.getColor(0, -13388315);
            this.m = t6.c(3)[typedArrayObtainStyledAttributes.getInt(2, 0)];
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final Rect a() {
        RectF rectF = this.a;
        RectF rectF2 = new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom);
        this.c.mapRect(rectF2);
        return new Rect(Math.round(rectF2.left), Math.round(rectF2.top), Math.round(rectF2.right), Math.round(rectF2.bottom));
    }

    public final void b() {
        this.b = a();
    }
}
