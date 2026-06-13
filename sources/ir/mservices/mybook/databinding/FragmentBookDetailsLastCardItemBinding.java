package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.card.MaterialCardView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentBookDetailsLastCardItemBinding extends ViewDataBinding {

    @NonNull
    public final LinearLayout bookDetailsTopCellLayout;

    @NonNull
    public final MaterialCardView button;

    @NonNull
    public final ImageView image;

    public FragmentBookDetailsLastCardItemBinding(Object obj, View view, int i, LinearLayout linearLayout, MaterialCardView materialCardView, ImageView imageView) {
        super(obj, view, i);
        this.bookDetailsTopCellLayout = linearLayout;
        this.button = materialCardView;
        this.image = imageView;
    }

    public static FragmentBookDetailsLastCardItemBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentBookDetailsLastCardItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentBookDetailsLastCardItemBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentBookDetailsLastCardItemBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_book_details_last_card_item);
    }

    @NonNull
    @Deprecated
    public static FragmentBookDetailsLastCardItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentBookDetailsLastCardItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_book_details_last_card_item, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentBookDetailsLastCardItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentBookDetailsLastCardItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentBookDetailsLastCardItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_book_details_last_card_item, null, false, obj);
    }
}
