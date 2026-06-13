package com.webengage.sdk.android.actions.render;

import android.content.Context;
import com.google.android.exoplayer2.util.FileTypes;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.g0;
import com.webengage.sdk.android.utils.DataType;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.m.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class f extends com.webengage.sdk.android.a {
    private Context c;
    private boolean d;
    private boolean e;
    private String f;
    private String g;
    private String h;
    private InAppNotificationData i;

    public f(Context context) {
        super(context);
        this.c = null;
        this.d = false;
        this.e = false;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.c = context.getApplicationContext();
    }

    private String i(String str) {
        String str2;
        List<Object> list;
        Object objA;
        Map<String, List<Object>> mapX = DataHolder.get().x();
        if (mapX != null && (list = mapX.get(str)) != null) {
            Iterator<Object> it = list.iterator();
            while (it.hasNext()) {
                List<Object> list2 = (List) it.next();
                if (list2 != null && list2.size() > 0 && (objA = com.webengage.sdk.android.actions.rules.h.b().getFunction("$we_getResolvedData").a(list2)) != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str);
                    arrayList.addAll(list2);
                    DataHolder.get().a(arrayList, objA);
                }
            }
        }
        Object map = (Map) DataHolder.get().a(str);
        if (map == null) {
            map = new HashMap();
        }
        try {
            str2 = (String) DataType.convert(map, DataType.STRING, true);
        } catch (Exception unused) {
            str2 = null;
        }
        DataHolder.get().a(str, (Object) null);
        HashMap map2 = new HashMap();
        map2.put(FileTypes.HEADER_CONTENT_TYPE, AbstractSpiCall.ACCEPT_JSON_VALUE);
        map2.put("Content-Encoding", "gzip");
        com.webengage.sdk.android.utils.m.g gVarA = new f.b(WebEngageConstant.d.a(WebEngage.get().getWebEngageConfig().getWebEngageKey(), g(), str, d()), com.webengage.sdk.android.utils.m.e.POST, this.c).a(3).a((Object) str2).a((Map<String, String>) map2).a().a();
        if (gVarA.n()) {
            return com.webengage.sdk.android.utils.g.a(gVarA.h());
        }
        gVarA.a();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x010b A[Catch: Exception -> 0x010e, TRY_LEAVE, TryCatch #0 {Exception -> 0x010e, blocks: (B:5:0x000a, B:9:0x006b, B:19:0x007d, B:21:0x0083, B:23:0x008f, B:25:0x009f, B:26:0x00a1, B:28:0x00a5, B:30:0x00ab, B:32:0x00b1, B:34:0x00bd, B:38:0x00e8, B:40:0x00ef, B:42:0x00f6, B:43:0x010b, B:17:0x007a), top: B:48:0x000a }] */
    @Override // com.webengage.sdk.android.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.render.f.d(java.lang.Object):java.lang.Object");
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Map<String, Object> map) {
        this.f = (String) map.get("action_data");
        Map<String, String> map2 = n().get(this.f);
        if (map2 != null) {
            String next = map2.keySet().iterator().next();
            this.g = next;
            this.h = map2.get(next);
            this.d = true;
        } else {
            try {
                Map<String, Object> mapA = new com.webengage.sdk.android.actions.rules.c(this.c).a(this.f, WebEngageConstant.a.NOTIFICATION);
                if (mapA.get("controlGroup") != null && Long.parseLong(mapA.get("controlGroup").toString()) > 0) {
                    Logger.d("WebEngage", "In-app (" + this.f + ") has fallen in control group");
                    this.d = false;
                    this.e = true;
                    HashMap map3 = new HashMap();
                    map3.put("experiment_id", this.f);
                    WebEngage.startService(com.webengage.sdk.android.o.a(g0.b, com.webengage.sdk.android.k.b("notification_control_group", map3, null, null, this.c), this.c), this.c);
                }
            } catch (Exception unused) {
            }
        }
        return Boolean.valueOf(this.d);
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
        if (this.d || this.e) {
            return;
        }
        DataHolder.get().c(false);
    }
}
