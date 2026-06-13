package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemEpubSearchHeaderLtrBinding implements ViewBinding {

    @NonNull
    private final TextView rootView;

    @NonNull
    public final TextView txtSearchHeader;

    private ItemEpubSearchHeaderLtrBinding(@NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = textView;
        this.txtSearchHeader = textView2;
    }

    @NonNull
    public static ItemEpubSearchHeaderLtrBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new ItemEpubSearchHeaderLtrBinding(textView, textView);
    }

    @NonNull
    public static ItemEpubSearchHeaderLtrBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemEpubSearchHeaderLtrBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_epub_search_header_ltr, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public TextView getRoot() {
        return this.rootView;
    }
}
