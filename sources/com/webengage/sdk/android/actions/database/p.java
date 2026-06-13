package com.webengage.sdk.android.actions.database;

import android.content.Context;
import com.webengage.sdk.android.WebEngage;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class p extends com.webengage.sdk.android.a {
    public Context c;

    public p(Context context) {
        super(context);
        this.c = null;
        this.c = context.getApplicationContext();
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        com.webengage.sdk.android.l lVar;
        Map map = (Map) obj;
        if (map == null) {
            return null;
        }
        Object obj2 = map.get("action_data");
        if (obj2 instanceof com.webengage.sdk.android.l) {
            lVar = (com.webengage.sdk.android.l) obj2;
            lVar.f(WebEngage.get().getWebEngageConfig().getWebEngageKey());
            lVar.d(f());
        } else {
            lVar = null;
        }
        ((s) map.get("strategy")).a(lVar);
        return null;
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Map<String, Object> map) {
        return map;
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
    }
}
