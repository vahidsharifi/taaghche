package ir.mservices.mybook.databinding;

import android.os.Bundle;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import defpackage.d;
import defpackage.da;
import defpackage.je;
import defpackage.ke;
import defpackage.t81;
import defpackage.wv2;
import defpackage.xm;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.RatingBar;

/* JADX INFO: loaded from: classes2.dex */
public class LayoutAudioTopDetailBindingImpl extends LayoutAudioTopDetailBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private OnClickListenerImpl2 mAudioBookDetailTopCellViewHolderOnBookmarkClickedAndroidViewViewOnClickListener;
    private OnClickListenerImpl mAudioBookDetailTopCellViewHolderOnSendGiftClickedAndroidViewViewOnClickListener;
    private OnClickListenerImpl1 mAudioBookDetailTopCellViewHolderOnShareBtnClickedAndroidViewViewOnClickListener;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    public static class OnClickListenerImpl implements View.OnClickListener {
        private je value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.value.h(view);
        }

        public OnClickListenerImpl setValue(je jeVar) {
            this.value = jeVar;
            if (jeVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl1 implements View.OnClickListener {
        private je value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            je jeVar = this.value;
            jeVar.getClass();
            if (!wv2.m()) {
                d.c(jeVar.i, R.string.network_error, null, null, null);
                return;
            }
            int id = jeVar.j.getId();
            int i = jeVar.i.e.d().id;
            boolean zN = t81.n(jeVar.j, wv2.l(), jeVar.f.e());
            xm xmVar = da.e;
            if (xmVar != null) {
                Bundle bundleD = xmVar.d(id, i, "Audio");
                bundleD.putBoolean("is_user_owned", zN);
                xmVar.c("bd_click_share", bundleD);
            }
            jeVar.i.W();
            jeVar.k.a(new ke(jeVar));
        }

        public OnClickListenerImpl1 setValue(je jeVar) {
            this.value = jeVar;
            if (jeVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl2 implements View.OnClickListener {
        private je value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.value.f();
        }

        public OnClickListenerImpl2 setValue(je jeVar) {
            this.value = jeVar;
            if (jeVar == null) {
                return null;
            }
            return this;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.ratingBarPanel, 4);
        sparseIntArray.put(R.id.bookDetailsRatingBar, 5);
        sparseIntArray.put(R.id.bookDetailsCommentNumber, 6);
        sparseIntArray.put(R.id.divider_1, 7);
        sparseIntArray.put(R.id.bookDetailsDurationPanel, 8);
        sparseIntArray.put(R.id.durationHourValue, 9);
        sparseIntArray.put(R.id.durationMinuteValue, 10);
        sparseIntArray.put(R.id.divider_2, 11);
        sparseIntArray.put(R.id.pricePanel, 12);
        sparseIntArray.put(R.id.currentPrice, 13);
        sparseIntArray.put(R.id.oldPrice, 14);
    }

    public LayoutAudioTopDetailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        OnClickListenerImpl onClickListenerImpl;
        OnClickListenerImpl1 value;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        je jeVar = this.mAudioBookDetailTopCellViewHolder;
        long j2 = j & 3;
        OnClickListenerImpl2 value2 = null;
        if (j2 == 0 || jeVar == null) {
            onClickListenerImpl = null;
            value = null;
        } else {
            OnClickListenerImpl onClickListenerImpl2 = this.mAudioBookDetailTopCellViewHolderOnSendGiftClickedAndroidViewViewOnClickListener;
            if (onClickListenerImpl2 == null) {
                onClickListenerImpl2 = new OnClickListenerImpl();
                this.mAudioBookDetailTopCellViewHolderOnSendGiftClickedAndroidViewViewOnClickListener = onClickListenerImpl2;
            }
            OnClickListenerImpl value3 = onClickListenerImpl2.setValue(jeVar);
            OnClickListenerImpl1 onClickListenerImpl1 = this.mAudioBookDetailTopCellViewHolderOnShareBtnClickedAndroidViewViewOnClickListener;
            if (onClickListenerImpl1 == null) {
                onClickListenerImpl1 = new OnClickListenerImpl1();
                this.mAudioBookDetailTopCellViewHolderOnShareBtnClickedAndroidViewViewOnClickListener = onClickListenerImpl1;
            }
            value = onClickListenerImpl1.setValue(jeVar);
            OnClickListenerImpl2 onClickListenerImpl22 = this.mAudioBookDetailTopCellViewHolderOnBookmarkClickedAndroidViewViewOnClickListener;
            if (onClickListenerImpl22 == null) {
                onClickListenerImpl22 = new OnClickListenerImpl2();
                this.mAudioBookDetailTopCellViewHolderOnBookmarkClickedAndroidViewViewOnClickListener = onClickListenerImpl22;
            }
            value2 = onClickListenerImpl22.setValue(jeVar);
            onClickListenerImpl = value3;
        }
        if (j2 != 0) {
            this.imageViewBookmark.setOnClickListener(value2);
            this.imageViewGift.setOnClickListener(onClickListenerImpl);
            this.imageViewShare.setOnClickListener(value);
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

    @Override // ir.mservices.mybook.databinding.LayoutAudioTopDetailBinding
    public void setAudioBookDetailTopCellViewHolder(@Nullable je jeVar) {
        this.mAudioBookDetailTopCellViewHolder = jeVar;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(1);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, @Nullable Object obj) {
        if (1 != i) {
            return false;
        }
        setAudioBookDetailTopCellViewHolder((je) obj);
        return true;
    }

    private LayoutAudioTopDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[6], (LinearLayout) objArr[8], (RatingBar) objArr[5], (TextView) objArr[13], (View) objArr[7], (View) objArr[11], (TextView) objArr[9], (TextView) objArr[10], (AppCompatImageView) objArr[3], (AppCompatImageView) objArr[2], (AppCompatImageView) objArr[1], (TextView) objArr[14], (LinearLayout) objArr[12], (LinearLayout) objArr[4]);
        this.mDirtyFlags = -1L;
        this.imageViewBookmark.setTag(null);
        this.imageViewGift.setTag(null);
        this.imageViewShare.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
