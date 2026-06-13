package defpackage;

import io.adtrace.sdk.Constants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class c40 implements un1<Object>, b40 {
    public static final Map<Class<? extends n41<?>>, Integer> b;
    public static final Map<String, String> c;
    public final Class<?> a;

    static {
        int i = 0;
        List listM = fm1.m(w31.class, y31.class, m41.class, o41.class, p41.class, q41.class, r41.class, s41.class, t41.class, u41.class, x31.class, z31.class, a41.class, b41.class, c41.class, d41.class, e41.class, f41.class, g41.class, h41.class, j41.class, k41.class, l41.class);
        ArrayList arrayList = new ArrayList(g50.s(listM, 10));
        for (Object obj : listM) {
            int i2 = i + 1;
            if (i < 0) {
                fm1.q();
                throw null;
            }
            arrayList.add(new qe2((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = b02.o(arrayList);
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put(Constants.LONG, "kotlin.Long");
        map.put("double", "kotlin.Double");
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        kb.e(collectionValues, "primitiveFqNames.values");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            kb.e(str, "kotlinName");
            sb.append(eg3.L(str));
            sb.append("CompanionObject");
            map3.put(sb.toString(), str + ".Companion");
        }
        for (Map.Entry<Class<? extends n41<?>>, Integer> entry : b.entrySet()) {
            Class<? extends n41<?>> key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            map3.put(key.getName(), "n41" + iIntValue);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ug1.b(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), eg3.L((String) entry2.getValue()));
        }
        c = linkedHashMap;
    }

    public c40(Class<?> cls) {
        kb.f(cls, "jClass");
        this.a = cls;
    }

    @Override // defpackage.b40
    public final Class<?> a() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.LinkedHashMap, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.LinkedHashMap, java.util.Map<java.lang.String, java.lang.String>] */
    public final String b() {
        String str;
        Class<?> cls = this.a;
        kb.f(cls, "jClass");
        String strA = null;
        if (!cls.isAnonymousClass()) {
            if (cls.isLocalClass()) {
                String simpleName = cls.getSimpleName();
                Method enclosingMethod = cls.getEnclosingMethod();
                if (enclosingMethod != null) {
                    return eg3.K(simpleName, enclosingMethod.getName() + '$');
                }
                Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
                if (enclosingConstructor != null) {
                    return eg3.K(simpleName, enclosingConstructor.getName() + '$');
                }
                int iC = eg3.C(simpleName, '$', 0, 6);
                if (iC == -1) {
                    return simpleName;
                }
                String strSubstring = simpleName.substring(iC + 1, simpleName.length());
                kb.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                return strSubstring;
            }
            if (!cls.isArray()) {
                String str2 = (String) c.get(cls.getName());
                return str2 == null ? cls.getSimpleName() : str2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) c.get(componentType.getName())) != null) {
                strA = th3.a(str, "Array");
            }
            if (strA == null) {
                return "Array";
            }
        }
        return strA;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c40) && kb.a(y53.f(this), y53.f((un1) obj));
    }

    public final int hashCode() {
        return y53.f(this).hashCode();
    }

    public final String toString() {
        return this.a.toString() + " (Kotlin reflection is not available)";
    }
}
