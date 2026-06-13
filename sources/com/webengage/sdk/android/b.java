package com.webengage.sdk.android;

import android.content.Context;
import com.webengage.sdk.android.c0;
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
        if (g0Var.equals(g0.o) && a(obj)) {
            new v(this.c).c(b(g0Var, obj));
        }
    }

    public boolean a(Object obj) {
        return true;
    }

    public Map<String, Object> b(g0 g0Var, Object obj) {
        return null;
    }
}
