package com.webengage.sdk.android.actions.database;

import android.content.Context;
import com.google.firebase.messaging.Constants;
import com.webengage.sdk.android.c0;
import com.webengage.sdk.android.g0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class l implements c0 {
    private static l a;
    public static final c0.a b = new a();
    private Context c;

    public class a implements c0.a {
        @Override // com.webengage.sdk.android.c0.a
        public c0 a(Context context) {
            if (l.a == null) {
                l unused = l.a = new l(context, null);
            }
            return l.a;
        }
    }

    private l(Context context) {
        this.c = null;
        this.c = context.getApplicationContext();
    }

    public /* synthetic */ l(Context context, a aVar) {
        this(context);
    }

    @Override // com.webengage.sdk.android.c0
    public void a(g0 g0Var, Object obj) {
        new k(this.c).c(b(g0Var, obj));
    }

    public Map<String, Object> b(g0 g0Var, Object obj) {
        HashMap map = new HashMap();
        map.put(Constants.FirelogAnalytics.PARAM_TOPIC, g0Var);
        map.put("data", obj);
        return map;
    }
}
