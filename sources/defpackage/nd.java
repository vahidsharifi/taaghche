package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class nd extends da {
    public static final List u(Object[] objArr) {
        List listAsList = Arrays.asList(objArr);
        kb.e(listAsList, "asList(this)");
        return listAsList;
    }

    public static final Object[] v(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        kb.f(objArr, "<this>");
        kb.f(objArr2, "destination");
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
        return objArr2;
    }

    public static /* synthetic */ Object[] w(Object[] objArr, Object[] objArr2, int i, int i2, int i3, int i4) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = objArr.length;
        }
        v(objArr, objArr2, i, i2, i3);
        return objArr2;
    }

    public static final void x(Object[] objArr, int i, int i2) {
        kb.f(objArr, "<this>");
        Arrays.fill(objArr, i, i2, (Object) null);
    }

    public static final <T> int y(T[] tArr) {
        kb.f(tArr, "<this>");
        return tArr.length - 1;
    }

    public static final <T> List<T> z(T[] tArr) {
        int length = tArr.length;
        return length != 0 ? length != 1 ? new ArrayList(new fd(tArr, false)) : fm1.l(tArr[0]) : bq0.a;
    }
}
