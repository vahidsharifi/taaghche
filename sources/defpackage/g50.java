package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
public class g50 extends fm1 {
    public static final int s(Iterable iterable, int i) {
        kb.f(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i;
    }
}
