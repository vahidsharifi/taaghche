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
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public final class LoadStateFooterViewItemBinding implements ViewBinding {

    @NonNull
    public final LinearLayout controlRowLayout;

    @NonNull
    public final LProgressWheel progressBar;

    @NonNull
    public final ButtonWithLoading retryButton;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView title;

    private LoadStateFooterViewItemBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull LProgressWheel lProgressWheel, @NonNull ButtonWithLoading buttonWithLoading, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.controlRowLayout = linearLayout2;
        this.progressBar = lProgressWheel;
        this.retryButton = buttonWithLoading;
        this.title = textView;
    }

    @NonNull
    public static LoadStateFooterViewItemBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.progress_bar;
        LProgressWheel lProgressWheel = (LProgressWheel) ViewBindings.findChildViewById(view, R.id.progress_bar);
        if (lProgressWheel != null) {
            i = R.id.retryButton;
            ButtonWithLoading buttonWithLoading = (ButtonWithLoading) ViewBindings.findChildViewById(view, R.id.retryButton);
            if (buttonWithLoading != null) {
                i = R.id.title;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.title);
                if (textView != null) {
                    return new LoadStateFooterViewItemBinding(linearLayout, linearLayout, lProgressWheel, buttonWithLoading, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LoadStateFooterViewItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LoadStateFooterViewItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.load_state_footer_view_item, viewGroup, false);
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
