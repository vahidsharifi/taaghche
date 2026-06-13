package defpackage;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.FragmentWebviewAnalyticBinding;
import ir.taaghche.generics.base.MservicesActivity;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class cw3 extends xd1 implements zv3 {
    public static final a E = new a();
    public oi3 p;
    public w8 q;
    public String r;
    public FragmentWebviewAnalyticBinding y;
    public boolean z;
    public Map<Integer, View> D = new LinkedHashMap();
    public int s = -1;
    public final fi3 A = (fi3) t81.o(new c());
    public final fi3 B = (fi3) t81.o(new d());

    @SuppressLint({"ClickableViewAccessibility"})
    public final bw3 C = bw3.a;

    public static final class a {
        public final Bundle a(String str) {
            kb.f(str, "url");
            Bundle bundle = new Bundle();
            bundle.putInt("BUNDLE_KEY_TYPE", 2);
            bundle.putString("URL", str);
            return bundle;
        }

        public final Bundle b(String str) {
            kb.f(str, "url");
            Bundle bundle = new Bundle();
            bundle.putInt("BUNDLE_KEY_TYPE", 1);
            bundle.putString("URL", str);
            return bundle;
        }
    }

    public final class b extends w83 {
        /* JADX WARN: Illegal instructions before constructor call */
        public b() {
            a aVar = cw3.E;
            MservicesActivity mservicesActivity = cw3.this.h;
            kb.e(mservicesActivity, "activity");
            w8 w8Var = cw3.this.q;
            if (w8Var == null) {
                kb.m("apiProvider");
                throw null;
            }
            g60 g60Var = cw3.this.c;
            kb.e(g60Var, "commonServiceProxy");
            kx3 kx3Var = cw3.this.e;
            kb.e(kx3Var, "workerManager");
            super(mservicesActivity, w8Var, g60Var, kx3Var, null, true);
        }

        @Override // defpackage.t51
        public final void a() {
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
        }

        @Override // defpackage.w83
        public final void f(c92 c92Var) {
            cw3.this.p.b.M(new dw3());
            cw3.this.g.e(new ht2(7));
        }
    }

    public static final class c extends fp1 implements w31<WebChromeClient> {
        public c() {
            super(0);
        }

        @Override // defpackage.w31
        public final WebChromeClient invoke() {
            cw3 cw3Var = cw3.this;
            cw3Var.getClass();
            return new ew3(cw3Var);
        }
    }

    public static final class d extends fp1 implements w31<WebViewClient> {
        public d() {
            super(0);
        }

        @Override // defpackage.w31
        public final WebViewClient invoke() {
            cw3 cw3Var = cw3.this;
            return new fw3(cw3Var, cw3Var.h);
        }
    }

    public static final Bundle P2(String str) {
        kb.f(str, "url");
        Bundle bundle = new Bundle();
        bundle.putInt("BUNDLE_KEY_TYPE", 4);
        bundle.putString("URL", str);
        return bundle;
    }

    public static final Bundle Q2(String str) {
        return E.b(str);
    }

    @Override // defpackage.t42
    public final boolean D2() {
        return false;
    }

    @Override // defpackage.t42
    public final boolean E2() {
        return true;
    }

    @Override // defpackage.t42
    public final boolean F2() {
        return false;
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        kb.f(mcVar, "appTheme");
        if (mcVar.id() != 1) {
            FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding = this.y;
            if (fragmentWebviewAnalyticBinding == null) {
                kb.m("binding");
                throw null;
            }
            fragmentWebviewAnalyticBinding.actionBar.setBackgroundColor(mcVar.Q0(this.h));
            FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding2 = this.y;
            if (fragmentWebviewAnalyticBinding2 == null) {
                kb.m("binding");
                throw null;
            }
            fragmentWebviewAnalyticBinding2.txtTitle.setTextColor(mcVar.Q1(this.h));
            FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding3 = this.y;
            if (fragmentWebviewAnalyticBinding3 == null) {
                kb.m("binding");
                throw null;
            }
            fragmentWebviewAnalyticBinding3.btnClose.setColorFilter(mcVar.I1(this.h));
            FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding4 = this.y;
            if (fragmentWebviewAnalyticBinding4 == null) {
                kb.m("binding");
                throw null;
            }
            fragmentWebviewAnalyticBinding4.btnClose.setBackground(ContextCompat.getDrawable(this.h, R.drawable.design_action_bar_item_background));
            FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding5 = this.y;
            if (fragmentWebviewAnalyticBinding5 == null) {
                kb.m("binding");
                throw null;
            }
            fragmentWebviewAnalyticBinding5.btnBack.setColorFilter(mcVar.I1(this.h));
            FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding6 = this.y;
            if (fragmentWebviewAnalyticBinding6 != null) {
                fragmentWebviewAnalyticBinding6.btnBack.setBackground(ContextCompat.getDrawable(this.h, R.drawable.design_action_bar_item_background));
            } else {
                kb.m("binding");
                throw null;
            }
        }
    }

    @Override // defpackage.zv3
    public final void R0(boolean z) {
        this.z = z;
    }

    @SuppressLint({"SetJavaScriptEnabled", "ClickableViewAccessibility"})
    public final void R2() {
        FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding = this.y;
        if (fragmentWebviewAnalyticBinding == null) {
            kb.m("binding");
            throw null;
        }
        fragmentWebviewAnalyticBinding.webView.getSettings().setJavaScriptEnabled(true);
        fragmentWebviewAnalyticBinding.webView.getSettings().setDomStorageEnabled(true);
        fragmentWebviewAnalyticBinding.webView.getSettings().setLoadWithOverviewMode(false);
        fragmentWebviewAnalyticBinding.webView.getSettings().setUseWideViewPort(false);
        fragmentWebviewAnalyticBinding.webView.stopLoading();
        fragmentWebviewAnalyticBinding.webView.requestFocus(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        fragmentWebviewAnalyticBinding.webView.setOnTouchListener(this.C);
        fragmentWebviewAnalyticBinding.webView.setWebChromeClient((WebChromeClient) this.A.getValue());
        fragmentWebviewAnalyticBinding.webView.setWebViewClient((WebViewClient) this.B.getValue());
        if (Build.VERSION.SDK_INT >= 21) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(fragmentWebviewAnalyticBinding.webView, true);
        } else {
            CookieManager.getInstance().setAcceptCookie(true);
        }
        WebStorage.getInstance().deleteAllData();
    }

    @Override // defpackage.zv3
    public final void a() {
        v2();
        FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding = this.y;
        if (fragmentWebviewAnalyticBinding == null) {
            kb.m("binding");
            throw null;
        }
        fragmentWebviewAnalyticBinding.webView.destroy();
        this.h.I();
        this.h.onBackPressed();
    }

    @Override // defpackage.zv3
    public final void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        qw0 qw0Var = new qw0();
        qw0Var.setArguments(qw0.Q2(str));
        this.h.V(qw0Var);
    }

    @Override // defpackage.zv3
    public final void login(String str) {
        kb.f(str, "websiteSession");
        uc3 uc3Var = new uc3(str);
        w8 w8Var = this.q;
        if (w8Var != null) {
            w8Var.f().f(uc3Var).h(c23.c).d(v5.a()).e(new b());
        } else {
            kb.m("apiProvider");
            throw null;
        }
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i = arguments.getInt("BUNDLE_KEY_TYPE");
            this.s = i;
            if (i == 1 || i == 2 || i == 3 || i == 4 || i == 5) {
                this.r = arguments.getString("URL");
            }
        }
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_webview_analytic, null, false);
        kb.e(viewDataBindingInflate, "inflate(\n            lay…          false\n        )");
        this.y = (FragmentWebviewAnalyticBinding) viewDataBindingInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"AddJavascriptInterface"})
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding = this.y;
        if (fragmentWebviewAnalyticBinding == null) {
            kb.m("binding");
            throw null;
        }
        qk2.y(fragmentWebviewAnalyticBinding.webView);
        int i = this.s;
        if (i == 1 || i == 2 || i == 3 || i == 4 || i == 5) {
            FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding2 = this.y;
            if (fragmentWebviewAnalyticBinding2 == null) {
                kb.m("binding");
                throw null;
            }
            fragmentWebviewAnalyticBinding2.txtTitle.setAlpha(0.0f);
            fragmentWebviewAnalyticBinding2.txtTitle.setTranslationY(this.h.getResources().getDimensionPixelSize(R.dimen.action_bar_height) / 2);
            fragmentWebviewAnalyticBinding2.txtTitle.setText(z2());
            fragmentWebviewAnalyticBinding2.txtTitle.animate().alpha(1.0f).translationY(0.0f).setDuration(359L).start();
            int i2 = 8;
            fragmentWebviewAnalyticBinding2.btnClose.setOnClickListener(new ty(this, i2));
            fragmentWebviewAnalyticBinding2.btnBack.setOnClickListener(new sy(this, i2));
        }
        if (Build.VERSION.SDK_INT >= 17) {
            FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding3 = this.y;
            if (fragmentWebviewAnalyticBinding3 == null) {
                kb.m("binding");
                throw null;
            }
            WebView webView = fragmentWebviewAnalyticBinding3.webView;
            MservicesActivity mservicesActivity = this.h;
            kb.e(mservicesActivity, "activity");
            webView.addJavascriptInterface(new rw3(mservicesActivity, this), "AnalyticsWebInterface");
        }
        int i3 = this.s;
        if (i3 == 1) {
            R2();
            String str = this.r;
            if (str != null) {
                FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding4 = this.y;
                if (fragmentWebviewAnalyticBinding4 == null) {
                    kb.m("binding");
                    throw null;
                }
                fragmentWebviewAnalyticBinding4.webView.loadUrl(str);
            }
        } else if (i3 == 2) {
            R2();
            String str2 = this.r;
            if (str2 != null) {
                FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding5 = this.y;
                if (fragmentWebviewAnalyticBinding5 == null) {
                    kb.m("binding");
                    throw null;
                }
                fragmentWebviewAnalyticBinding5.webView.loadUrl(str2);
            }
        } else if (i3 == 3) {
            R2();
            String str3 = this.r;
            if (str3 != null) {
                FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding6 = this.y;
                if (fragmentWebviewAnalyticBinding6 == null) {
                    kb.m("binding");
                    throw null;
                }
                fragmentWebviewAnalyticBinding6.webView.loadUrl(str3);
            }
        } else if (i3 == 4) {
            R2();
            String str4 = this.r;
            if (str4 != null) {
                FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding7 = this.y;
                if (fragmentWebviewAnalyticBinding7 == null) {
                    kb.m("binding");
                    throw null;
                }
                fragmentWebviewAnalyticBinding7.webView.loadUrl(str4);
            }
        } else if (i3 == 5) {
            R2();
            String str5 = this.r;
            if (str5 != null) {
                FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding8 = this.y;
                if (fragmentWebviewAnalyticBinding8 == null) {
                    kb.m("binding");
                    throw null;
                }
                fragmentWebviewAnalyticBinding8.webView.loadUrl(str5);
            }
        }
        FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding9 = this.y;
        if (fragmentWebviewAnalyticBinding9 == null) {
            kb.m("binding");
            throw null;
        }
        View root = fragmentWebviewAnalyticBinding9.getRoot();
        kb.e(root, "binding.root");
        return root;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.D.clear();
    }

    @Override // defpackage.t42
    public final boolean u2() {
        int i = this.s;
        int i2 = 4;
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            return false;
        }
        FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding = this.y;
        if (fragmentWebviewAnalyticBinding == null) {
            kb.m("binding");
            throw null;
        }
        if (!fragmentWebviewAnalyticBinding.webView.canGoBack() || this.z) {
            if (!this.z) {
                return false;
            }
            this.h.R(getString(R.string.webview_back_confirm_is_typing), getString(R.string.send_msg), getString(R.string.exit), x63.c, new e70(this, i2));
            return true;
        }
        FragmentWebviewAnalyticBinding fragmentWebviewAnalyticBinding2 = this.y;
        if (fragmentWebviewAnalyticBinding2 != null) {
            fragmentWebviewAnalyticBinding2.webView.goBack();
            return true;
        }
        kb.m("binding");
        throw null;
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return "";
        }
        int i = arguments.getInt("BUNDLE_KEY_TYPE");
        this.s = i;
        if (i == 1) {
            String string = this.h.getResources().getString(R.string.rooyesh);
            kb.e(string, "activity.resources.getString(R.string.rooyesh)");
            return string;
        }
        if (i == 2) {
            String string2 = this.h.getResources().getString(R.string.reportCard);
            kb.e(string2, "activity.resources.getString(R.string.reportCard)");
            return string2;
        }
        if (i == 3) {
            String string3 = this.h.getResources().getString(R.string.device_management);
            kb.e(string3, "activity.resources.getSt…string.device_management)");
            return string3;
        }
        if (i == 4) {
            String string4 = this.h.getResources().getString(R.string.contact_us);
            kb.e(string4, "activity.resources.getString(R.string.contact_us)");
            return string4;
        }
        if (i != 5) {
            return "";
        }
        String string5 = this.h.getResources().getString(R.string.transaction);
        kb.e(string5, "activity.resources.getString(R.string.transaction)");
        return string5;
    }
}
