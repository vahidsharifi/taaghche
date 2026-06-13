package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemProfileBottomSheetHeaderBinding implements ViewBinding {

    @NonNull
    public final TextView headerTitle;

    @NonNull
    public final ConstraintLayout linearHeader;

    @NonNull
    public final ImageView loginImage;

    @NonNull
    public final TextView loginTitle;

    @NonNull
    private final FrameLayout rootView;

    private ItemProfileBottomSheetHeaderBinding(@NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView2) {
        this.rootView = frameLayout;
        this.headerTitle = textView;
        this.linearHeader = constraintLayout;
        this.loginImage = imageView;
        this.loginTitle = textView2;
    }

    @NonNull
    public static ItemProfileBottomSheetHeaderBinding bind(@NonNull View view) {
        int i = R.id.headerTitle;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.headerTitle);
        if (textView != null) {
            i = R.id.linearHeader;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, R.id.linearHeader);
            if (constraintLayout != null) {
                i = R.id.loginImage;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.loginImage);
                if (imageView != null) {
                    i = R.id.loginTitle;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.loginTitle);
                    if (textView2 != null) {
                        return new ItemProfileBottomSheetHeaderBinding((FrameLayout) view, textView, constraintLayout, imageView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemProfileBottomSheetHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemProfileBottomSheetHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_profile_bottom_sheet_header, viewGroup, false);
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
