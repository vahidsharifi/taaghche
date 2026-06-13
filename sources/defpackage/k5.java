package defpackage;

import android.os.Bundle;
import android.webkit.JavascriptInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.adtrace.sdk.AdTrace;
import io.adtrace.sdk.AdTraceEvent;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class k5 {
    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(defpackage.fm2 r4, java.lang.String r5) {
        /*
            r3 = this;
            float r0 = r4.currencyPrice
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L10
            java.lang.String r0 = "USD"
            java.util.Currency r0 = java.util.Currency.getInstance(r0)
            float r1 = r4.currencyPrice
            goto L1e
        L10:
            float r0 = r4.price
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L25
            java.lang.String r0 = "EUR"
            java.util.Currency r0 = java.util.Currency.getInstance(r0)
            float r1 = r4.price
        L1e:
            r2 = 1232348160(0x49742400, float:1000000.0)
            float r1 = r1 * r2
            long r1 = (long) r1
            goto L28
        L25:
            r0 = 0
            r1 = 0
        L28:
            if (r0 == 0) goto L72
            com.yandex.metrica.Revenue$Builder r0 = com.yandex.metrica.Revenue.newBuilderWithMicros(r1, r0)
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.yandex.metrica.Revenue$Builder r0 = r0.withQuantity(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "{\"type\":\""
            r1.append(r2)
            r1.append(r5)
            java.lang.String r5 = "\"}"
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            com.yandex.metrica.Revenue$Builder r5 = r0.withPayload(r5)
            int r0 = r4.book_id
            if (r0 == 0) goto L6b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r4 = r4.book_id
            r0.append(r4)
            java.lang.String r4 = ""
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r5.withProductID(r4)
        L6b:
            com.yandex.metrica.Revenue r4 = r5.build()
            com.yandex.metrica.YandexMetrica.reportRevenue(r4)
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k5.a(fm2, java.lang.String):void");
    }

    public final void b(fm2 fm2Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (fm2Var.coupon > 0) {
                jSONObject.put("type", "code");
            } else if (fm2Var.price > 0.0f) {
                jSONObject.put("type", "cash");
            }
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
        }
        if (fm2Var.coupon > 0) {
            l.k("code");
        } else if (fm2Var.price > 0.0f) {
            l.k("cash");
        }
        a(fm2Var, "charge");
    }

    public final void c(fm2 fm2Var) {
        float f = fm2Var.price;
        float f2 = fm2Var.currencyPrice;
        if (fm2Var.is_gift) {
            g51 g51Var = l.g;
            if (g51Var != null) {
                Bundle bundle = new Bundle();
                if (f2 > 0.0f) {
                    bundle.putDouble("value", f2);
                    bundle.putString(FirebaseAnalytics.Param.CURRENCY, "USD");
                    g51Var.c("tg_gift_usd_success", bundle);
                } else if (f > 0.0f) {
                    bundle.putDouble("value", f);
                    bundle.putString(FirebaseAnalytics.Param.CURRENCY, "USD");
                    g51Var.c("tg_gift_irr_success", bundle);
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                float f3 = fm2Var.currencyPrice;
                if (f3 > 0.0f) {
                    jSONObject.put(jp.COL_CURRENCY_PRICE, f3);
                } else {
                    float f4 = fm2Var.price;
                    if (f4 > 0.0f) {
                        jSONObject.put("price", f4);
                    }
                }
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
            }
            a(fm2Var, "gift");
            return;
        }
        g51 g51Var2 = l.g;
        if (g51Var2 != null) {
            Bundle bundle2 = new Bundle();
            if (f2 > 0.0f) {
                bundle2.putDouble("value", f2);
                bundle2.putString(FirebaseAnalytics.Param.CURRENCY, "USD");
                g51Var2.c("tg_purchase_usd_success", bundle2);
            } else if (f > 0.0f) {
                bundle2.putDouble("value", f);
                bundle2.putString(FirebaseAnalytics.Param.CURRENCY, "USD");
                g51Var2.c("tg_purchase_irr_success", bundle2);
            }
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            float f5 = fm2Var.currencyPrice;
            if (f5 > 0.0f) {
                jSONObject2.put(jp.COL_CURRENCY_PRICE, f5);
            } else {
                float f6 = fm2Var.price;
                if (f6 > 0.0f) {
                    jSONObject2.put("price", f6);
                }
            }
        } catch (Exception e2) {
            pa.d(e2);
            pa.i(e2);
        }
        a(fm2Var, "purchase");
    }

    public final void d(fm2 fm2Var) {
        String str = fm2Var.type;
        float f = fm2Var.price;
        float f2 = fm2Var.currencyPrice;
        g51 g51Var = l.g;
        if (g51Var != null) {
            Bundle bundle = new Bundle();
            if (f2 > 0.0f) {
                bundle.putDouble("value", f2);
                bundle.putString(FirebaseAnalytics.Param.CURRENCY, "USD");
                bundle.putString("type", str);
                g51Var.c("tg_subscription_usd_success", bundle);
            } else if (f > 0.0f) {
                bundle.putDouble("value", f);
                bundle.putString(FirebaseAnalytics.Param.CURRENCY, "USD");
                bundle.putString("type", str);
                g51Var.c("tg_subscription_irr_success", bundle);
            }
        }
        try {
            new JSONObject().put("type", fm2Var.type);
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
        }
        a(fm2Var, "subscription");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00c5 -> B:51:0x00cb). Please report as a decompilation issue!!! */
    @JavascriptInterface
    public void logEvent(String str, String str2) {
        if (ma0.m(str) || ma0.m(str2)) {
            return;
        }
        if (str.equalsIgnoreCase("tg_purchase_success") || str.equalsIgnoreCase("tg_subscription_success")) {
            try {
                fm2 fm2Var = (fm2) new y71().c(str2, fm2.class);
                AdTraceEvent adTraceEvent = new AdTraceEvent("jwxb8t");
                float f = fm2Var.currencyPrice;
                if (f != 0.0f) {
                    adTraceEvent.setRevenue(f, "USD");
                } else {
                    adTraceEvent.setRevenue(fm2Var.price, "IRR");
                }
                AdTrace.trackEvent(adTraceEvent);
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
            }
            try {
                fm2 fm2Var2 = (fm2) new y71().c(str2, fm2.class);
                AdTraceEvent adTraceEvent2 = new AdTraceEvent("wvp79m");
                float f2 = fm2Var2.currencyPrice;
                if (f2 != 0.0f) {
                    adTraceEvent2.setRevenue(f2, "USD");
                } else {
                    adTraceEvent2.setRevenue(fm2Var2.price, "IRR");
                }
                AdTrace.trackEvent(adTraceEvent2);
            } catch (Exception e2) {
                pa.d(e2);
                pa.i(e2);
            }
        }
        if (str.equalsIgnoreCase("tg_subscription_success")) {
            try {
                AdTrace.trackEvent(new AdTraceEvent("haxg4z"));
            } catch (Exception e3) {
                pa.d(e3);
                pa.i(e3);
            }
        }
        try {
            fm2 fm2Var3 = (fm2) new y71().c(str2, fm2.class);
            if (str.equalsIgnoreCase("tg_purchase_success")) {
                c(fm2Var3);
            } else if (str.equalsIgnoreCase("tg_subscription_success")) {
                d(fm2Var3);
            } else if (str.equalsIgnoreCase("tg_charge_success")) {
                b(fm2Var3);
            }
        } catch (Exception e4) {
            pa.d(e4);
            pa.i(e4);
        }
    }

    @JavascriptInterface
    public void setUserProperty(String str, String str2) {
    }
}
