package com.google.firebase.perf.v1;

import com.google.firebase.perf.v1.NetworkConnectionInfo;
import com.google.protobuf.g;
import com.google.protobuf.k;
import com.google.protobuf.p;
import defpackage.af2;
import defpackage.jt;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class IosApplicationInfo extends p<IosApplicationInfo, Builder> implements IosApplicationInfoOrBuilder {
    public static final int BUNDLE_SHORT_VERSION_FIELD_NUMBER = 3;
    private static final IosApplicationInfo DEFAULT_INSTANCE;
    public static final int MCC_MNC_FIELD_NUMBER = 4;
    public static final int NETWORK_CONNECTION_INFO_FIELD_NUMBER = 5;
    private static volatile af2<IosApplicationInfo> PARSER = null;
    public static final int SDK_VERSION_FIELD_NUMBER = 2;
    private int bitField0_;
    private NetworkConnectionInfo networkConnectionInfo_;
    private String sdkVersion_ = "";
    private String bundleShortVersion_ = "";
    private String mccMnc_ = "";

    /* JADX INFO: renamed from: com.google.firebase.perf.v1.IosApplicationInfo$1, reason: invalid class name */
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

    public static final class Builder extends p.a<IosApplicationInfo, Builder> implements IosApplicationInfoOrBuilder {
        public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder clearBundleShortVersion() {
            copyOnWrite();
            ((IosApplicationInfo) this.instance).clearBundleShortVersion();
            return this;
        }

        public Builder clearMccMnc() {
            copyOnWrite();
            ((IosApplicationInfo) this.instance).clearMccMnc();
            return this;
        }

        public Builder clearNetworkConnectionInfo() {
            copyOnWrite();
            ((IosApplicationInfo) this.instance).clearNetworkConnectionInfo();
            return this;
        }

        public Builder clearSdkVersion() {
            copyOnWrite();
            ((IosApplicationInfo) this.instance).clearSdkVersion();
            return this;
        }

        @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
        public String getBundleShortVersion() {
            return ((IosApplicationInfo) this.instance).getBundleShortVersion();
        }

        @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
        public jt getBundleShortVersionBytes() {
            return ((IosApplicationInfo) this.instance).getBundleShortVersionBytes();
        }

        @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
        public String getMccMnc() {
            return ((IosApplicationInfo) this.instance).getMccMnc();
        }

        @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
        public jt getMccMncBytes() {
            return ((IosApplicationInfo) this.instance).getMccMncBytes();
        }

        @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
        public NetworkConnectionInfo getNetworkConnectionInfo() {
            return ((IosApplicationInfo) this.instance).getNetworkConnectionInfo();
        }

        @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
        public String getSdkVersion() {
            return ((IosApplicationInfo) this.instance).getSdkVersion();
        }

        @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
        public jt getSdkVersionBytes() {
            return ((IosApplicationInfo) this.instance).getSdkVersionBytes();
        }

        @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
        public boolean hasBundleShortVersion() {
            return ((IosApplicationInfo) this.instance).hasBundleShortVersion();
        }

        @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
        public boolean hasMccMnc() {
            return ((IosApplicationInfo) this.instance).hasMccMnc();
        }

        @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
        public boolean hasNetworkConnectionInfo() {
            return ((IosApplicationInfo) this.instance).hasNetworkConnectionInfo();
        }

        @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
        public boolean hasSdkVersion() {
            return ((IosApplicationInfo) this.instance).hasSdkVersion();
        }

        public Builder mergeNetworkConnectionInfo(NetworkConnectionInfo networkConnectionInfo) {
            copyOnWrite();
            ((IosApplicationInfo) this.instance).mergeNetworkConnectionInfo(networkConnectionInfo);
            return this;
        }

        public Builder setBundleShortVersion(String str) {
            copyOnWrite();
            ((IosApplicationInfo) this.instance).setBundleShortVersion(str);
            return this;
        }

        public Builder setBundleShortVersionBytes(jt jtVar) {
            copyOnWrite();
            ((IosApplicationInfo) this.instance).setBundleShortVersionBytes(jtVar);
            return this;
        }

        public Builder setMccMnc(String str) {
            copyOnWrite();
            ((IosApplicationInfo) this.instance).setMccMnc(str);
            return this;
        }

        public Builder setMccMncBytes(jt jtVar) {
            copyOnWrite();
            ((IosApplicationInfo) this.instance).setMccMncBytes(jtVar);
            return this;
        }

        public Builder setNetworkConnectionInfo(NetworkConnectionInfo networkConnectionInfo) {
            copyOnWrite();
            ((IosApplicationInfo) this.instance).setNetworkConnectionInfo(networkConnectionInfo);
            return this;
        }

        public Builder setSdkVersion(String str) {
            copyOnWrite();
            ((IosApplicationInfo) this.instance).setSdkVersion(str);
            return this;
        }

        public Builder setSdkVersionBytes(jt jtVar) {
            copyOnWrite();
            ((IosApplicationInfo) this.instance).setSdkVersionBytes(jtVar);
            return this;
        }

        private Builder() {
            super(IosApplicationInfo.DEFAULT_INSTANCE);
        }

        public Builder setNetworkConnectionInfo(NetworkConnectionInfo.Builder builder) {
            copyOnWrite();
            ((IosApplicationInfo) this.instance).setNetworkConnectionInfo(builder.build());
            return this;
        }
    }

    static {
        IosApplicationInfo iosApplicationInfo = new IosApplicationInfo();
        DEFAULT_INSTANCE = iosApplicationInfo;
        p.registerDefaultInstance(IosApplicationInfo.class, iosApplicationInfo);
    }

    private IosApplicationInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBundleShortVersion() {
        this.bitField0_ &= -3;
        this.bundleShortVersion_ = getDefaultInstance().getBundleShortVersion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMccMnc() {
        this.bitField0_ &= -5;
        this.mccMnc_ = getDefaultInstance().getMccMnc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNetworkConnectionInfo() {
        this.networkConnectionInfo_ = null;
        this.bitField0_ &= -9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSdkVersion() {
        this.bitField0_ &= -2;
        this.sdkVersion_ = getDefaultInstance().getSdkVersion();
    }

    public static IosApplicationInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeNetworkConnectionInfo(NetworkConnectionInfo networkConnectionInfo) {
        networkConnectionInfo.getClass();
        NetworkConnectionInfo networkConnectionInfo2 = this.networkConnectionInfo_;
        if (networkConnectionInfo2 == null || networkConnectionInfo2 == NetworkConnectionInfo.getDefaultInstance()) {
            this.networkConnectionInfo_ = networkConnectionInfo;
        } else {
            this.networkConnectionInfo_ = NetworkConnectionInfo.newBuilder(this.networkConnectionInfo_).mergeFrom(networkConnectionInfo).buildPartial();
        }
        this.bitField0_ |= 8;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static IosApplicationInfo parseDelimitedFrom(InputStream inputStream) {
        return (IosApplicationInfo) p.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static IosApplicationInfo parseFrom(ByteBuffer byteBuffer) {
        return (IosApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static af2<IosApplicationInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBundleShortVersion(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.bundleShortVersion_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBundleShortVersionBytes(jt jtVar) {
        this.bundleShortVersion_ = jtVar.n0();
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMccMnc(String str) {
        str.getClass();
        this.bitField0_ |= 4;
        this.mccMnc_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMccMncBytes(jt jtVar) {
        this.mccMnc_ = jtVar.n0();
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNetworkConnectionInfo(NetworkConnectionInfo networkConnectionInfo) {
        networkConnectionInfo.getClass();
        this.networkConnectionInfo_ = networkConnectionInfo;
        this.bitField0_ |= 8;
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

    @Override // com.google.protobuf.p
    public final Object dynamicMethod(p.f fVar, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (fVar) {
            case GET_MEMOIZED_IS_INITIALIZED:
                return (byte) 1;
            case SET_MEMOIZED_IS_INITIALIZED:
                return null;
            case BUILD_MESSAGE_INFO:
                return p.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0002\u0005\u0004\u0000\u0000\u0000\u0002\b\u0000\u0003\b\u0001\u0004\b\u0002\u0005\t\u0003", new Object[]{"bitField0_", "sdkVersion_", "bundleShortVersion_", "mccMnc_", "networkConnectionInfo_"});
            case NEW_MUTABLE_INSTANCE:
                return new IosApplicationInfo();
            case NEW_BUILDER:
                return new Builder(anonymousClass1);
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                af2<IosApplicationInfo> bVar = PARSER;
                if (bVar == null) {
                    synchronized (IosApplicationInfo.class) {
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

    @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
    public String getBundleShortVersion() {
        return this.bundleShortVersion_;
    }

    @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
    public jt getBundleShortVersionBytes() {
        return jt.g(this.bundleShortVersion_);
    }

    @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
    public String getMccMnc() {
        return this.mccMnc_;
    }

    @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
    public jt getMccMncBytes() {
        return jt.g(this.mccMnc_);
    }

    @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
    public NetworkConnectionInfo getNetworkConnectionInfo() {
        NetworkConnectionInfo networkConnectionInfo = this.networkConnectionInfo_;
        return networkConnectionInfo == null ? NetworkConnectionInfo.getDefaultInstance() : networkConnectionInfo;
    }

    @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
    public String getSdkVersion() {
        return this.sdkVersion_;
    }

    @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
    public jt getSdkVersionBytes() {
        return jt.g(this.sdkVersion_);
    }

    @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
    public boolean hasBundleShortVersion() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
    public boolean hasMccMnc() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
    public boolean hasNetworkConnectionInfo() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.google.firebase.perf.v1.IosApplicationInfoOrBuilder
    public boolean hasSdkVersion() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(IosApplicationInfo iosApplicationInfo) {
        return DEFAULT_INSTANCE.createBuilder(iosApplicationInfo);
    }

    public static IosApplicationInfo parseDelimitedFrom(InputStream inputStream, k kVar) {
        return (IosApplicationInfo) p.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, kVar);
    }

    public static IosApplicationInfo parseFrom(ByteBuffer byteBuffer, k kVar) {
        return (IosApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, byteBuffer, kVar);
    }

    public static IosApplicationInfo parseFrom(jt jtVar) {
        return (IosApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, jtVar);
    }

    public static IosApplicationInfo parseFrom(jt jtVar, k kVar) {
        return (IosApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, jtVar, kVar);
    }

    public static IosApplicationInfo parseFrom(byte[] bArr) {
        return (IosApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static IosApplicationInfo parseFrom(byte[] bArr, k kVar) {
        return (IosApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, bArr, kVar);
    }

    public static IosApplicationInfo parseFrom(InputStream inputStream) {
        return (IosApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static IosApplicationInfo parseFrom(InputStream inputStream, k kVar) {
        return (IosApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, inputStream, kVar);
    }

    public static IosApplicationInfo parseFrom(g gVar) {
        return (IosApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, gVar);
    }

    public static IosApplicationInfo parseFrom(g gVar, k kVar) {
        return (IosApplicationInfo) p.parseFrom(DEFAULT_INSTANCE, gVar, kVar);
    }
}
