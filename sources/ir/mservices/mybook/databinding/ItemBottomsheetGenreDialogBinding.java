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
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemBottomsheetGenreDialogBinding implements ViewBinding {

    @NonNull
    public final ButtonWithLoading btnSelectGenre;

    @NonNull
    public final LinearLayout extensionLayout;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView txtGenreMessage;

    private ItemBottomsheetGenreDialogBinding(@NonNull LinearLayout linearLayout, @NonNull ButtonWithLoading buttonWithLoading, @NonNull LinearLayout linearLayout2, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.btnSelectGenre = buttonWithLoading;
        this.extensionLayout = linearLayout2;
        this.txtGenreMessage = textView;
    }

    @NonNull
    public static ItemBottomsheetGenreDialogBinding bind(@NonNull View view) {
        int i = R.id.btnSelectGenre;
        ButtonWithLoading buttonWithLoading = (ButtonWithLoading) ViewBindings.findChildViewById(view, R.id.btnSelectGenre);
        if (buttonWithLoading != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.txtGenreMessage);
            if (textView != null) {
                return new ItemBottomsheetGenreDialogBinding(linearLayout, buttonWithLoading, linearLayout, textView);
            }
            i = R.id.txtGenreMessage;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemBottomsheetGenreDialogBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemBottomsheetGenreDialogBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_bottomsheet_genre_dialog, viewGroup, false);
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
