package com.webengage.sdk.android.actions.database;

import android.content.Context;
import com.google.firebase.messaging.Constants;
import com.webengage.sdk.android.c0;
import com.webengage.sdk.android.g0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class a0 implements c0 {
    private static a0 a;
    public static final c0.a b = new a();
    private Context c;

    public class a implements c0.a {
        @Override // com.webengage.sdk.android.c0.a
        public c0 a(Context context) {
            if (a0.a == null) {
                a0 unused = a0.a = new a0(context, null);
            }
            return a0.a;
        }
    }

    private a0(Context context) {
        this.c = null;
        this.c = context.getApplicationContext();
    }

    public /* synthetic */ a0(Context context, a aVar) {
        this(context);
    }

    @Override // com.webengage.sdk.android.c0
    public void a(g0 g0Var, Object obj) {
        new z(this.c).c(b(g0Var, obj));
    }

    public Map<String, Object> b(g0 g0Var, Object obj) {
        HashMap map = new HashMap();
        map.put(Constants.FirelogAnalytics.PARAM_TOPIC, g0Var);
        map.put("data", obj);
        return map;
    }
}
