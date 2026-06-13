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
public final class ItemStickyFooterCategoryManagerBinding implements ViewBinding {

    @NonNull
    public final TextView addCategory;

    @NonNull
    public final View bottomDivider;

    @NonNull
    public final TextView cancel;

    @NonNull
    public final View midleDivider;

    @NonNull
    public final TextView register;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final View topDivider;

    private ItemStickyFooterCategoryManagerBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull View view, @NonNull TextView textView2, @NonNull View view2, @NonNull TextView textView3, @NonNull View view3) {
        this.rootView = linearLayout;
        this.addCategory = textView;
        this.bottomDivider = view;
        this.cancel = textView2;
        this.midleDivider = view2;
        this.register = textView3;
        this.topDivider = view3;
    }

    @NonNull
    public static ItemStickyFooterCategoryManagerBinding bind(@NonNull View view) {
        int i = R.id.addCategory;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.addCategory);
        if (textView != null) {
            i = R.id.bottomDivider;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.bottomDivider);
            if (viewFindChildViewById != null) {
                i = R.id.cancel;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.cancel);
                if (textView2 != null) {
                    i = R.id.midleDivider;
                    View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.midleDivider);
                    if (viewFindChildViewById2 != null) {
                        i = R.id.register;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.register);
                        if (textView3 != null) {
                            i = R.id.topDivider;
                            View viewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.topDivider);
                            if (viewFindChildViewById3 != null) {
                                return new ItemStickyFooterCategoryManagerBinding((LinearLayout) view, textView, viewFindChildViewById, textView2, viewFindChildViewById2, textView3, viewFindChildViewById3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemStickyFooterCategoryManagerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemStickyFooterCategoryManagerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_sticky_footer_category_manager, viewGroup, false);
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
