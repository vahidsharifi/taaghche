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
import defpackage.ck3;
import defpackage.d;
import defpackage.da;
import defpackage.dk3;
import defpackage.t81;
import defpackage.wv2;
import defpackage.xm;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.RatingBar;

/* JADX INFO: loaded from: classes2.dex */
public class LayoutTextTopDetailBindingImpl extends LayoutTextTopDetailBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private OnClickListenerImpl1 mTextBookDetailTopCellViewHolderOnBookmarkClickedAndroidViewViewOnClickListener;
    private OnClickListenerImpl mTextBookDetailTopCellViewHolderOnSendGiftClickedAndroidViewViewOnClickListener;
    private OnClickListenerImpl2 mTextBookDetailTopCellViewHolderOnShareBtnClickedAndroidViewViewOnClickListener;

    @NonNull
    private final ConstraintLayout mboundView0;

    public static class OnClickListenerImpl implements View.OnClickListener {
        private dk3 value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.value.d(view);
        }

        public OnClickListenerImpl setValue(dk3 dk3Var) {
            this.value = dk3Var;
            if (dk3Var == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl1 implements View.OnClickListener {
        private dk3 value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.value.c();
        }

        public OnClickListenerImpl1 setValue(dk3 dk3Var) {
            this.value = dk3Var;
            if (dk3Var == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl2 implements View.OnClickListener {
        private dk3 value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            dk3 dk3Var = this.value;
            dk3Var.getClass();
            if (!wv2.m()) {
                d.c(dk3Var.j, R.string.network_error, null, null, null);
                return;
            }
            int id = dk3Var.k.getId();
            int i = dk3Var.j.e.d().id;
            boolean zN = t81.n(dk3Var.k, wv2.l(), dk3Var.g.e());
            xm xmVar = da.e;
            if (xmVar != null) {
                Bundle bundleD = xmVar.d(id, i, "Text");
                bundleD.putBoolean("is_user_owned", zN);
                xmVar.c("bd_click_share", bundleD);
            }
            dk3Var.j.W();
            dk3Var.l.a(new ck3(dk3Var));
        }

        public OnClickListenerImpl2 setValue(dk3 dk3Var) {
            this.value = dk3Var;
            if (dk3Var == null) {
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
        sparseIntArray.put(R.id.bookDetailsTypeImage, 8);
        sparseIntArray.put(R.id.bookDetailsDurationPanel, 9);
        sparseIntArray.put(R.id.durationHourValue, 10);
        sparseIntArray.put(R.id.durationMinuteValue, 11);
        sparseIntArray.put(R.id.divider_2, 12);
        sparseIntArray.put(R.id.pricePanel, 13);
        sparseIntArray.put(R.id.currentPrice, 14);
        sparseIntArray.put(R.id.oldPrice, 15);
    }

    public LayoutTextTopDetailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        OnClickListenerImpl onClickListenerImpl;
        OnClickListenerImpl2 value;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        dk3 dk3Var = this.mTextBookDetailTopCellViewHolder;
        long j2 = j & 3;
        OnClickListenerImpl1 onClickListenerImpl1 = null;
        if (j2 == 0 || dk3Var == null) {
            onClickListenerImpl = null;
            value = null;
        } else {
            OnClickListenerImpl onClickListenerImpl2 = this.mTextBookDetailTopCellViewHolderOnSendGiftClickedAndroidViewViewOnClickListener;
            if (onClickListenerImpl2 == null) {
                onClickListenerImpl2 = new OnClickListenerImpl();
                this.mTextBookDetailTopCellViewHolderOnSendGiftClickedAndroidViewViewOnClickListener = onClickListenerImpl2;
            }
            OnClickListenerImpl value2 = onClickListenerImpl2.setValue(dk3Var);
            OnClickListenerImpl1 onClickListenerImpl12 = this.mTextBookDetailTopCellViewHolderOnBookmarkClickedAndroidViewViewOnClickListener;
            if (onClickListenerImpl12 == null) {
                onClickListenerImpl12 = new OnClickListenerImpl1();
                this.mTextBookDetailTopCellViewHolderOnBookmarkClickedAndroidViewViewOnClickListener = onClickListenerImpl12;
            }
            OnClickListenerImpl1 value3 = onClickListenerImpl12.setValue(dk3Var);
            OnClickListenerImpl2 onClickListenerImpl22 = this.mTextBookDetailTopCellViewHolderOnShareBtnClickedAndroidViewViewOnClickListener;
            if (onClickListenerImpl22 == null) {
                onClickListenerImpl22 = new OnClickListenerImpl2();
                this.mTextBookDetailTopCellViewHolderOnShareBtnClickedAndroidViewViewOnClickListener = onClickListenerImpl22;
            }
            value = onClickListenerImpl22.setValue(dk3Var);
            onClickListenerImpl = value2;
            onClickListenerImpl1 = value3;
        }
        if (j2 != 0) {
            this.imageViewBookmark.setOnClickListener(onClickListenerImpl1);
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

    @Override // ir.mservices.mybook.databinding.LayoutTextTopDetailBinding
    public void setTextBookDetailTopCellViewHolder(@Nullable dk3 dk3Var) {
        this.mTextBookDetailTopCellViewHolder = dk3Var;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(2);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, @Nullable Object obj) {
        if (2 != i) {
            return false;
        }
        setTextBookDetailTopCellViewHolder((dk3) obj);
        return true;
    }

    private LayoutTextTopDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[6], (LinearLayout) objArr[9], (RatingBar) objArr[5], (AppCompatImageView) objArr[8], (TextView) objArr[14], (View) objArr[7], (View) objArr[12], (TextView) objArr[10], (TextView) objArr[11], (AppCompatImageView) objArr[3], (AppCompatImageView) objArr[2], (AppCompatImageView) objArr[1], (TextView) objArr[15], (LinearLayout) objArr[13], (LinearLayout) objArr[4]);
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
