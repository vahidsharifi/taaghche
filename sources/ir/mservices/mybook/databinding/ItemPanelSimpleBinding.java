package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import carbon.widget.TextView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemPanelSimpleBinding implements ViewBinding {

    @NonNull
    public final TextView panelBottomText;

    @NonNull
    public final TextView panelCenterText;

    @NonNull
    public final LinearLayout panelLayout;

    @NonNull
    public final TextView panelTitle;

    @NonNull
    private final LinearLayout rootView;

    private ItemPanelSimpleBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull LinearLayout linearLayout2, @NonNull TextView textView3) {
        this.rootView = linearLayout;
        this.panelBottomText = textView;
        this.panelCenterText = textView2;
        this.panelLayout = linearLayout2;
        this.panelTitle = textView3;
    }

    @NonNull
    public static ItemPanelSimpleBinding bind(@NonNull View view) {
        int i = R.id.panelBottomText;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.panelBottomText);
        if (textView != null) {
            i = R.id.panelCenterText;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.panelCenterText);
            if (textView2 != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i = R.id.panelTitle;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.panelTitle);
                if (textView3 != null) {
                    return new ItemPanelSimpleBinding(linearLayout, textView, textView2, linearLayout, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemPanelSimpleBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemPanelSimpleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_panel_simple, viewGroup, false);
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
