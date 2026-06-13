package com.yandex.metrica.impl.ob;

import com.yandex.metrica.plugins.StackTraceItem;
import defpackage.g50;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.q7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0646q7 {
    public static final C0621p7 a(Throwable th, C0347e7 c0347e7, List<StackTraceElement> list, String str, Boolean bool) {
        ArrayList arrayList = null;
        C0571n7 c0571n7A = th != null ? C0596o7.a(th) : null;
        if (list != null) {
            arrayList = new ArrayList(g50.s(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C0521l7((StackTraceElement) it.next()));
            }
        }
        return new C0621p7(c0571n7A, c0347e7, arrayList, null, null, null, str, bool);
    }

    public static final C0621p7 a(String str, String str2, List<? extends StackTraceItem> list, String str3, String str4, Map<String, String> map, String str5, Boolean bool) {
        ArrayList arrayList;
        if (list != null) {
            arrayList = new ArrayList(g50.s(list, 10));
            for (StackTraceItem stackTraceItem : list) {
                arrayList.add(new C0521l7(stackTraceItem.getClassName(), stackTraceItem.getFileName(), stackTraceItem.getLine(), stackTraceItem.getColumn(), stackTraceItem.getMethodName(), null));
            }
        } else {
            arrayList = null;
        }
        return new C0621p7(new C0571n7(str, str2, arrayList, null, null), null, null, str3, str4, map, str5, bool);
    }
}
