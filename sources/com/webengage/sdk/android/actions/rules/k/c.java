package com.webengage.sdk.android.actions.rules.k;

import androidx.webkit.ProxyConfig;
import defpackage.th3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static volatile c a;
    private final Map<String, com.webengage.sdk.android.actions.rules.k.g> b = new HashMap();
    private final Map<String, com.webengage.sdk.android.actions.rules.k.e> c = new HashMap();
    private final Map<String, com.webengage.sdk.android.actions.rules.k.h> d = new HashMap();
    private com.webengage.sdk.android.actions.rules.k.a e = new com.webengage.sdk.android.actions.rules.k.b();

    public class a extends com.webengage.sdk.android.actions.rules.k.g {
        public a(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            return Boolean.valueOf(!((Boolean) c.a().b("==").a(obj, obj2)).booleanValue());
        }
    }

    public class b extends com.webengage.sdk.android.actions.rules.k.g {
        public b(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            if (obj == null && obj2 == null) {
                return null;
            }
            if (obj == null) {
                if (obj2 instanceof String) {
                    return obj2.toString();
                }
                return null;
            }
            if (obj2 == null) {
                if (obj instanceof String) {
                    return obj.toString();
                }
                return null;
            }
            if ((obj instanceof Number) && (obj2 instanceof Number)) {
                return Double.valueOf(((Number) obj2).doubleValue() + ((Number) obj).doubleValue());
            }
            return obj.toString() + obj2.toString();
        }
    }

    /* JADX INFO: renamed from: com.webengage.sdk.android.actions.rules.k.c$c, reason: collision with other inner class name */
    public class C0107c extends com.webengage.sdk.android.actions.rules.k.g {
        public C0107c(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return null;
            }
            return Double.valueOf(((Number) obj).doubleValue() - ((Number) obj2).doubleValue());
        }
    }

    public class d extends com.webengage.sdk.android.actions.rules.k.g {
        public d(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return null;
            }
            return Double.valueOf(((Number) obj2).doubleValue() * ((Number) obj).doubleValue());
        }
    }

    public class e extends com.webengage.sdk.android.actions.rules.k.g {
        public e(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return null;
            }
            return Double.valueOf(((Number) obj).doubleValue() / ((Number) obj2).doubleValue());
        }
    }

    public class f extends com.webengage.sdk.android.actions.rules.k.g {
        public f(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return null;
            }
            return Double.valueOf(Math.pow(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()));
        }
    }

    public class g extends com.webengage.sdk.android.actions.rules.k.e {
        public g(String str) {
            super(str);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.e
        public Object a(List<Object> list) {
            return (list.size() == 0 || list.get(0) == null) ? Boolean.FALSE : Boolean.valueOf(!((Boolean) list.get(0)).booleanValue());
        }
    }

    public class h extends com.webengage.sdk.android.actions.rules.k.g {
        public h(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            ArrayList arrayList = new ArrayList();
            if (obj instanceof Collection) {
                arrayList.addAll((Collection) obj);
            } else {
                arrayList.add(obj);
            }
            if (obj2 instanceof Collection) {
                arrayList.addAll((Collection) obj2);
            } else {
                arrayList.add(obj2);
            }
            return arrayList;
        }
    }

    public class i extends com.webengage.sdk.android.actions.rules.k.g {
        public i(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return Boolean.FALSE;
            }
            return Boolean.valueOf(Double.compare(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()) >= 0);
        }
    }

    public class j extends com.webengage.sdk.android.actions.rules.k.g {
        public j(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return Boolean.FALSE;
            }
            return Boolean.valueOf(Double.compare(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()) <= 0);
        }
    }

    public class k extends com.webengage.sdk.android.actions.rules.k.g {
        public k(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return Boolean.FALSE;
            }
            return Boolean.valueOf(Double.compare(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()) > 0);
        }
    }

    public class l extends com.webengage.sdk.android.actions.rules.k.g {
        public l(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return Boolean.FALSE;
            }
            return Boolean.valueOf(Double.compare(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()) < 0);
        }
    }

    public class m extends com.webengage.sdk.android.actions.rules.k.g {
        public m(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return Boolean.FALSE;
            }
            if (obj.getClass().getSimpleName().equalsIgnoreCase(obj2.getClass().getSimpleName())) {
                return Boolean.valueOf(((Boolean) obj).booleanValue() && ((Boolean) obj2).booleanValue());
            }
            return Boolean.FALSE;
        }
    }

    public class n extends com.webengage.sdk.android.actions.rules.k.g {
        public n(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            if (obj == null || obj2 == null) {
                return Boolean.FALSE;
            }
            if (obj.getClass().getSimpleName().equalsIgnoreCase(obj2.getClass().getSimpleName())) {
                return Boolean.valueOf(((Boolean) obj).booleanValue() || ((Boolean) obj2).booleanValue());
            }
            return Boolean.FALSE;
        }
    }

    public class o extends com.webengage.sdk.android.actions.rules.k.g {
        public o(String str, int i) {
            super(str, i);
        }

        @Override // com.webengage.sdk.android.actions.rules.k.g
        public Object a(Object obj, Object obj2) {
            if (obj == null && obj2 == null) {
                return Boolean.TRUE;
            }
            if (obj == null || obj2 == null) {
                return Boolean.FALSE;
            }
            if ((obj instanceof Number) && (obj2 instanceof Number)) {
                return Boolean.valueOf(Double.compare(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()) == 0);
            }
            return !obj.getClass().getSimpleName().equals(obj2.getClass().getSimpleName()) ? Boolean.FALSE : Boolean.valueOf(obj.toString().equals(obj2.toString()));
        }
    }

    private c() {
        b();
    }

    public static c a() {
        if (a == null) {
            synchronized (c.class) {
                if (a == null) {
                    a = new c();
                }
            }
        }
        return a;
    }

    private void b() {
        a(new g("!"));
        a(new h(",", Integer.MIN_VALUE));
        a(new i(">=", 100));
        a(new j("<=", 100));
        a(new k(">", 100));
        a(new l("<", 100));
        a(new m("&&", 10));
        a(new n("||", 9));
        a(new o("==", 100));
        a(new a("!=", 100));
        a(new b("+", 101));
        a(new C0107c("-", 101));
        a(new d(ProxyConfig.MATCH_ALL_SCHEMES, 102));
        a(new e("/", 102));
        a(new f("^", 103));
    }

    public com.webengage.sdk.android.actions.rules.k.e a(String str) {
        com.webengage.sdk.android.actions.rules.k.e eVar;
        synchronized (this.c) {
            eVar = this.c.get(str);
        }
        return eVar;
    }

    public Object a(List<String> list, boolean z) {
        Object objA;
        if (list == null) {
            return null;
        }
        Stack stack = new Stack();
        for (String strG : list) {
            if (!strG.equalsIgnoreCase(" ") && !strG.isEmpty()) {
                if (f(strG)) {
                    objA = this.d.get(strG).a();
                } else if (d(strG)) {
                    Object objPop = stack.pop();
                    objA = this.b.get(strG).a(stack.pop(), objPop);
                } else if (c(strG)) {
                    Object objPop2 = stack.pop();
                    if (objPop2 instanceof List) {
                        objA = this.c.get(strG).a((List) objPop2);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(objPop2);
                        objA = this.c.get(strG).a(arrayList);
                    }
                } else {
                    com.webengage.sdk.android.actions.rules.k.a aVar = this.e;
                    if (z) {
                        strG = g(strG);
                    }
                    objA = aVar.a(strG);
                }
                stack.push(objA);
            }
        }
        return stack.pop();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x009a -> B:35:0x0079). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<java.lang.String> a(java.lang.String r7, boolean r8) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.rules.k.c.a(java.lang.String, boolean):java.util.List");
    }

    public void a(com.webengage.sdk.android.actions.rules.k.e eVar) {
        synchronized (this.c) {
            this.c.put(eVar.a(), eVar);
        }
    }

    public void a(com.webengage.sdk.android.actions.rules.k.g gVar) {
        synchronized (this.b) {
            this.b.put(gVar.a(), gVar);
        }
    }

    public boolean a(String str, String str2) {
        if (!d(str)) {
            return false;
        }
        if (!d(str2)) {
            return c(str2);
        }
        com.webengage.sdk.android.actions.rules.k.g gVar = this.b.get(str2);
        com.webengage.sdk.android.actions.rules.k.g gVar2 = this.b.get(str);
        return gVar.b() == gVar2.b() ? gVar2.c() : gVar2.b() < gVar.b();
    }

    public com.webengage.sdk.android.actions.rules.k.g b(String str) {
        com.webengage.sdk.android.actions.rules.k.g gVar;
        synchronized (this.b) {
            gVar = this.b.get(str);
        }
        return gVar;
    }

    public boolean c(String str) {
        boolean zContainsKey;
        synchronized (this.c) {
            zContainsKey = this.c.containsKey(str);
        }
        return zContainsKey;
    }

    public boolean d(String str) {
        boolean zContainsKey;
        synchronized (this.b) {
            zContainsKey = this.b.containsKey(str);
        }
        return zContainsKey;
    }

    public boolean e(String str) {
        return a().d(str) || a().c(str) || a().f(str) || str.equals("[") || str.equals("]") || str.equals("(") || str.equals(")");
    }

    public boolean f(String str) {
        boolean zContainsKey;
        synchronized (this.d) {
            zContainsKey = this.d.containsKey(str);
        }
        return zContainsKey;
    }

    public String g(String str) {
        String strA = "";
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '\\') {
                i2++;
            } else {
                i2 >>= 1;
                while (i2 != 0) {
                    strA = th3.a(strA, "\\");
                    i2--;
                }
                strA = strA + cCharAt;
            }
        }
        for (int i4 = i2 >> 1; i4 != 0; i4--) {
            strA = th3.a(strA, "\\");
        }
        return strA;
    }
}
