package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemGenericBinding implements ViewBinding {

    @NonNull
    public final TextView genericItemLeftSubtitle;

    @NonNull
    public final TextView genericItemLeftTitle;

    @NonNull
    public final TextView genericItemRightSubtitle;

    @NonNull
    public final TextView genericItemRightTitle;

    @NonNull
    private final FrameLayout rootView;

    private ItemGenericBinding(@NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.rootView = frameLayout;
        this.genericItemLeftSubtitle = textView;
        this.genericItemLeftTitle = textView2;
        this.genericItemRightSubtitle = textView3;
        this.genericItemRightTitle = textView4;
    }

    @NonNull
    public static ItemGenericBinding bind(@NonNull View view) {
        int i = R.id.generic_item_left_subtitle;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.generic_item_left_subtitle);
        if (textView != null) {
            i = R.id.generic_item_left_title;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.generic_item_left_title);
            if (textView2 != null) {
                i = R.id.generic_item_right_subtitle;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.generic_item_right_subtitle);
                if (textView3 != null) {
                    i = R.id.generic_item_right_title;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R.id.generic_item_right_title);
                    if (textView4 != null) {
                        return new ItemGenericBinding((FrameLayout) view, textView, textView2, textView3, textView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemGenericBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemGenericBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_generic, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
