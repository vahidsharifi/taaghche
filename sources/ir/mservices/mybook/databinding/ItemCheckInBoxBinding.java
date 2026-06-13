package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import carbon.widget.ImageView;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemCheckInBoxBinding implements ViewBinding {

    @NonNull
    public final TextView description;

    @NonNull
    public final LinearLayout detail;

    @NonNull
    public final TextView direction;

    @NonNull
    public final TextView gift;

    @NonNull
    public final ImageView imgCoverTabletBackground;

    @NonNull
    public final carbon.widget.LinearLayout mainBackground;

    @NonNull
    public final TextView outOfCapacity;

    @NonNull
    public final LinearLayout parent;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView title;

    private ItemCheckInBoxBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull LinearLayout linearLayout2, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull carbon.widget.LinearLayout linearLayout3, @NonNull TextView textView4, @NonNull LinearLayout linearLayout4, @NonNull TextView textView5) {
        this.rootView = linearLayout;
        this.description = textView;
        this.detail = linearLayout2;
        this.direction = textView2;
        this.gift = textView3;
        this.imgCoverTabletBackground = imageView;
        this.mainBackground = linearLayout3;
        this.outOfCapacity = textView4;
        this.parent = linearLayout4;
        this.title = textView5;
    }

    @NonNull
    public static ItemCheckInBoxBinding bind(@NonNull View view) {
        int i = R.id.description;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.description);
        if (textView != null) {
            i = R.id.detail;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.detail);
            if (linearLayout != null) {
                i = R.id.direction;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.direction);
                if (textView2 != null) {
                    i = R.id.gift;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.gift);
                    if (textView3 != null) {
                        i = R.id.imgCoverTabletBackground;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.imgCoverTabletBackground);
                        if (imageView != null) {
                            i = R.id.mainBackground;
                            carbon.widget.LinearLayout linearLayout2 = (carbon.widget.LinearLayout) ViewBindings.findChildViewById(view, R.id.mainBackground);
                            if (linearLayout2 != null) {
                                i = R.id.outOfCapacity;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R.id.outOfCapacity);
                                if (textView4 != null) {
                                    LinearLayout linearLayout3 = (LinearLayout) view;
                                    i = R.id.title;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R.id.title);
                                    if (textView5 != null) {
                                        return new ItemCheckInBoxBinding(linearLayout3, textView, linearLayout, textView2, textView3, imageView, linearLayout2, textView4, linearLayout3, textView5);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemCheckInBoxBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemCheckInBoxBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_check_in_box, viewGroup, false);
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
