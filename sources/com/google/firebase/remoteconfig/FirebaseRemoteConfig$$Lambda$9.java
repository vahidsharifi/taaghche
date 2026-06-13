package com.google.firebase.remoteconfig;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.internal.ConfigContainer;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class FirebaseRemoteConfig$$Lambda$9 implements SuccessContinuation {
    private static final FirebaseRemoteConfig$$Lambda$9 instance = new FirebaseRemoteConfig$$Lambda$9();

    private FirebaseRemoteConfig$$Lambda$9() {
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        return FirebaseRemoteConfig.lambda$setDefaultsWithStringsMapAsync$7((ConfigContainer) obj);
    }
}
