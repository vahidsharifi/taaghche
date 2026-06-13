package com.google.protobuf;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.a;
import com.google.protobuf.a.AbstractC0094a;
import com.google.protobuf.b0;
import defpackage.jq1;
import defpackage.jt;
import defpackage.p12;
import defpackage.tk2;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0094a<MessageType, BuilderType>> implements b0 {
    public int memoizedHashCode = 0;

    /* JADX INFO: renamed from: com.google.protobuf.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0094a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0094a<MessageType, BuilderType>> implements b0.a {
        @Deprecated
        public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
            addAll((Iterable) iterable, (List) collection);
        }

        private static <T> void addAllCheckingNulls(Iterable<T> iterable, List<? super T> list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
            }
            int size = list.size();
            for (T t : iterable) {
                if (t == null) {
                    StringBuilder sbA = p12.a("Element at index ");
                    sbA.append(list.size() - size);
                    sbA.append(" is null.");
                    String string = sbA.toString();
                    int size2 = list.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            throw new NullPointerException(string);
                        }
                        list.remove(size2);
                    }
                } else {
                    list.add(t);
                }
            }
        }

        private String getReadingExceptionMessage(String str) {
            StringBuilder sbA = p12.a("Reading ");
            sbA.append(getClass().getName());
            sbA.append(" from a ");
            sbA.append(str);
            sbA.append(" threw an IOException (should never happen).");
            return sbA.toString();
        }

        public static UninitializedMessageException newUninitializedMessageException(b0 b0Var) {
            return new UninitializedMessageException();
        }

        @Override // 
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public abstract BuilderType mo24clone();

        public abstract BuilderType internalMergeFrom(MessageType messagetype);

        public boolean mergeDelimitedFrom(InputStream inputStream, k kVar) throws IOException {
            int i = inputStream.read();
            if (i == -1) {
                return false;
            }
            m28mergeFrom((InputStream) new C0095a(inputStream, g.t(i, inputStream)), kVar);
            return true;
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom */
        public abstract BuilderType mo26mergeFrom(g gVar, k kVar);

        @Override // 
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo32mergeFrom(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
            try {
                g gVarH = g.h(bArr, i, i2, false);
                m25mergeFrom(gVarH);
                gVarH.a(0);
                return this;
            } catch (InvalidProtocolBufferException e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e2);
            }
        }

        public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
            Charset charset = r.a;
            iterable.getClass();
            if (!(iterable instanceof jq1)) {
                if (iterable instanceof tk2) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    addAllCheckingNulls(iterable, list);
                    return;
                }
            }
            List<?> listV = ((jq1) iterable).V();
            jq1 jq1Var = (jq1) list;
            int size = list.size();
            for (Object obj : listV) {
                if (obj == null) {
                    StringBuilder sbA = p12.a("Element at index ");
                    sbA.append(jq1Var.size() - size);
                    sbA.append(" is null.");
                    String string = sbA.toString();
                    int size2 = jq1Var.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            throw new NullPointerException(string);
                        }
                        jq1Var.remove(size2);
                    }
                } else if (obj instanceof jt) {
                    jq1Var.a0((jt) obj);
                } else {
                    jq1Var.add((String) obj);
                }
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.a$a$a, reason: collision with other inner class name */
        public static final class C0095a extends FilterInputStream {
            public int a;

            public C0095a(InputStream inputStream, int i) {
                super(inputStream);
                this.a = i;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int available() {
                return Math.min(super.available(), this.a);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read() throws IOException {
                if (this.a <= 0) {
                    return -1;
                }
                int i = super.read();
                if (i >= 0) {
                    this.a--;
                }
                return i;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final long skip(long j) throws IOException {
                long jSkip = super.skip(Math.min(j, this.a));
                if (jSkip >= 0) {
                    this.a = (int) (((long) this.a) - jSkip);
                }
                return jSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read(byte[] bArr, int i, int i2) throws IOException {
                int i3 = this.a;
                if (i3 <= 0) {
                    return -1;
                }
                int i4 = super.read(bArr, i, Math.min(i2, i3));
                if (i4 >= 0) {
                    this.a -= i4;
                }
                return i4;
            }
        }

        public boolean mergeDelimitedFrom(InputStream inputStream) {
            return mergeDelimitedFrom(inputStream, k.a());
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo33mergeFrom(byte[] bArr, int i, int i2, k kVar) throws InvalidProtocolBufferException {
            try {
                g gVarH = g.h(bArr, i, i2, false);
                mo26mergeFrom(gVarH, kVar);
                gVarH.a(0);
                return this;
            } catch (InvalidProtocolBufferException e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e2);
            }
        }

        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType m25mergeFrom(g gVar) {
            return (BuilderType) mo26mergeFrom(gVar, k.a());
        }

        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType m29mergeFrom(jt jtVar) throws InvalidProtocolBufferException {
            try {
                g gVarY = jtVar.y();
                m25mergeFrom(gVarY);
                gVarY.a(0);
                return this;
            } catch (InvalidProtocolBufferException e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e2);
            }
        }

        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType m30mergeFrom(jt jtVar, k kVar) throws InvalidProtocolBufferException {
            try {
                g gVarY = jtVar.y();
                mo26mergeFrom(gVarY, kVar);
                gVarY.a(0);
                return this;
            } catch (InvalidProtocolBufferException e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e2);
            }
        }

        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType m31mergeFrom(byte[] bArr) {
            return (BuilderType) mo32mergeFrom(bArr, 0, bArr.length);
        }

        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType m34mergeFrom(byte[] bArr, k kVar) {
            return (BuilderType) mo33mergeFrom(bArr, 0, bArr.length, kVar);
        }

        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType m27mergeFrom(InputStream inputStream) {
            g gVarF = g.f(inputStream);
            m25mergeFrom(gVarF);
            gVarF.a(0);
            return this;
        }

        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType m28mergeFrom(InputStream inputStream, k kVar) {
            g gVarF = g.f(inputStream);
            mo26mergeFrom(gVarF, kVar);
            gVarF.a(0);
            return this;
        }

        @Override // com.google.protobuf.b0.a
        public BuilderType mergeFrom(b0 b0Var) {
            if (getDefaultInstanceForType().getClass().isInstance(b0Var)) {
                return (BuilderType) internalMergeFrom((a) b0Var);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        AbstractC0094a.addAll((Iterable) iterable, (List) collection);
    }

    public static void checkByteStringIsUtf8(jt jtVar) {
        if (!jtVar.j()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    private String getSerializingExceptionMessage(String str) {
        StringBuilder sbA = p12.a("Serializing ");
        sbA.append(getClass().getName());
        sbA.append(" to a ");
        sbA.append(str);
        sbA.append(" threw an IOException (should never happen).");
        return sbA.toString();
    }

    public int getMemoizedSerializedSize() {
        throw new UnsupportedOperationException();
    }

    public int getSerializedSize(i0 i0Var) {
        int memoizedSerializedSize = getMemoizedSerializedSize();
        if (memoizedSerializedSize != -1) {
            return memoizedSerializedSize;
        }
        int iJ = i0Var.j(this);
        setMemoizedSerializedSize(iJ);
        return iJ;
    }

    public UninitializedMessageException newUninitializedMessageException() {
        return new UninitializedMessageException();
    }

    public void setMemoizedSerializedSize(int i) {
        throw new UnsupportedOperationException();
    }

    public byte[] toByteArray() {
        try {
            int serializedSize = getSerializedSize();
            byte[] bArr = new byte[serializedSize];
            Logger logger = CodedOutputStream.c;
            CodedOutputStream.c cVar = new CodedOutputStream.c(bArr, serializedSize);
            writeTo(cVar);
            if (cVar.f - cVar.g == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException(getSerializingExceptionMessage("byte array"), e);
        }
    }

    @Override // com.google.protobuf.b0
    public jt toByteString() {
        try {
            int serializedSize = getSerializedSize();
            jt.h hVar = jt.b;
            byte[] bArr = new byte[serializedSize];
            Logger logger = CodedOutputStream.c;
            CodedOutputStream.c cVar = new CodedOutputStream.c(bArr, serializedSize);
            writeTo(cVar);
            if (cVar.f - cVar.g == 0) {
                return new jt.h(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException(getSerializingExceptionMessage("ByteString"), e);
        }
    }

    public void writeDelimitedTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        int I = CodedOutputStream.I(serializedSize) + serializedSize;
        if (I > 4096) {
            I = 4096;
        }
        CodedOutputStream.d dVar = new CodedOutputStream.d(outputStream, I);
        dVar.g0(serializedSize);
        writeTo(dVar);
        if (dVar.g > 0) {
            dVar.o0();
        }
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        Logger logger = CodedOutputStream.c;
        if (serializedSize > 4096) {
            serializedSize = 4096;
        }
        CodedOutputStream.d dVar = new CodedOutputStream.d(outputStream, serializedSize);
        writeTo(dVar);
        if (dVar.g > 0) {
            dVar.o0();
        }
    }

    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        AbstractC0094a.addAll((Iterable) iterable, (List) list);
    }
}
