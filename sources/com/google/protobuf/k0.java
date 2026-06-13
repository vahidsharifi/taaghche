package com.google.protobuf;

import com.google.protobuf.n;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class k0 extends l0<n.a<Object>, Object> {
    public k0(int i) {
        super(i);
    }

    @Override // com.google.protobuf.l0
    public final void g() {
        if (!this.d) {
            for (int i = 0; i < d(); i++) {
                Map.Entry<n.a<Object>, Object> entryC = c(i);
                if (entryC.getKey().g()) {
                    entryC.setValue(Collections.unmodifiableList((List) entryC.getValue()));
                }
            }
            for (Map.Entry<n.a<Object>, Object> entry : e()) {
                if (entry.getKey().g()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.g();
    }

    @Override // com.google.protobuf.l0, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return put((n.a) obj, obj2);
    }
}
