package com.google.firebase.perf.v1;

import com.google.protobuf.b0;
import defpackage.jt;
import defpackage.v22;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface ApplicationInfoOrBuilder extends v22 {
    boolean containsCustomAttributes(String str);

    AndroidApplicationInfo getAndroidAppInfo();

    String getAppInstanceId();

    jt getAppInstanceIdBytes();

    ApplicationProcessState getApplicationProcessState();

    @Deprecated
    Map<String, String> getCustomAttributes();

    int getCustomAttributesCount();

    Map<String, String> getCustomAttributesMap();

    String getCustomAttributesOrDefault(String str, String str2);

    String getCustomAttributesOrThrow(String str);

    @Override // defpackage.v22
    /* synthetic */ b0 getDefaultInstanceForType();

    String getGoogleAppId();

    jt getGoogleAppIdBytes();

    IosApplicationInfo getIosAppInfo();

    WebApplicationInfo getWebAppInfo();

    boolean hasAndroidAppInfo();

    boolean hasAppInstanceId();

    boolean hasApplicationProcessState();

    boolean hasGoogleAppId();

    boolean hasIosAppInfo();

    boolean hasWebAppInfo();

    @Override // defpackage.v22
    /* synthetic */ boolean isInitialized();
}
