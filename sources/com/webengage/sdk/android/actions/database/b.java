package com.webengage.sdk.android.actions.database;

import android.content.Context;
import com.webengage.sdk.android.c0;
import com.webengage.sdk.android.g0;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b implements c0 {
    private static volatile b a;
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
        new com.webengage.sdk.android.actions.database.a(this.c).c((Map<String, Object>) null);
    }
}
