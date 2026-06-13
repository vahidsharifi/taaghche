package defpackage;

import butterknife.internal.ButterKnifeProcessor;
import butterknife.internal.ListenerClass;
import butterknife.internal.ListenerMethod;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class lu3 {
    public final Map<Integer, ku3> a = new LinkedHashMap();
    public final Map<c50, int[]> b = new LinkedHashMap();
    public final String c;
    public final String d;
    public final String e;
    public String f;

    public lu3(String str, String str2, String str3) {
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    public static void b(StringBuilder sb, String str) {
        if (ButterKnifeProcessor.VIEW_TYPE.equals(str)) {
            return;
        }
        sb.append('(');
        sb.append(str);
        sb.append(") ");
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.LinkedHashMap, java.util.Map<c50, int[]>] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, ku3>] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, ku3>] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.LinkedHashMap, java.util.Map<c50, int[]>] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.LinkedHashMap, java.util.Map, java.util.Map<butterknife.internal.ListenerClass, java.util.Map<butterknife.internal.ListenerMethod, yt1>>] */
    public final String a() {
        String str;
        Iterator it;
        Iterator it2;
        Iterator it3;
        List listAsList;
        Iterator it4;
        StringBuilder sbE = v1.e("// Generated code from Butter Knife. Do not modify!\n", "package ");
        i0.d(sbE, this.c, ";\n\n", "import android.view.View;\n", "import butterknife.ButterKnife.Finder;\n\n");
        sbE.append("public class ");
        i0.c(sbE, this.d, " {\n", "  public static void inject(Finder finder, final ");
        sbE.append(this.e);
        sbE.append(" target, Object source) {\n");
        if (this.f != null) {
            sbE.append("    ");
            sbE.append(this.f);
            sbE.append(".inject(finder, target, source);\n\n");
        }
        sbE.append("    View view;\n");
        Iterator it5 = this.a.values().iterator();
        while (true) {
            int i = 0;
            boolean z = true;
            if (!it5.hasNext()) {
                for (Map.Entry entry : this.b.entrySet()) {
                    c50 c50Var = (c50) entry.getKey();
                    int[] iArr = (int[]) entry.getValue();
                    sbE.append("    target.");
                    sbE.append(c50Var.a);
                    sbE.append(" = ");
                    int iB = t6.b(c50Var.c);
                    if (iB == 0) {
                        sbE.append("Finder.arrayOf(");
                    } else {
                        if (iB != 1) {
                            StringBuilder sbA = p12.a("Unknown kind: ");
                            sbA.append(s6.f(c50Var.c));
                            throw new IllegalStateException(sbA.toString());
                        }
                        sbE.append("Finder.listOf(");
                    }
                    for (int i2 = 0; i2 < iArr.length; i2++) {
                        if (i2 > 0) {
                            sbE.append(',');
                        }
                        sbE.append("\n        ");
                        b(sbE, c50Var.b);
                        if (c50Var.d) {
                            sbE.append("finder.findRequiredView(source, ");
                            sbE.append(iArr[i2]);
                            sbE.append(", \"");
                            sbE.append(c50Var.a);
                            sbE.append("\")");
                        } else {
                            sbE.append("finder.findOptionalView(source, ");
                            sbE.append(iArr[i2]);
                            sbE.append(")");
                        }
                    }
                    sbE.append("\n    );");
                }
                s31.b(sbE, "  }\n", '\n', "  public static void reset(");
                sbE.append(this.e);
                sbE.append(" target) {\n");
                if (this.f != null) {
                    sbE.append("    ");
                    sbE.append(this.f);
                    sbE.append(".reset(target);\n\n");
                }
                Iterator it6 = this.a.values().iterator();
                while (it6.hasNext()) {
                    for (wt3 wt3Var : ((ku3) it6.next()).b) {
                        sbE.append("    target.");
                        sbE.append(wt3Var.a);
                        sbE.append(" = null;\n");
                    }
                }
                for (c50 c50Var2 : this.b.keySet()) {
                    sbE.append("    target.");
                    sbE.append(c50Var2.a);
                    sbE.append(" = null;\n");
                }
                return h0.a(sbE, "  }\n", "}\n");
            }
            ku3 ku3Var = (ku3) it5.next();
            sbE.append("    view = ");
            ArrayList arrayList = (ArrayList) ku3Var.a();
            if (arrayList.isEmpty()) {
                sbE.append("finder.findOptionalView(source, ");
                sbE.append(ku3Var.a);
                sbE.append(");\n");
            } else {
                sbE.append("finder.findRequiredView(source, ");
                sbE.append(ku3Var.a);
                sbE.append(", \"");
                int size = arrayList.size();
                if (size == 1) {
                    sbE.append(((ol) arrayList.get(0)).getDescription());
                } else if (size != 2) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ol olVar = (ol) arrayList.get(i3);
                        if (i3 != 0) {
                            sbE.append(", ");
                        }
                        if (i3 == size2 - 1) {
                            sbE.append("and ");
                        }
                        sbE.append(olVar.getDescription());
                    }
                } else {
                    sbE.append(((ol) arrayList.get(0)).getDescription());
                    sbE.append(" and ");
                    sbE.append(((ol) arrayList.get(1)).getDescription());
                }
                sbE.append("\");\n");
            }
            Set<wt3> set = ku3Var.b;
            if (!set.isEmpty()) {
                for (wt3 wt3Var2 : set) {
                    sbE.append("    target.");
                    sbE.append(wt3Var2.a);
                    sbE.append(" = ");
                    b(sbE, wt3Var2.b);
                    sbE.append("view;\n");
                }
            }
            ?? r5 = ku3Var.c;
            if (r5.isEmpty()) {
                it = it5;
            } else {
                boolean zIsEmpty = ((ArrayList) ku3Var.a()).isEmpty();
                if (zIsEmpty) {
                    sbE.append("    if (view != null) {\n");
                    str = "  ";
                } else {
                    str = "";
                }
                Iterator it7 = r5.entrySet().iterator();
                while (it7.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it7.next();
                    ListenerClass listenerClass = (ListenerClass) entry2.getKey();
                    Map map = (Map) entry2.getValue();
                    boolean zEquals = ButterKnifeProcessor.VIEW_TYPE.equals(listenerClass.targetType()) ^ z;
                    sbE.append(str);
                    sbE.append("    ");
                    if (zEquals) {
                        sbE.append("((");
                        sbE.append(listenerClass.targetType());
                        if (listenerClass.genericArguments() > 0) {
                            sbE.append('<');
                            for (int i4 = 0; i4 < listenerClass.genericArguments(); i4++) {
                                if (i4 > 0) {
                                    sbE.append(", ");
                                }
                                sbE.append('?');
                            }
                            sbE.append('>');
                        }
                        sbE.append(") ");
                    }
                    sbE.append(Promotion.ACTION_VIEW);
                    if (zEquals) {
                        sbE.append(')');
                    }
                    sbE.append('.');
                    sbE.append(listenerClass.setter());
                    sbE.append("(\n");
                    sbE.append(str);
                    sbE.append("      new ");
                    sbE.append(listenerClass.type());
                    sbE.append("() {\n");
                    if (listenerClass.method().length == z) {
                        listAsList = Arrays.asList(listenerClass.method());
                        it2 = it5;
                        it3 = it7;
                    } else {
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            Class<? extends Enum<?>> clsCallbacks = listenerClass.callbacks();
                            Enum[] enumArr = (Enum[]) clsCallbacks.getEnumConstants();
                            int length = enumArr.length;
                            while (i < length) {
                                Enum r16 = enumArr[i];
                                Iterator it8 = it5;
                                Iterator it9 = it7;
                                ListenerMethod listenerMethod = (ListenerMethod) clsCallbacks.getField(r16.name()).getAnnotation(ListenerMethod.class);
                                if (listenerMethod == null) {
                                    throw new IllegalStateException(String.format("@%s's %s.%s missing @%s annotation.", clsCallbacks.getEnclosingClass().getSimpleName(), clsCallbacks.getSimpleName(), r16.name(), "ListenerMethod"));
                                }
                                arrayList2.add(listenerMethod);
                                i++;
                                it5 = it8;
                                it7 = it9;
                            }
                            it2 = it5;
                            it3 = it7;
                            listAsList = arrayList2;
                        } catch (NoSuchFieldException e) {
                            throw new AssertionError(e);
                        }
                    }
                    Iterator it10 = listAsList.iterator();
                    while (it10.hasNext()) {
                        ListenerMethod listenerMethod2 = (ListenerMethod) it10.next();
                        sbE.append(str);
                        sbE.append("        @Override public ");
                        sbE.append(listenerMethod2.returnType());
                        sbE.append(' ');
                        sbE.append(listenerMethod2.name());
                        sbE.append("(\n");
                        String[] strArrParameters = listenerMethod2.parameters();
                        int length2 = strArrParameters.length;
                        for (int i5 = 0; i5 < length2; i5++) {
                            sbE.append(str);
                            sbE.append("          ");
                            sbE.append(strArrParameters[i5]);
                            sbE.append(" p");
                            sbE.append(i5);
                            if (i5 < length2 - 1) {
                                sbE.append(',');
                            }
                            sbE.append('\n');
                        }
                        i0.d(sbE, str, "        ) {\n", str, "          ");
                        boolean z2 = !"void".equals(listenerMethod2.returnType());
                        if (z2) {
                            sbE.append("return ");
                        }
                        if (map.containsKey(listenerMethod2)) {
                            yt1 yt1Var = (yt1) map.get(listenerMethod2);
                            sbE.append("target.");
                            sbE.append(yt1Var.a);
                            sbE.append('(');
                            List<se2> list = yt1Var.b;
                            String[] strArrParameters2 = listenerMethod2.parameters();
                            int size3 = list.size();
                            int i6 = 0;
                            while (i6 < size3) {
                                se2 se2Var = list.get(i6);
                                int i7 = se2Var.a;
                                Iterator it11 = it10;
                                String str2 = strArrParameters2[i7];
                                String str3 = se2Var.b;
                                if (!str2.equals(str3)) {
                                    sbE.append('(');
                                    sbE.append(str3);
                                    sbE.append(") ");
                                }
                                sbE.append('p');
                                sbE.append(i7);
                                if (i6 < size3 - 1) {
                                    sbE.append(", ");
                                }
                                i6++;
                                it10 = it11;
                            }
                            it4 = it10;
                            sbE.append(");");
                        } else {
                            it4 = it10;
                            if (z2) {
                                sbE.append(listenerMethod2.defaultReturn());
                                sbE.append(';');
                            }
                        }
                        sbE.append('\n');
                        sbE.append(str);
                        sbE.append("        }\n");
                        it10 = it4;
                    }
                    sbE.append(str);
                    sbE.append("      });\n");
                    i = 0;
                    z = true;
                    it5 = it2;
                    it7 = it3;
                }
                it = it5;
                if (zIsEmpty) {
                    sbE.append("    }\n");
                }
            }
            it5 = it;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, ku3>] */
    public final ku3 c(int i) {
        ku3 ku3Var = (ku3) this.a.get(Integer.valueOf(i));
        if (ku3Var != null) {
            return ku3Var;
        }
        ku3 ku3Var2 = new ku3(i);
        this.a.put(Integer.valueOf(i), ku3Var2);
        return ku3Var2;
    }
}
