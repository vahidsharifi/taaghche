package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemShortcutTagFooterBinding implements ViewBinding {

    @NonNull
    public final MaterialCardView cvShortcutContainer;

    @NonNull
    public final AppCompatImageView imgShortcutArrow;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final AppCompatTextView txtShortcutTitle;

    private ItemShortcutTagFooterBinding(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatTextView appCompatTextView) {
        this.rootView = constraintLayout;
        this.cvShortcutContainer = materialCardView;
        this.imgShortcutArrow = appCompatImageView;
        this.txtShortcutTitle = appCompatTextView;
    }

    @NonNull
    public static ItemShortcutTagFooterBinding bind(@NonNull View view) {
        int i = R.id.cvShortcutContainer;
        MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(view, R.id.cvShortcutContainer);
        if (materialCardView != null) {
            i = R.id.imgShortcutArrow;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, R.id.imgShortcutArrow);
            if (appCompatImageView != null) {
                i = R.id.txtShortcutTitle;
                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtShortcutTitle);
                if (appCompatTextView != null) {
                    return new ItemShortcutTagFooterBinding((ConstraintLayout) view, materialCardView, appCompatImageView, appCompatTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemShortcutTagFooterBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemShortcutTagFooterBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_shortcut_tag_footer, viewGroup, false);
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
