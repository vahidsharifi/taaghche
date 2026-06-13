package com.google.firebase.remoteconfig;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class FirebaseRemoteConfig$$Lambda$5 implements SuccessContinuation {
    private static final FirebaseRemoteConfig$$Lambda$5 instance = new FirebaseRemoteConfig$$Lambda$5();

    private FirebaseRemoteConfig$$Lambda$5() {
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        return FirebaseRemoteConfig.lambda$fetch$3((ConfigFetchHandler.FetchResponse) obj);
    }
}
