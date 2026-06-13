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
public final class ItemBannerBoxImageBinding implements ViewBinding {

    @NonNull
    public final TextView bannerBoxImageDes;

    @NonNull
    public final TextView bannerBoxImageTitle;

    @NonNull
    public final ImageView bannerBoxImageView;

    @NonNull
    private final LinearLayout rootView;

    private ItemBannerBoxImageBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView) {
        this.rootView = linearLayout;
        this.bannerBoxImageDes = textView;
        this.bannerBoxImageTitle = textView2;
        this.bannerBoxImageView = imageView;
    }

    @NonNull
    public static ItemBannerBoxImageBinding bind(@NonNull View view) {
        int i = R.id.bannerBoxImageDes;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.bannerBoxImageDes);
        if (textView != null) {
            i = R.id.bannerBoxImageTitle;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.bannerBoxImageTitle);
            if (textView2 != null) {
                i = R.id.bannerBoxImageView;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.bannerBoxImageView);
                if (imageView != null) {
                    return new ItemBannerBoxImageBinding((LinearLayout) view, textView, textView2, imageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemBannerBoxImageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemBannerBoxImageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_banner_box_image, viewGroup, false);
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
