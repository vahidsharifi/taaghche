package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xi<T extends ViewBinding> extends rk {
    public final Context c;
    public final T d;
    public final m41<View, Integer, jq3> e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public xi(Context context, T t, m41<? super View, ? super Integer, jq3> m41Var) {
        super(context, t, m41Var);
        kb.f(context, "context");
        this.c = context;
        this.d = t;
        this.e = m41Var;
    }

    @Override // defpackage.rk
    public final void a(x42 x42Var) {
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        b(mcVarB);
    }

    public final void c(int i, int i2) {
        if (i == 0) {
            Resources resources = this.c.getResources();
            ViewGroup.LayoutParams layoutParams = this.d.getRoot().getLayoutParams();
            kb.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.rightMargin = (int) resources.getDimension(R.dimen.new_large_padding);
            marginLayoutParams.leftMargin = ((int) resources.getDimension(R.dimen.new_micro_padding)) / 2;
            marginLayoutParams.topMargin = (int) resources.getDimension(R.dimen.new_half_large_padding);
            marginLayoutParams.bottomMargin = (int) resources.getDimension(R.dimen.new_small_padding);
            this.d.getRoot().setLayoutParams(marginLayoutParams);
            return;
        }
        if (i == i2 - 1) {
            Resources resources2 = this.c.getResources();
            ViewGroup.LayoutParams layoutParams2 = this.d.getRoot().getLayoutParams();
            kb.d(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.leftMargin = (int) resources2.getDimension(R.dimen.new_large_padding);
            marginLayoutParams2.rightMargin = ((int) resources2.getDimension(R.dimen.new_micro_padding)) / 2;
            marginLayoutParams2.topMargin = (int) resources2.getDimension(R.dimen.new_half_large_padding);
            marginLayoutParams2.bottomMargin = (int) resources2.getDimension(R.dimen.new_small_padding);
            this.d.getRoot().setLayoutParams(marginLayoutParams2);
            return;
        }
        Resources resources3 = this.c.getResources();
        ViewGroup.LayoutParams layoutParams3 = this.d.getRoot().getLayoutParams();
        kb.d(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
        marginLayoutParams3.rightMargin = ((int) resources3.getDimension(R.dimen.new_micro_padding)) / 2;
        marginLayoutParams3.leftMargin = ((int) resources3.getDimension(R.dimen.new_micro_padding)) / 2;
        marginLayoutParams3.topMargin = (int) resources3.getDimension(R.dimen.new_half_large_padding);
        marginLayoutParams3.bottomMargin = (int) resources3.getDimension(R.dimen.new_small_padding);
        this.d.getRoot().setLayoutParams(marginLayoutParams3);
    }
}
