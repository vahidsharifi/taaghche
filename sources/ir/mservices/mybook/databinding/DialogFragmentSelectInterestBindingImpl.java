package ir.mservices.mybook.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.FrameLayout;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public class DialogFragmentSelectInterestBindingImpl extends DialogFragmentSelectInterestBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(11);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"select_interest_actionbar", "select_interest_loggin_actionbar"}, new int[]{2, 3}, new int[]{R.layout.select_interest_actionbar, R.layout.select_interest_loggin_actionbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.recyclerView, 4);
        sparseIntArray.put(R.id.registerInterestRoot, 5);
        sparseIntArray.put(R.id.registerInterest, 6);
        sparseIntArray.put(R.id.progressbar, 7);
        sparseIntArray.put(R.id.empty, 8);
        sparseIntArray.put(R.id.firstPageErrorRetryBtn, 9);
        sparseIntArray.put(R.id.firstPageErrorTitle, 10);
    }

    public DialogFragmentSelectInterestBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, sIncludes, sViewsWithIds));
    }

    private boolean onChangeActionBar1(SelectInterestActionbarBinding selectInterestActionbarBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeActionBar2(SelectInterestLogginActionbarBinding selectInterestLogginActionbarBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
        ViewDataBinding.executeBindingsOn(this.actionBar1);
        ViewDataBinding.executeBindingsOn(this.actionBar2);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.mDirtyFlags != 0) {
                return true;
            }
            return this.actionBar1.hasPendingBindings() || this.actionBar2.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 4L;
        }
        this.actionBar1.invalidateAll();
        this.actionBar2.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return onChangeActionBar2((SelectInterestLogginActionbarBinding) obj, i2);
        }
        if (i != 1) {
            return false;
        }
        return onChangeActionBar1((SelectInterestActionbarBinding) obj, i2);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.actionBar1.setLifecycleOwner(lifecycleOwner);
        this.actionBar2.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, @Nullable Object obj) {
        return true;
    }

    private DialogFragmentSelectInterestBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (SelectInterestActionbarBinding) objArr[2], (SelectInterestLogginActionbarBinding) objArr[3], (LinearLayout) objArr[8], (ImageView) objArr[9], (TextView) objArr[10], (FrameLayout) objArr[1], (LProgressWheel) objArr[7], (RecyclerView) objArr[4], (ButtonWithLoading) objArr[6], (carbon.widget.LinearLayout) objArr[5]);
        this.mDirtyFlags = -1L;
        setContainedBinding(this.actionBar1);
        setContainedBinding(this.actionBar2);
        this.frame.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
