package com.webengage.sdk.android.actions.rules;

import android.content.Context;
import com.webengage.sdk.android.c0;
import com.webengage.sdk.android.g0;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class g implements c0 {
    private static g a;
    public static final c0.a b = new a();
    private Context c;

    public class a implements c0.a {
        @Override // com.webengage.sdk.android.c0.a
        public c0 a(Context context) {
            if (g.a == null) {
                g unused = g.a = new g(context, null);
            }
            return g.a;
        }
    }

    private g(Context context) {
        this.c = null;
        this.c = context.getApplicationContext();
    }

    public /* synthetic */ g(Context context, a aVar) {
        this(context);
    }

    @Override // com.webengage.sdk.android.c0
    public void a(g0 g0Var, Object obj) {
        Map<String, Object> mapB = b(g0Var, obj);
        if (mapB.get("execution_chain") != null) {
            new f(this.c).c(mapB);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e5, code lost:
    
        if ("app_crashed".equals(r2) == false) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Map<java.lang.String, java.lang.Object> b(com.webengage.sdk.android.g0 r6, java.lang.Object r7) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.rules.g.b(com.webengage.sdk.android.g0, java.lang.Object):java.util.Map");
    }
}
