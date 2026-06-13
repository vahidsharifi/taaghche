package ir.taaghche.register.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentLoginWebviewBindingImpl extends FragmentLoginWebviewBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.webviewActionBarLayout, 1);
        sparseIntArray.put(R.id.webviewActionBarTitleText, 2);
        sparseIntArray.put(R.id.webviewActionBarCloseButton, 3);
        sparseIntArray.put(R.id.titleHolder, 4);
        sparseIntArray.put(R.id.webviewActionBarCloseButton2, 5);
        sparseIntArray.put(R.id.webViewAddressBar, 6);
        sparseIntArray.put(R.id.backAddress, 7);
        sparseIntArray.put(R.id.imgGreenLock, 8);
        sparseIntArray.put(R.id.hsvAddress, 9);
        sparseIntArray.put(R.id.txtAddress, 10);
        sparseIntArray.put(R.id.webviewProgressBar, 11);
        sparseIntArray.put(R.id.paymentWebview, 12);
    }

    public FragmentLoginWebviewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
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
            this.mDirtyFlags = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, @Nullable Object obj) {
        return true;
    }

    private FragmentLoginWebviewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[7], (HorizontalScrollView) objArr[9], (ImageView) objArr[8], (WebView) objArr[12], (LinearLayout) objArr[0], (LinearLayout) objArr[4], (TextView) objArr[10], (FrameLayout) objArr[6], (ImageView) objArr[3], (ImageView) objArr[5], (FrameLayout) objArr[1], (ir.mservices.presentation.TextView) objArr[2], (ProgressBar) objArr[11]);
        this.mDirtyFlags = -1L;
        this.rootView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
