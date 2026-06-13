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
public final class ItemFaqBinding implements ViewBinding {

    @NonNull
    public final LinearLayout faqFoo;

    @NonNull
    public final TextView faqPopularQuestionAnswer;

    @NonNull
    public final TextView faqPopularQuestionTitle;

    @NonNull
    private final LinearLayout rootView;

    private ItemFaqBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.faqFoo = linearLayout2;
        this.faqPopularQuestionAnswer = textView;
        this.faqPopularQuestionTitle = textView2;
    }

    @NonNull
    public static ItemFaqBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.faqPopularQuestionAnswer;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.faqPopularQuestionAnswer);
        if (textView != null) {
            i = R.id.faqPopularQuestionTitle;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.faqPopularQuestionTitle);
            if (textView2 != null) {
                return new ItemFaqBinding(linearLayout, linearLayout, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemFaqBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemFaqBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_faq, viewGroup, false);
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
