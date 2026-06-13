package com.webengage.sdk.android.actions.rules;

import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.utils.DataType;
import com.webengage.sdk.android.utils.WebEngageConstant;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
class i extends RuleExecutor {
    private static final Object a = new Object();
    private Map<String, com.webengage.sdk.android.actions.rules.e> c;
    private List<String> b = new ArrayList();
    private Map<String, List<com.webengage.sdk.android.actions.rules.d>> d = new HashMap();

    public class a extends com.webengage.sdk.android.actions.rules.k.e {
        public a(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.e
        public Object a(List<Object> list) {
            if (list.size() == 0 || list.size() == 0) {
                return null;
            }
            return com.webengage.sdk.android.utils.l.a(list.get(0).toString());
        }
    }

    public class b extends com.webengage.sdk.android.actions.rules.k.e {
        public b(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.e
        public Object a(List<Object> list) {
            if (list == null) {
                return Boolean.FALSE;
            }
            return Boolean.valueOf(list.get(0) != null);
        }
    }

    public class c extends com.webengage.sdk.android.actions.rules.k.e {
        public c(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.e
        public Object a(List<Object> list) {
            if (list.size() <= 1) {
                return null;
            }
            return list.get(0) == null ? list.get(1) : list.get(0);
        }
    }

    public class d extends com.webengage.sdk.android.actions.rules.k.e {
        public d(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.e
        public Object a(List<Object> list) {
            if (list == null || list.size() == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(com.webengage.sdk.android.actions.database.f.EVENT_CRITERIA.toString());
            arrayList.add(list.get(0));
            arrayList.add("val");
            return com.webengage.sdk.android.actions.rules.h.b().getFunction("$we_getData").a(arrayList);
        }
    }

    public class e extends com.webengage.sdk.android.actions.rules.k.e {
        public e(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.e
        public Object a(List<Object> list) {
            if (list == null || list.size() == 0) {
                return null;
            }
            Number number = (Number) list.get(0);
            Map map = (Map) list.get(1);
            if (map == null) {
                HashMap map2 = new HashMap();
                map2.put("val", number);
                return map2;
            }
            Number number2 = (Number) map.get("val");
            if (number2 == null) {
                map.put("val", number);
                return map;
            }
            map.put("val", Double.valueOf(number.doubleValue() + number2.doubleValue()));
            return map;
        }
    }

    public class f extends com.webengage.sdk.android.actions.rules.k.e {
        public f(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.e
        public Object a(List<Object> list) {
            if (list == null || list.size() == 0) {
                return null;
            }
            Number number = (Number) list.get(0);
            Map map = (Map) list.get(1);
            if (map == null) {
                HashMap map2 = new HashMap();
                map2.put("val", number);
                map2.put("count", 1L);
                return map2;
            }
            Number number2 = (Number) map.get("val");
            Number number3 = (Number) map.get("count");
            if (number2 == null || number3 == null) {
                map.put("val", number);
                map.put("count", 1L);
                return map;
            }
            double dDoubleValue = number2.doubleValue();
            double dLongValue = number3.longValue();
            Double.isNaN(dLongValue);
            double dDoubleValue2 = number.doubleValue() + (dDoubleValue * dLongValue);
            double dLongValue2 = number3.longValue() + 1;
            Double.isNaN(dLongValue2);
            map.put("val", Double.valueOf(dDoubleValue2 / dLongValue2));
            map.put("count", Long.valueOf(number3.longValue() + 1));
            return map;
        }
    }

    public class g extends com.webengage.sdk.android.actions.rules.k.e {
        public g(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.e
        public Object a(List<Object> list) {
            if (list == null || list.size() == 0) {
                return null;
            }
            Map map = (Map) list.get(1);
            if (map == null) {
                HashMap map2 = new HashMap();
                map2.put("val", 1L);
                return map2;
            }
            Number number = (Number) map.get("val");
            if (number == null) {
                map.put("val", 1L);
                return map;
            }
            map.put("val", Long.valueOf(number.longValue() + 1));
            return map;
        }
    }

    public class h extends com.webengage.sdk.android.actions.rules.k.e {
        public h(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.e
        public Object a(List<Object> list) {
            if (list == null || list.size() == 0) {
                return null;
            }
            Object obj = list.get(0);
            Map map = (Map) list.get(1);
            if (map == null) {
                HashMap map2 = new HashMap();
                map2.put("val", obj);
                return map2;
            }
            if (obj instanceof Date) {
                Object objConvert = map.get("val");
                if (!(objConvert instanceof Date)) {
                    try {
                        objConvert = DataType.convert(objConvert, DataType.DATE, true);
                    } catch (Exception unused) {
                        map.put("val", obj);
                        return map;
                    }
                }
                if (((Date) obj).getTime() < ((Date) objConvert).getTime()) {
                    map.put("val", obj);
                }
                return map;
            }
            if (!(obj instanceof Number)) {
                return null;
            }
            Number number = (Number) map.get("val");
            if (number == null) {
                map.put("val", obj);
                return map;
            }
            if (((Number) obj).doubleValue() < number.doubleValue()) {
                map.put("val", obj);
            }
            return map;
        }
    }

    /* JADX INFO: renamed from: com.webengage.sdk.android.actions.rules.i$i, reason: collision with other inner class name */
    public class C0106i extends com.webengage.sdk.android.actions.rules.k.e {
        public C0106i(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.e
        public Object a(List<Object> list) {
            if (list == null || list.size() == 0) {
                return null;
            }
            Object obj = list.get(0);
            Map map = (Map) list.get(1);
            if (map == null) {
                HashMap map2 = new HashMap();
                map2.put("val", obj);
                return map2;
            }
            if (obj instanceof Date) {
                Object objConvert = map.get("val");
                if (!(objConvert instanceof Date)) {
                    try {
                        objConvert = DataType.convert(objConvert, DataType.DATE, true);
                    } catch (Exception unused) {
                        map.put("val", obj);
                        return map;
                    }
                }
                if (((Date) obj).getTime() > ((Date) objConvert).getTime()) {
                    map.put("val", obj);
                }
                return map;
            }
            if (!(obj instanceof Number)) {
                return null;
            }
            Number number = (Number) map.get("val");
            if (number == null) {
                map.put("val", obj);
                return map;
            }
            if (((Number) obj).doubleValue() > number.doubleValue()) {
                map.put("val", obj);
            }
            return map;
        }
    }

    public class j extends com.webengage.sdk.android.actions.rules.k.e {
        public j(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.e
        public Object a(List<Object> list) {
            if (list != null && list.size() != 0) {
                try {
                    return Long.valueOf(((Date) DataType.convert(list.get(0), DataType.DATE, false)).getTime());
                } catch (Exception unused) {
                }
            }
            return null;
        }
    }

    public class k extends com.webengage.sdk.android.actions.rules.k.g {
        public k(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            boolean z = obj2 instanceof List;
            if (z && (obj instanceof List)) {
                ((List) obj).addAll((List) obj2);
                return obj;
            }
            if (z) {
                ((List) obj2).add(0, obj);
                return obj2;
            }
            if (obj instanceof List) {
                ((List) obj).add(obj2);
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(obj);
            arrayList.add(obj2);
            return arrayList;
        }
    }

    public class l extends com.webengage.sdk.android.actions.rules.k.e {
        public l(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.e
        public Object a(List<Object> list) {
            if (list.size() == 0 || list.size() < 2) {
                return null;
            }
            return Long.valueOf(TimeUnit.MILLISECONDS.convert(((Integer) list.get(0)).intValue(), TimeUnit.valueOf(((String) list.get(1)).toUpperCase())));
        }
    }

    public class m extends com.webengage.sdk.android.actions.rules.k.e {
        public m(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.e
        public Object a(List<Object> list) {
            return Long.valueOf(new Date().getTime());
        }
    }

    public class n extends com.webengage.sdk.android.actions.rules.k.e {
        public n(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.e
        public Object a(List<Object> list) {
            return list.size() < 2 ? Boolean.FALSE : com.webengage.sdk.android.actions.rules.h.b().getOperator("==").a(list.get(0), list.get(1));
        }
    }

    public class o extends com.webengage.sdk.android.actions.rules.k.e {
        public o(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.e
        public Object a(List<Object> list) {
            Date dateA;
            if (list == null || list.size() < 2 || list.get(0) == null || list.get(1) == null || (dateA = new com.webengage.sdk.android.utils.j(((Long) list.get(0)).longValue(), (String) list.get(1)).a()) == null) {
                return null;
            }
            return Long.valueOf(dateA.getTime());
        }
    }

    public class p extends com.webengage.sdk.android.actions.rules.k.e {
        public p(String str) {
            super(str);
        }

        /* JADX WARN: Removed duplicated region for block: B:128:0x0294  */
        /* JADX WARN: Removed duplicated region for block: B:133:0x02b8  */
        /* JADX WARN: Removed duplicated region for block: B:136:0x02c1 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:137:0x02c2 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:78:0x0191  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x019b  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x01af  */
        @Override // com.webengage.sdk.android.actions.rules.k.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(java.util.List<java.lang.Object> r11) {
            /*
                Method dump skipped, instruction units count: 708
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.rules.i.p.a(java.util.List):java.lang.Object");
        }
    }

    public static /* synthetic */ class q {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WebEngageConstant.c.values().length];
            a = iArr;
            try {
                iArr[WebEngageConstant.c.SESSION_RULE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WebEngageConstant.c.PAGE_RULE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WebEngageConstant.c.EVENT_RULE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public class r extends com.webengage.sdk.android.actions.rules.k.g {
        public r(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            if (obj != null && (obj2 instanceof List)) {
                List list = (List) obj2;
                if (list.size() < 2) {
                    return Boolean.FALSE;
                }
                double dDoubleValue = ((Number) obj).doubleValue();
                boolean z = false;
                if (list.get(0) == null || list.get(1) == null) {
                    return Boolean.FALSE;
                }
                double dDoubleValue2 = ((Number) list.get(0)).doubleValue();
                double dDoubleValue3 = ((Number) list.get(1)).doubleValue();
                if (dDoubleValue >= dDoubleValue2 && dDoubleValue <= dDoubleValue3) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            return Boolean.FALSE;
        }
    }

    public class s extends com.webengage.sdk.android.actions.rules.k.g {
        public s(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            if (obj == null && obj2 == null) {
                return Boolean.FALSE;
            }
            if (!(obj2 instanceof List)) {
                return com.webengage.sdk.android.actions.rules.h.b().getOperator("==").a(obj, obj2);
            }
            Iterator it = ((List) obj2).iterator();
            while (it.hasNext()) {
                if (((Boolean) com.webengage.sdk.android.actions.rules.h.b().getOperator("$we_in").a(obj, it.next())).booleanValue()) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        }
    }

    public class t extends com.webengage.sdk.android.actions.rules.k.g {
        public t(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            return Boolean.valueOf(!((Boolean) com.webengage.sdk.android.actions.rules.h.b().getOperator("$we_in").a(obj, obj2)).booleanValue());
        }
    }

    public class u extends com.webengage.sdk.android.actions.rules.k.g {
        public u(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return Boolean.FALSE;
            }
            if (!(obj instanceof List)) {
                return obj2 instanceof List ? Boolean.FALSE : com.webengage.sdk.android.actions.rules.h.b().getOperator("==").a(obj, obj2);
            }
            if (!(obj2 instanceof List)) {
                return com.webengage.sdk.android.actions.rules.h.b().getOperator("$we_in").a(obj2, obj);
            }
            Iterator it = ((List) obj2).iterator();
            boolean z = false;
            boolean z2 = false;
            while (true) {
                if (!it.hasNext()) {
                    z = z2;
                    break;
                }
                if (!((Boolean) com.webengage.sdk.android.actions.rules.h.b().getOperator("$we_contains_all").a(obj, it.next())).booleanValue()) {
                    break;
                }
                z2 = true;
            }
            return Boolean.valueOf(z);
        }
    }

    public class v extends com.webengage.sdk.android.actions.rules.k.g {
        public v(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return Boolean.FALSE;
            }
            boolean z = false;
            if (obj instanceof List) {
                if (!(obj2 instanceof List)) {
                    return com.webengage.sdk.android.actions.rules.h.b().getOperator("$we_in").a(obj2, obj);
                }
                Iterator it = ((List) obj2).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((Boolean) com.webengage.sdk.android.actions.rules.h.b().getOperator("$we_contains_any").a(obj, it.next())).booleanValue()) {
                        z = true;
                        break;
                    }
                }
                return Boolean.valueOf(z);
            }
            if (!(obj2 instanceof List)) {
                return com.webengage.sdk.android.actions.rules.h.b().getOperator("==").a(obj, obj2);
            }
            Iterator it2 = ((List) obj2).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (((Boolean) com.webengage.sdk.android.actions.rules.h.b().getOperator("$we_contains_any").a(obj, it2.next())).booleanValue()) {
                    z = true;
                    break;
                }
            }
            return Boolean.valueOf(z);
        }
    }

    public class w extends com.webengage.sdk.android.actions.rules.k.g {
        public w(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            return Boolean.valueOf(!((Boolean) com.webengage.sdk.android.actions.rules.h.b().getOperator("$we_contains_any").a(obj, obj2)).booleanValue());
        }
    }

    public class x extends com.webengage.sdk.android.actions.rules.k.e {
        public x(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.e
        public Object a(List<Object> list) {
            if (list.size() <= 1) {
                return Boolean.FALSE;
            }
            if (list.get(0) != null) {
                String string = list.get(0).toString();
                if (list.get(1) instanceof List) {
                    for (Object obj : (List) list.get(1)) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(string);
                        arrayList.add(obj);
                        if (((Boolean) com.webengage.sdk.android.actions.rules.h.b().getFunction("$we_matches").a(arrayList)).booleanValue()) {
                            return Boolean.TRUE;
                        }
                    }
                } else if (list.get(1) != null) {
                    return Boolean.valueOf(Pattern.compile(list.get(1).toString()).matcher(string).find());
                }
            }
            return Boolean.FALSE;
        }
    }

    public class y extends com.webengage.sdk.android.actions.rules.k.e {
        public y(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.e
        public Object a(List<Object> list) {
            Object objA = DataHolder.get().a((List<? extends Object>) list);
            return (objA == null || !(objA instanceof Date)) ? objA : Long.valueOf(((Date) objA).getTime());
        }
    }

    public i() {
        this.c = null;
        this.c = new LinkedHashMap();
        a();
    }

    private void a() {
        com.webengage.sdk.android.actions.rules.k.c.a().a(new k("->", -2147483647));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new r("$we_between", 100));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new s("$we_in", 100));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new t("$we_nin", 100));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new u("$we_contains_all", 100));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new v("$we_contains_any", 100));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new w("$we_exclude_all", 100));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new x("$we_matches"));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new y("$we_getData"));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new a("$we_escapeRegex"));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new b("$we_exists"));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new c("$we_default"));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new d("$we_event_criteria"));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new e("SUM"));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new f("AVG"));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new g("COUNT"));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new h("MIN"));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new C0106i("MAX"));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new j("$we_date"));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new l("$we_ms"));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new m("$we_now"));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new n("$we_boolean"));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new o("$we_ref_date"));
        com.webengage.sdk.android.actions.rules.k.c.a().a(new p("$we_getResolvedData"));
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public Object evaluateInfixRule(String str) {
        try {
            return new com.webengage.sdk.android.actions.rules.k.d(str).a();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public Object evaluatePostfixRule(List<String> list) {
        try {
            return new com.webengage.sdk.android.actions.rules.k.d(list).a();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0052 A[RETURN] */
    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean evaluateRule(java.lang.String r3, com.webengage.sdk.android.utils.WebEngageConstant.c r4) {
        /*
            r2 = this;
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            int[] r1 = com.webengage.sdk.android.actions.rules.i.q.a     // Catch: java.lang.Exception -> L43
            int r4 = r4.ordinal()     // Catch: java.lang.Exception -> L43
            r4 = r1[r4]     // Catch: java.lang.Exception -> L43
            r1 = 1
            if (r4 == r1) goto L32
            r1 = 2
            if (r4 == r1) goto L25
            r1 = 3
            if (r4 == r1) goto L14
            goto L4b
        L14:
            java.util.Map<java.lang.String, com.webengage.sdk.android.actions.rules.e> r4 = r2.c     // Catch: java.lang.Exception -> L43
            java.lang.Object r3 = r4.get(r3)     // Catch: java.lang.Exception -> L43
            com.webengage.sdk.android.actions.rules.e r3 = (com.webengage.sdk.android.actions.rules.e) r3     // Catch: java.lang.Exception -> L43
            com.webengage.sdk.android.actions.rules.k.d r3 = r3.a()     // Catch: java.lang.Exception -> L43
        L20:
            java.lang.Object r3 = r3.a()     // Catch: java.lang.Exception -> L43
            goto L3f
        L25:
            java.util.Map<java.lang.String, com.webengage.sdk.android.actions.rules.e> r4 = r2.c     // Catch: java.lang.Exception -> L43
            java.lang.Object r3 = r4.get(r3)     // Catch: java.lang.Exception -> L43
            com.webengage.sdk.android.actions.rules.e r3 = (com.webengage.sdk.android.actions.rules.e) r3     // Catch: java.lang.Exception -> L43
            com.webengage.sdk.android.actions.rules.k.d r3 = r3.c()     // Catch: java.lang.Exception -> L43
            goto L20
        L32:
            java.util.Map<java.lang.String, com.webengage.sdk.android.actions.rules.e> r4 = r2.c     // Catch: java.lang.Exception -> L43
            java.lang.Object r3 = r4.get(r3)     // Catch: java.lang.Exception -> L43
            com.webengage.sdk.android.actions.rules.e r3 = (com.webengage.sdk.android.actions.rules.e) r3     // Catch: java.lang.Exception -> L43
            com.webengage.sdk.android.actions.rules.k.d r3 = r3.d()     // Catch: java.lang.Exception -> L43
            goto L20
        L3f:
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.Exception -> L43
            r0 = r3
            goto L4b
        L43:
            r3 = move-exception
            java.lang.String r4 = "WebEngage"
            java.lang.String r1 = "Exception while evaluating rule for experiment by category"
            com.webengage.sdk.android.Logger.e(r4, r1, r3)
        L4b:
            if (r0 == 0) goto L52
            boolean r3 = r0.booleanValue()
            return r3
        L52:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.rules.i.evaluateRule(java.lang.String, com.webengage.sdk.android.utils.WebEngageConstant$c):boolean");
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public List<String> evaluateRulesByCategory(WebEngageConstant.c cVar) {
        ArrayList arrayList = new ArrayList();
        synchronized (a) {
            for (String str : this.b) {
                if (evaluateRule(str, cVar)) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public List<String> filterRenderingIds(List<String> list, WebEngageConstant.c cVar) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            synchronized (a) {
                for (String str : list) {
                    if (this.c.get(str).b().compareTo(cVar) <= 0) {
                        arrayList.add(str);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public List<com.webengage.sdk.android.actions.rules.d> getEventCriteriasForEvent(String str) {
        List<com.webengage.sdk.android.actions.rules.d> list;
        synchronized (a) {
            list = this.d.get(str);
        }
        return list;
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public com.webengage.sdk.android.actions.rules.k.e getFunction(String str) {
        return com.webengage.sdk.android.actions.rules.k.c.a().a(str);
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public com.webengage.sdk.android.actions.rules.k.g getOperator(String str) {
        return com.webengage.sdk.android.actions.rules.k.c.a().b(str);
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public void reset() {
        synchronized (a) {
            this.b.clear();
            if (this.c != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.c.keySet());
                this.b.addAll(arrayList);
            }
        }
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public void setCompetingIds(List<String> list) {
        synchronized (a) {
            this.b.clear();
            if (list != null) {
                this.b.addAll(list);
            }
        }
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public void setEventCriteriaMap(Map<String, List<com.webengage.sdk.android.actions.rules.d>> map) {
        synchronized (a) {
            this.d.clear();
            if (map != null) {
                this.d.putAll(map);
            }
        }
    }

    @Override // com.webengage.sdk.android.actions.rules.RuleExecutor
    public void setRuleMap(Map<String, com.webengage.sdk.android.actions.rules.e> map) {
        synchronized (a) {
            this.c.clear();
            this.b.clear();
            if (map != null) {
                this.c.putAll(map);
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(map.keySet());
                this.b.addAll(arrayList);
            }
        }
    }
}
