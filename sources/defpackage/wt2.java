package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import com.google.android.gms.common.Scopes;
import com.google.firebase.analytics.FirebaseAnalytics;
import ir.taaghche.register.base.BaseRegisterActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class wt2 {
    public final vt2 a;

    public wt2(BaseRegisterActivity baseRegisterActivity, vt2 vt2Var) {
        kb.f(vt2Var, "fragment");
        this.a = vt2Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(String str) {
        if (ma0.m(str)) {
            return;
        }
        pk0 pk0Var = new pk0();
        pk0Var.type = 11;
        switch (str.hashCode()) {
            case -906336856:
                if (str.equals(FirebaseAnalytics.Event.SEARCH)) {
                    pk0Var.navigationPage = 3;
                }
                break;
            case -309425751:
                if (str.equals(Scopes.PROFILE)) {
                    pk0Var.navigationPage = 5;
                }
                break;
            case 109770977:
                if (str.equals("store")) {
                    pk0Var.navigationPage = 6;
                }
                break;
            case 166208699:
                if (str.equals("library")) {
                    pk0Var.navigationPage = 4;
                }
                break;
            case 341203229:
                if (str.equals("subscription")) {
                    pk0Var.navigationPage = 2;
                }
                break;
            case 1296516636:
                if (str.equals(jp.COL_CATEGORIES)) {
                    pk0Var.navigationPage = 1;
                }
                break;
        }
        new Handler(Looper.getMainLooper()).post(new tu1(this, pk0Var, 6));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JavascriptInterface
    public final void webviewEvent(String str, String str2) {
        kb.f(str2, "param");
        if (ma0.m(str) || str == null) {
            return;
        }
        try {
            switch (str.hashCode()) {
                case -1225610911:
                    if (str.equals("translateurl") && !ma0.m(str2)) {
                        new Handler(Looper.getMainLooper()).post(new qu1(this, str2, 4));
                    }
                    break;
                case 94756344:
                    if (str.equals("close")) {
                        new Handler(Looper.getMainLooper()).post(new py1(this, 8));
                    }
                    break;
                case 103149417:
                    if (str.equals(FirebaseAnalytics.Event.LOGIN) && !ma0.m(str2) && !wv2.l()) {
                        new Handler(Looper.getMainLooper()).post(new su1(this, str2, 7));
                    }
                    break;
                case 2102494577:
                    if (str.equals("navigate")) {
                        a(str2);
                    }
                    break;
            }
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
        }
    }
}
