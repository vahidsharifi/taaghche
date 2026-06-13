package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class a02 extends do3<Map.Entry<Object, Object>, Object> {
    public a02(Iterator it) {
        super(it);
    }

    @Override // defpackage.do3
    public final Object a(Map.Entry<Object, Object> entry) {
        return entry.getValue();
    }
}
