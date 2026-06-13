package defpackage;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import defpackage.p62;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.FragmentWebviewBinding;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.apache.http.util.EncodingUtils;

/* JADX INFO: loaded from: classes2.dex */
public class mw3 extends ae1<uc2> {
    public static final /* synthetic */ int L = 0;
    public int D;
    public String E;
    public String F;
    public tc2 G;
    public p62.d H;
    public FragmentWebviewBinding J;
    public boolean A = false;
    public boolean B = false;
    public boolean C = true;
    public final a I = new a();
    public d K = new d();

    public class a {
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            mw3 mw3Var = mw3.this;
            int i = mw3.L;
            mw3Var.a();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            mw3 mw3Var = mw3.this;
            int i = mw3.L;
            mw3Var.a();
        }
    }

    public class d implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if ((action != 0 && action != 1) || view.hasFocus()) {
                return false;
            }
            view.requestFocus();
            return false;
        }
    }

    public static void P2(mw3 mw3Var, String str, String str2, String str3) {
        mw3Var.getClass();
        try {
            str = URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        if (mw3Var.H != null) {
            Bundle bundle = new Bundle();
            bundle.putString("GIFT_URL", str);
            bundle.putString("GIFT_IMAGE", str2);
            bundle.putString("GIFT_TITLE", str3);
            mw3Var.H.b(bundle);
        }
    }

    public static void Q2(mw3 mw3Var) {
        ((MainActivity) mw3Var.h).getClass();
        if (((MainActivity) mw3Var.h).j0) {
            mw3Var.h.T(null, mw3Var.getResources().getString(R.string.iab_generic_error), null, 17, false, new i20(mw3Var, 3));
        } else {
            mw3Var.h.T(null, mw3Var.getResources().getString(R.string.iab_not_install_error), null, 17, false, new kz0(mw3Var, 4));
        }
    }

    public static Bundle R2(String str, String str2, tc2 tc2Var) {
        Bundle bundleC = ze.c("BUNDLE_KEY_TYPE", 1, "URL", str);
        bundleC.putSerializable("ir.mservices.mybook.ORDER_REQUESTV2", tc2Var);
        bundleC.putString("POST_DATA", str2);
        return bundleC;
    }

    public static Bundle S2(String str) {
        return ze.c("BUNDLE_KEY_TYPE", 3, "URL", str);
    }

    @Override // defpackage.t42
    public final boolean D2() {
        return false;
    }

    @Override // defpackage.t42
    public final boolean F2() {
        return false;
    }

    @Override // defpackage.t42
    public final boolean K2() {
        return false;
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        if (mcVar.id() != 1) {
            this.J.webviewActionBarTitleText.setBackgroundColor(mcVar.Q0(this.h));
            this.J.titleHolder.setBackgroundColor(mcVar.Q0(this.h));
            this.J.webviewActionBarTitleText.setTextColor(mcVar.Q1(this.h));
            this.J.txtAddress.setTextColor(mcVar.Q1(this.h));
            this.J.webviewActionBarCloseButton.setColorFilter(mcVar.I1(this.h));
            this.J.webViewAddressBar.setBackgroundColor(mcVar.Q0(this.h));
            this.J.backAddress.setBackground(mcVar.C0(this.h));
            this.J.webviewActionBarLayout.setBackgroundColor(mcVar.Q0(this.h));
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public final void T2() {
        this.J.paymentWebview.getSettings().setJavaScriptEnabled(true);
        this.J.paymentWebview.getSettings().setDomStorageEnabled(true);
        this.J.paymentWebview.getSettings().setLoadWithOverviewMode(false);
        this.J.paymentWebview.getSettings().setUseWideViewPort(false);
        this.J.paymentWebview.stopLoading();
        this.J.paymentWebview.requestFocus(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        this.J.paymentWebview.setOnTouchListener(this.K);
        this.J.paymentWebview.setWebChromeClient(new ow3(this));
        this.J.paymentWebview.setWebViewClient(new nw3(this, this.h));
        CookieManager cookieManager = CookieManager.getInstance();
        if (Build.VERSION.SDK_INT >= 21) {
            cookieManager.setAcceptThirdPartyCookies(this.J.paymentWebview, true);
        } else {
            cookieManager.setAcceptCookie(true);
        }
    }

    public final void a() {
        this.A = false;
        v2();
        this.J.paymentWebview.destroy();
        this.h.I();
        this.h.onBackPressed();
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.C = true;
        this.A = false;
        Bundle arguments = getArguments();
        int i = arguments.getInt("BUNDLE_KEY_TYPE");
        this.D = i;
        switch (i) {
            case 1:
                this.E = arguments.getString("URL");
                this.F = arguments.getString("POST_DATA");
                this.G = (tc2) arguments.getSerializable("ir.mservices.mybook.ORDER_REQUESTV2");
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                this.E = arguments.getString("URL");
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"SetJavaScriptEnabled"})
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FragmentWebviewBinding fragmentWebviewBindingInflate = FragmentWebviewBinding.inflate(layoutInflater);
        this.J = fragmentWebviewBindingInflate;
        qk2.y(fragmentWebviewBindingInflate.paymentWebview);
        if (this.D == 5) {
            this.J.webViewAddressBar.setVisibility(8);
        }
        if (this.D == 6) {
            this.J.webviewActionBarLayout.setVisibility(8);
            this.J.webViewAddressBar.setPadding(0, this.h.getResources().getDimensionPixelOffset(R.dimen.small_padding), this.h.getResources().getDimensionPixelOffset(R.dimen.small_padding), this.h.getResources().getDimensionPixelOffset(R.dimen.small_padding));
        } else {
            this.J.webviewActionBarTitleText.setAlpha(0.0f);
            this.J.webviewActionBarTitleText.setTranslationY(this.h.getResources().getDimensionPixelSize(R.dimen.action_bar_height) / 2);
            this.J.webViewAddressBar.setPadding(this.h.getResources().getDimensionPixelOffset(R.dimen.small_padding), 0, this.h.getResources().getDimensionPixelOffset(R.dimen.small_padding), this.h.getResources().getDimensionPixelOffset(R.dimen.small_padding));
        }
        this.C = true;
        this.A = false;
        switch (this.D) {
            case 1:
                T2();
                this.J.paymentWebview.postUrl(this.E, EncodingUtils.getBytes(this.F, "BASE64"));
                break;
            case 2:
            case 3:
            case 4:
            case 7:
                T2();
                this.J.paymentWebview.loadUrl(this.E);
                break;
            case 5:
                T2();
                this.J.paymentWebview.loadUrl(this.E);
                break;
            case 6:
                T2();
                this.J.paymentWebview.loadUrl(this.E);
                break;
        }
        if (this.D != 6) {
            this.J.webviewActionBarTitleText.setText(z2());
            this.J.webviewActionBarTitleText.animate().alpha(1.0f).translationY(0.0f).setDuration(359L).start();
            this.J.webviewActionBarCloseButton2.setVisibility(8);
            this.J.webviewActionBarCloseButton.setVisibility(0);
            this.J.webviewActionBarCloseButton.setOnClickListener(new b());
        } else {
            this.J.webviewActionBarCloseButton.setVisibility(8);
            this.J.webviewActionBarCloseButton2.setVisibility(0);
            this.J.webviewActionBarCloseButton2.setOnClickListener(new c());
        }
        if (Build.VERSION.SDK_INT >= 17) {
            this.J.paymentWebview.addJavascriptInterface(new k5(), "AnalyticsWebInterface");
        }
        return this.J.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
    }

    @Override // defpackage.lc0, defpackage.t42, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.B = true;
    }

    @Override // defpackage.lc0, defpackage.t42, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.B = false;
    }

    @Override // defpackage.t42
    public final boolean u2() {
        int i = this.D;
        if (i == 5 || i == 6) {
            WebView webView = this.J.paymentWebview;
            if (webView != null && webView.canGoBack()) {
                this.J.paymentWebview.goBack();
                return true;
            }
        } else {
            f5 f5VarA = f5.a(this.h);
            getResources().getString(R.string.payment_page);
            getResources().getString(R.string.payment_cancel);
            tc2 tc2Var = this.G;
            String.valueOf(tc2Var != null ? tc2Var.bookId : 0);
            f5VarA.getClass();
            if (this.A && !this.B) {
                this.h.Q(getResources().getString(R.string.webview_back_confirm), getResources().getString(R.string.yes), getResources().getString(R.string.no), new lz0(this, 4));
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        int i = this.D;
        return i == 1 ? getResources().getString(R.string.buy) : i == 3 ? getResources().getString(R.string.send_gift) : i == 4 ? getResources().getString(R.string.buy_subscription) : i == 5 ? getString(R.string.taaghche_public_help) : i == 6 ? getString(R.string.taaghche_browser) : i == 7 ? getString(R.string.buy_taaghche_book) : getResources().getString(R.string.increase_account);
    }
}
