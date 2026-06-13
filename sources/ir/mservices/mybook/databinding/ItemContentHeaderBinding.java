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
import ir.mservices.presentation.views.MyEllipsizeTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemContentHeaderBinding implements ViewBinding {

    @NonNull
    public final TextView headerContentCallToActionPanel;

    @NonNull
    public final MyEllipsizeTextView headerContentDes;

    @NonNull
    public final TextView headerContentSubTitle;

    @NonNull
    public final TextView headerContentTitle;

    @NonNull
    private final LinearLayout rootView;

    private ItemContentHeaderBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull MyEllipsizeTextView myEllipsizeTextView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.rootView = linearLayout;
        this.headerContentCallToActionPanel = textView;
        this.headerContentDes = myEllipsizeTextView;
        this.headerContentSubTitle = textView2;
        this.headerContentTitle = textView3;
    }

    @NonNull
    public static ItemContentHeaderBinding bind(@NonNull View view) {
        int i = R.id.headerContentCallToActionPanel;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.headerContentCallToActionPanel);
        if (textView != null) {
            i = R.id.headerContentDes;
            MyEllipsizeTextView myEllipsizeTextView = (MyEllipsizeTextView) ViewBindings.findChildViewById(view, R.id.headerContentDes);
            if (myEllipsizeTextView != null) {
                i = R.id.headerContentSubTitle;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.headerContentSubTitle);
                if (textView2 != null) {
                    i = R.id.headerContentTitle;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.headerContentTitle);
                    if (textView3 != null) {
                        return new ItemContentHeaderBinding((LinearLayout) view, textView, myEllipsizeTextView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemContentHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemContentHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_content_header, viewGroup, false);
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
