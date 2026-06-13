package defpackage;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import carbon.widget.ImageView;
import carbon.widget.RelativeLayout;
import carbon.widget.TextView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public final class ww extends vw {

    @Nullable
    public static final SparseIntArray f;

    @NonNull
    public final ImageView d;
    public long e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f = sparseIntArray;
        sparseIntArray.put(R.id.carbon_marker, 4);
        sparseIntArray.put(R.id.carbon_marker2, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ww(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        Object[] objArrMapBindings = ViewDataBinding.mapBindings(dataBindingComponent, view, 6, (ViewDataBinding.IncludedLayouts) null, f);
        super(dataBindingComponent, view, (TextView) objArrMapBindings[3], (TextView) objArrMapBindings[2]);
        this.e = -1L;
        this.a.setTag(null);
        this.b.setTag(null);
        ((RelativeLayout) objArrMapBindings[0]).setTag(null);
        ImageView imageView = (ImageView) objArrMapBindings[1];
        this.d = imageView;
        imageView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void executeBindings() {
        long j;
        Drawable drawable;
        String text;
        synchronized (this) {
            j = this.e;
            this.e = 0L;
        }
        dh1 dh1Var = this.c;
        long j2 = j & 3;
        String strN = null;
        if (j2 == 0 || dh1Var == null) {
            drawable = null;
            text = null;
        } else {
            Drawable drawableR = dh1Var.r();
            text = dh1Var.getText();
            strN = dh1Var.n();
            drawable = drawableR;
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.a, strN);
            TextViewBindingAdapter.setText(this.b, text);
            ImageViewBindingAdapter.setImageDrawable(this.d, drawable);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean hasPendingBindings() {
        synchronized (this) {
            return this.e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void invalidateAll() {
        synchronized (this) {
            this.e = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean setVariable(int i, @Nullable Object obj) {
        if (4 != i) {
            return false;
        }
        this.c = (dh1) obj;
        synchronized (this) {
            this.e |= 1;
        }
        notifyPropertyChanged(4);
        super.requestRebind();
        return true;
    }
}
