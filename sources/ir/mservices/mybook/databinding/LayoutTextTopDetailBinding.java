package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import defpackage.dk3;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.RatingBar;

/* JADX INFO: loaded from: classes2.dex */
public abstract class LayoutTextTopDetailBinding extends ViewDataBinding {

    @NonNull
    public final TextView bookDetailsCommentNumber;

    @NonNull
    public final LinearLayout bookDetailsDurationPanel;

    @NonNull
    public final RatingBar bookDetailsRatingBar;

    @NonNull
    public final AppCompatImageView bookDetailsTypeImage;

    @NonNull
    public final TextView currentPrice;

    @NonNull
    public final View divider1;

    @NonNull
    public final View divider2;

    @NonNull
    public final TextView durationHourValue;

    @NonNull
    public final TextView durationMinuteValue;

    @NonNull
    public final AppCompatImageView imageViewBookmark;

    @NonNull
    public final AppCompatImageView imageViewGift;

    @NonNull
    public final AppCompatImageView imageViewShare;

    @Bindable
    public dk3 mTextBookDetailTopCellViewHolder;

    @NonNull
    public final TextView oldPrice;

    @NonNull
    public final LinearLayout pricePanel;

    @NonNull
    public final LinearLayout ratingBarPanel;

    public LayoutTextTopDetailBinding(Object obj, View view, int i, TextView textView, LinearLayout linearLayout, RatingBar ratingBar, AppCompatImageView appCompatImageView, TextView textView2, View view2, View view3, TextView textView3, TextView textView4, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, TextView textView5, LinearLayout linearLayout2, LinearLayout linearLayout3) {
        super(obj, view, i);
        this.bookDetailsCommentNumber = textView;
        this.bookDetailsDurationPanel = linearLayout;
        this.bookDetailsRatingBar = ratingBar;
        this.bookDetailsTypeImage = appCompatImageView;
        this.currentPrice = textView2;
        this.divider1 = view2;
        this.divider2 = view3;
        this.durationHourValue = textView3;
        this.durationMinuteValue = textView4;
        this.imageViewBookmark = appCompatImageView2;
        this.imageViewGift = appCompatImageView3;
        this.imageViewShare = appCompatImageView4;
        this.oldPrice = textView5;
        this.pricePanel = linearLayout2;
        this.ratingBarPanel = linearLayout3;
    }

    public static LayoutTextTopDetailBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static LayoutTextTopDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public dk3 getTextBookDetailTopCellViewHolder() {
        return this.mTextBookDetailTopCellViewHolder;
    }

    public abstract void setTextBookDetailTopCellViewHolder(@Nullable dk3 dk3Var);

    @Deprecated
    public static LayoutTextTopDetailBinding bind(@NonNull View view, @Nullable Object obj) {
        return (LayoutTextTopDetailBinding) ViewDataBinding.bind(obj, view, R.layout.layout_text_top_detail);
    }

    @NonNull
    @Deprecated
    public static LayoutTextTopDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (LayoutTextTopDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_text_top_detail, viewGroup, z, obj);
    }

    @NonNull
    public static LayoutTextTopDetailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static LayoutTextTopDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (LayoutTextTopDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_text_top_detail, null, false, obj);
    }
}
