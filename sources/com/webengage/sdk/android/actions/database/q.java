package com.webengage.sdk.android.actions.database;

import android.content.Context;
import com.google.android.exoplayer2.util.MimeTypes;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.c0;
import com.webengage.sdk.android.g0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class q implements c0 {
    public static t a;
    private static q b;
    public static final c0.a c = new a();
    private Context d;

    public class a implements c0.a {
        @Override // com.webengage.sdk.android.c0.a
        public c0 a(Context context) {
            if (q.b == null) {
                q unused = q.b = new q(context, null);
            }
            return q.b;
        }
    }

    private q(Context context) {
        this.d = null;
        this.d = context.getApplicationContext();
        if (a == null) {
            a = new t(new r(), this.d);
        }
    }

    public /* synthetic */ q(Context context, a aVar) {
        this(context);
    }

    @Override // com.webengage.sdk.android.c0
    public void a(g0 g0Var, Object obj) {
        if (obj == null || a(obj)) {
            new p(this.d).c(b(g0Var, obj));
        }
    }

    public boolean a(Object obj) {
        if (obj instanceof com.webengage.sdk.android.l) {
            return (WebEngage.get().getWebEngageConfig().getFilterCustomEvents() && MimeTypes.BASE_TYPE_APPLICATION.equals(((com.webengage.sdk.android.l) obj).b())) ? false : true;
        }
        return false;
    }

    public Map<String, Object> b(g0 g0Var, Object obj) {
        s sVarC;
        HashMap map = new HashMap();
        if (obj != null) {
            map.put("action_data", obj);
            sVarC = a.b((com.webengage.sdk.android.l) obj);
        } else {
            map.put("action_data", null);
            sVarC = a.c();
        }
        map.put("strategy", sVarC);
        return map;
    }
}
