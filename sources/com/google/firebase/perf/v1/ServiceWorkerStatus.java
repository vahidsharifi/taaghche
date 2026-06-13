package com.google.firebase.perf.v1;

import com.google.protobuf.r;

/* JADX INFO: loaded from: classes2.dex */
public enum ServiceWorkerStatus implements r.c {
    SERVICE_WORKER_STATUS_UNKNOWN(0),
    UNSUPPORTED(1),
    CONTROLLED(2),
    UNCONTROLLED(3);

    public static final int CONTROLLED_VALUE = 2;
    public static final int SERVICE_WORKER_STATUS_UNKNOWN_VALUE = 0;
    public static final int UNCONTROLLED_VALUE = 3;
    public static final int UNSUPPORTED_VALUE = 1;
    private static final r.d<ServiceWorkerStatus> internalValueMap = new r.d<ServiceWorkerStatus>() { // from class: com.google.firebase.perf.v1.ServiceWorkerStatus.1
        @Override // com.google.protobuf.r.d
        public ServiceWorkerStatus findValueByNumber(int i) {
            return ServiceWorkerStatus.forNumber(i);
        }
    };
    private final int value;

    public static final class ServiceWorkerStatusVerifier implements r.e {
        public static final r.e INSTANCE = new ServiceWorkerStatusVerifier();

        private ServiceWorkerStatusVerifier() {
        }

        @Override // com.google.protobuf.r.e
        public boolean isInRange(int i) {
            return ServiceWorkerStatus.forNumber(i) != null;
        }
    }

    ServiceWorkerStatus(int i) {
        this.value = i;
    }

    public static ServiceWorkerStatus forNumber(int i) {
        if (i == 0) {
            return SERVICE_WORKER_STATUS_UNKNOWN;
        }
        if (i == 1) {
            return UNSUPPORTED;
        }
        if (i == 2) {
            return CONTROLLED;
        }
        if (i != 3) {
            return null;
        }
        return UNCONTROLLED;
    }

    public static r.d<ServiceWorkerStatus> internalGetValueMap() {
        return internalValueMap;
    }

    public static r.e internalGetVerifier() {
        return ServiceWorkerStatusVerifier.INSTANCE;
    }

    @Override // com.google.protobuf.r.c
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static ServiceWorkerStatus valueOf(int i) {
        return forNumber(i);
    }
}
