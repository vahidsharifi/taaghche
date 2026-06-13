package com.google.protobuf;

import defpackage.jt;
import defpackage.v22;

/* JADX INFO: loaded from: classes2.dex */
public interface b0 extends v22 {

    public interface a extends v22, Cloneable {
        b0 build();

        b0 buildPartial();

        a mergeFrom(b0 b0Var);
    }

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    jt toByteString();

    void writeTo(CodedOutputStream codedOutputStream);
}
