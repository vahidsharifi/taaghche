package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.warkiz.widget.ArrowView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class yh1 {
    public final int a;
    public int[] b = new int[2];
    public ArrowView c;
    public TextView d;
    public PopupWindow e;
    public LinearLayout f;
    public int g;
    public int h;
    public Context i;
    public int j;
    public zh1 k;
    public View l;
    public View m;
    public View n;
    public float o;
    public int p;

    public yh1(Context context, zh1 zh1Var, int i, int i2, int i3, int i4, View view, View view2) {
        View viewFindViewById;
        this.i = context;
        this.k = zh1Var;
        this.h = i;
        this.j = i2;
        this.m = view;
        this.n = view2;
        this.o = i3;
        this.p = i4;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        this.a = windowManager != null ? windowManager.getDefaultDisplay().getWidth() : 0;
        this.g = l.d(this.i, 2.0f);
        int i5 = this.j;
        if (i5 == 4) {
            View view3 = this.m;
            if (view3 == null) {
                throw new IllegalArgumentException("the attr：indicator_custom_layout must be set while you set the indicator type to CUSTOM.");
            }
            this.l = view3;
            int identifier = this.i.getResources().getIdentifier("isb_progress", "id", this.i.getApplicationContext().getPackageName());
            if (identifier <= 0 || (viewFindViewById = this.l.findViewById(identifier)) == null) {
                return;
            }
            if (!(viewFindViewById instanceof TextView)) {
                throw new ClassCastException("the view identified by isb_progress in indicator custom layout can not be cast to TextView");
            }
            TextView textView = (TextView) viewFindViewById;
            this.d = textView;
            textView.setText(this.k.getIndicatorTextString());
            this.d.setTextSize((int) ((this.o / this.i.getResources().getDisplayMetrics().scaledDensity) + 0.5f));
            this.d.setTextColor(this.p);
            return;
        }
        if (i5 == 1) {
            a30 a30Var = new a30(this.i, this.o, this.p, this.h);
            this.l = a30Var;
            a30Var.setProgress(this.k.getIndicatorTextString());
            return;
        }
        View viewInflate = View.inflate(this.i, R.layout.isb_indicator, null);
        this.l = viewInflate;
        this.f = (LinearLayout) viewInflate.findViewById(R.id.indicator_container);
        ArrowView arrowView = (ArrowView) this.l.findViewById(R.id.indicator_arrow);
        this.c = arrowView;
        arrowView.setColor(this.h);
        TextView textView2 = (TextView) this.l.findViewById(R.id.isb_progress);
        this.d = textView2;
        textView2.setText(this.k.getIndicatorTextString());
        this.d.setTextSize((int) ((this.o / this.i.getResources().getDisplayMetrics().scaledDensity) + 0.5f));
        this.d.setTextColor(this.p);
        this.f.setBackground(b());
        if (this.n != null) {
            int identifier2 = this.i.getResources().getIdentifier("isb_progress", "id", this.i.getApplicationContext().getPackageName());
            View view4 = this.n;
            if (identifier2 <= 0) {
                e(view4);
                return;
            }
            View viewFindViewById2 = view4.findViewById(identifier2);
            if (viewFindViewById2 == null || !(viewFindViewById2 instanceof TextView)) {
                e(view4);
                return;
            }
            this.d = (TextView) viewFindViewById2;
            this.f.removeAllViews();
            view4.setBackground(b());
            this.f.addView(view4);
        }
    }

    public final void a(float f) {
        int i = this.j;
        if (i == 4 || i == 1) {
            return;
        }
        this.k.getLocationOnScreen(this.b);
        if (this.b[0] + f < this.e.getContentView().getMeasuredWidth() / 2) {
            d(this.c, -((int) (((this.e.getContentView().getMeasuredWidth() / 2) - r0) - f)), -1, -1, -1);
        } else if ((this.a - r0) - f < this.e.getContentView().getMeasuredWidth() / 2) {
            d(this.c, (int) ((this.e.getContentView().getMeasuredWidth() / 2) - ((this.a - r0) - f)), -1, -1, -1);
        } else {
            d(this.c, 0, 0, 0, 0);
        }
    }

    @NonNull
    public final GradientDrawable b() {
        GradientDrawable gradientDrawable = this.j == 2 ? (GradientDrawable) this.i.getResources().getDrawable(R.drawable.isb_indicator_rounded_corners) : (GradientDrawable) this.i.getResources().getDrawable(R.drawable.isb_indicator_square_corners);
        gradientDrawable.setColor(this.h);
        return gradientDrawable;
    }

    public final void c() {
        String indicatorTextString = this.k.getIndicatorTextString();
        View view = this.l;
        if (view instanceof a30) {
            ((a30) view).setProgress(indicatorTextString);
            return;
        }
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(indicatorTextString);
        }
    }

    public final void d(View view, int i, int i2, int i3, int i4) {
        if (view != null && (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            if (i == -1) {
                i = marginLayoutParams.leftMargin;
            }
            if (i2 == -1) {
                i2 = marginLayoutParams.topMargin;
            }
            if (i3 == -1) {
                i3 = marginLayoutParams.rightMargin;
            }
            if (i4 == -1) {
                i4 = marginLayoutParams.bottomMargin;
            }
            marginLayoutParams.setMargins(i, i2, i3, i4);
            view.requestLayout();
        }
    }

    public final void e(@NonNull View view) {
        this.d = null;
        this.f.removeAllViews();
        view.setBackground(b());
        this.f.addView(view);
    }
}
