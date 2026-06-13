package com.google.protobuf;

import com.google.firebase.perf.v1.NetworkRequestMetric;
import com.google.protobuf.a;
import com.google.protobuf.b0;
import com.google.protobuf.d;
import com.google.protobuf.n;
import com.google.protobuf.p;
import com.google.protobuf.p.a;
import com.google.protobuf.r;
import defpackage.af2;
import defpackage.jt;
import defpackage.kw0;
import defpackage.p12;
import defpackage.rl2;
import defpackage.to2;
import defpackage.v22;
import defpackage.xw3;
import defpackage.yw3;
import defpackage.zq3;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p<MessageType extends p<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends com.google.protobuf.a<MessageType, BuilderType> {
    private static Map<Object, p<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    public n0 unknownFields = n0.f;
    public int memoizedSerializedSize = -1;

    public static abstract class a<MessageType extends p<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends a.AbstractC0094a<MessageType, BuilderType> {
        private final MessageType defaultInstance;
        public MessageType instance;
        public boolean isBuilt = false;

        public a(MessageType messagetype) {
            this.defaultInstance = messagetype;
            this.instance = (MessageType) messagetype.dynamicMethod(f.NEW_MUTABLE_INSTANCE);
        }

        private void mergeFromInstance(MessageType messagetype, MessageType messagetype2) {
            rl2 rl2Var = rl2.c;
            rl2Var.getClass();
            rl2Var.a(messagetype.getClass()).d(messagetype, messagetype2);
        }

        public final void copyOnWrite() {
            if (this.isBuilt) {
                copyOnWriteInternal();
                this.isBuilt = false;
            }
        }

        public void copyOnWriteInternal() {
            MessageType messagetype = (MessageType) this.instance.dynamicMethod(f.NEW_MUTABLE_INSTANCE);
            mergeFromInstance(messagetype, this.instance);
            this.instance = messagetype;
        }

        @Override // defpackage.v22
        public final boolean isInitialized() {
            return p.isInitialized(this.instance, false);
        }

        @Override // com.google.protobuf.b0.a
        public final MessageType build() {
            MessageType messagetype = (MessageType) buildPartial();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw a.AbstractC0094a.newUninitializedMessageException(messagetype);
        }

        @Override // com.google.protobuf.b0.a
        public MessageType buildPartial() {
            if (this.isBuilt) {
                return this.instance;
            }
            this.instance.makeImmutable();
            this.isBuilt = true;
            return this.instance;
        }

        public final BuilderType clear() {
            this.instance = (MessageType) this.instance.dynamicMethod(f.NEW_MUTABLE_INSTANCE);
            return this;
        }

        @Override // defpackage.v22
        public MessageType getDefaultInstanceForType() {
            return this.defaultInstance;
        }

        @Override // com.google.protobuf.a.AbstractC0094a
        public BuilderType internalMergeFrom(MessageType messagetype) {
            return (BuilderType) mergeFrom((p) messagetype);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.a.AbstractC0094a
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType mo24clone() {
            NetworkRequestMetric.Builder builder = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            builder.mergeFrom(buildPartial());
            return builder;
        }

        public BuilderType mergeFrom(MessageType messagetype) {
            copyOnWrite();
            mergeFromInstance(this.instance, messagetype);
            return this;
        }

        @Override // com.google.protobuf.a.AbstractC0094a
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo33mergeFrom(byte[] bArr, int i, int i2, k kVar) throws InvalidProtocolBufferException {
            copyOnWrite();
            try {
                rl2.c.b(this.instance).i(this.instance, bArr, i, i + i2, new d.a(kVar));
                return this;
            } catch (InvalidProtocolBufferException e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
            } catch (IndexOutOfBoundsException unused) {
                throw InvalidProtocolBufferException.j();
            }
        }

        @Override // com.google.protobuf.a.AbstractC0094a
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo32mergeFrom(byte[] bArr, int i, int i2) {
            return (BuilderType) mo33mergeFrom(bArr, i, i2, k.a());
        }

        @Override // com.google.protobuf.a.AbstractC0094a
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo26mergeFrom(g gVar, k kVar) throws IOException {
            copyOnWrite();
            try {
                i0 i0VarB = rl2.c.b(this.instance);
                MessageType messagetype = this.instance;
                h hVar = gVar.d;
                if (hVar == null) {
                    hVar = new h(gVar);
                }
                i0VarB.h(messagetype, hVar, kVar);
                return this;
            } catch (RuntimeException e) {
                if (e.getCause() instanceof IOException) {
                    throw ((IOException) e.getCause());
                }
                throw e;
            }
        }
    }

    public static class b<T extends p<T, ?>> extends com.google.protobuf.b<T> {
        public final T a;

        public b(T t) {
            this.a = t;
        }
    }

    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends p<MessageType, BuilderType> implements v22 {
        public n<d> extensions = n.d;

        public final n<d> a() {
            n<d> nVar = this.extensions;
            if (nVar.b) {
                this.extensions = nVar.clone();
            }
            return this.extensions;
        }

        @Override // com.google.protobuf.p, defpackage.v22
        public final /* bridge */ /* synthetic */ b0 getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // com.google.protobuf.p, com.google.protobuf.b0
        public final /* bridge */ /* synthetic */ b0.a newBuilderForType() {
            return super.newBuilderForType();
        }

        @Override // com.google.protobuf.p, com.google.protobuf.b0
        public final /* bridge */ /* synthetic */ b0.a toBuilder() {
            return super.toBuilder();
        }
    }

    public static final class d implements n.a<d> {
        public final r.d<?> a;
        public final int b;
        public final xw3 c;
        public final boolean d;
        public final boolean e;

        public d(r.d<?> dVar, int i, xw3 xw3Var, boolean z, boolean z2) {
            this.a = dVar;
            this.b = i;
            this.c = xw3Var;
            this.d = z;
            this.e = z2;
        }

        @Override // com.google.protobuf.n.a
        public final xw3 E() {
            return this.c;
        }

        @Override // com.google.protobuf.n.a
        public final yw3 K0() {
            return this.c.a;
        }

        @Override // com.google.protobuf.n.a
        public final boolean M0() {
            return this.e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.n.a
        public final b0.a N(b0.a aVar, b0 b0Var) {
            return ((a) aVar).mergeFrom((p) b0Var);
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.b - ((d) obj).b;
        }

        @Override // com.google.protobuf.n.a
        public final boolean g() {
            return this.d;
        }

        @Override // com.google.protobuf.n.a
        public final int getNumber() {
            return this.b;
        }
    }

    public static class e<ContainingType extends b0, Type> extends kw0<ContainingType, Type> {
        public final ContainingType a;
        public final Type b;
        public final b0 c;
        public final d d;

        /* JADX WARN: Multi-variable type inference failed */
        public e(b0 b0Var, Object obj, b0 b0Var2, d dVar) {
            if (b0Var == 0) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (dVar.c == xw3.m && b0Var2 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.a = b0Var;
            this.b = obj;
            this.c = b0Var2;
            this.d = dVar;
        }
    }

    public enum f {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends c<MessageType, BuilderType>, BuilderType, T> e<MessageType, T> checkIsLite(kw0<MessageType, T> kw0Var) {
        kw0Var.getClass();
        return (e) kw0Var;
    }

    private static <T extends p<T, ?>> T checkMessageInitialized(T t) throws InvalidProtocolBufferException {
        if (t == null || t.isInitialized()) {
            return t;
        }
        UninitializedMessageException uninitializedMessageExceptionNewUninitializedMessageException = t.newUninitializedMessageException();
        uninitializedMessageExceptionNewUninitializedMessageException.getClass();
        throw new InvalidProtocolBufferException(uninitializedMessageExceptionNewUninitializedMessageException.getMessage());
    }

    public static r.a emptyBooleanList() {
        return com.google.protobuf.f.d;
    }

    public static r.b emptyDoubleList() {
        return j.d;
    }

    public static r.f emptyFloatList() {
        return o.d;
    }

    public static r.g emptyIntList() {
        return q.d;
    }

    public static r.i emptyLongList() {
        return w.d;
    }

    public static <E> r.j<E> emptyProtobufList() {
        return g0.d;
    }

    private final void ensureUnknownFieldsInitialized() {
        if (this.unknownFields == n0.f) {
            this.unknownFields = new n0();
        }
    }

    public static <T extends p<?, ?>> T getDefaultInstance(Class<T> cls) {
        p<?, ?> pVar = defaultInstanceMap.get(cls);
        if (pVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                pVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (pVar == null) {
            pVar = (T) ((p) zq3.c(cls)).getDefaultInstanceForType();
            if (pVar == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, pVar);
        }
        return (T) pVar;
    }

    public static Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e2) {
            StringBuilder sbA = p12.a("Generated message class \"");
            sbA.append(cls.getName());
            sbA.append("\" missing method \"");
            sbA.append(str);
            sbA.append("\".");
            throw new RuntimeException(sbA.toString(), e2);
        }
    }

    public static Object invokeOrDie(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static r.g mutableCopy(r.g gVar) {
        int i = ((q) gVar).c;
        return ((q) gVar).I(i == 0 ? 10 : i * 2);
    }

    public static Object newMessageInfo(b0 b0Var, String str, Object[] objArr) {
        return new to2(b0Var, str, objArr);
    }

    public static <ContainingType extends b0, Type> e<ContainingType, Type> newRepeatedGeneratedExtension(ContainingType containingtype, b0 b0Var, r.d<?> dVar, int i, xw3 xw3Var, boolean z, Class cls) {
        return new e<>(containingtype, Collections.emptyList(), b0Var, new d(dVar, i, xw3Var, true, z));
    }

    public static <ContainingType extends b0, Type> e<ContainingType, Type> newSingularGeneratedExtension(ContainingType containingtype, Type type, b0 b0Var, r.d<?> dVar, int i, xw3 xw3Var, Class cls) {
        return new e<>(containingtype, type, b0Var, new d(dVar, i, xw3Var, false, false));
    }

    public static <T extends p<T, ?>> T parseDelimitedFrom(T t, InputStream inputStream) {
        return (T) checkMessageInitialized(parsePartialDelimitedFrom(t, inputStream, k.a()));
    }

    public static <T extends p<T, ?>> T parseFrom(T t, ByteBuffer byteBuffer, k kVar) {
        return (T) checkMessageInitialized(parseFrom(t, g.g(byteBuffer, false), kVar));
    }

    private static <T extends p<T, ?>> T parsePartialDelimitedFrom(T t, InputStream inputStream, k kVar) throws InvalidProtocolBufferException {
        try {
            int i = inputStream.read();
            if (i == -1) {
                return null;
            }
            g gVarF = g.f(new a.AbstractC0094a.C0095a(inputStream, g.t(i, inputStream)));
            T t2 = (T) parsePartialFrom(t, gVarF, kVar);
            try {
                gVarF.a(0);
                return t2;
            } catch (InvalidProtocolBufferException e2) {
                throw e2;
            }
        } catch (IOException e3) {
            throw new InvalidProtocolBufferException(e3.getMessage());
        }
    }

    public static <T extends p<T, ?>> T parsePartialFrom(T t, g gVar, k kVar) throws InvalidProtocolBufferException {
        T t2 = (T) t.dynamicMethod(f.NEW_MUTABLE_INSTANCE);
        try {
            i0 i0VarB = rl2.c.b(t2);
            h hVar = gVar.d;
            if (hVar == null) {
                hVar = new h(gVar);
            }
            i0VarB.h(t2, hVar, kVar);
            i0VarB.f(t2);
            return t2;
        } catch (IOException e2) {
            if (e2.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e2.getCause());
            }
            throw new InvalidProtocolBufferException(e2.getMessage());
        } catch (RuntimeException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw e3;
        }
    }

    public static <T extends p<?, ?>> void registerDefaultInstance(Class<T> cls, T t) {
        defaultInstanceMap.put(cls, t);
    }

    public Object buildMessageInfo() {
        return dynamicMethod(f.BUILD_MESSAGE_INFO);
    }

    public final <MessageType extends p<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType createBuilder() {
        return (BuilderType) dynamicMethod(f.NEW_BUILDER);
    }

    public Object dynamicMethod(f fVar, Object obj) {
        return dynamicMethod(fVar, obj, null);
    }

    public abstract Object dynamicMethod(f fVar, Object obj, Object obj2);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!getDefaultInstanceForType().getClass().isInstance(obj)) {
            return false;
        }
        rl2 rl2Var = rl2.c;
        rl2Var.getClass();
        return rl2Var.a(getClass()).a(this, (p) obj);
    }

    @Override // com.google.protobuf.a
    public int getMemoizedSerializedSize() {
        return this.memoizedSerializedSize;
    }

    public final af2<MessageType> getParserForType() {
        return (af2) dynamicMethod(f.GET_PARSER);
    }

    @Override // com.google.protobuf.b0
    public int getSerializedSize() {
        if (this.memoizedSerializedSize == -1) {
            rl2 rl2Var = rl2.c;
            rl2Var.getClass();
            this.memoizedSerializedSize = rl2Var.a(getClass()).j(this);
        }
        return this.memoizedSerializedSize;
    }

    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        rl2 rl2Var = rl2.c;
        rl2Var.getClass();
        int iC = rl2Var.a(getClass()).c(this);
        this.memoizedHashCode = iC;
        return iC;
    }

    @Override // defpackage.v22
    public final boolean isInitialized() {
        return isInitialized(this, true);
    }

    public void makeImmutable() {
        rl2 rl2Var = rl2.c;
        rl2Var.getClass();
        rl2Var.a(getClass()).f(this);
    }

    public void mergeLengthDelimitedField(int i, jt jtVar) {
        ensureUnknownFieldsInitialized();
        n0 n0Var = this.unknownFields;
        n0Var.a();
        if (i == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        n0Var.e((i << 3) | 2, jtVar);
    }

    public final void mergeUnknownFields(n0 n0Var) {
        this.unknownFields = n0.d(this.unknownFields, n0Var);
    }

    public void mergeVarintField(int i, int i2) {
        ensureUnknownFieldsInitialized();
        n0 n0Var = this.unknownFields;
        n0Var.a();
        if (i == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        n0Var.e((i << 3) | 0, Long.valueOf(i2));
    }

    public boolean parseUnknownField(int i, g gVar) {
        if ((i & 7) == 4) {
            return false;
        }
        ensureUnknownFieldsInitialized();
        return this.unknownFields.c(i, gVar);
    }

    @Override // com.google.protobuf.a
    public void setMemoizedSerializedSize(int i) {
        this.memoizedSerializedSize = i;
    }

    public String toString() {
        String string = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        c0.c(this, sb, 0);
        return sb.toString();
    }

    @Override // com.google.protobuf.b0
    public void writeTo(CodedOutputStream codedOutputStream) {
        rl2 rl2Var = rl2.c;
        rl2Var.getClass();
        i0 i0VarA = rl2Var.a(getClass());
        i iVar = codedOutputStream.b;
        if (iVar == null) {
            iVar = new i(codedOutputStream);
        }
        i0VarA.e(this, iVar);
    }

    public static final <T extends p<T, ?>> boolean isInitialized(T t, boolean z) {
        byte bByteValue = ((Byte) t.dynamicMethod(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        rl2 rl2Var = rl2.c;
        rl2Var.getClass();
        boolean zG = rl2Var.a(t.getClass()).g(t);
        if (z) {
            t.dynamicMethod(f.SET_MEMOIZED_IS_INITIALIZED, zG ? t : null);
        }
        return zG;
    }

    public final <MessageType extends p<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType createBuilder(MessageType messagetype) {
        return (BuilderType) createBuilder().mergeFrom((p) messagetype);
    }

    public Object dynamicMethod(f fVar) {
        return dynamicMethod(fVar, null, null);
    }

    @Override // defpackage.v22
    public final MessageType getDefaultInstanceForType() {
        return (MessageType) dynamicMethod(f.GET_DEFAULT_INSTANCE);
    }

    @Override // com.google.protobuf.b0
    public final BuilderType newBuilderForType() {
        return (BuilderType) dynamicMethod(f.NEW_BUILDER);
    }

    @Override // com.google.protobuf.b0
    public final BuilderType toBuilder() {
        BuilderType buildertype = (BuilderType) dynamicMethod(f.NEW_BUILDER);
        buildertype.mergeFrom(this);
        return buildertype;
    }

    public static r.i mutableCopy(r.i iVar) {
        int i = ((w) iVar).c;
        return ((w) iVar).I(i == 0 ? 10 : i * 2);
    }

    public static <T extends p<T, ?>> T parseDelimitedFrom(T t, InputStream inputStream, k kVar) {
        return (T) checkMessageInitialized(parsePartialDelimitedFrom(t, inputStream, kVar));
    }

    public static <T extends p<T, ?>> T parseFrom(T t, ByteBuffer byteBuffer) {
        return (T) parseFrom(t, byteBuffer, k.a());
    }

    public static <T extends p<T, ?>> T parseFrom(T t, jt jtVar) {
        return (T) checkMessageInitialized(parseFrom(t, jtVar, k.a()));
    }

    public static r.f mutableCopy(r.f fVar) {
        int i = ((o) fVar).c;
        return ((o) fVar).I(i == 0 ? 10 : i * 2);
    }

    public static <T extends p<T, ?>> T parseFrom(T t, jt jtVar, k kVar) {
        return (T) checkMessageInitialized(parsePartialFrom(t, jtVar, kVar));
    }

    public static <T extends p<T, ?>> T parseFrom(T t, byte[] bArr) {
        return (T) checkMessageInitialized(parsePartialFrom(t, bArr, 0, bArr.length, k.a()));
    }

    public static r.b mutableCopy(r.b bVar) {
        int i = ((j) bVar).c;
        return ((j) bVar).I(i == 0 ? 10 : i * 2);
    }

    public static <T extends p<T, ?>> T parseFrom(T t, byte[] bArr, k kVar) {
        return (T) checkMessageInitialized(parsePartialFrom(t, bArr, 0, bArr.length, kVar));
    }

    public static r.a mutableCopy(r.a aVar) {
        int i = ((com.google.protobuf.f) aVar).c;
        return ((com.google.protobuf.f) aVar).I(i == 0 ? 10 : i * 2);
    }

    public static <T extends p<T, ?>> T parseFrom(T t, InputStream inputStream) {
        return (T) checkMessageInitialized(parsePartialFrom(t, g.f(inputStream), k.a()));
    }

    public static <T extends p<T, ?>> T parsePartialFrom(T t, byte[] bArr, int i, int i2, k kVar) throws InvalidProtocolBufferException {
        T t2 = (T) t.dynamicMethod(f.NEW_MUTABLE_INSTANCE);
        try {
            i0 i0VarB = rl2.c.b(t2);
            i0VarB.i(t2, bArr, i, i + i2, new d.a(kVar));
            i0VarB.f(t2);
            if (t2.memoizedHashCode == 0) {
                return t2;
            }
            throw new RuntimeException();
        } catch (IOException e2) {
            if (e2.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e2.getCause());
            }
            throw new InvalidProtocolBufferException(e2.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.j();
        }
    }

    public static <E> r.j<E> mutableCopy(r.j<E> jVar) {
        int size = jVar.size();
        return jVar.I(size == 0 ? 10 : size * 2);
    }

    public static <T extends p<T, ?>> T parseFrom(T t, InputStream inputStream, k kVar) {
        return (T) checkMessageInitialized(parsePartialFrom(t, g.f(inputStream), kVar));
    }

    public static <T extends p<T, ?>> T parseFrom(T t, g gVar) {
        return (T) parseFrom(t, gVar, k.a());
    }

    public static <T extends p<T, ?>> T parseFrom(T t, g gVar, k kVar) {
        return (T) checkMessageInitialized(parsePartialFrom(t, gVar, kVar));
    }

    public static <T extends p<T, ?>> T parsePartialFrom(T t, g gVar) {
        return (T) parsePartialFrom(t, gVar, k.a());
    }

    private static <T extends p<T, ?>> T parsePartialFrom(T t, jt jtVar, k kVar) throws InvalidProtocolBufferException {
        try {
            g gVarY = jtVar.y();
            T t2 = (T) parsePartialFrom(t, gVarY, kVar);
            try {
                gVarY.a(0);
                return t2;
            } catch (InvalidProtocolBufferException e2) {
                throw e2;
            }
        } catch (InvalidProtocolBufferException e3) {
            throw e3;
        }
    }

    private static <T extends p<T, ?>> T parsePartialFrom(T t, byte[] bArr, k kVar) {
        return (T) checkMessageInitialized(parsePartialFrom(t, bArr, 0, bArr.length, kVar));
    }
}
