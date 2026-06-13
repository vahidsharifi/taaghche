package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import defpackage.u63;
import ir.mservices.mybook.R;
import ir.mservices.presentation.views.Button;
import ir.mservices.presentation.views.EditText;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentSendBookSuggestionBinding extends ViewDataBinding {

    @NonNull
    public final RelativeLayout frame;

    @Bindable
    public u63.a mHandler;

    @NonNull
    public final View sendBookSuggestionDivider10;

    @NonNull
    public final View sendBookSuggestionDivider20;

    @NonNull
    public final View sendBookSuggestionDivider30;

    @NonNull
    public final View sendBookSuggestionDividerTop;

    @NonNull
    public final Button sendBookSuggestionSendBtn;

    @NonNull
    public final EditText suggestedBookAuthor;

    @NonNull
    public final EditText suggestedBookDescription;

    @NonNull
    public final EditText suggestedBookName;

    @NonNull
    public final EditText suggestedBookPublisher;

    public FragmentSendBookSuggestionBinding(Object obj, View view, int i, RelativeLayout relativeLayout, View view2, View view3, View view4, View view5, Button button, EditText editText, EditText editText2, EditText editText3, EditText editText4) {
        super(obj, view, i);
        this.frame = relativeLayout;
        this.sendBookSuggestionDivider10 = view2;
        this.sendBookSuggestionDivider20 = view3;
        this.sendBookSuggestionDivider30 = view4;
        this.sendBookSuggestionDividerTop = view5;
        this.sendBookSuggestionSendBtn = button;
        this.suggestedBookAuthor = editText;
        this.suggestedBookDescription = editText2;
        this.suggestedBookName = editText3;
        this.suggestedBookPublisher = editText4;
    }

    public static FragmentSendBookSuggestionBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentSendBookSuggestionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public u63.a getHandler() {
        return this.mHandler;
    }

    public abstract void setHandler(@Nullable u63.a aVar);

    @Deprecated
    public static FragmentSendBookSuggestionBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentSendBookSuggestionBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_send_book_suggestion);
    }

    @NonNull
    @Deprecated
    public static FragmentSendBookSuggestionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentSendBookSuggestionBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_send_book_suggestion, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentSendBookSuggestionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentSendBookSuggestionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentSendBookSuggestionBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_send_book_suggestion, null, false, obj);
    }
}
