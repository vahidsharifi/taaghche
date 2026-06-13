package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemTableOfContentLtrBinding implements ViewBinding {

    @NonNull
    public final ImageView imgExpand;

    @NonNull
    public final LinearLayout linearPadding;

    @NonNull
    public final LinearLayout linearTocTitle;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final View tableOfContentDivider;

    @NonNull
    public final TextView tableOfContentPageNo;

    @NonNull
    public final ImageView tableOfContentSelected;

    @NonNull
    public final TextView tableOfContentTitle;

    @NonNull
    public final View viewPadding;

    private ItemTableOfContentLtrBinding(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull View view, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull TextView textView2, @NonNull View view2) {
        this.rootView = relativeLayout;
        this.imgExpand = imageView;
        this.linearPadding = linearLayout;
        this.linearTocTitle = linearLayout2;
        this.tableOfContentDivider = view;
        this.tableOfContentPageNo = textView;
        this.tableOfContentSelected = imageView2;
        this.tableOfContentTitle = textView2;
        this.viewPadding = view2;
    }

    @NonNull
    public static ItemTableOfContentLtrBinding bind(@NonNull View view) {
        int i = R.id.imgExpand;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.imgExpand);
        if (imageView != null) {
            i = R.id.linearPadding;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linearPadding);
            if (linearLayout != null) {
                i = R.id.linearTocTitle;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linearTocTitle);
                if (linearLayout2 != null) {
                    i = R.id.tableOfContentDivider;
                    View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tableOfContentDivider);
                    if (viewFindChildViewById != null) {
                        i = R.id.tableOfContentPageNo;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.tableOfContentPageNo);
                        if (textView != null) {
                            i = R.id.tableOfContentSelected;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.tableOfContentSelected);
                            if (imageView2 != null) {
                                i = R.id.tableOfContentTitle;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.tableOfContentTitle);
                                if (textView2 != null) {
                                    i = R.id.viewPadding;
                                    View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.viewPadding);
                                    if (viewFindChildViewById2 != null) {
                                        return new ItemTableOfContentLtrBinding((RelativeLayout) view, imageView, linearLayout, linearLayout2, viewFindChildViewById, textView, imageView2, textView2, viewFindChildViewById2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemTableOfContentLtrBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemTableOfContentLtrBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_table_of_content_ltr, viewGroup, false);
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
