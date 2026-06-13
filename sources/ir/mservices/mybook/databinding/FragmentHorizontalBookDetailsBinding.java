package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.dolatkia.horizontallycardslibrary.CardViewPager;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentHorizontalBookDetailsBinding extends ViewDataBinding {

    @NonNull
    public final CardViewPager cardViewPager;

    public FragmentHorizontalBookDetailsBinding(Object obj, View view, int i, CardViewPager cardViewPager) {
        super(obj, view, i);
        this.cardViewPager = cardViewPager;
    }

    public static FragmentHorizontalBookDetailsBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentHorizontalBookDetailsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentHorizontalBookDetailsBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentHorizontalBookDetailsBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_horizontal_book_details);
    }

    @NonNull
    @Deprecated
    public static FragmentHorizontalBookDetailsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentHorizontalBookDetailsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_horizontal_book_details, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentHorizontalBookDetailsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentHorizontalBookDetailsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentHorizontalBookDetailsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_horizontal_book_details, null, false, obj);
    }
}
