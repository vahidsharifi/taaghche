package defpackage;

import defpackage.qa0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class z03<T> extends z90 implements vz0<T> {
    public final vz0<T> a;
    public final qa0 b;
    public final int c;
    public qa0 d;
    public x90<? super jq3> e;

    public static final class a extends fp1 implements m41<Integer, qa0.a, Integer> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Integer mo4invoke(Integer num, qa0.a aVar) {
            return Integer.valueOf(num.intValue() + 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public z03(vz0<? super T> vz0Var, qa0 qa0Var) {
        super(p92.a, yp0.a);
        this.a = vz0Var;
        this.b = qa0Var;
        this.c = ((Number) qa0Var.fold(0, a.a)).intValue();
    }

    @Override // defpackage.vz0
    public final Object emit(T t, x90<? super jq3> x90Var) {
        try {
            Object objX = x(x90Var, t);
            return objX == ya0.COROUTINE_SUSPENDED ? objX : jq3.a;
        } catch (Throwable th) {
            this.d = new kn0(th, x90Var.getContext());
            throw th;
        }
    }

    @Override // defpackage.zi, defpackage.za0
    public final za0 getCallerFrame() {
        x90<? super jq3> x90Var = this.e;
        if (x90Var instanceof za0) {
            return (za0) x90Var;
        }
        return null;
    }

    @Override // defpackage.z90, defpackage.x90
    public final qa0 getContext() {
        qa0 qa0Var = this.d;
        return qa0Var == null ? yp0.a : qa0Var;
    }

    @Override // defpackage.zi
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) {
        Throwable thA = ay2.a(obj);
        if (thA != null) {
            this.d = new kn0(thA, getContext());
        }
        x90<? super jq3> x90Var = this.e;
        if (x90Var != null) {
            x90Var.resumeWith(obj);
        }
        return ya0.COROUTINE_SUSPENDED;
    }

    @Override // defpackage.z90, defpackage.zi
    public final void releaseIntercepted() {
        super.releaseIntercepted();
    }

    public final Object x(x90<? super jq3> x90Var, T t) throws IOException {
        Comparable comparable;
        qa0 context = x90Var.getContext();
        l.e(context);
        qa0 qa0Var = this.d;
        if (qa0Var != context) {
            if (qa0Var instanceof kn0) {
                StringBuilder sbA = p12.a("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception ");
                sbA.append(((kn0) qa0Var).a);
                sbA.append(", but then emission attempt of value '");
                sbA.append(t);
                sbA.append("' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ");
                String string = sbA.toString();
                kb.f(string, "<this>");
                List<String> listE = eg3.E(string);
                ArrayList<String> arrayList = new ArrayList();
                for (T t2 : listE) {
                    if (!bg3.u((String) t2)) {
                        arrayList.add(t2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(g50.s(arrayList, 10));
                for (String str : arrayList) {
                    int length = str.length();
                    int length2 = 0;
                    while (true) {
                        if (length2 >= length) {
                            length2 = -1;
                            break;
                        }
                        if (!ky0.k(str.charAt(length2))) {
                            break;
                        }
                        length2++;
                    }
                    if (length2 == -1) {
                        length2 = str.length();
                    }
                    arrayList2.add(Integer.valueOf(length2));
                }
                Iterator it = arrayList2.iterator();
                if (it.hasNext()) {
                    comparable = (Comparable) it.next();
                    while (it.hasNext()) {
                        Comparable comparable2 = (Comparable) it.next();
                        if (comparable.compareTo(comparable2) > 0) {
                            comparable = comparable2;
                        }
                    }
                } else {
                    comparable = null;
                }
                Integer num = (Integer) comparable;
                int iIntValue = num != null ? num.intValue() : 0;
                int size = (listE.size() * 0) + string.length();
                y31 y31VarS = xf3.s();
                int iJ = fm1.j(listE);
                ArrayList arrayList3 = new ArrayList();
                int i = 0;
                for (T t3 : listE) {
                    int i2 = i + 1;
                    if (i < 0) {
                        fm1.q();
                        throw null;
                    }
                    String str2 = (String) t3;
                    if ((i == 0 || i == iJ) && bg3.u(str2)) {
                        str2 = null;
                    } else {
                        kb.f(str2, "<this>");
                        if (!(iIntValue >= 0)) {
                            throw new IllegalArgumentException(it1.a("Requested character count ", iIntValue, " is less than zero.").toString());
                        }
                        int length3 = str2.length();
                        if (iIntValue <= length3) {
                            length3 = iIntValue;
                        }
                        String strSubstring = str2.substring(length3);
                        kb.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                        String str3 = (String) y31VarS.invoke(strSubstring);
                        if (str3 != null) {
                            str2 = str3;
                        }
                    }
                    if (str2 != null) {
                        arrayList3.add(str2);
                    }
                    i = i2;
                }
                StringBuilder sb = new StringBuilder(size);
                j50.x(arrayList3, sb);
                String string2 = sb.toString();
                kb.e(string2, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
                throw new IllegalStateException(string2.toString());
            }
            if (((Number) context.fold(0, new b13(this))).intValue() != this.c) {
                StringBuilder sbA2 = p12.a("Flow invariant is violated:\n\t\tFlow was collected in ");
                sbA2.append(this.b);
                sbA2.append(",\n\t\tbut emission happened in ");
                sbA2.append(context);
                sbA2.append(".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead");
                throw new IllegalStateException(sbA2.toString().toString());
            }
            this.d = context;
        }
        this.e = x90Var;
        Object objInvoke = a13.a.invoke(this.a, t, this);
        if (!kb.a(objInvoke, ya0.COROUTINE_SUSPENDED)) {
            this.e = null;
        }
        return objInvoke;
    }
}
