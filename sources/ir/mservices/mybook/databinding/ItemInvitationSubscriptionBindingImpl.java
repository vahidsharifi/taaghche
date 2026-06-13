package ir.mservices.mybook.databinding;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import carbon.widget.FrameLayout;
import defpackage.jl1;
import defpackage.kb;
import defpackage.qk2;
import defpackage.tf3;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public class ItemInvitationSubscriptionBindingImpl extends ItemInvitationSubscriptionBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    public ItemInvitationSubscriptionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String str;
        String string;
        String activationTitle;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        jl1 jl1Var = this.mPrize;
        long j2 = j & 3;
        String str2 = null;
        if (j2 != 0) {
            if (jl1Var != null) {
                String description = jl1Var.getDescription();
                String persianExpirationDate = jl1Var.getPersianExpirationDate();
                activationTitle = jl1Var.getActivationTitle();
                str = description;
                str2 = persianExpirationDate;
            } else {
                str = null;
                activationTitle = null;
            }
            String str3 = activationTitle;
            string = this.txtExpirationDate.getResources().getString(R.string.expiration_date, str2);
            str2 = str3;
        } else {
            str = null;
            string = null;
        }
        if (j2 != 0) {
            TextView textView = this.txtActivationTitle;
            kb.f(textView, "textView");
            if (str2 != null) {
                Context context = textView.getContext();
                SpannableString spannableStringL = qk2.l(context, tf3.b(str2), ContextCompat.getDrawable(context, R.drawable.ic_arrow_left_green));
                spannableStringL.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, R.color.green)), 0, spannableStringL.length() - 1, 17);
                textView.setText(spannableStringL);
            }
            TextViewBindingAdapter.setText(this.txtDescription, str);
            ir.mservices.presentation.TextView textView2 = this.txtExpirationDate;
            kb.f(textView2, "textView");
            if (string != null) {
                textView2.setText(tf3.b(string));
            }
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

    @Override // ir.mservices.mybook.databinding.ItemInvitationSubscriptionBinding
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

    private ItemInvitationSubscriptionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[0], (TextView) objArr[2], (ir.mservices.presentation.TextView) objArr[1], (ir.mservices.presentation.TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.carbonLayout.setTag(null);
        this.txtActivationTitle.setTag(null);
        this.txtDescription.setTag(null);
        this.txtExpirationDate.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
