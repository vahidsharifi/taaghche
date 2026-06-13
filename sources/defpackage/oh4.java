package defpackage;

import com.google.android.gms.internal.auth.zzeb;
import com.google.android.gms.internal.auth.zzep;
import com.google.android.gms.internal.auth.zzeq;
import com.google.android.gms.internal.auth.zzfq;
import com.google.android.gms.internal.auth.zzgq;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes2.dex */
public final class oh4 {
    public static final void a(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(' ');
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(da.t(zzeb.zzl((String) obj)));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzeb) {
            sb.append(": \"");
            sb.append(da.t((zzeb) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzeq) {
            sb.append(" {");
            c((zzeq) obj, sb, i + 2);
            sb.append("\n");
            while (i2 < i) {
                sb.append(' ');
                i2++;
            }
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj.toString());
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i4 = i + 2;
        a(sb, i4, "key", entry.getKey());
        a(sb, i4, "value", entry.getValue());
        sb.append("\n");
        while (i2 < i) {
            sb.append(' ');
            i2++;
        }
        sb.append("}");
    }

    public static final String b(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(cCharAt));
        }
        return sb.toString();
    }

    public static void c(zzfq zzfqVar, StringBuilder sb, int i) {
        boolean zEquals;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : zzfqVar.getClass().getDeclaredMethods()) {
            map2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                map.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String strSubstring = str.startsWith("get") ? str.substring(3) : str;
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List")) {
                String strValueOf = String.valueOf(strSubstring.substring(0, 1).toLowerCase());
                String strValueOf2 = String.valueOf(strSubstring.substring(1, strSubstring.length() - 4));
                String strConcat = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
                Method method2 = (Method) map.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    a(sb, i, b(strConcat), zzeq.b(method2, zzfqVar, new Object[0]));
                }
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map")) {
                String strValueOf3 = String.valueOf(strSubstring.substring(0, 1).toLowerCase());
                String strValueOf4 = String.valueOf(strSubstring.substring(1, strSubstring.length() - 3));
                String strConcat2 = strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3);
                Method method3 = (Method) map.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    a(sb, i, b(strConcat2), zzeq.b(method3, zzfqVar, new Object[0]));
                }
            }
            if (((Method) map2.get(strSubstring.length() != 0 ? "set".concat(strSubstring) : new String("set"))) != null) {
                if (strSubstring.endsWith("Bytes")) {
                    String strValueOf5 = String.valueOf(strSubstring.substring(0, strSubstring.length() - 5));
                    if (!map.containsKey(strValueOf5.length() != 0 ? "get".concat(strValueOf5) : new String("get"))) {
                    }
                }
                String strValueOf6 = String.valueOf(strSubstring.substring(0, 1).toLowerCase());
                String strValueOf7 = String.valueOf(strSubstring.substring(1));
                String strConcat3 = strValueOf7.length() != 0 ? strValueOf6.concat(strValueOf7) : new String(strValueOf6);
                Method method4 = (Method) map.get(strSubstring.length() != 0 ? "get".concat(strSubstring) : new String("get"));
                Method method5 = (Method) map.get(strSubstring.length() != 0 ? "has".concat(strSubstring) : new String("has"));
                if (method4 != null) {
                    Object objB = zzeq.b(method4, zzfqVar, new Object[0]);
                    if (method5 == null) {
                        if (objB instanceof Boolean) {
                            if (((Boolean) objB).booleanValue()) {
                                a(sb, i, b(strConcat3), objB);
                            }
                        } else if (objB instanceof Integer) {
                            if (((Integer) objB).intValue() != 0) {
                                a(sb, i, b(strConcat3), objB);
                            }
                        } else if (objB instanceof Float) {
                            if (((Float) objB).floatValue() != 0.0f) {
                                a(sb, i, b(strConcat3), objB);
                            }
                        } else if (!(objB instanceof Double)) {
                            if (objB instanceof String) {
                                zEquals = objB.equals("");
                            } else if (objB instanceof zzeb) {
                                zEquals = objB.equals(zzeb.zzb);
                            } else if (objB instanceof zzfq) {
                                if (objB != ((zzfq) objB).zzh()) {
                                    a(sb, i, b(strConcat3), objB);
                                }
                            } else if (!(objB instanceof Enum) || ((Enum) objB).ordinal() != 0) {
                                a(sb, i, b(strConcat3), objB);
                            }
                            if (!zEquals) {
                                a(sb, i, b(strConcat3), objB);
                            }
                        } else if (((Double) objB).doubleValue() != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                            a(sb, i, b(strConcat3), objB);
                        }
                    } else if (((Boolean) zzeq.b(method5, zzfqVar, new Object[0])).booleanValue()) {
                        a(sb, i, b(strConcat3), objB);
                    }
                }
            }
        }
        if (zzfqVar instanceof zzep) {
            throw null;
        }
        zzgq zzgqVar = ((zzeq) zzfqVar).zzc;
        if (zzgqVar != null) {
            for (int i2 = 0; i2 < zzgqVar.a; i2++) {
                a(sb, i, String.valueOf(zzgqVar.b[i2] >>> 3), zzgqVar.c[i2]);
            }
        }
    }
}
