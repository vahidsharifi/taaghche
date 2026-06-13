package com.google.firebase.perf.v1;

import com.google.protobuf.g;
import com.google.protobuf.k;
import com.google.protobuf.p;
import defpackage.af2;
import defpackage.jt;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class IosMemoryReading extends p<IosMemoryReading, Builder> implements IosMemoryReadingOrBuilder {
    public static final int CLIENT_TIME_US_FIELD_NUMBER = 1;
    private static final IosMemoryReading DEFAULT_INSTANCE;
    public static final int FREE_APP_HEAP_MEMORY_KB_FIELD_NUMBER = 3;
    private static volatile af2<IosMemoryReading> PARSER = null;
    public static final int USED_APP_HEAP_MEMORY_KB_FIELD_NUMBER = 2;
    private int bitField0_;
    private long clientTimeUs_;
    private int freeAppHeapMemoryKb_;
    private int usedAppHeapMemoryKb_;

    /* JADX INFO: renamed from: com.google.firebase.perf.v1.IosMemoryReading$1, reason: invalid class name */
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

    public static final class Builder extends p.a<IosMemoryReading, Builder> implements IosMemoryReadingOrBuilder {
        public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder clearClientTimeUs() {
            copyOnWrite();
            ((IosMemoryReading) this.instance).clearClientTimeUs();
            return this;
        }

        public Builder clearFreeAppHeapMemoryKb() {
            copyOnWrite();
            ((IosMemoryReading) this.instance).clearFreeAppHeapMemoryKb();
            return this;
        }

        public Builder clearUsedAppHeapMemoryKb() {
            copyOnWrite();
            ((IosMemoryReading) this.instance).clearUsedAppHeapMemoryKb();
            return this;
        }

        @Override // com.google.firebase.perf.v1.IosMemoryReadingOrBuilder
        public long getClientTimeUs() {
            return ((IosMemoryReading) this.instance).getClientTimeUs();
        }

        @Override // com.google.firebase.perf.v1.IosMemoryReadingOrBuilder
        public int getFreeAppHeapMemoryKb() {
            return ((IosMemoryReading) this.instance).getFreeAppHeapMemoryKb();
        }

        @Override // com.google.firebase.perf.v1.IosMemoryReadingOrBuilder
        public int getUsedAppHeapMemoryKb() {
            return ((IosMemoryReading) this.instance).getUsedAppHeapMemoryKb();
        }

        @Override // com.google.firebase.perf.v1.IosMemoryReadingOrBuilder
        public boolean hasClientTimeUs() {
            return ((IosMemoryReading) this.instance).hasClientTimeUs();
        }

        @Override // com.google.firebase.perf.v1.IosMemoryReadingOrBuilder
        public boolean hasFreeAppHeapMemoryKb() {
            return ((IosMemoryReading) this.instance).hasFreeAppHeapMemoryKb();
        }

        @Override // com.google.firebase.perf.v1.IosMemoryReadingOrBuilder
        public boolean hasUsedAppHeapMemoryKb() {
            return ((IosMemoryReading) this.instance).hasUsedAppHeapMemoryKb();
        }

        public Builder setClientTimeUs(long j) {
            copyOnWrite();
            ((IosMemoryReading) this.instance).setClientTimeUs(j);
            return this;
        }

        public Builder setFreeAppHeapMemoryKb(int i) {
            copyOnWrite();
            ((IosMemoryReading) this.instance).setFreeAppHeapMemoryKb(i);
            return this;
        }

        public Builder setUsedAppHeapMemoryKb(int i) {
            copyOnWrite();
            ((IosMemoryReading) this.instance).setUsedAppHeapMemoryKb(i);
            return this;
        }

        private Builder() {
            super(IosMemoryReading.DEFAULT_INSTANCE);
        }
    }

    static {
        IosMemoryReading iosMemoryReading = new IosMemoryReading();
        DEFAULT_INSTANCE = iosMemoryReading;
        p.registerDefaultInstance(IosMemoryReading.class, iosMemoryReading);
    }

    private IosMemoryReading() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearClientTimeUs() {
        this.bitField0_ &= -2;
        this.clientTimeUs_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFreeAppHeapMemoryKb() {
        this.bitField0_ &= -5;
        this.freeAppHeapMemoryKb_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUsedAppHeapMemoryKb() {
        this.bitField0_ &= -3;
        this.usedAppHeapMemoryKb_ = 0;
    }

    public static IosMemoryReading getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static IosMemoryReading parseDelimitedFrom(InputStream inputStream) {
        return (IosMemoryReading) p.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static IosMemoryReading parseFrom(ByteBuffer byteBuffer) {
        return (IosMemoryReading) p.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static af2<IosMemoryReading> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClientTimeUs(long j) {
        this.bitField0_ |= 1;
        this.clientTimeUs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFreeAppHeapMemoryKb(int i) {
        this.bitField0_ |= 4;
        this.freeAppHeapMemoryKb_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUsedAppHeapMemoryKb(int i) {
        this.bitField0_ |= 2;
        this.usedAppHeapMemoryKb_ = i;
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
                return p.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0002\u0000\u0002\u0004\u0001\u0003\u0004\u0002", new Object[]{"bitField0_", "clientTimeUs_", "usedAppHeapMemoryKb_", "freeAppHeapMemoryKb_"});
            case NEW_MUTABLE_INSTANCE:
                return new IosMemoryReading();
            case NEW_BUILDER:
                return new Builder(anonymousClass1);
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                af2<IosMemoryReading> bVar = PARSER;
                if (bVar == null) {
                    synchronized (IosMemoryReading.class) {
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

    @Override // com.google.firebase.perf.v1.IosMemoryReadingOrBuilder
    public long getClientTimeUs() {
        return this.clientTimeUs_;
    }

    @Override // com.google.firebase.perf.v1.IosMemoryReadingOrBuilder
    public int getFreeAppHeapMemoryKb() {
        return this.freeAppHeapMemoryKb_;
    }

    @Override // com.google.firebase.perf.v1.IosMemoryReadingOrBuilder
    public int getUsedAppHeapMemoryKb() {
        return this.usedAppHeapMemoryKb_;
    }

    @Override // com.google.firebase.perf.v1.IosMemoryReadingOrBuilder
    public boolean hasClientTimeUs() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.firebase.perf.v1.IosMemoryReadingOrBuilder
    public boolean hasFreeAppHeapMemoryKb() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.firebase.perf.v1.IosMemoryReadingOrBuilder
    public boolean hasUsedAppHeapMemoryKb() {
        return (this.bitField0_ & 2) != 0;
    }

    public static Builder newBuilder(IosMemoryReading iosMemoryReading) {
        return DEFAULT_INSTANCE.createBuilder(iosMemoryReading);
    }

    public static IosMemoryReading parseDelimitedFrom(InputStream inputStream, k kVar) {
        return (IosMemoryReading) p.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, kVar);
    }

    public static IosMemoryReading parseFrom(ByteBuffer byteBuffer, k kVar) {
        return (IosMemoryReading) p.parseFrom(DEFAULT_INSTANCE, byteBuffer, kVar);
    }

    public static IosMemoryReading parseFrom(jt jtVar) {
        return (IosMemoryReading) p.parseFrom(DEFAULT_INSTANCE, jtVar);
    }

    public static IosMemoryReading parseFrom(jt jtVar, k kVar) {
        return (IosMemoryReading) p.parseFrom(DEFAULT_INSTANCE, jtVar, kVar);
    }

    public static IosMemoryReading parseFrom(byte[] bArr) {
        return (IosMemoryReading) p.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static IosMemoryReading parseFrom(byte[] bArr, k kVar) {
        return (IosMemoryReading) p.parseFrom(DEFAULT_INSTANCE, bArr, kVar);
    }

    public static IosMemoryReading parseFrom(InputStream inputStream) {
        return (IosMemoryReading) p.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static IosMemoryReading parseFrom(InputStream inputStream, k kVar) {
        return (IosMemoryReading) p.parseFrom(DEFAULT_INSTANCE, inputStream, kVar);
    }

    public static IosMemoryReading parseFrom(g gVar) {
        return (IosMemoryReading) p.parseFrom(DEFAULT_INSTANCE, gVar);
    }

    public static IosMemoryReading parseFrom(g gVar, k kVar) {
        return (IosMemoryReading) p.parseFrom(DEFAULT_INSTANCE, gVar, kVar);
    }
}
