package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import com.google.android.gms.common.Scopes;
import com.google.firebase.analytics.FirebaseAnalytics;
import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class rw3 {
    public final MservicesActivity a;
    public final zv3 b;

    public rw3(MservicesActivity mservicesActivity, zv3 zv3Var) {
        kb.f(zv3Var, "fragment");
        this.a = mservicesActivity;
        this.b = zv3Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(String str) {
        if (!ma0.m(str) && (this.a instanceof MainActivity)) {
            pk0 pk0Var = new pk0();
            pk0Var.type = 11;
            int i = 1;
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
            new Handler(Looper.getMainLooper()).post(new sy1(this, pk0Var, i));
        }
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
                case -1815491675:
                    if (str.equals("messageBoxIsTyping") && !ma0.m(str2)) {
                        new Handler(Looper.getMainLooper()).post(new qw3(this, str2, 0));
                    }
                    break;
                case -1225610911:
                    if (str.equals("translateurl") && !ma0.m(str2)) {
                        new Handler(Looper.getMainLooper()).post(new uy1(this, str2, 1));
                    }
                    break;
                case 94756344:
                    if (str.equals("close")) {
                        new Handler(Looper.getMainLooper()).post(new n90(this, 5));
                    }
                    break;
                case 103149417:
                    if (str.equals(FirebaseAnalytics.Event.LOGIN) && !ma0.m(str2) && !wv2.l()) {
                        this.b.login(str2);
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
