package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemPriceBinding implements ViewBinding {

    @NonNull
    public final TextView bookCoverBeforeOffPrice;

    @NonNull
    public final TextView bookCoverPrice;

    @NonNull
    private final LinearLayout rootView;

    private ItemPriceBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.bookCoverBeforeOffPrice = textView;
        this.bookCoverPrice = textView2;
    }

    @NonNull
    public static ItemPriceBinding bind(@NonNull View view) {
        int i = R.id.bookCoverBeforeOffPrice;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.bookCoverBeforeOffPrice);
        if (textView != null) {
            i = R.id.bookCoverPrice;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.bookCoverPrice);
            if (textView2 != null) {
                return new ItemPriceBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemPriceBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemPriceBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_price, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
