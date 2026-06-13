package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutDeskDialogButtonsBinding implements ViewBinding {

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final AppCompatTextView txtCancelDeskDialog;

    @NonNull
    public final AppCompatTextView txtConfirmDeskDialog;

    @NonNull
    public final View vReadingDeskDialogLineBottom;

    @NonNull
    public final View vSeprator;

    private LayoutDeskDialogButtonsBinding(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull View view, @NonNull View view2) {
        this.rootView = constraintLayout;
        this.txtCancelDeskDialog = appCompatTextView;
        this.txtConfirmDeskDialog = appCompatTextView2;
        this.vReadingDeskDialogLineBottom = view;
        this.vSeprator = view2;
    }

    @NonNull
    public static LayoutDeskDialogButtonsBinding bind(@NonNull View view) {
        int i = R.id.txtCancelDeskDialog;
        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtCancelDeskDialog);
        if (appCompatTextView != null) {
            i = R.id.txtConfirmDeskDialog;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(view, R.id.txtConfirmDeskDialog);
            if (appCompatTextView2 != null) {
                i = R.id.vReadingDeskDialogLineBottom;
                View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.vReadingDeskDialogLineBottom);
                if (viewFindChildViewById != null) {
                    i = R.id.vSeprator;
                    View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.vSeprator);
                    if (viewFindChildViewById2 != null) {
                        return new LayoutDeskDialogButtonsBinding((ConstraintLayout) view, appCompatTextView, appCompatTextView2, viewFindChildViewById, viewFindChildViewById2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutDeskDialogButtonsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutDeskDialogButtonsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_desk_dialog_buttons, viewGroup, false);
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
