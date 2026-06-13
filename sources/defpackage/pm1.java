package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class pm1 {
    public final List<String> a;
    public final Map<String, z30> b;

    public pm1(List list, Map map) {
        this.a = list;
        this.b = Collections.unmodifiableMap(map);
    }
}
