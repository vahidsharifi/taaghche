package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public class aj3 extends gj3 {
    public final LinkedHashMap<String, String> c;
    public final List<jk> d;
    public List<jk> e;
    public Map<String, String> f;
    public transient boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public final boolean m;

    public aj3(String str, boolean z) {
        super(str);
        this.c = new LinkedHashMap<>();
        this.d = new ArrayList();
        this.j = false;
        this.k = true;
        this.m = z;
    }

    @Override // defpackage.gj3
    public final void b(String str, String str2) {
        if (str != null) {
            String strTrim = str.trim();
            if (!this.i && this.j) {
                strTrim = strTrim.toLowerCase();
            }
            if (str2 == null) {
                str2 = "";
            }
            if (this.k) {
                str2 = str2.trim().replaceAll("\\p{Cntrl}", " ");
            }
            if (strTrim.length() == 0 || this.c.containsKey(strTrim)) {
                return;
            }
            this.c.put(strTrim, str2);
        }
    }

    @Override // defpackage.gj3
    public final String c() {
        if (this.i) {
            return this.b;
        }
        String str = this.b;
        if (str == null) {
            return null;
        }
        return str.toLowerCase();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void d(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof List) {
            e((List) obj);
            return;
        }
        if (obj instanceof wl2) {
            List<jk> list = this.d;
            wl2 wl2Var = (wl2) obj;
            jk jkVar = wl2Var.n;
            if (jkVar == null) {
                jkVar = wl2Var.o;
            }
            list.add(jkVar);
            return;
        }
        if (!(obj instanceof jk)) {
            StringBuilder sbA = p12.a("Attempted to add invalid child object to TagNode; class=");
            sbA.append(obj.getClass());
            throw new RuntimeException(sbA.toString());
        }
        this.d.add((jk) obj);
        if (obj instanceof aj3) {
            ((aj3) obj).a = this;
        }
    }

    public final void e(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                d(it.next());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map<java.lang.String, java.lang.String>, java.util.TreeMap] */
    public final void f(String str, String str2) {
        if (this.f == null) {
            this.f = new TreeMap();
        }
        this.f.put(str, str2);
    }

    public final String g(String str) {
        return (String) ((LinkedHashMap) i()).get(str.toLowerCase());
    }

    public final Map<String, String> h() {
        return new LinkedHashMap(this.c);
    }

    public final Map<String, String> i() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, String>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            if (!linkedHashMap.containsKey(key.toLowerCase())) {
                linkedHashMap.put(key.toLowerCase(), this.c.get(key));
            }
        }
        return linkedHashMap;
    }

    public final boolean j(String str) {
        Iterator<String> it = this.c.keySet().iterator();
        while (it.hasNext()) {
            if (it.next().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<jk>] */
    public final boolean k() {
        if (this.l) {
            return true;
        }
        for (Object obj : this.d) {
            if (obj instanceof aj3) {
                if (!((aj3) obj).l) {
                    return false;
                }
            } else {
                if (!(obj instanceof t90)) {
                    boolean z = obj instanceof t50;
                    return false;
                }
                if (!((t90) obj).c) {
                    return false;
                }
            }
        }
        return true;
    }

    public final aj3 l() {
        aj3 aj3Var = new aj3(this.b, true);
        aj3Var.c.putAll(this.c);
        return aj3Var;
    }

    public final void m(String str) {
        if ("".equals(str.trim())) {
            return;
        }
        this.c.remove(str.toLowerCase());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<jk>] */
    public final boolean n(Object obj) {
        return this.d.remove(obj);
    }

    public boolean o() {
        aj3 aj3Var = this.a;
        if (aj3Var != null) {
            return aj3Var.n(this);
        }
        return false;
    }

    public final void p(Map<String, String> map) {
        this.c.clear();
        this.c.putAll(map);
    }

    public final void q(Map<String, String> map) {
        if (this.j) {
            p(map);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            if (Thread.currentThread().isInterrupted()) {
                return;
            }
            String str = map.get(key);
            if (!this.j) {
                String str2 = key;
                for (String str3 : this.c.keySet()) {
                    if (str3.equalsIgnoreCase(key)) {
                        str2 = str3;
                    }
                }
                key = str2;
            }
            if (!linkedHashMap.containsKey(key)) {
                linkedHashMap.put(key, str);
            }
        }
        p(linkedHashMap);
    }
}
