package com.webengage.sdk.android.actions.rules;

import android.content.Context;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.actions.rules.d;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.m.f;
import defpackage.p12;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private Map<String, Object> a;
    private Context b;
    private long c = -1;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WebEngageConstant.a.values().length];
            a = iArr;
            try {
                iArr[WebEngageConstant.a.NOTIFICATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WebEngageConstant.a.SURVEY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public c(Context context) throws IOException {
        this.b = context.getApplicationContext();
        com.webengage.sdk.android.utils.m.g gVarA = new f.b(WebEngageConstant.d.a(WebEngage.get().getWebEngageConfig().getWebEngageKey()), com.webengage.sdk.android.utils.m.e.GET, context.getApplicationContext()).a(4).a().a();
        if (gVarA.n()) {
            this.a = com.webengage.sdk.android.utils.g.a(gVarA.h(), false);
        } else {
            gVarA.a();
            throw new IOException("Some error during parsing config");
        }
    }

    public c(Map<String, Object> map) {
        this.a = map;
    }

    private e a(Map<String, Object> map) {
        Map map2 = (Map) map.get("rules");
        if (map2 == null) {
            return new e("true", "true", "true");
        }
        String str = (String) map2.get(WebEngageConstant.c.SESSION_RULE.toString());
        String str2 = (String) map2.get(WebEngageConstant.c.PAGE_RULE.toString());
        String str3 = (String) map2.get(WebEngageConstant.c.EVENT_RULE.toString());
        if (str == null) {
            str = "true";
        }
        if (str2 == null) {
            str2 = "true";
        }
        return new e(str, str2, str3 != null ? str3 : "true");
    }

    private Set<String> a() {
        HashSet hashSet = new HashSet();
        List list = (List) this.a.get(WebEngageConstant.b.get(0).a);
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                List list2 = (List) list.get(i);
                if (list2 != null) {
                    for (int i2 = 0; i2 < list2.size(); i2++) {
                        Map<String, Object> map = (Map) list2.get(i2);
                        if (map != null) {
                            hashSet.addAll(a(map, WebEngageConstant.a.NOTIFICATION));
                        }
                    }
                }
            }
        }
        return hashSet;
    }

    private Set<String> c() {
        return new HashSet();
    }

    private Map<String, List<d>> g() {
        HashMap map = new HashMap();
        List<Object> listF = f();
        if (listF != null) {
            for (int i = 0; i < listF.size(); i++) {
                Map map2 = (Map) listF.get(i);
                if (map2 != null && map2.get("function") != null) {
                    d dVarA = new d.b().d((String) map2.get("criteria_id")).c(map2.get("function").toString()).a((String) map2.get("attribute")).b((String) map2.get("attributeCategory")).a(new com.webengage.sdk.android.actions.rules.k.d((String) map2.get("rule"))).a();
                    String str = (String) map2.get("eventName");
                    if (map.get(str) == null) {
                        map.put(str, new ArrayList());
                    }
                    ((List) map.get(str)).add(dVarA);
                }
            }
        }
        return map;
    }

    public String a(String str) {
        return WebEngageConstant.d.a(d(), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Map<java.lang.String, java.lang.Object> a(java.lang.String r9, com.webengage.sdk.android.utils.WebEngageConstant.a r10) {
        /*
            r8 = this;
            int[] r0 = com.webengage.sdk.android.actions.rules.c.a.a
            int r10 = r10.ordinal()
            r10 = r0[r10]
            r0 = 0
            r1 = 0
            r2 = 1
            if (r10 == r2) goto L19
            r3 = 2
            if (r10 == r3) goto L12
            r10 = r0
            goto L21
        L12:
            java.util.List<com.webengage.sdk.android.utils.WebEngageConstant$b> r10 = com.webengage.sdk.android.utils.WebEngageConstant.b
            java.lang.Object r10 = r10.get(r2)
            goto L1f
        L19:
            java.util.List<com.webengage.sdk.android.utils.WebEngageConstant$b> r10 = com.webengage.sdk.android.utils.WebEngageConstant.b
            java.lang.Object r10 = r10.get(r1)
        L1f:
            com.webengage.sdk.android.utils.WebEngageConstant$b r10 = (com.webengage.sdk.android.utils.WebEngageConstant.b) r10
        L21:
            java.util.Map<java.lang.String, java.lang.Object> r2 = r8.a
            java.lang.String r3 = r10.a
            java.lang.Object r2 = r2.get(r3)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L6a
            if (r9 == 0) goto L6a
            boolean r3 = r9.isEmpty()
            if (r3 != 0) goto L6a
            r3 = 0
        L36:
            int r4 = r2.size()
            if (r3 >= r4) goto L6a
            java.lang.Object r4 = r2.get(r3)
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L67
            r5 = 0
        L45:
            int r6 = r4.size()
            if (r5 >= r6) goto L67
            java.lang.Object r6 = r4.get(r5)
            java.util.Map r6 = (java.util.Map) r6
            if (r6 == 0) goto L64
            java.lang.String r7 = r10.b
            java.lang.Object r7 = r6.get(r7)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L64
            boolean r7 = r7.equals(r9)
            if (r7 == 0) goto L64
            return r6
        L64:
            int r5 = r5 + 1
            goto L45
        L67:
            int r3 = r3 + 1
            goto L36
        L6a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.rules.c.a(java.lang.String, com.webengage.sdk.android.utils.WebEngageConstant$a):java.util.Map");
    }

    public Map<String, Object> a(String str, Map<String, Object> map) {
        List list = (List) map.get("variations");
        if (list == null) {
            return null;
        }
        for (int i = 0; i < list.size(); i++) {
            Map<String, Object> map2 = (Map) list.get(i);
            if (map2 != null && str.equals((String) map2.get("id"))) {
                return map2;
            }
        }
        return null;
    }

    public Set<String> a(RuleExecutor ruleExecutor, DataHolder dataHolder) {
        String str;
        HashMap map = new HashMap();
        map.put("tzo", this.a.get("tzo"));
        map.put("events", this.a.get("events"));
        map.put("gbp", d());
        map.put("geoFences", this.a.get("geoFences"));
        map.put("upfc", this.a.get("upfc"));
        Object obj = this.a.get("useLegacyRuleCompiler");
        DataHolder.get().d(obj != null ? Boolean.parseBoolean(obj.toString()) : false);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap map2 = new HashMap();
        HashSet hashSet = new HashSet();
        Iterator<WebEngageConstant.b> it = WebEngageConstant.b.iterator();
        while (it.hasNext()) {
            WebEngageConstant.b next = it.next();
            String str2 = next.a;
            String str3 = next.b;
            List list = (List) this.a.get(str2);
            if (list != null) {
                int i = 0;
                while (i < list.size()) {
                    List list2 = (List) list.get(i);
                    if (list2 != null) {
                        int i2 = 0;
                        while (i2 < list2.size()) {
                            Map<String, Object> map3 = (Map) list2.get(i2);
                            if (map3 != null && (str = (String) map3.get(str3)) != null) {
                                hashSet.add(str);
                                linkedHashMap.put(str, a(map3));
                                List list3 = (List) map3.get("variations");
                                if (list3 != null) {
                                    int i3 = 0;
                                    while (i3 < list3.size()) {
                                        Map map4 = (Map) list3.get(i3);
                                        Iterator<WebEngageConstant.b> it2 = it;
                                        if (map4 != null) {
                                            String str4 = (String) map4.get("id");
                                            List list4 = (List) map4.get("tokens");
                                            if (list4 != null && str4 != null) {
                                                map2.put(str4, list4);
                                            }
                                        }
                                        i3++;
                                        it = it2;
                                    }
                                }
                            }
                            i2++;
                            it = it;
                        }
                    }
                    i++;
                    it = it;
                }
            }
        }
        ruleExecutor.setRuleMap(linkedHashMap);
        ruleExecutor.setEventCriteriaMap(g());
        map.put("tokens", map2);
        dataHolder.b("config", (Object) map);
        this.c = this.a.get("sdt") != null ? ((Long) this.a.get("sdt")).longValue() : -1L;
        StringBuilder sbA = p12.a("initRuntime sessionDestroyTime: ");
        sbA.append(this.c);
        Logger.d("WebEngage", sbA.toString());
        return hashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037 A[LOOP:0: B:12:0x0037->B:17:0x004c, LOOP_START, PHI: r0
      0x0037: PHI (r0v2 int) = (r0v1 int), (r0v3 int) binds: [B:11:0x0035, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Set<java.lang.String> a(java.util.Map<java.lang.String, java.lang.Object> r4, com.webengage.sdk.android.utils.WebEngageConstant.a r5) {
        /*
            r3 = this;
            int[] r0 = com.webengage.sdk.android.actions.rules.c.a.a
            int r5 = r5.ordinal()
            r5 = r0[r5]
            r0 = 0
            r1 = 1
            if (r5 == r1) goto L18
            r2 = 2
            if (r5 == r2) goto L11
            r5 = 0
            goto L22
        L11:
            java.util.List<com.webengage.sdk.android.utils.WebEngageConstant$b> r5 = com.webengage.sdk.android.utils.WebEngageConstant.b
            java.lang.Object r5 = r5.get(r1)
            goto L1e
        L18:
            java.util.List<com.webengage.sdk.android.utils.WebEngageConstant$b> r5 = com.webengage.sdk.android.utils.WebEngageConstant.b
            java.lang.Object r5 = r5.get(r0)
        L1e:
            com.webengage.sdk.android.utils.WebEngageConstant$b r5 = (com.webengage.sdk.android.utils.WebEngageConstant.b) r5
            java.lang.String r5 = r5.b
        L22:
            java.lang.Object r5 = r4.get(r5)
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r1 = "variations"
            java.lang.Object r4 = r4.get(r1)
            java.util.List r4 = (java.util.List) r4
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            if (r4 == 0) goto L4f
        L37:
            int r2 = r4.size()
            if (r0 >= r2) goto L4f
            java.lang.Object r2 = r4.get(r0)
            java.util.Map r2 = (java.util.Map) r2
            if (r2 == 0) goto L4c
            java.util.Set r2 = r3.b(r5, r2)
            r1.addAll(r2)
        L4c:
            int r0 = r0 + 1
            goto L37
        L4f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.rules.c.a(java.util.Map, com.webengage.sdk.android.utils.WebEngageConstant$a):java.util.Set");
    }

    public Set<String> b() {
        Set<String> setH = h();
        setH.addAll(a());
        setH.addAll(c());
        setH.add(WebEngageConstant.d.a(WebEngage.get().getWebEngageConfig().getWebEngageKey()));
        return setH;
    }

    public Set<String> b(String str, Map<String, Object> map) {
        HashSet hashSet = new HashSet();
        hashSet.add(a((String) map.get(TtmlNode.TAG_LAYOUT)));
        hashSet.addAll(b(map));
        return hashSet;
    }

    public Set<String> b(Map<String, Object> map) {
        HashSet hashSet = new HashSet();
        try {
            ArrayList arrayList = (ArrayList) map.get("resources");
            if (arrayList != null) {
                hashSet.addAll(arrayList);
            }
        } catch (Exception unused) {
        }
        return hashSet;
    }

    public String d() {
        return (String) this.a.get("gbp");
    }

    public Set<String> e() {
        HashSet hashSet = new HashSet();
        List<Object> listF = f();
        if (listF != null) {
            for (int i = 0; i < listF.size(); i++) {
                Map map = (Map) listF.get(i);
                if (map != null) {
                    hashSet.add((String) map.get("criteria_id"));
                }
            }
        }
        return hashSet;
    }

    public List<Object> f() {
        return (List) this.a.get("ecl");
    }

    public Set<String> h() {
        List list;
        HashSet hashSet = new HashSet();
        String strD = d();
        if (strD != null && (list = (List) this.a.get("grs")) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hashSet.add(strD + ((String) it.next()));
            }
        }
        return hashSet;
    }

    public long i() {
        return this.c;
    }
}
