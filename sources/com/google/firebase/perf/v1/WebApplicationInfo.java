package com.google.firebase.perf.v1;

import com.google.protobuf.g;
import com.google.protobuf.k;
import com.google.protobuf.p;
import defpackage.af2;
import defpackage.jt;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class WebApplicationInfo extends p<WebApplicationInfo, Builder> implements WebApplicationInfoOrBuilder {
    private static final WebApplicationInfo DEFAULT_INSTANCE;
    public static final int EFFECTIVE_CONNECTION_TYPE_FIELD_NUMBER = 5;
    public static final int PAGE_URL_FIELD_NUMBER = 2;
    private static volatile af2<WebApplicationInfo> PARSER = null;
    public static final int SDK_VERSION_FIELD_NUMBER = 1;
    public static final int SERVICE_WORKER_STATUS_FIELD_NUMBER = 3;
    public static final int VISIBILITY_STATE_FIELD_NUMBER = 4;
    private int bitField0_;
    private int effectiveConnectionType_;
    private int serviceWorkerStatus_;
    private int visibilityState_;
    private String sdkVersion_ = "";
    private String pageUrl_ = "";

    /* JADX INFO: renamed from: com.google.firebase.perf.v1.WebApplicationInfo$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[p.f.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class Builder extends p.a<WebApplicationInfo, Builder> implements WebApplicationInfoOrBuilder {
        public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder clearEffectiveConnectionType() {
            copyOnWrite();
            ((WebApplicationInfo) this.instance).clearEffectiveConnectionType();
            return this;
        }

        public Builder clearPageUrl() {
            copyOnWrite();
            ((WebApplicationInfo) this.instance).clearPageUrl();
            return this;
        }

        public Builder clearSdkVersion() {
            copyOnWrite();
            ((WebApplicationInfo) this.instance).clearSdkVersion();
            return this;
        }

        public Builder clearServiceWorkerStatus() {
            copyOnWrite();
            ((WebApplicationInfo) this.instance).clearServiceWorkerStatus();
            return this;
        }

        public Builder clearVisibilityState() {
            copyOnWrite();
            ((WebApplicationInfo) this.instance).clearVisibilityState();
            return this;
        }

        @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
        public EffectiveConnectionType getEffectiveConnectionType() {
            return ((WebApplicationInfo) this.instance).getEffectiveConnectionType();
        }

        @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
        public String getPageUrl() {
            return ((WebApplicationInfo) this.instance).getPageUrl();
        }

        @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
        public jt getPageUrlBytes() {
            return ((WebApplicationInfo) this.instance).getPageUrlBytes();
        }

        @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
        public String getSdkVersion() {
            return ((WebApplicationInfo) this.instance).getSdkVersion();
        }

        @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
        public jt getSdkVersionBytes() {
            return ((WebApplicationInfo) this.instance).getSdkVersionBytes();
        }

        @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
        public ServiceWorkerStatus getServiceWorkerStatus() {
            return ((WebApplicationInfo) this.instance).getServiceWorkerStatus();
        }

        @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
        public VisibilityState getVisibilityState() {
            return ((WebApplicationInfo) this.instance).getVisibilityState();
        }

        @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
        public boolean hasEffectiveConnectionType() {
            return ((WebApplicationInfo) this.instance).hasEffectiveConnectionType();
        }

        @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
        public boolean hasPageUrl() {
            return ((WebApplicationInfo) this.instance).hasPageUrl();
        }

        @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
        public boolean hasSdkVersion() {
            return ((WebApplicationInfo) this.instance).hasSdkVersion();
        }

        @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
        public boolean hasServiceWorkerStatus() {
            return ((WebApplicationInfo) this.instance).hasServiceWorkerStatus();
        }

        @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
        public boolean hasVisibilityState() {
            return ((WebApplicationInfo) this.instance).hasVisibilityState();
        }

        public Builder setEffectiveConnectionType(EffectiveConnectionType effectiveConnectionType) {
            copyOnWrite();
            ((WebApplicationInfo) this.instance).setEffectiveConnectionType(effectiveConnectionType);
            return this;
        }

        public Builder setPageUrl(String str) {
            copyOnWrite();
            ((WebApplicationInfo) this.instance).setPageUrl(str);
            return this;
        }

        public Builder setPageUrlBytes(jt jtVar) {
            copyOnWrite();
            ((WebApplicationInfo) this.instance).setPageUrlBytes(jtVar);
            return this;
        }

        public Builder setSdkVersion(String str) {
            copyOnWrite();
            ((WebApplicationInfo) this.instance).setSdkVersion(str);
            return this;
        }

        public Builder setSdkVersionBytes(jt jtVar) {
            copyOnWrite();
            ((WebApplicationInfo) this.instance).setSdkVersionBytes(jtVar);
            return this;
        }

        public Builder setServiceWorkerStatus(ServiceWorkerStatus serviceWorkerStatus) {
            copyOnWrite();
            ((WebApplicationInfo) this.instance).setServiceWorkerStatus(serviceWorkerStatus);
            return this;
        }

        public Builder setVisibilityState(VisibilityState visibilityState) {
            copyOnWrite();
            ((WebApplicationInfo) this.instance).setVisibilityState(visibilityState);
            return this;
        }

        private Builder() {
            super(WebApplicationInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        WebApplicationInfo webApplicationInfo = new WebApplicationInfo();
        DEFAULT_INSTANCE = webApplicationInfo;
        p.registerDefaultInstance(WebApplicationInfo.class, webApplicationInfo);
    }

    private WebApplicationInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEffectiveConnectionType() {
        this.bitField0_ &= -17;
        this.effectiveConnectionType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPageUrl() {
        this.bitField0_ &= -3;
        this.pageUrl_ = getDefaultInstance().getPageUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSdkVersion() {
        this.bitField0_ &= -2;
        this.sdkVersion_ = getDefaultInstance().getSdkVersion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearServiceWorkerStatus() {
        this.bitField0_ &= -5;
        this.serviceWorkerStatus_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearVisibilityState() {
        this.bitField0_ &= -9;
        this.visibilityState_ = 0;
    }

    public static WebApplicationInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WebApplicationInfo parseDelimitedFrom(InputStream inputStream) {
        return (WebApplicationInfo) p.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WebApplicationInfo parseFrom(ByteBuffer byteBuffer) {
        return (WebApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static af2<WebApplicationInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEffectiveConnectionType(EffectiveConnectionType effectiveConnectionType) {
        this.effectiveConnectionType_ = effectiveConnectionType.getNumber();
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageUrl(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.pageUrl_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageUrlBytes(jt jtVar) {
        this.pageUrl_ = jtVar.n0();
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSdkVersion(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.sdkVersion_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSdkVersionBytes(jt jtVar) {
        this.sdkVersion_ = jtVar.n0();
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setServiceWorkerStatus(ServiceWorkerStatus serviceWorkerStatus) {
        this.serviceWorkerStatus_ = serviceWorkerStatus.getNumber();
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVisibilityState(VisibilityState visibilityState) {
        this.visibilityState_ = visibilityState.getNumber();
        this.bitField0_ |= 8;
    }

    @Override // com.google.protobuf.p
    public final Object dynamicMethod(p.f fVar, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (fVar) {
            case GET_MEMOIZED_IS_INITIALIZED:
                return (byte) 1;
            case SET_MEMOIZED_IS_INITIALIZED:
                return null;
            case BUILD_MESSAGE_INFO:
                return p.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\b\u0000\u0002\b\u0001\u0003\f\u0002\u0004\f\u0003\u0005\f\u0004", new Object[]{"bitField0_", "sdkVersion_", "pageUrl_", "serviceWorkerStatus_", ServiceWorkerStatus.internalGetVerifier(), "visibilityState_", VisibilityState.internalGetVerifier(), "effectiveConnectionType_", EffectiveConnectionType.internalGetVerifier()});
            case NEW_MUTABLE_INSTANCE:
                return new WebApplicationInfo();
            case NEW_BUILDER:
                return new Builder(anonymousClass1);
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                af2<WebApplicationInfo> bVar = PARSER;
                if (bVar == null) {
                    synchronized (WebApplicationInfo.class) {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new p.b<>(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                        break;
                    }
                }
                return bVar;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
    public EffectiveConnectionType getEffectiveConnectionType() {
        EffectiveConnectionType effectiveConnectionTypeForNumber = EffectiveConnectionType.forNumber(this.effectiveConnectionType_);
        return effectiveConnectionTypeForNumber == null ? EffectiveConnectionType.EFFECTIVE_CONNECTION_TYPE_UNKNOWN : effectiveConnectionTypeForNumber;
    }

    @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
    public String getPageUrl() {
        return this.pageUrl_;
    }

    @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
    public jt getPageUrlBytes() {
        return jt.g(this.pageUrl_);
    }

    @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
    public String getSdkVersion() {
        return this.sdkVersion_;
    }

    @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
    public jt getSdkVersionBytes() {
        return jt.g(this.sdkVersion_);
    }

    @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
    public ServiceWorkerStatus getServiceWorkerStatus() {
        ServiceWorkerStatus serviceWorkerStatusForNumber = ServiceWorkerStatus.forNumber(this.serviceWorkerStatus_);
        return serviceWorkerStatusForNumber == null ? ServiceWorkerStatus.SERVICE_WORKER_STATUS_UNKNOWN : serviceWorkerStatusForNumber;
    }

    @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
    public VisibilityState getVisibilityState() {
        VisibilityState visibilityStateForNumber = VisibilityState.forNumber(this.visibilityState_);
        return visibilityStateForNumber == null ? VisibilityState.VISIBILITY_STATE_UNKNOWN : visibilityStateForNumber;
    }

    @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
    public boolean hasEffectiveConnectionType() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
    public boolean hasPageUrl() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
    public boolean hasSdkVersion() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
    public boolean hasServiceWorkerStatus() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.firebase.perf.v1.WebApplicationInfoOrBuilder
    public boolean hasVisibilityState() {
        return (this.bitField0_ & 8) != 0;
    }

    public static Builder newBuilder(WebApplicationInfo webApplicationInfo) {
        return DEFAULT_INSTANCE.createBuilder(webApplicationInfo);
    }

    public static WebApplicationInfo parseDelimitedFrom(InputStream inputStream, k kVar) {
        return (WebApplicationInfo) p.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, kVar);
    }

    public static WebApplicationInfo parseFrom(ByteBuffer byteBuffer, k kVar) {
        return (WebApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, byteBuffer, kVar);
    }

    public static WebApplicationInfo parseFrom(jt jtVar) {
        return (WebApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, jtVar);
    }

    public static WebApplicationInfo parseFrom(jt jtVar, k kVar) {
        return (WebApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, jtVar, kVar);
    }

    public static WebApplicationInfo parseFrom(byte[] bArr) {
        return (WebApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WebApplicationInfo parseFrom(byte[] bArr, k kVar) {
        return (WebApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, bArr, kVar);
    }

    public static WebApplicationInfo parseFrom(InputStream inputStream) {
        return (WebApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WebApplicationInfo parseFrom(InputStream inputStream, k kVar) {
        return (WebApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, inputStream, kVar);
    }

    public static WebApplicationInfo parseFrom(g gVar) {
        return (WebApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, gVar);
    }

    public static WebApplicationInfo parseFrom(g gVar, k kVar) {
        return (WebApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, gVar, kVar);
    }
}
