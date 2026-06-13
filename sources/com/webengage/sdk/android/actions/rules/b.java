package com.webengage.sdk.android.actions.rules;

import android.content.Context;
import com.google.firebase.messaging.Constants;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.c0;
import com.webengage.sdk.android.g0;
import com.webengage.sdk.android.utils.WebEngageConstant;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b implements c0 {
    private static b a;
    public static final c0.a b = new a();
    private Context c;

    public class a implements c0.a {
        @Override // com.webengage.sdk.android.c0.a
        public c0 a(Context context) {
            if (b.a == null) {
                b unused = b.a = new b(context, null);
            }
            return b.a;
        }
    }

    private b(Context context) {
        this.c = null;
        this.c = context.getApplicationContext();
    }

    public /* synthetic */ b(Context context, a aVar) {
        this(context);
    }

    @Override // com.webengage.sdk.android.c0
    public void a(g0 g0Var, Object obj) {
        new com.webengage.sdk.android.actions.rules.a(this.c).c(b(g0Var, obj));
    }

    public Map<String, Object> b(g0 g0Var, Object obj) {
        HashMap map = new HashMap();
        map.put("config_url", WebEngageConstant.d.a(WebEngage.get().getWebEngageConfig().getWebEngageKey()));
        map.put(Constants.FirelogAnalytics.PARAM_TOPIC, g0Var);
        return map;
    }
}
