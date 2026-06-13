package com.google.protobuf;

import com.google.protobuf.x;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class a0 implements z {
    @Override // com.google.protobuf.z
    public final Object d(Object obj, Object obj2) {
        y yVarD = (y) obj;
        y yVar = (y) obj2;
        if (!yVar.isEmpty()) {
            if (!yVarD.a) {
                yVarD = yVarD.d();
            }
            yVarD.c();
            if (!yVar.isEmpty()) {
                yVarD.putAll(yVar);
            }
        }
        return yVarD;
    }

    @Override // com.google.protobuf.z
    public final Object e(Object obj) {
        ((y) obj).a = false;
        return obj;
    }

    @Override // com.google.protobuf.z
    public final x.a<?, ?> f(Object obj) {
        return ((x) obj).a;
    }

    @Override // com.google.protobuf.z
    public final Object g() {
        return y.b.d();
    }

    @Override // com.google.protobuf.z
    public final Map<?, ?> h(Object obj) {
        return (y) obj;
    }

    @Override // com.google.protobuf.z
    public final int i(int i, Object obj, Object obj2) {
        y yVar = (y) obj;
        x xVar = (x) obj2;
        int I = 0;
        if (!yVar.isEmpty()) {
            for (Map.Entry entry : yVar.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                xVar.getClass();
                int iG = CodedOutputStream.G(i);
                int iA = x.a(xVar.a, key, value);
                I += CodedOutputStream.I(iA) + iA + iG;
            }
        }
        return I;
    }

    @Override // com.google.protobuf.z
    public final boolean j(Object obj) {
        return !((y) obj).a;
    }

    @Override // com.google.protobuf.z
    public final Map<?, ?> k(Object obj) {
        return (y) obj;
    }
}
