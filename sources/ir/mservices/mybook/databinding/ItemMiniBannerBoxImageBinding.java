package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import carbon.widget.ImageView;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemMiniBannerBoxImageBinding implements ViewBinding {

    @NonNull
    public final TextView miniBannerBoxImageDes;

    @NonNull
    public final TextView miniBannerBoxImageTitle;

    @NonNull
    public final ImageView miniBannerBoxImageView;

    @NonNull
    private final LinearLayout rootView;

    private ItemMiniBannerBoxImageBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView) {
        this.rootView = linearLayout;
        this.miniBannerBoxImageDes = textView;
        this.miniBannerBoxImageTitle = textView2;
        this.miniBannerBoxImageView = imageView;
    }

    @NonNull
    public static ItemMiniBannerBoxImageBinding bind(@NonNull View view) {
        int i = R.id.miniBannerBoxImageDes;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.miniBannerBoxImageDes);
        if (textView != null) {
            i = R.id.miniBannerBoxImageTitle;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.miniBannerBoxImageTitle);
            if (textView2 != null) {
                i = R.id.miniBannerBoxImageView;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.miniBannerBoxImageView);
                if (imageView != null) {
                    return new ItemMiniBannerBoxImageBinding((LinearLayout) view, textView, textView2, imageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemMiniBannerBoxImageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemMiniBannerBoxImageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_mini_banner_box_image, viewGroup, false);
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
