package com.webengage.sdk.android.actions.render;

import android.content.Context;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.c0;
import com.webengage.sdk.android.g0;
import com.webengage.sdk.android.utils.WebEngageConstant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class n implements c0 {
    private static n a;
    public static final c0.a b = new a();
    private Context c;

    public class a implements c0.a {
        @Override // com.webengage.sdk.android.c0.a
        public c0 a(Context context) {
            if (n.a == null) {
                n unused = n.a = new n(context, null);
            }
            return n.a;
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
                a[g0.j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[g0.b.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[g0.h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private n(Context context) {
        this.c = null;
        this.c = context.getApplicationContext();
    }

    public /* synthetic */ n(Context context, a aVar) {
        this(context);
    }

    @Override // com.webengage.sdk.android.c0
    public void a(g0 g0Var, Object obj) {
        String string;
        int i = b.a[g0Var.ordinal()];
        if (i == 1) {
            Bundle bundle = (Bundle) obj;
            if (bundle != null && bundle.containsKey("source") && "webengage".equalsIgnoreCase(bundle.getString("source")) && (string = bundle.getString("message_action")) != null && string.equalsIgnoreCase("show_system_tray_notification") && bundle.containsKey("message_data")) {
                try {
                    String string2 = bundle.getString("message_data");
                    Logger.d("WebEngage", " Push Payload: " + string2);
                    new h(this.c).c(b(g0Var, new JSONObject(string2).getString("identifier")));
                    return;
                } catch (JSONException e) {
                    WebEngage.startService(com.webengage.sdk.android.o.a(g0.g, e, this.c), this.c);
                    return;
                }
            }
            return;
        }
        if (i != 2) {
            if ((i == 3 || i == 4) && (obj instanceof com.webengage.sdk.android.l) && "we_wk_push_notification_rerender".equals(((com.webengage.sdk.android.l) obj).d())) {
                new h(this.c).c(b(g0Var, obj));
                return;
            }
            return;
        }
        List<String> list = (List) obj;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (String str : list) {
            if (DataHolder.get().a(WebEngageConstant.a.NOTIFICATION) && DataHolder.get().B() && DataHolder.get().a(false, true)) {
                new f(this.c).c(b(g0Var, str));
            }
        }
    }

    public Map<String, Object> b(g0 g0Var, Object obj) {
        HashMap map = new HashMap();
        int i = b.a[g0Var.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i == 4) {
                    obj = (com.webengage.sdk.android.l) obj;
                    map.put("first_time", Boolean.FALSE);
                }
            }
            return map;
        }
        map.put("first_time", Boolean.TRUE);
        map.put("current", 0);
        map.put(NotificationCompat.CATEGORY_NAVIGATION, TtmlNode.RIGHT);
        map.put("action_data", obj);
        return map;
    }
}
