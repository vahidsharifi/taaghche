package com.google.protobuf;

import defpackage.xw3;

/* JADX INFO: loaded from: classes2.dex */
public final class x<K, V> {
    public final a<K, V> a;
    public final K b = "";
    public final V c;

    public static class a<K, V> {
        public final xw3 a;
        public final K b = "";
        public final xw3 c;
        public final V d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(xw3 xw3Var, xw3 xw3Var2, Object obj) {
            this.a = xw3Var;
            this.c = xw3Var2;
            this.d = obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x(xw3 xw3Var, xw3 xw3Var2, Object obj) {
        this.a = new a<>(xw3Var, xw3Var2, obj);
        this.c = obj;
    }

    public static <K, V> int a(a<K, V> aVar, K k, V v) {
        return n.d(aVar.c, 2, v) + n.d(aVar.a, 1, k);
    }

    public static <K, V> void b(CodedOutputStream codedOutputStream, a<K, V> aVar, K k, V v) {
        n.q(codedOutputStream, aVar.a, 1, k);
        n.q(codedOutputStream, aVar.c, 2, v);
    }
}
