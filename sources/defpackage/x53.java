package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class x53 extends LinearLayout {
    public List<z53> a;
    public int b;
    public int c;
    public int d;
    public int e;

    public x53(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList, java.util.List<z53>] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList, java.util.List<z53>] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList, java.util.List<z53>] */
    public final void a() {
        this.a = new ArrayList();
        this.e = qk2.c(16.0f, getContext());
        this.c = qk2.j(getContext()) - (this.e * 2);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            z53 z53Var = (z53) getChildAt(i);
            z53Var.setTag(Integer.valueOf(this.a.size()));
            addView(z53Var);
            this.a.add(z53Var);
            this.b = this.a.size();
            z53Var.measure(0, 0);
            int measuredWidth = z53Var.getMeasuredWidth();
            if (measuredWidth > this.d) {
                this.d = measuredWidth;
            }
        }
        setGravity(17);
        setOrientation(0);
    }

    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.ArrayList, java.util.List<z53>] */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.d;
        int i6 = this.b;
        int i7 = i5 * i6;
        int i8 = this.c;
        if (i7 > i8) {
            i5 = i8 / i6;
        }
        int i9 = ((i8 / 2) - ((i6 * i5) / 2)) + this.e;
        int i10 = 0;
        while (i10 < this.b) {
            int i11 = i9 + i5;
            ((z53) this.a.get(i10)).layout(i9, getPaddingTop() + i2, i11, i4 - getPaddingBottom());
            i10++;
            i9 = i11;
        }
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList, java.util.List<z53>] */
    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.b <= 0) {
            super.onMeasure(i, i2);
        }
        int i3 = this.d;
        int i4 = this.b;
        int i5 = i3 * i4;
        int i6 = this.c;
        if (i5 > i6) {
            i3 = i6 / i4;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        int i7 = i3 * (this.b - 1);
        for (int i8 = 0; i8 < this.b; i8++) {
            measureChildWithMargins((View) this.a.get(i8), iMakeMeasureSpec, i7, i2, 0);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    public void setClickListener(u53 u53Var) {
    }

    public x53(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
