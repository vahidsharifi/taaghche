package com.webengage.sdk.android.actions.database;

import android.content.Context;
import android.os.Bundle;
import com.google.firebase.messaging.Constants;
import com.webengage.sdk.android.c0;
import com.webengage.sdk.android.g0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class g implements c0 {
    private static volatile g a;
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

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[g0.values().length];
            a = iArr;
            try {
                iArr[g0.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[g0.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[g0.h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[g0.i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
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
        h hVar;
        Object obj2;
        int i = b.a[g0Var.ordinal()];
        if (i == 1) {
            Bundle bundle = (Bundle) obj;
            if (bundle == null || !bundle.containsKey("source") || !"webengage".equalsIgnoreCase(bundle.getString("source")) || !bundle.containsKey("message_data") || !bundle.containsKey("message_action")) {
                return;
            }
            hVar = new h(this.c);
            obj2 = bundle;
        } else {
            if (i != 2 && i != 3 && i != 4) {
                return;
            }
            hVar = new h(this.c);
            obj2 = obj;
        }
        hVar.c(b(g0Var, obj2));
    }

    public Map<String, Object> b(g0 g0Var, Object obj) {
        String str;
        HashMap map = new HashMap();
        map.put("action_data", obj);
        int i = b.a[g0Var.ordinal()];
        if (i == 1) {
            str = Constants.MessageTypes.MESSAGE;
        } else if (i == 2) {
            str = "event";
        } else {
            if (i != 3) {
                if (i == 4) {
                    str = "change_data";
                }
                return map;
            }
            str = "internal_event";
        }
        map.put("action_type", str);
        return map;
    }
}
