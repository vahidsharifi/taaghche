package carbon.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuItem;
import defpackage.h61;
import defpackage.hv;
import defpackage.kz0;
import defpackage.lz0;
import defpackage.n22;
import defpackage.q6;
import defpackage.uz2;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public class FloatingActionButton extends ImageView {
    public b P;

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.r, R.attr.carbon_fabStyle, 18), attributeSet, R.attr.carbon_fabStyle);
        m(attributeSet, R.attr.carbon_fabStyle);
    }

    public b getFloatingActionMenu() {
        return this.P;
    }

    public final void m(AttributeSet attributeSet, int i) {
        int resourceId;
        q6.d(getStateAnimator(), this);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.r, i, R.style.carbon_FloatingActionButton);
        setCornerRadius(typedArrayObtainStyledAttributes.getDimension(10, -1.0f));
        if (typedArrayObtainStyledAttributes.hasValue(15) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(15, 0)) != 0) {
            setMenu(resourceId);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // carbon.widget.ImageView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        uz2<n22> uz2Var;
        super.onLayout(z, i, i2, i3, i4);
        b bVar = this.P;
        if (bVar == null || (uz2Var = bVar.f) == null) {
            return;
        }
        uz2Var.notifyDataSetChanged();
    }

    public void setMenu(int i) {
        b bVar = new b(getContext());
        this.P = bVar;
        bVar.c = hv.e(bVar.getContentView().getContext(), i);
        this.P.e = this;
        setOnClickListener(new kz0(this, 0));
    }

    public void setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        b bVar = this.P;
        if (bVar != null) {
            bVar.d = onMenuItemClickListener;
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.r, i, 18), attributeSet, i);
        m(attributeSet, i);
    }

    public void setMenu(Menu menu) {
        if (menu != null) {
            b bVar = new b(getContext());
            this.P = bVar;
            bVar.c = hv.f(bVar.getContentView().getContext(), menu);
            this.P.e = this;
            setOnClickListener(new lz0(this, 0));
            return;
        }
        this.P = null;
        setOnClickListener(null);
    }
}
