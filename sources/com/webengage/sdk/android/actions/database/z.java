package com.webengage.sdk.android.actions.database;

import android.content.Context;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.n0;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.m.f;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class z extends com.webengage.sdk.android.a {
    public Context c;
    public String d;
    public com.webengage.sdk.android.actions.rules.c e;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[f.values().length];
            a = iArr;
            try {
                iArr[f.USER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[f.EVENT_CRITERIA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[f.ATTR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[f.ANDROID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[f.IOS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[f.WEB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public z(Context context) {
        super(context);
        this.d = null;
        this.e = null;
        this.c = context;
    }

    private void a(f fVar, Map<String, Object> map) {
        int i = a.a[fVar.ordinal()];
        if (i == 1) {
            for (String str : map.keySet()) {
                n0 n0VarA = n0.a(str);
                if (!"event_criterias".equals(str) && !"devices".equals(str) && !"user_attributes".equals(str) && !"journey".equals(str)) {
                    try {
                        DataHolder.get().a(this.d, str, map.get(str), fVar, n0VarA == null ? o.FORCE_UPDATE : n0VarA.a());
                    } catch (Exception unused) {
                    }
                }
            }
            return;
        }
        if (i != 2) {
            if (i == 3) {
                try {
                    DataHolder.get().e(this.d, (Map<String, Object>) map.get("user_attributes"));
                    return;
                } catch (Exception unused2) {
                    return;
                }
            } else {
                if (i == 5 || i == 6) {
                    a(map, fVar);
                    return;
                }
                return;
            }
        }
        Set<String> setE = this.e.e();
        List list = (List) map.get("event_criterias");
        if (list != null) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                Map<String, Object> map2 = (Map) list.get(i2);
                if (map2 != null) {
                    try {
                        String str2 = (String) map2.get("criteria_id");
                        if (setE != null && setE.contains(str2)) {
                            DataHolder.get().a(this.d, str2, map2);
                        }
                    } catch (Exception unused3) {
                    }
                }
            }
        }
    }

    private void a(n0 n0Var, Map<String, Object> map) {
        String string;
        Object obj;
        if (map == null || n0Var == null || (obj = map.get((string = n0Var.toString()))) == null) {
            return;
        }
        DataHolder.get().a(this.d, string, obj, f.USER, o.FORCE_UPDATE);
    }

    private void a(Map<String, Object> map, f fVar) {
        List list;
        Map map2;
        Map map3 = (Map) map.get("devices");
        if (map3 == null || (list = (List) map3.get(fVar.b())) == null || list.size() <= 0 || (map2 = (Map) list.get(0)) == null) {
            return;
        }
        for (String str : map2.keySet()) {
            try {
                DataHolder.get().a(this.d, str, map2.get(str), fVar);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        Map<String, Object> mapA;
        Map<String, Object> map;
        if (((Boolean) obj).booleanValue()) {
            com.webengage.sdk.android.utils.m.g gVarA = new f.b(WebEngageConstant.d.b(g(), d(), WebEngage.get().getWebEngageConfig().getWebEngageKey()), com.webengage.sdk.android.utils.m.e.GET, this.c).a(3).a().a();
            if (gVarA != null && gVarA.n()) {
                this.d = d().isEmpty() ? g() : d();
                try {
                    mapA = com.webengage.sdk.android.utils.g.a(gVarA.h(), true);
                } catch (Exception e) {
                    b(e);
                    mapA = null;
                }
                if (mapA != null && (map = (Map) mapA.get("upf")) != null) {
                    int i = 0;
                    if (d().isEmpty()) {
                        f[] fVarArrValues = f.values();
                        int length = fVarArrValues.length;
                        while (i < length) {
                            f fVar = fVarArrValues[i];
                            if (fVar.c()) {
                                a(fVar, map);
                            }
                            i++;
                        }
                        a(n0.q, map);
                        a(n0.r, map);
                        a(n0.s, map);
                        a(n0.u, map);
                        a(n0.t, map);
                    } else if (d().equals(map.get("cuid"))) {
                        f[] fVarArrValues2 = f.values();
                        int length2 = fVarArrValues2.length;
                        while (i < length2) {
                            f fVar2 = fVarArrValues2[i];
                            if (fVar2.d()) {
                                a(fVar2, map);
                            }
                            i++;
                        }
                    }
                }
            } else if (gVarA != null) {
                gVarA.a();
            }
        }
        return null;
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Map<String, Object> map) {
        try {
            com.webengage.sdk.android.actions.rules.c cVar = new com.webengage.sdk.android.actions.rules.c(this.c);
            this.e = cVar;
            List<Object> listF = cVar.f();
            return (listF == null || listF.size() <= 0) ? Boolean.valueOf(!d().isEmpty()) : Boolean.TRUE;
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
    }
}
