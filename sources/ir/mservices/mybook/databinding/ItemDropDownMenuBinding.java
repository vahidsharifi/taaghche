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
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemDropDownMenuBinding implements ViewBinding {

    @NonNull
    public final ImageView dropDownImage;

    @NonNull
    public final TextView dropDownTitle;

    @NonNull
    private final LinearLayout rootView;

    private ItemDropDownMenuBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.dropDownImage = imageView;
        this.dropDownTitle = textView;
    }

    @NonNull
    public static ItemDropDownMenuBinding bind(@NonNull View view) {
        int i = R.id.dropDownImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.dropDownImage);
        if (imageView != null) {
            i = R.id.dropDownTitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.dropDownTitle);
            if (textView != null) {
                return new ItemDropDownMenuBinding((LinearLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemDropDownMenuBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemDropDownMenuBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_drop_down_menu, viewGroup, false);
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
