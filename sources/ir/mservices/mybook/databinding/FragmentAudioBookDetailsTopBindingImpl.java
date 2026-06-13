package ir.mservices.mybook.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import defpackage.je;
import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.purchase.AudioButtonView;
import ir.mservices.presentation.purchase.InfinityAudioProgressBar;
import ir.mservices.presentation.purchase.InfinityRowBtnProgressBar;
import ir.mservices.presentation.purchase.SampleAudioProgressBar;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentAudioBookDetailsTopBindingImpl extends FragmentAudioBookDetailsTopBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(21);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"layout_audio_top_detail"}, new int[]{1}, new int[]{R.layout.layout_audio_top_detail});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.bookDetailsBookCover, 2);
        sparseIntArray.put(R.id.bookDetailsTitle, 3);
        sparseIntArray.put(R.id.bookDetailsAuthorScrollPanel, 4);
        sparseIntArray.put(R.id.bookDetailsAuthorScroll, 5);
        sparseIntArray.put(R.id.bookDetailsAuthorLinearLayout, 6);
        sparseIntArray.put(R.id.bookDetailsButtonsBar, 7);
        sparseIntArray.put(R.id.firstRowPanel, 8);
        sparseIntArray.put(R.id.bookDetailsAudioMainButton, 9);
        sparseIntArray.put(R.id.audioBookDetailsInfinityDownloadBtnInUserSubscription, 10);
        sparseIntArray.put(R.id.audioSecondRowPanel, 11);
        sparseIntArray.put(R.id.bookDetailsAudioBuyInfinityBtn, 12);
        sparseIntArray.put(R.id.bookDetailsAudioInfinityDownloadBtnInUserNotSubscription, 13);
        sparseIntArray.put(R.id.bookDetailsDownloadSampleAudioBtn, 14);
        sparseIntArray.put(R.id.ownerBookPanel, 15);
        sparseIntArray.put(R.id.priceTitle, 16);
        sparseIntArray.put(R.id.bookDetailsMessageText, 17);
        sparseIntArray.put(R.id.divider_under_btns, 18);
        sparseIntArray.put(R.id.corresponding_panel, 19);
        sparseIntArray.put(R.id.layout_download_infinity, 20);
    }

    public FragmentAudioBookDetailsTopBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 21, sIncludes, sViewsWithIds));
    }

    private boolean onChangeShareAndRatingBarPanel(LayoutAudioTopDetailBinding layoutAudioTopDetailBinding, int i) {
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
        long j;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        je jeVar = this.mAudioBookDetailTopCellViewHolder;
        if ((j & 6) != 0) {
            this.shareAndRatingBarPanel.setAudioBookDetailTopCellViewHolder(jeVar);
        }
        ViewDataBinding.executeBindingsOn(this.shareAndRatingBarPanel);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.mDirtyFlags != 0) {
                return true;
            }
            return this.shareAndRatingBarPanel.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 4L;
        }
        this.shareAndRatingBarPanel.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return onChangeShareAndRatingBarPanel((LayoutAudioTopDetailBinding) obj, i2);
    }

    @Override // ir.mservices.mybook.databinding.FragmentAudioBookDetailsTopBinding
    public void setAudioBookDetailTopCellViewHolder(@Nullable je jeVar) {
        this.mAudioBookDetailTopCellViewHolder = jeVar;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(1);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.shareAndRatingBarPanel.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, @Nullable Object obj) {
        if (1 != i) {
            return false;
        }
        setAudioBookDetailTopCellViewHolder((je) obj);
        return true;
    }

    private FragmentAudioBookDetailsTopBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (InfinityAudioProgressBar) objArr[10], (LinearLayout) objArr[11], (AudioButtonView) objArr[12], (InfinityAudioProgressBar) objArr[13], (AudioButtonView) objArr[9], (LinearLayout) objArr[6], (HorizontalScrollView) objArr[5], (RelativeLayout) objArr[4], (BookCoverImageView) objArr[2], (RelativeLayout) objArr[7], (SampleAudioProgressBar) objArr[14], (TextView) objArr[17], (TextView) objArr[3], (RelativeLayout) objArr[0], (LinearLayout) objArr[19], (View) objArr[18], (LinearLayout) objArr[8], (InfinityRowBtnProgressBar) objArr[20], (LinearLayout) objArr[15], (TextView) objArr[16], (LayoutAudioTopDetailBinding) objArr[1]);
        this.mDirtyFlags = -1L;
        this.bookDetailsTopCellLayout.setTag(null);
        setContainedBinding(this.shareAndRatingBarPanel);
        setRootTag(view);
        invalidateAll();
    }
}
