package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mikhaellopez.circularimageview.CircularImageView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemProfileAvatarBinding implements ViewBinding {

    @NonNull
    public final CircularImageView cimgProfileAvatar;

    @NonNull
    private final ConstraintLayout rootView;

    private ItemProfileAvatarBinding(@NonNull ConstraintLayout constraintLayout, @NonNull CircularImageView circularImageView) {
        this.rootView = constraintLayout;
        this.cimgProfileAvatar = circularImageView;
    }

    @NonNull
    public static ItemProfileAvatarBinding bind(@NonNull View view) {
        CircularImageView circularImageView = (CircularImageView) ViewBindings.findChildViewById(view, R.id.cimgProfileAvatar);
        if (circularImageView != null) {
            return new ItemProfileAvatarBinding((ConstraintLayout) view, circularImageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.cimgProfileAvatar)));
    }

    @NonNull
    public static ItemProfileAvatarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemProfileAvatarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_profile_avatar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
