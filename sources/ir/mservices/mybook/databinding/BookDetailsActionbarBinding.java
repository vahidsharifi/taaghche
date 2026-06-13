package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import carbon.widget.TextView;
import ir.mservices.mybook.R;
import ir.mservices.presentation.purchase.AudioButtonView;
import ir.mservices.presentation.purchase.ButtonProgressBar;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BookDetailsActionbarBinding extends ViewDataBinding {

    @NonNull
    public final LinearLayout bookDetailsActionBarBg;

    @NonNull
    public final TextView bookDetailsActionBarTitle;

    @NonNull
    public final AudioButtonView toolbarAudioBuyBtn;

    @NonNull
    public final ButtonProgressBar toolbarBuyBtn;

    public BookDetailsActionbarBinding(Object obj, View view, int i, LinearLayout linearLayout, TextView textView, AudioButtonView audioButtonView, ButtonProgressBar buttonProgressBar) {
        super(obj, view, i);
        this.bookDetailsActionBarBg = linearLayout;
        this.bookDetailsActionBarTitle = textView;
        this.toolbarAudioBuyBtn = audioButtonView;
        this.toolbarBuyBtn = buttonProgressBar;
    }

    public static BookDetailsActionbarBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static BookDetailsActionbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static BookDetailsActionbarBinding bind(@NonNull View view, @Nullable Object obj) {
        return (BookDetailsActionbarBinding) ViewDataBinding.bind(obj, view, R.layout.book_details_actionbar);
    }

    @NonNull
    @Deprecated
    public static BookDetailsActionbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (BookDetailsActionbarBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.book_details_actionbar, viewGroup, z, obj);
    }

    @NonNull
    public static BookDetailsActionbarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static BookDetailsActionbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (BookDetailsActionbarBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.book_details_actionbar, null, false, obj);
    }
}
