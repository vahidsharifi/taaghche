package com.google.firebase.messaging;

import androidx.annotation.Keep;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.events.Subscriber;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.google.firebase.platforminfo.UserAgentPublisher;
import defpackage.eo3;
import defpackage.it0;
import defpackage.ko3;
import defpackage.mt;
import defpackage.no3;
import defpackage.nq0;
import defpackage.uo3;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@KeepForSdk
public class FirebaseMessagingRegistrar implements ComponentRegistrar {

    public static class DevNullTransport<T> implements ko3<T> {
        private DevNullTransport() {
        }

        @Override // defpackage.ko3
        public void schedule(it0<T> it0Var, uo3 uo3Var) {
            uo3Var.onSchedule(null);
        }

        @Override // defpackage.ko3
        public void send(it0<T> it0Var) {
        }
    }

    @VisibleForTesting
    public static class DevNullTransportFactory implements no3 {
        public <T> ko3<T> getTransport(String str, Class<T> cls, eo3<T, byte[]> eo3Var) {
            return new DevNullTransport();
        }

        @Override // defpackage.no3
        public <T> ko3<T> getTransport(String str, Class<T> cls, nq0 nq0Var, eo3<T, byte[]> eo3Var) {
            return new DevNullTransport();
        }
    }

    @VisibleForTesting
    public static no3 determineFactory(no3 no3Var) {
        if (no3Var != null) {
            mt.e.getClass();
            if (mt.d.contains(new nq0("json"))) {
                return no3Var;
            }
        }
        return new DevNullTransportFactory();
    }

    public static final /* synthetic */ FirebaseMessaging lambda$getComponents$0$FirebaseMessagingRegistrar(ComponentContainer componentContainer) {
        return new FirebaseMessaging((FirebaseApp) componentContainer.get(FirebaseApp.class), (FirebaseInstanceId) componentContainer.get(FirebaseInstanceId.class), componentContainer.getProvider(UserAgentPublisher.class), componentContainer.getProvider(HeartBeatInfo.class), (FirebaseInstallationsApi) componentContainer.get(FirebaseInstallationsApi.class), determineFactory((no3) componentContainer.get(no3.class)), (Subscriber) componentContainer.get(Subscriber.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<Component<?>> getComponents() {
        return Arrays.asList(Component.builder(FirebaseMessaging.class).add(Dependency.required(FirebaseApp.class)).add(Dependency.required(FirebaseInstanceId.class)).add(Dependency.optionalProvider(UserAgentPublisher.class)).add(Dependency.optionalProvider(HeartBeatInfo.class)).add(Dependency.optional(no3.class)).add(Dependency.required(FirebaseInstallationsApi.class)).add(Dependency.required(Subscriber.class)).factory(FirebaseMessagingRegistrar$$Lambda$0.$instance).alwaysEager().build(), LibraryVersionComponent.create("fire-fcm", BuildConfig.VERSION_NAME));
    }
}
