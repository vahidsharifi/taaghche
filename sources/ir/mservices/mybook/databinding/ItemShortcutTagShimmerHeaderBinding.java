package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import carbon.widget.TextView;
import com.google.android.material.card.MaterialCardView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemShortcutTagShimmerHeaderBinding implements ViewBinding {

    @NonNull
    public final MaterialCardView cvShortcutContainer;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView txtShortcutTitle;

    private ItemShortcutTagShimmerHeaderBinding(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull TextView textView) {
        this.rootView = constraintLayout;
        this.cvShortcutContainer = materialCardView;
        this.txtShortcutTitle = textView;
    }

    @NonNull
    public static ItemShortcutTagShimmerHeaderBinding bind(@NonNull View view) {
        int i = R.id.cvShortcutContainer;
        MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(view, R.id.cvShortcutContainer);
        if (materialCardView != null) {
            i = R.id.txtShortcutTitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.txtShortcutTitle);
            if (textView != null) {
                return new ItemShortcutTagShimmerHeaderBinding((ConstraintLayout) view, materialCardView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemShortcutTagShimmerHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemShortcutTagShimmerHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_shortcut_tag_shimmer_header, viewGroup, false);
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
