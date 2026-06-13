package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import carbon.widget.FloatingActionButton;
import carbon.widget.LinearLayout;
import carbon.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class pv extends ov {
    public long d;

    /* JADX WARN: Illegal instructions before constructor call */
    public pv(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        Object[] objArrMapBindings = ViewDataBinding.mapBindings(dataBindingComponent, view, 3, (ViewDataBinding.IncludedLayouts) null, (SparseIntArray) null);
        super(dataBindingComponent, view, (FloatingActionButton) objArrMapBindings[1], (TextView) objArrMapBindings[2]);
        this.d = -1L;
        this.a.setTag(null);
        this.b.setTag(null);
        ((LinearLayout) objArrMapBindings[0]).setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void executeBindings() {
        long j;
        synchronized (this) {
            j = this.d;
            this.d = 0L;
        }
        CharSequence charSequence = null;
        n22 n22Var = this.c;
        boolean z = false;
        long j2 = j & 3;
        if (j2 != 0 && n22Var != null) {
            charSequence = n22Var.e;
            z = n22Var.a;
        }
        if (j2 != 0) {
            this.a.setEnabled(z);
            this.b.setEnabled(z);
            TextViewBindingAdapter.setText(this.b, charSequence);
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
        this.c = (n22) obj;
        synchronized (this) {
            this.d |= 1;
        }
        notifyPropertyChanged(4);
        super.requestRebind();
        return true;
    }
}
