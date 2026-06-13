package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemEpubSearchValueLtrBinding implements ViewBinding {

    @NonNull
    public final View divider;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final TextView txtSearchPageNo;

    @NonNull
    public final TextView txtSearchValue;

    private ItemEpubSearchValueLtrBinding(@NonNull RelativeLayout relativeLayout, @NonNull View view, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = relativeLayout;
        this.divider = view;
        this.txtSearchPageNo = textView;
        this.txtSearchValue = textView2;
    }

    @NonNull
    public static ItemEpubSearchValueLtrBinding bind(@NonNull View view) {
        int i = R.id.divider;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.divider);
        if (viewFindChildViewById != null) {
            i = R.id.txtSearchPageNo;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.txtSearchPageNo);
            if (textView != null) {
                i = R.id.txtSearchValue;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.txtSearchValue);
                if (textView2 != null) {
                    return new ItemEpubSearchValueLtrBinding((RelativeLayout) view, viewFindChildViewById, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemEpubSearchValueLtrBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemEpubSearchValueLtrBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_epub_search_value_ltr, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
