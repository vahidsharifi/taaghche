package com.webengage.sdk.android.actions.rules;

import android.content.Context;
import com.google.firebase.messaging.Constants;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.actions.database.y;
import com.webengage.sdk.android.g0;
import com.webengage.sdk.android.q;
import com.webengage.sdk.android.utils.m.f;
import io.adtrace.sdk.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class a extends com.webengage.sdk.android.a {
    private Context c;
    private g0 d;

    /* JADX INFO: renamed from: com.webengage.sdk.android.actions.rules.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0105a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[g0.values().length];
            a = iArr;
            try {
                iArr[g0.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[g0.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public a(Context context) {
        super(context);
        this.c = null;
        this.d = null;
        this.c = context.getApplicationContext();
    }

    private void a(c cVar, Set<String> set) {
        Set<String> setB = cVar.b();
        Set<String> setD = com.webengage.sdk.android.utils.m.b.b(this.c).d();
        setD.removeAll(setB);
        com.webengage.sdk.android.utils.m.b.b(this.c).a(setD);
        Set<String> setE = cVar.e();
        Map<String, Set<String>> mapD = y.b(this.c).d();
        if (mapD != null) {
            for (Map.Entry<String, Set<String>> entry : mapD.entrySet()) {
                String key = entry.getKey();
                Set<String> value = entry.getValue();
                value.removeAll(setE);
                if (value.size() > 0) {
                    Iterator<String> it = value.iterator();
                    while (it.hasNext()) {
                        DataHolder.get().a(key, it.next(), null);
                    }
                }
            }
        }
        Map<String, Set<String>> mapE = y.b(this.c).e();
        if (mapE != null) {
            for (Map.Entry<String, Set<String>> entry2 : mapE.entrySet()) {
                String key2 = entry2.getKey();
                Set<String> value2 = entry2.getValue();
                HashSet<String> hashSet = new HashSet();
                for (String str : value2) {
                    int iIndexOf = str.indexOf(91);
                    if (iIndexOf == -1) {
                        iIndexOf = str.indexOf(95);
                    }
                    if (iIndexOf != -1) {
                        hashSet.add(str.substring(0, iIndexOf));
                    }
                }
                hashSet.removeAll(set);
                if (hashSet.size() > 0) {
                    for (String str2 : hashSet) {
                        for (String str3 : value2) {
                            if (str3.startsWith(str2)) {
                                DataHolder.get().a(key2, str3, (Object) null, com.webengage.sdk.android.actions.database.f.SCOPES);
                            }
                        }
                    }
                }
            }
        }
    }

    private void a(Map<String, Object> map, Map<String, Object> map2) {
        e(map2);
        if (map != null) {
            ArrayList arrayList = new ArrayList(map.keySet());
            if (map2 != null) {
                arrayList.removeAll(map2.keySet());
            }
            if (arrayList.isEmpty()) {
                return;
            }
            q.a(this.c).a(arrayList);
        }
    }

    private void e(Map<String, Object> map) {
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                Map map2 = (Map) entry.getValue();
                if (map2 != null) {
                    q.a(this.c).a(((Double) map2.get("lat")).doubleValue(), ((Double) map2.get(Constants.LONG)).doubleValue(), Float.parseFloat(map2.get("radius").toString()), entry.getKey(), WebEngage.get().getWebEngageConfig());
                }
            }
        }
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        com.webengage.sdk.android.utils.m.g gVar = (com.webengage.sdk.android.utils.m.g) obj;
        if (!gVar.n()) {
            gVar.a();
            return null;
        }
        int i = C0105a.a[this.d.ordinal()];
        if (i != 1) {
            try {
                if (i == 2) {
                    try {
                        if (gVar.i() == 200) {
                            Map<String, Object> mapI = DataHolder.get().i();
                            c cVar = new c(com.webengage.sdk.android.utils.g.a(gVar.h(), false));
                            a(cVar, cVar.a(h.b(), DataHolder.get()));
                            com.webengage.sdk.android.utils.g.a(cVar.h(), this.c);
                            a(mapI, DataHolder.get().i());
                            b(cVar.i());
                        }
                    } catch (Exception e) {
                        b(e);
                    }
                }
            } finally {
                gVar.b();
            }
        } else {
            try {
                c cVar2 = new c(com.webengage.sdk.android.utils.g.a(gVar.h(), false));
                cVar2.a(h.b(), DataHolder.get());
                e(DataHolder.get().i());
                b(cVar2.i());
            } catch (Exception e2) {
                b(e2);
            }
        }
        return gVar;
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Map<String, Object> map) {
        String str = (String) map.get("config_url");
        g0 g0Var = (g0) map.get(Constants.FirelogAnalytics.PARAM_TOPIC);
        this.d = g0Var;
        return new f.b(str, com.webengage.sdk.android.utils.m.e.GET, this.c).a(C0105a.a[g0Var.ordinal()] != 1 ? 2 : 4).a().a();
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
    }
}
