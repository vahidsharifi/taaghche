package com.webengage.sdk.android.w0.b;

import android.content.Context;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.c0;
import com.webengage.sdk.android.g0;
import com.webengage.sdk.android.l;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class b implements c0 {
    public static AtomicBoolean a = new AtomicBoolean(false);
    private static b b = null;
    public static final c0.a c = new a();
    private Context d;

    public class a implements c0.a {
        @Override // com.webengage.sdk.android.c0.a
        public c0 a(Context context) {
            if (b.b == null) {
                b unused = b.b = new b(context, null);
            }
            return b.b;
        }
    }

    private b(Context context) {
        this.d = null;
        this.d = context.getApplicationContext();
    }

    public /* synthetic */ b(Context context, a aVar) {
        this(context);
    }

    @Override // com.webengage.sdk.android.c0
    public void a(g0 g0Var, Object obj) {
        if (WebEngage.get().getWebEngageConfig().getAutoGCMRegistrationFlag()) {
            l lVar = (l) obj;
            com.webengage.sdk.android.w0.b.a aVar = new com.webengage.sdk.android.w0.b.a(this.d);
            if (g0Var != null) {
                if (!g0.a.equals(g0Var)) {
                    if (!g0.b.equals(g0Var) || lVar == null) {
                        return;
                    }
                    if (!"app_upgraded".equals(lVar.d()) && !"visitor_new_session".equals(lVar.d())) {
                        return;
                    }
                }
                if (a.compareAndSet(false, true)) {
                    aVar.b(b(g0Var, obj));
                }
            }
        }
    }

    public Map<String, Object> b(g0 g0Var, Object obj) {
        HashMap map = new HashMap();
        map.put("action_data", obj);
        return map;
    }
}
