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
import carbon.widget.SearchEditText;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public final class sw extends rw {

    @Nullable
    public static final SparseIntArray e;

    @NonNull
    public final ImageView c;
    public long d;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        e = sparseIntArray;
        sparseIntArray.put(R.id.carbon_marker, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public sw(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        Object[] objArrMapBindings = ViewDataBinding.mapBindings(dataBindingComponent, view, 4, (ViewDataBinding.IncludedLayouts) null, e);
        super(dataBindingComponent, view, (SearchEditText) objArrMapBindings[2]);
        this.d = -1L;
        this.a.setTag(null);
        ((RelativeLayout) objArrMapBindings[0]).setTag(null);
        ImageView imageView = (ImageView) objArrMapBindings[1];
        this.c = imageView;
        imageView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void executeBindings() {
        long j;
        Drawable icon;
        String strM;
        synchronized (this) {
            j = this.d;
            this.d = 0L;
        }
        qg1 qg1Var = this.b;
        long j2 = j & 3;
        String hint = null;
        if (j2 == 0 || qg1Var == null) {
            icon = null;
            strM = null;
        } else {
            hint = qg1Var.getHint();
            strM = qg1Var.M();
            icon = qg1Var.getIcon();
        }
        if (j2 != 0) {
            this.a.setHint(hint);
            TextViewBindingAdapter.setText(this.a, strM);
            ImageViewBindingAdapter.setImageDrawable(this.c, icon);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean hasPendingBindings() {
        synchronized (this) {
            return this.d != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void invalidateAll() {
        synchronized (this) {
            this.d = 2L;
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
        this.b = (qg1) obj;
        synchronized (this) {
            this.d |= 1;
        }
        notifyPropertyChanged(4);
        super.requestRebind();
        return true;
    }
}
