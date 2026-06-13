package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemBooksBoxHeaderBinding implements ViewBinding {

    @NonNull
    public final TextView itemBoxHeaderSubTitle;

    @NonNull
    public final TextView itemBoxHeaderTitle;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final TextView tagTitle;

    private ItemBooksBoxHeaderBinding(@NonNull RelativeLayout relativeLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.rootView = relativeLayout;
        this.itemBoxHeaderSubTitle = textView;
        this.itemBoxHeaderTitle = textView2;
        this.tagTitle = textView3;
    }

    @NonNull
    public static ItemBooksBoxHeaderBinding bind(@NonNull View view) {
        int i = R.id.itemBoxHeaderSubTitle;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.itemBoxHeaderSubTitle);
        if (textView != null) {
            i = R.id.itemBoxHeaderTitle;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.itemBoxHeaderTitle);
            if (textView2 != null) {
                i = R.id.tagTitle;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.tagTitle);
                if (textView3 != null) {
                    return new ItemBooksBoxHeaderBinding((RelativeLayout) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemBooksBoxHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemBooksBoxHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_books_box_header, viewGroup, false);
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
