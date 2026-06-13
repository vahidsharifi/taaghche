package ir.taaghche.features.search.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.ViewFlipper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import ir.mservices.mybook.R;
import ir.mservices.presentation.shimmer.ShimmerFrameLayout;
import ir.taaghche.features.search.ui.SearchHistoryView;
import ir.taaghche.features.search.ui.SearchQuickLinksView;
import ir.taaghche.features.search.ui.SearchResultView;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentSearchBindingImpl extends FragmentSearchBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(11);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"item_search_input"}, new int[]{2}, new int[]{R.layout.item_search_input});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.rootNoConnection, 3);
        sparseIntArray.put(R.id.frameNoConnection, 4);
        sparseIntArray.put(R.id.rootSearchHistory, 5);
        sparseIntArray.put(R.id.searchHistoryView, 6);
        sparseIntArray.put(R.id.quickLinkShimmerContainer, 7);
        sparseIntArray.put(R.id.rootCategoryView, 8);
        sparseIntArray.put(R.id.searchResultView, 9);
        sparseIntArray.put(R.id.subcategoryView, 10);
    }

    public FragmentSearchBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, sIncludes, sViewsWithIds));
    }

    private boolean onChangeRootSearchInput(ItemSearchInputBinding itemSearchInputBinding, int i) {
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
        ViewDataBinding.executeBindingsOn(this.rootSearchInput);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.mDirtyFlags != 0) {
                return true;
            }
            return this.rootSearchInput.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 2L;
        }
        this.rootSearchInput.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return onChangeRootSearchInput((ItemSearchInputBinding) obj, i2);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.rootSearchInput.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, @Nullable Object obj) {
        return true;
    }

    private FragmentSearchBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ViewFlipper) objArr[0], (FrameLayout) objArr[4], (ConstraintLayout) objArr[1], (ShimmerFrameLayout) objArr[7], (SearchQuickLinksView) objArr[8], (ScrollView) objArr[3], (ScrollView) objArr[5], (ItemSearchInputBinding) objArr[2], (SearchHistoryView) objArr[6], (SearchResultView) objArr[9], (SearchQuickLinksView) objArr[10]);
        this.mDirtyFlags = -1L;
        this.flipper.setTag(null);
        this.parent.setTag(null);
        setContainedBinding(this.rootSearchInput);
        setRootTag(view);
        invalidateAll();
    }
}
