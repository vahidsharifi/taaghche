package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemBottomsheetExtensionBinding implements ViewBinding {

    @NonNull
    public final ButtonWithLoading btnSubscriptionExtendedTitle;

    @NonNull
    public final LinearLayout extensionLayout;

    @NonNull
    public final FrameLayout rootLayout;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final TextView txtSubscriptionMessage;

    private ItemBottomsheetExtensionBinding(@NonNull FrameLayout frameLayout, @NonNull ButtonWithLoading buttonWithLoading, @NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout2, @NonNull TextView textView) {
        this.rootView = frameLayout;
        this.btnSubscriptionExtendedTitle = buttonWithLoading;
        this.extensionLayout = linearLayout;
        this.rootLayout = frameLayout2;
        this.txtSubscriptionMessage = textView;
    }

    @NonNull
    public static ItemBottomsheetExtensionBinding bind(@NonNull View view) {
        int i = R.id.btnSubscriptionExtendedTitle;
        ButtonWithLoading buttonWithLoading = (ButtonWithLoading) ViewBindings.findChildViewById(view, R.id.btnSubscriptionExtendedTitle);
        if (buttonWithLoading != null) {
            i = R.id.extensionLayout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.extensionLayout);
            if (linearLayout != null) {
                FrameLayout frameLayout = (FrameLayout) view;
                i = R.id.txtSubscriptionMessage;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.txtSubscriptionMessage);
                if (textView != null) {
                    return new ItemBottomsheetExtensionBinding(frameLayout, buttonWithLoading, linearLayout, frameLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemBottomsheetExtensionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemBottomsheetExtensionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_bottomsheet_extension, viewGroup, false);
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
