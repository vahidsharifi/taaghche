package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import carbon.widget.TextView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemPanelWithImageBinding implements ViewBinding {

    @NonNull
    public final TextView panelBottomText;

    @NonNull
    public final ImageView panelImage;

    @NonNull
    public final LinearLayout panelLayout;

    @NonNull
    public final TextView panelTitle;

    @NonNull
    private final LinearLayout rootView;

    private ItemPanelWithImageBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout2, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.panelBottomText = textView;
        this.panelImage = imageView;
        this.panelLayout = linearLayout2;
        this.panelTitle = textView2;
    }

    @NonNull
    public static ItemPanelWithImageBinding bind(@NonNull View view) {
        int i = R.id.panelBottomText;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.panelBottomText);
        if (textView != null) {
            i = R.id.panelImage;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.panelImage);
            if (imageView != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i = R.id.panelTitle;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.panelTitle);
                if (textView2 != null) {
                    return new ItemPanelWithImageBinding(linearLayout, textView, imageView, linearLayout, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemPanelWithImageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemPanelWithImageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_panel_with_image, viewGroup, false);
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
