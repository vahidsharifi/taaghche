package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutLibraryLogoutBinding implements ViewBinding {

    @NonNull
    public final ImageView igmNotLoggedIn;

    @NonNull
    public final TextView login;

    @NonNull
    public final LinearLayout logoutRoot;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView sample;

    @NonNull
    public final TextView txtNotLoggedIn;

    private LayoutLibraryLogoutBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull LinearLayout linearLayout2, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.rootView = linearLayout;
        this.igmNotLoggedIn = imageView;
        this.login = textView;
        this.logoutRoot = linearLayout2;
        this.sample = textView2;
        this.txtNotLoggedIn = textView3;
    }

    @NonNull
    public static LayoutLibraryLogoutBinding bind(@NonNull View view) {
        int i = R.id.igmNotLoggedIn;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.igmNotLoggedIn);
        if (imageView != null) {
            i = R.id.login;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.login);
            if (textView != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i = R.id.sample;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.sample);
                if (textView2 != null) {
                    i = R.id.txtNotLoggedIn;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.txtNotLoggedIn);
                    if (textView3 != null) {
                        return new LayoutLibraryLogoutBinding(linearLayout, imageView, textView, linearLayout, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutLibraryLogoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutLibraryLogoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_library_logout, viewGroup, false);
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
