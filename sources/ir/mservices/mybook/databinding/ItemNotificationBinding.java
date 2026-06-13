package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.CircleImageView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ItemNotificationBinding extends ViewDataBinding {

    @NonNull
    public final FrameLayout coverContainer;

    @NonNull
    public final ImageView itemNotificationActionView;

    @NonNull
    public final BookCoverImageView itemNotificationBookCover;

    @NonNull
    public final TextView itemNotificationDate;

    @NonNull
    public final CircleImageView itemNotificationDefaultCover;

    @NonNull
    public final TextView itemNotificationDesc;

    @NonNull
    public final View itemNotificationDivider;

    @NonNull
    public final carbon.widget.ImageView itemNotificationProfileCover;

    @NonNull
    public final TextView itemNotificationTitle;

    @NonNull
    public final RelativeLayout mainLayout;

    public ItemNotificationBinding(Object obj, View view, int i, FrameLayout frameLayout, ImageView imageView, BookCoverImageView bookCoverImageView, TextView textView, CircleImageView circleImageView, TextView textView2, View view2, carbon.widget.ImageView imageView2, TextView textView3, RelativeLayout relativeLayout) {
        super(obj, view, i);
        this.coverContainer = frameLayout;
        this.itemNotificationActionView = imageView;
        this.itemNotificationBookCover = bookCoverImageView;
        this.itemNotificationDate = textView;
        this.itemNotificationDefaultCover = circleImageView;
        this.itemNotificationDesc = textView2;
        this.itemNotificationDivider = view2;
        this.itemNotificationProfileCover = imageView2;
        this.itemNotificationTitle = textView3;
        this.mainLayout = relativeLayout;
    }

    public static ItemNotificationBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemNotificationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemNotificationBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemNotificationBinding) ViewDataBinding.bind(obj, view, R.layout.item_notification);
    }

    @NonNull
    @Deprecated
    public static ItemNotificationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemNotificationBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_notification, viewGroup, z, obj);
    }

    @NonNull
    public static ItemNotificationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemNotificationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemNotificationBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_notification, null, false, obj);
    }
}
