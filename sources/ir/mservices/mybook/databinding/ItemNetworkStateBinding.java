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
public final class ItemNetworkStateBinding implements ViewBinding {

    @NonNull
    public final TextView errorMsg;

    @NonNull
    public final LinearLayout linearLayout;

    @NonNull
    public final View progressBar;

    @NonNull
    public final ButtonWithLoading retryButton;

    @NonNull
    private final LinearLayout rootView;

    private ItemNetworkStateBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull LinearLayout linearLayout2, @NonNull View view, @NonNull ButtonWithLoading buttonWithLoading) {
        this.rootView = linearLayout;
        this.errorMsg = textView;
        this.linearLayout = linearLayout2;
        this.progressBar = view;
        this.retryButton = buttonWithLoading;
    }

    @NonNull
    public static ItemNetworkStateBinding bind(@NonNull View view) {
        int i = R.id.error_msg;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.error_msg);
        if (textView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.progress_bar;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.progress_bar);
            if (viewFindChildViewById != null) {
                i = R.id.retry_button;
                ButtonWithLoading buttonWithLoading = (ButtonWithLoading) ViewBindings.findChildViewById(view, R.id.retry_button);
                if (buttonWithLoading != null) {
                    return new ItemNetworkStateBinding(linearLayout, textView, linearLayout, viewFindChildViewById, buttonWithLoading);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemNetworkStateBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemNetworkStateBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_network_state, viewGroup, false);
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
