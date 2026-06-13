package ir.mservices.mybook.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import carbon.widget.FrameLayout;
import defpackage.jl1;
import defpackage.kb;
import defpackage.tf3;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class ItemInvitationBookOffBindingImpl extends ItemInvitationBookOffBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    public ItemInvitationBookOffBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String str;
        String string;
        String coupon;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        jl1 jl1Var = this.mPrize;
        long j2 = 3 & j;
        String str2 = null;
        if (j2 != 0) {
            if (jl1Var != null) {
                String description = jl1Var.getDescription();
                String persianExpirationDate = jl1Var.getPersianExpirationDate();
                coupon = jl1Var.getCoupon();
                str = description;
                str2 = persianExpirationDate;
            } else {
                str = null;
                coupon = null;
            }
            String str3 = coupon;
            string = this.txtExpirationDate.getResources().getString(R.string.expiration_date, str2);
            str2 = str3;
        } else {
            str = null;
            string = null;
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.txtCopoun, str2);
            TextViewBindingAdapter.setText(this.txtDescription, str);
            TextView textView = this.txtExpirationDate;
            kb.f(textView, "textView");
            if (string != null) {
                textView.setText(tf3.b(string));
            }
        }
        if ((j & 2) != 0) {
            TextView textView2 = this.txtCopyCode;
            TextViewBindingAdapter.setText(textView2, textView2.getResources().getString(R.string.copy_code));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.mDirtyFlags != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override // ir.mservices.mybook.databinding.ItemInvitationBookOffBinding
    public void setPrize(@Nullable jl1 jl1Var) {
        this.mPrize = jl1Var;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(10);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, @Nullable Object obj) {
        if (10 != i) {
            return false;
        }
        setPrize((jl1) obj);
        return true;
    }

    private ItemInvitationBookOffBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[0], (TextView) objArr[2], (TextView) objArr[3], (TextView) objArr[1], (TextView) objArr[4]);
        this.mDirtyFlags = -1L;
        this.carbonLayout.setTag(null);
        this.txtCopoun.setTag(null);
        this.txtCopyCode.setTag(null);
        this.txtDescription.setTag(null);
        this.txtExpirationDate.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
