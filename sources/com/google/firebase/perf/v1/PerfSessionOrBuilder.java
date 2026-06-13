package com.google.firebase.perf.v1;

import com.google.protobuf.b0;
import defpackage.jt;
import defpackage.v22;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface PerfSessionOrBuilder extends v22 {
    @Override // defpackage.v22
    /* synthetic */ b0 getDefaultInstanceForType();

    String getSessionId();

    jt getSessionIdBytes();

    SessionVerbosity getSessionVerbosity(int i);

    int getSessionVerbosityCount();

    List<SessionVerbosity> getSessionVerbosityList();

    boolean hasSessionId();

    @Override // defpackage.v22
    /* synthetic */ boolean isInitialized();
}
