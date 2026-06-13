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

/* JADX INFO: loaded from: classes2.dex */
public final class ViewMapInfoContentBinding implements ViewBinding {

    @NonNull
    public final TextView infoDescText;

    @NonNull
    public final TextView infoTitleText;

    @NonNull
    private final LinearLayout rootView;

    private ViewMapInfoContentBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.infoDescText = textView;
        this.infoTitleText = textView2;
    }

    @NonNull
    public static ViewMapInfoContentBinding bind(@NonNull View view) {
        int i = R.id.infoDescText;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.infoDescText);
        if (textView != null) {
            i = R.id.infoTitleText;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.infoTitleText);
            if (textView2 != null) {
                return new ViewMapInfoContentBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewMapInfoContentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewMapInfoContentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_map_info_content, viewGroup, false);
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
