package com.webengage.sdk.android.actions.rules;

import android.content.Context;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.l;
import defpackage.th3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class f extends com.webengage.sdk.android.a {
    private Context c;
    private List<WebEngageConstant.c> d;
    public String e;

    public f(Context context) {
        super(context);
        this.c = null;
        this.d = null;
        this.e = null;
        this.c = context.getApplicationContext();
    }

    private String a(String str, Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (map.get("journeyId") != null) {
            str = (String) map.get("journeyId");
        }
        double dA = l.a(str, this.e);
        List list = (List) map.get("variations");
        if (list == null) {
            return null;
        }
        for (int i = 0; i < list.size(); i++) {
            Map map2 = (Map) list.get(i);
            if (map2 != null) {
                double dDoubleValue = map2.get("sampling") == null ? 100.0d : ((Double) map2.get("sampling")).doubleValue();
                if (dA >= d && dA < d + dDoubleValue) {
                    return (String) map2.get("id");
                }
                d += dDoubleValue;
            }
        }
        return null;
    }

    public static boolean a(String str, Map<String, Object> map, Map<String, Object> map2, WebEngageConstant.a aVar) {
        Long l = (Long) map.get("maxTimesPerUser");
        boolean z = (l == null || (DataHolder.get().d(map, aVar).longValue() > l.longValue() ? 1 : (DataHolder.get().d(map, aVar).longValue() == l.longValue() ? 0 : -1)) < 0) && DataHolder.get().a(map, aVar).longValue() < 1 && DataHolder.get().b(map, aVar).longValue() < 1 && DataHolder.get().c(map, aVar).longValue() < 1;
        if (map2 != null) {
            List list = (List) map2.get("targetActivities");
            boolean zBooleanValue = map.containsKey("skipTargetPage") ? Boolean.valueOf(map.get("skipTargetPage").toString()).booleanValue() : false;
            if (list != null && !list.isEmpty() && zBooleanValue) {
                z = z && !list.contains(DataHolder.get().r());
            }
        }
        Long lValueOf = Long.valueOf(map.get("startTimestamp") == null ? Long.MIN_VALUE : ((Long) map.get("startTimestamp")).longValue());
        Long lValueOf2 = Long.valueOf(map.get("endTimestamp") == null ? Long.MAX_VALUE : ((Long) map.get("endTimestamp")).longValue());
        Long lValueOf3 = Long.valueOf(System.currentTimeMillis());
        return z && lValueOf3.longValue() >= lValueOf.longValue() && lValueOf3.longValue() <= lValueOf2.longValue();
    }

    public boolean a(com.webengage.sdk.android.l lVar) {
        String strD = lVar.d();
        boolean z = false;
        if (strD != null) {
            if ("system".equals(lVar.b()) && !strD.startsWith("we_")) {
                strD = th3.a("we_", strD);
            }
            List<d> eventCriteriasForEvent = h.b().getEventCriteriasForEvent(strD);
            if (eventCriteriasForEvent != null) {
                for (d dVar : eventCriteriasForEvent) {
                    Object objA = dVar.c().a();
                    if (objA != null && ((Boolean) objA).booleanValue()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(com.webengage.sdk.android.actions.database.f.EVENT.toString());
                        arrayList.add(strD);
                        if ("system".equals(dVar.b())) {
                            arrayList.add("we_wk_sys");
                        }
                        arrayList.add(dVar.a());
                        Object objA2 = DataHolder.get().a(arrayList);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(objA2);
                        arrayList2.add(DataHolder.get().e(dVar.e()));
                        com.webengage.sdk.android.actions.rules.k.e function = h.b().getFunction(dVar.d());
                        Object objA3 = function != null ? function.a(arrayList2) : null;
                        if (objA3 != null) {
                            z = true;
                            DataHolder.get().a(this.e, dVar.e(), (Map) objA3);
                        }
                    }
                }
            }
        }
        return z;
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        c cVar;
        Map<String, Object> mapA;
        List<WebEngageConstant.c> list;
        WebEngageConstant.c cVar2;
        this.e = d().isEmpty() ? g() : d();
        Map map = (Map) obj;
        this.d = (List) map.get("execution_chain");
        com.webengage.sdk.android.l lVar = (com.webengage.sdk.android.l) map.get("event_state_data");
        if (lVar != null && a(lVar)) {
            if (this.d.size() > 0) {
                WebEngageConstant.c cVar3 = this.d.get(0);
                WebEngageConstant.c cVar4 = WebEngageConstant.c.SESSION_RULE;
                if (cVar3 != cVar4) {
                    this.d.add(0, cVar4);
                }
                if (this.d.size() > 1) {
                    WebEngageConstant.c cVar5 = this.d.get(1);
                    cVar2 = WebEngageConstant.c.PAGE_RULE;
                    if (cVar5 != cVar2) {
                        list = this.d;
                    }
                }
                list.add(1, cVar2);
            } else {
                this.d.add(0, WebEngageConstant.c.SESSION_RULE);
            }
            list = this.d;
            cVar2 = WebEngageConstant.c.PAGE_RULE;
            list.add(1, cVar2);
        }
        List<String> listEvaluateRulesByCategory = null;
        for (WebEngageConstant.c cVar6 : this.d) {
            WebEngageConstant.c cVar7 = WebEngageConstant.c.PAGE_RULE;
            if (cVar6.equals(cVar7)) {
                h.b().setCompetingIds(k());
                Map<String, Map<String, String>> mapN = n();
                List<String> listEvaluateRulesByCategory2 = h.b().evaluateRulesByCategory(cVar7);
                try {
                    ArrayList arrayList = new ArrayList();
                    try {
                        if (listEvaluateRulesByCategory2.size() > 0) {
                            c cVar8 = new c(this.c);
                            long j = Long.MAX_VALUE;
                            long jMin = Long.MAX_VALUE;
                            for (String str : listEvaluateRulesByCategory2) {
                                WebEngageConstant.a aVar = WebEngageConstant.a.NOTIFICATION;
                                Map<String, Object> mapA2 = cVar8.a(str, aVar);
                                c cVar9 = cVar8;
                                long jLongValue = mapA2.get("order") == null ? 0L : ((Long) mapA2.get("order")).longValue();
                                if (jMin == j || jLongValue == jMin) {
                                    Map<String, String> map2 = mapN.get(str);
                                    if (map2 != null) {
                                        cVar = cVar9;
                                        mapA = cVar.a(map2.keySet().iterator().next(), mapA2);
                                    } else {
                                        cVar = cVar9;
                                        mapA = null;
                                    }
                                    if (a(str, mapA2, mapA, aVar)) {
                                        jMin = Math.min(jLongValue, jMin);
                                        arrayList.add(str);
                                    }
                                } else {
                                    cVar = cVar9;
                                }
                                cVar8 = cVar;
                                j = Long.MAX_VALUE;
                            }
                        }
                        h.b().setCompetingIds(arrayList);
                    } catch (Exception unused) {
                    }
                    listEvaluateRulesByCategory = arrayList;
                } catch (Exception unused2) {
                }
            } else {
                WebEngageConstant.c cVar10 = WebEngageConstant.c.SESSION_RULE;
                if (cVar6.equals(cVar10)) {
                    c cVar11 = new c(this.c);
                    h.b().reset();
                    listEvaluateRulesByCategory = h.b().evaluateRulesByCategory(cVar10);
                    HashMap map3 = new HashMap();
                    HashSet hashSet = new HashSet();
                    for (String str2 : listEvaluateRulesByCategory) {
                        Map<String, Object> mapA3 = cVar11.a(str2, WebEngageConstant.a.NOTIFICATION);
                        String strA = a(str2, mapA3);
                        if (strA != null) {
                            String str3 = (String) cVar11.a(strA, mapA3).get(TtmlNode.TAG_LAYOUT);
                            hashSet.add(cVar11.a(str3));
                            HashMap map4 = new HashMap();
                            map4.put(strA, str3);
                            map3.put(str2, map4);
                        }
                    }
                    if (!hashSet.isEmpty() && lVar != null && "visitor_new_session".equals(lVar.d())) {
                        com.webengage.sdk.android.utils.g.a(hashSet, this.c);
                    }
                    h.b().setCompetingIds(listEvaluateRulesByCategory);
                    a(listEvaluateRulesByCategory);
                    a((Map<String, Map<String, String>>) map3);
                } else {
                    WebEngageConstant.c cVar12 = WebEngageConstant.c.EVENT_RULE;
                    if (cVar6.equals(cVar12)) {
                        listEvaluateRulesByCategory = h.b().evaluateRulesByCategory(cVar12);
                    }
                }
            }
        }
        return listEvaluateRulesByCategory;
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Map<String, Object> map) {
        return map;
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
        List<String> list = (List) obj;
        if (list != null) {
            List<String> listFilterRenderingIds = h.b().filterRenderingIds(list, this.d.get(r1.size() - 1));
            if (listFilterRenderingIds.size() > 0) {
                c(listFilterRenderingIds);
            }
        }
    }
}
