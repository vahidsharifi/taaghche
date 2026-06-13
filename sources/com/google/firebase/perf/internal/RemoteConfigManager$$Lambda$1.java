package com.google.firebase.perf.internal;

import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class RemoteConfigManager$$Lambda$1 implements OnSuccessListener {
    private final RemoteConfigManager arg$1;

    private RemoteConfigManager$$Lambda$1(RemoteConfigManager remoteConfigManager) {
        this.arg$1 = remoteConfigManager;
    }

    public static OnSuccessListener lambdaFactory$(RemoteConfigManager remoteConfigManager) {
        return new RemoteConfigManager$$Lambda$1(remoteConfigManager);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        RemoteConfigManager remoteConfigManager = this.arg$1;
        remoteConfigManager.syncConfigValues(remoteConfigManager.firebaseRemoteConfig.getAll());
    }
}
