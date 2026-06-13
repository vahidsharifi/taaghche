package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class FragmentEssayBinding implements ViewBinding {

    @NonNull
    private final WebView rootView;

    private FragmentEssayBinding(@NonNull WebView webView) {
        this.rootView = webView;
    }

    @NonNull
    public static FragmentEssayBinding bind(@NonNull View view) {
        if (view != null) {
            return new FragmentEssayBinding((WebView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static FragmentEssayBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentEssayBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_essay, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public WebView getRoot() {
        return this.rootView;
    }
}
