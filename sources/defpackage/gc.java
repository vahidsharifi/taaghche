package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import com.facebook.c;
import defpackage.hc;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.core.MyBookApplication;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class gc implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ hc.a c;

    public gc(Context context, String str, hc.a aVar) {
        this.a = context;
        this.b = str;
        this.c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Uri uri;
        Context context = this.a;
        String str = this.b;
        hc.a aVar = this.c;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("event", "DEFERRED_APP_LINK");
            us3.v(jSONObject, ge.c(context), ub.a(context), c.d(context));
            at3.d();
            us3.w(jSONObject, c.i);
            jSONObject.put("application_package_name", context.getPackageName());
            hc hcVarA = null;
            try {
                JSONObject jSONObject2 = GraphRequest.n(null, String.format("%s/activities", str), jSONObject, null).d().b;
                if (jSONObject2 != null) {
                    String strOptString = jSONObject2.optString("applink_args");
                    long jOptLong = jSONObject2.optLong("click_time", -1L);
                    String strOptString2 = jSONObject2.optString("applink_class");
                    String strOptString3 = jSONObject2.optString("applink_url");
                    if (!TextUtils.isEmpty(strOptString) && (hcVarA = hc.a(strOptString)) != null) {
                        if (jOptLong != -1) {
                            try {
                                JSONObject jSONObject3 = hcVarA.b;
                                if (jSONObject3 != null) {
                                    jSONObject3.put("com.facebook.platform.APPLINK_TAP_TIME_UTC", jOptLong);
                                }
                                Bundle bundle = hcVarA.c;
                                if (bundle != null) {
                                    bundle.putString("com.facebook.platform.APPLINK_TAP_TIME_UTC", Long.toString(jOptLong));
                                }
                            } catch (JSONException unused) {
                                HashSet<uv1> hashSet = c.a;
                            }
                        }
                        if (strOptString2 != null) {
                            try {
                                JSONObject jSONObject4 = hcVarA.b;
                                if (jSONObject4 != null) {
                                    jSONObject4.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                }
                                Bundle bundle2 = hcVarA.c;
                                if (bundle2 != null) {
                                    bundle2.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                }
                            } catch (JSONException unused2) {
                                HashSet<uv1> hashSet2 = c.a;
                            }
                        }
                        if (strOptString3 != null) {
                            try {
                                JSONObject jSONObject5 = hcVarA.b;
                                if (jSONObject5 != null) {
                                    jSONObject5.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                }
                                Bundle bundle3 = hcVarA.c;
                                if (bundle3 != null) {
                                    bundle3.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                }
                            } catch (JSONException unused3) {
                                HashSet<uv1> hashSet3 = c.a;
                            }
                        }
                    }
                }
            } catch (Exception unused4) {
                HashSet<uv1> hashSet4 = c.a;
            }
            MainActivity mainActivity = (MainActivity) ((ay1) aVar).a;
            int i = MainActivity.s0;
            mainActivity.getClass();
            if (hcVarA == null || (uri = hcVarA.a) == null || ma0.m(uri.toString())) {
                return;
            }
            mainActivity.f0 = true;
            qw0 qw0Var = new qw0();
            qw0Var.setArguments(qw0.Q2(uri.toString()));
            MyBookApplication.k(new sy1(mainActivity, qw0Var, 0));
        } catch (JSONException e) {
            throw new FacebookException("An error occurred while preparing deferred app link", e);
        }
    }
}
