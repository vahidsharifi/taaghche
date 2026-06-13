package com.webengage.sdk.android.actions.database;

import android.content.Context;
import com.google.android.exoplayer2.util.FileTypes;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.utils.DataType;
import com.webengage.sdk.android.utils.m.f;
import com.webengage.sdk.android.utils.m.g;
import defpackage.p12;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class u extends com.webengage.sdk.android.a {
    private Context c;
    private String d;
    private Object e;

    public u(Context context) {
        super(context);
        this.c = null;
        this.d = null;
        this.e = null;
        this.c = context.getApplicationContext();
    }

    private String a(ArrayList<com.webengage.sdk.android.l> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return null;
        }
        try {
            return DataType.convert(arrayList, DataType.STRING, true).toString();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!r.d()) {
            return new g.b().a();
        }
        HashMap map = new HashMap();
        map.put(FileTypes.HEADER_CONTENT_TYPE, "application/transit+json");
        return new f.b(this.d, com.webengage.sdk.android.utils.m.e.POST, this.c).a(obj).a((Map<String, String>) map).a().a();
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Map<String, Object> map) {
        this.e = map.get("action_data");
        this.d = (String) map.get("server_url");
        return a((ArrayList<com.webengage.sdk.android.l>) this.e);
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
        if (obj != null) {
            com.webengage.sdk.android.utils.m.g gVar = (com.webengage.sdk.android.utils.m.g) obj;
            ArrayList arrayList = (ArrayList) this.e;
            if (gVar.f() != null || gVar.i() < 200 || gVar.i() >= 500) {
                if (r.d()) {
                    r.c(false);
                    q.a.e().a(false);
                    q.a.e().e();
                }
                ArrayList arrayList2 = new ArrayList();
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(Integer.toString(((com.webengage.sdk.android.l) it.next()).g().intValue()));
                    }
                }
                i.b(this.c).b(arrayList2);
                Logger.d("WebEngage", "Event Logging failed, scheduling next sync");
                if (gVar.f() != null) {
                    StringBuilder sbA = p12.a("Event sync failed due to Exception: ");
                    sbA.append(String.valueOf(gVar.f()));
                    Logger.e("WebEngage", sbA.toString(), gVar.f());
                }
            } else {
                q.a.e().a(true);
                q.a.e().f();
                Logger.d("WebEngage", "Events successfully Logged to server, scheduling next sync");
                ArrayList arrayList3 = new ArrayList();
                if (arrayList != null) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(Integer.toString(((com.webengage.sdk.android.l) it2.next()).g().intValue()));
                    }
                }
                i.b(this.c).a(arrayList3);
            }
            if (gVar.n()) {
                gVar.b();
            } else {
                gVar.a();
            }
        }
    }
}
