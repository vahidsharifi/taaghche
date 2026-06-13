package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutQuotesBinding implements ViewBinding {

    @NonNull
    public final View dividerUnderQoute;

    @NonNull
    public final FrameLayout headerCommentsLayout;

    @NonNull
    public final TextView moreQuotes;

    @NonNull
    public final RecyclerView quoteRecyclerView;

    @NonNull
    public final LinearLayout quotesLayout;

    @NonNull
    public final TextView quotesTitle;

    @NonNull
    private final LinearLayout rootView;

    private LayoutQuotesBinding(@NonNull LinearLayout linearLayout, @NonNull View view, @NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull LinearLayout linearLayout2, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.dividerUnderQoute = view;
        this.headerCommentsLayout = frameLayout;
        this.moreQuotes = textView;
        this.quoteRecyclerView = recyclerView;
        this.quotesLayout = linearLayout2;
        this.quotesTitle = textView2;
    }

    @NonNull
    public static LayoutQuotesBinding bind(@NonNull View view) {
        int i = R.id.divider_under_qoute;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.divider_under_qoute);
        if (viewFindChildViewById != null) {
            i = R.id.headerCommentsLayout;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.headerCommentsLayout);
            if (frameLayout != null) {
                i = R.id.moreQuotes;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.moreQuotes);
                if (textView != null) {
                    i = R.id.quote_recycler_view;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R.id.quote_recycler_view);
                    if (recyclerView != null) {
                        LinearLayout linearLayout = (LinearLayout) view;
                        i = R.id.quotesTitle;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.quotesTitle);
                        if (textView2 != null) {
                            return new LayoutQuotesBinding(linearLayout, viewFindChildViewById, frameLayout, textView, recyclerView, linearLayout, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutQuotesBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutQuotesBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_quotes, viewGroup, false);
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
