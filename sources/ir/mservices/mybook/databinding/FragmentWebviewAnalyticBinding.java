package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import carbon.widget.FrameLayout;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentWebviewAnalyticBinding extends ViewDataBinding {

    @NonNull
    public final FrameLayout actionBar;

    @NonNull
    public final ImageView btnBack;

    @NonNull
    public final ImageView btnClose;

    @NonNull
    public final ProgressBar progressBar;

    @NonNull
    public final LinearLayout rootView;

    @NonNull
    public final TextView txtTitle;

    @NonNull
    public final WebView webView;

    public FragmentWebviewAnalyticBinding(Object obj, View view, int i, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ProgressBar progressBar, LinearLayout linearLayout, TextView textView, WebView webView) {
        super(obj, view, i);
        this.actionBar = frameLayout;
        this.btnBack = imageView;
        this.btnClose = imageView2;
        this.progressBar = progressBar;
        this.rootView = linearLayout;
        this.txtTitle = textView;
        this.webView = webView;
    }

    public static FragmentWebviewAnalyticBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentWebviewAnalyticBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentWebviewAnalyticBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentWebviewAnalyticBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_webview_analytic);
    }

    @NonNull
    @Deprecated
    public static FragmentWebviewAnalyticBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentWebviewAnalyticBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_webview_analytic, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentWebviewAnalyticBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentWebviewAnalyticBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentWebviewAnalyticBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_webview_analytic, null, false, obj);
    }
}
