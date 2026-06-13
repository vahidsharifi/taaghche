package ir.taaghche.register.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentRegisterWebviewBinding extends ViewDataBinding {

    @NonNull
    public final ProgressBar progressBar;

    @NonNull
    public final LinearLayout rootView;

    @NonNull
    public final WebView webView;

    public FragmentRegisterWebviewBinding(Object obj, View view, int i, ProgressBar progressBar, LinearLayout linearLayout, WebView webView) {
        super(obj, view, i);
        this.progressBar = progressBar;
        this.rootView = linearLayout;
        this.webView = webView;
    }

    public static FragmentRegisterWebviewBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentRegisterWebviewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentRegisterWebviewBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentRegisterWebviewBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_register_webview);
    }

    @NonNull
    @Deprecated
    public static FragmentRegisterWebviewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentRegisterWebviewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_register_webview, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentRegisterWebviewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentRegisterWebviewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentRegisterWebviewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_register_webview, null, false, obj);
    }
}
