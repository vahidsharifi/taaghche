package com.squareup.okhttp.internal.spdy;

import androidx.exifinterface.media.ExifInterface;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.internal.spdy.FrameReader;
import com.squareup.okhttp.internal.spdy.a;
import defpackage.fs;
import defpackage.h0;
import defpackage.hd3;
import defpackage.is;
import defpackage.js;
import defpackage.kt;
import defpackage.ll3;
import defpackage.p12;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class Http2 implements Variant {
    public static final byte FLAG_ACK = 1;
    public static final byte FLAG_COMPRESSED = 32;
    public static final byte FLAG_END_HEADERS = 4;
    public static final byte FLAG_END_PUSH_PROMISE = 4;
    public static final byte FLAG_END_STREAM = 1;
    public static final byte FLAG_NONE = 0;
    public static final byte FLAG_PADDED = 8;
    public static final byte FLAG_PRIORITY = 32;
    public static final int INITIAL_MAX_FRAME_SIZE = 16384;
    public static final byte TYPE_CONTINUATION = 9;
    public static final byte TYPE_DATA = 0;
    public static final byte TYPE_GOAWAY = 7;
    public static final byte TYPE_HEADERS = 1;
    public static final byte TYPE_PING = 6;
    public static final byte TYPE_PRIORITY = 2;
    public static final byte TYPE_PUSH_PROMISE = 5;
    public static final byte TYPE_RST_STREAM = 3;
    public static final byte TYPE_SETTINGS = 4;
    public static final byte TYPE_WINDOW_UPDATE = 8;
    private static final Logger logger = Logger.getLogger(b.class.getName());
    private static final kt CONNECTION_PREFACE = kt.i("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    public static final class a implements hd3 {
        public final js a;
        public int b;
        public byte c;
        public int d;
        public int e;
        public short f;

        public a(js jsVar) {
            this.a = jsVar;
        }

        @Override // defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // defpackage.hd3
        public final long f(fs fsVar, long j) throws IOException {
            int i;
            int i2;
            do {
                int i3 = this.e;
                if (i3 != 0) {
                    long jF = this.a.f(fsVar, Math.min(j, i3));
                    if (jF == -1) {
                        return -1L;
                    }
                    this.e = (int) (((long) this.e) - jF);
                    return jF;
                }
                this.a.skip(this.f);
                this.f = (short) 0;
                if ((this.c & 4) != 0) {
                    return -1L;
                }
                i = this.d;
                int medium = Http2.readMedium(this.a);
                this.e = medium;
                this.b = medium;
                byte b = (byte) (this.a.readByte() & ExifInterface.MARKER);
                this.c = (byte) (this.a.readByte() & ExifInterface.MARKER);
                if (Http2.logger.isLoggable(Level.FINE)) {
                    Http2.logger.fine(b.a(true, this.d, this.b, b, this.c));
                }
                i2 = this.a.readInt() & Integer.MAX_VALUE;
                this.d = i2;
                if (b != 9) {
                    throw Http2.ioException("%s != TYPE_CONTINUATION", Byte.valueOf(b));
                }
            } while (i2 == i);
            throw Http2.ioException("TYPE_CONTINUATION streamId changed", new Object[0]);
        }

        @Override // defpackage.hd3
        public final ll3 timeout() {
            return this.a.timeout();
        }
    }

    public static final class b {
        public static final String[] a = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        public static final String[] b = new String[64];
        public static final String[] c = new String[256];

        static {
            int i = 0;
            int i2 = 0;
            while (true) {
                String[] strArr = c;
                if (i2 >= strArr.length) {
                    break;
                }
                strArr[i2] = String.format("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
                i2++;
            }
            String[] strArr2 = b;
            strArr2[0] = "";
            strArr2[1] = "END_STREAM";
            int[] iArr = {1};
            strArr2[8] = "PADDED";
            for (int i3 = 0; i3 < 1; i3++) {
                int i4 = iArr[i3];
                String[] strArr3 = b;
                strArr3[i4 | 8] = h0.a(new StringBuilder(), strArr3[i4], "|PADDED");
            }
            String[] strArr4 = b;
            strArr4[4] = "END_HEADERS";
            strArr4[32] = "PRIORITY";
            strArr4[36] = "END_HEADERS|PRIORITY";
            int[] iArr2 = {4, 32, 36};
            for (int i5 = 0; i5 < 3; i5++) {
                int i6 = iArr2[i5];
                for (int i7 = 0; i7 < 1; i7++) {
                    int i8 = iArr[i7];
                    String[] strArr5 = b;
                    int i9 = i8 | i6;
                    strArr5[i9] = strArr5[i8] + '|' + strArr5[i6];
                    StringBuilder sb = new StringBuilder();
                    sb.append(strArr5[i8]);
                    sb.append('|');
                    strArr5[i9 | 8] = h0.a(sb, strArr5[i6], "|PADDED");
                }
            }
            while (true) {
                String[] strArr6 = b;
                if (i >= strArr6.length) {
                    return;
                }
                if (strArr6[i] == null) {
                    strArr6[i] = c[i];
                }
                i++;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0069  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static java.lang.String a(boolean r9, int r10, int r11, byte r12, byte r13) {
            /*
                java.lang.String[] r0 = com.squareup.okhttp.internal.spdy.Http2.b.a
                r1 = 0
                r2 = 1
                r3 = 10
                if (r12 >= r3) goto Lb
                r0 = r0[r12]
                goto L19
            Lb:
                java.lang.Object[] r0 = new java.lang.Object[r2]
                java.lang.Byte r3 = java.lang.Byte.valueOf(r12)
                r0[r1] = r3
                java.lang.String r3 = "0x%02x"
                java.lang.String r0 = java.lang.String.format(r3, r0)
            L19:
                r3 = 5
                r4 = 3
                r5 = 2
                r6 = 4
                if (r13 != 0) goto L22
                java.lang.String r12 = ""
                goto L6d
            L22:
                if (r12 == r5) goto L69
                if (r12 == r4) goto L69
                if (r12 == r6) goto L5f
                r7 = 6
                if (r12 == r7) goto L5f
                r7 = 7
                if (r12 == r7) goto L69
                r7 = 8
                if (r12 == r7) goto L69
                java.lang.String[] r7 = com.squareup.okhttp.internal.spdy.Http2.b.b
                r8 = 64
                if (r13 >= r8) goto L3b
                r7 = r7[r13]
                goto L3f
            L3b:
                java.lang.String[] r7 = com.squareup.okhttp.internal.spdy.Http2.b.c
                r7 = r7[r13]
            L3f:
                if (r12 != r3) goto L4e
                r8 = r13 & 4
                if (r8 == 0) goto L4e
                java.lang.String r12 = "HEADERS"
                java.lang.String r13 = "PUSH_PROMISE"
                java.lang.String r12 = r7.replace(r12, r13)
                goto L6d
            L4e:
                if (r12 != 0) goto L5d
                r12 = r13 & 32
                if (r12 == 0) goto L5d
                java.lang.String r12 = "PRIORITY"
                java.lang.String r13 = "COMPRESSED"
                java.lang.String r12 = r7.replace(r12, r13)
                goto L6d
            L5d:
                r12 = r7
                goto L6d
            L5f:
                if (r13 != r2) goto L64
                java.lang.String r12 = "ACK"
                goto L6d
            L64:
                java.lang.String[] r12 = com.squareup.okhttp.internal.spdy.Http2.b.c
                r12 = r12[r13]
                goto L6d
            L69:
                java.lang.String[] r12 = com.squareup.okhttp.internal.spdy.Http2.b.c
                r12 = r12[r13]
            L6d:
                java.lang.Object[] r13 = new java.lang.Object[r3]
                if (r9 == 0) goto L74
                java.lang.String r9 = "<<"
                goto L76
            L74:
                java.lang.String r9 = ">>"
            L76:
                r13[r1] = r9
                java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
                r13[r2] = r9
                java.lang.Integer r9 = java.lang.Integer.valueOf(r11)
                r13[r5] = r9
                r13[r4] = r0
                r13[r6] = r12
                java.lang.String r9 = "%s 0x%08x %5d %-13s %s"
                java.lang.String r9 = java.lang.String.format(r9, r13)
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.Http2.b.a(boolean, int, int, byte, byte):java.lang.String");
        }
    }

    public static final class c implements FrameReader {
        public final js a;
        public final a b;
        public final boolean c;
        public final a.C0103a d;

        public c(js jsVar, boolean z) {
            this.a = jsVar;
            this.c = z;
            a aVar = new a(jsVar);
            this.b = aVar;
            this.d = new a.C0103a(aVar);
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList, java.util.List<com.squareup.okhttp.internal.spdy.Header>] */
        /* JADX WARN: Type inference failed for: r3v13, types: [java.util.ArrayList, java.util.List<com.squareup.okhttp.internal.spdy.Header>] */
        /* JADX WARN: Type inference failed for: r4v7, types: [java.util.ArrayList, java.util.List<com.squareup.okhttp.internal.spdy.Header>] */
        /* JADX WARN: Type inference failed for: r5v10, types: [java.util.ArrayList, java.util.List<com.squareup.okhttp.internal.spdy.Header>] */
        /* JADX WARN: Type inference failed for: r5v9, types: [java.util.ArrayList, java.util.List<com.squareup.okhttp.internal.spdy.Header>] */
        public final List<Header> a(int i, short s, byte b, int i2) throws IOException {
            a aVar = this.b;
            aVar.e = i;
            aVar.b = i;
            aVar.f = s;
            aVar.c = b;
            aVar.d = i2;
            a.C0103a c0103a = this.d;
            while (!c0103a.b.q()) {
                int i3 = c0103a.b.readByte() & ExifInterface.MARKER;
                if (i3 == 128) {
                    throw new IOException("index == 0");
                }
                if ((i3 & 128) == 128) {
                    int iF = c0103a.f(i3, 127) - 1;
                    if (!(iF >= 0 && iF <= com.squareup.okhttp.internal.spdy.a.a.length + (-1))) {
                        int length = c0103a.f + 1 + (iF - com.squareup.okhttp.internal.spdy.a.a.length);
                        if (length >= 0) {
                            Header[] headerArr = c0103a.e;
                            if (length <= headerArr.length - 1) {
                                c0103a.a.add(headerArr[length]);
                            }
                        }
                        StringBuilder sbA = p12.a("Header index too large ");
                        sbA.append(iF + 1);
                        throw new IOException(sbA.toString());
                    }
                    c0103a.a.add(com.squareup.okhttp.internal.spdy.a.a[iF]);
                } else if (i3 == 64) {
                    kt ktVarE = c0103a.e();
                    com.squareup.okhttp.internal.spdy.a.a(ktVarE);
                    c0103a.d(new Header(ktVarE, c0103a.e()));
                } else if ((i3 & 64) == 64) {
                    c0103a.d(new Header(c0103a.c(c0103a.f(i3, 63) - 1), c0103a.e()));
                } else if ((i3 & 32) == 32) {
                    int iF2 = c0103a.f(i3, 31);
                    c0103a.d = iF2;
                    if (iF2 < 0 || iF2 > c0103a.c) {
                        StringBuilder sbA2 = p12.a("Invalid dynamic table size update ");
                        sbA2.append(c0103a.d);
                        throw new IOException(sbA2.toString());
                    }
                    int i4 = c0103a.h;
                    if (iF2 < i4) {
                        if (iF2 == 0) {
                            c0103a.a();
                        } else {
                            c0103a.b(i4 - iF2);
                        }
                    }
                } else if (i3 == 16 || i3 == 0) {
                    kt ktVarE2 = c0103a.e();
                    com.squareup.okhttp.internal.spdy.a.a(ktVarE2);
                    c0103a.a.add(new Header(ktVarE2, c0103a.e()));
                } else {
                    c0103a.a.add(new Header(c0103a.c(c0103a.f(i3, 15) - 1), c0103a.e()));
                }
            }
            a.C0103a c0103a2 = this.d;
            c0103a2.getClass();
            ArrayList arrayList = new ArrayList(c0103a2.a);
            c0103a2.a.clear();
            return arrayList;
        }

        public final void b(FrameReader.Handler handler, int i) {
            int i2 = this.a.readInt();
            handler.priority(i, i2 & Integer.MAX_VALUE, (this.a.readByte() & ExifInterface.MARKER) + 1, (Integer.MIN_VALUE & i2) != 0);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.a.close();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.squareup.okhttp.internal.spdy.FrameReader
        public final boolean nextFrame(FrameReader.Handler handler) throws IOException {
            try {
                this.a.Q(9L);
                int medium = Http2.readMedium(this.a);
                if (medium < 0 || medium > 16384) {
                    throw Http2.ioException("FRAME_SIZE_ERROR: %s", Integer.valueOf(medium));
                }
                byte b = (byte) (this.a.readByte() & ExifInterface.MARKER);
                byte b2 = (byte) (this.a.readByte() & ExifInterface.MARKER);
                int i = this.a.readInt() & Integer.MAX_VALUE;
                if (Http2.logger.isLoggable(Level.FINE)) {
                    Http2.logger.fine(b.a(true, i, medium, b, b2));
                }
                switch (b) {
                    case 0:
                        boolean z = (b2 & 1) != 0;
                        if ((b2 & 32) != 0) {
                            throw Http2.ioException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
                        }
                        short s = (b2 & 8) != 0 ? (short) (this.a.readByte() & ExifInterface.MARKER) : (short) 0;
                        handler.data(z, i, this.a, Http2.lengthWithoutPadding(medium, b2, s));
                        this.a.skip(s);
                        return true;
                    case 1:
                        if (i == 0) {
                            throw Http2.ioException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
                        }
                        boolean z2 = (b2 & 1) != 0;
                        short s2 = (b2 & 8) != 0 ? (short) (this.a.readByte() & ExifInterface.MARKER) : (short) 0;
                        if ((b2 & 32) != 0) {
                            b(handler, i);
                            medium -= 5;
                        }
                        handler.headers(false, z2, i, -1, a(Http2.lengthWithoutPadding(medium, b2, s2), s2, b2, i), HeadersMode.HTTP_20_HEADERS);
                        return true;
                    case 2:
                        if (medium != 5) {
                            throw Http2.ioException("TYPE_PRIORITY length: %d != 5", Integer.valueOf(medium));
                        }
                        if (i == 0) {
                            throw Http2.ioException("TYPE_PRIORITY streamId == 0", new Object[0]);
                        }
                        b(handler, i);
                        return true;
                    case 3:
                        if (medium != 4) {
                            throw Http2.ioException("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(medium));
                        }
                        if (i == 0) {
                            throw Http2.ioException("TYPE_RST_STREAM streamId == 0", new Object[0]);
                        }
                        int i2 = this.a.readInt();
                        ErrorCode errorCodeFromHttp2 = ErrorCode.fromHttp2(i2);
                        if (errorCodeFromHttp2 == null) {
                            throw Http2.ioException("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i2));
                        }
                        handler.rstStream(i, errorCodeFromHttp2);
                        return true;
                    case 4:
                        if (i != 0) {
                            throw Http2.ioException("TYPE_SETTINGS streamId != 0", new Object[0]);
                        }
                        if ((b2 & 1) != 0) {
                            if (medium != 0) {
                                throw Http2.ioException("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                            }
                            handler.ackSettings();
                        } else {
                            if (medium % 6 != 0) {
                                throw Http2.ioException("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(medium));
                            }
                            Settings settings = new Settings();
                            for (int i3 = 0; i3 < medium; i3 += 6) {
                                short s3 = this.a.readShort();
                                int i4 = this.a.readInt();
                                switch (s3) {
                                    case 1:
                                    case 6:
                                        break;
                                    case 2:
                                        if (i4 != 0 && i4 != 1) {
                                            throw Http2.ioException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                        }
                                        break;
                                        break;
                                    case 3:
                                        s3 = 4;
                                        break;
                                    case 4:
                                        s3 = 7;
                                        if (i4 < 0) {
                                            throw Http2.ioException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                        }
                                        break;
                                        break;
                                    case 5:
                                        if (i4 < 16384 || i4 > 16777215) {
                                            throw Http2.ioException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i4));
                                        }
                                        break;
                                        break;
                                    default:
                                        throw Http2.ioException("PROTOCOL_ERROR invalid settings id: %s", Short.valueOf(s3));
                                }
                                settings.set(s3, 0, i4);
                            }
                            handler.settings(false, settings);
                            if (settings.getHeaderTableSize() >= 0) {
                                a.C0103a c0103a = this.d;
                                int headerTableSize = settings.getHeaderTableSize();
                                c0103a.c = headerTableSize;
                                c0103a.d = headerTableSize;
                                int i5 = c0103a.h;
                                if (headerTableSize < i5) {
                                    if (headerTableSize == 0) {
                                        c0103a.a();
                                    } else {
                                        c0103a.b(i5 - headerTableSize);
                                    }
                                }
                            }
                        }
                        return true;
                    case 5:
                        if (i == 0) {
                            throw Http2.ioException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
                        }
                        short s4 = (b2 & 8) != 0 ? (short) (this.a.readByte() & ExifInterface.MARKER) : (short) 0;
                        handler.pushPromise(i, this.a.readInt() & Integer.MAX_VALUE, a(Http2.lengthWithoutPadding(medium - 4, b2, s4), s4, b2, i));
                        return true;
                    case 6:
                        if (medium != 8) {
                            throw Http2.ioException("TYPE_PING length != 8: %s", Integer.valueOf(medium));
                        }
                        if (i != 0) {
                            throw Http2.ioException("TYPE_PING streamId != 0", new Object[0]);
                        }
                        handler.ping((b2 & 1) != 0, this.a.readInt(), this.a.readInt());
                        return true;
                    case 7:
                        if (medium < 8) {
                            throw Http2.ioException("TYPE_GOAWAY length < 8: %s", Integer.valueOf(medium));
                        }
                        if (i != 0) {
                            throw Http2.ioException("TYPE_GOAWAY streamId != 0", new Object[0]);
                        }
                        int i6 = this.a.readInt();
                        int i7 = this.a.readInt();
                        int i8 = medium - 8;
                        ErrorCode errorCodeFromHttp22 = ErrorCode.fromHttp2(i7);
                        if (errorCodeFromHttp22 == null) {
                            throw Http2.ioException("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i7));
                        }
                        kt ktVarD = kt.e;
                        if (i8 > 0) {
                            ktVarD = this.a.d(i8);
                        }
                        handler.goAway(i6, errorCodeFromHttp22, ktVarD);
                        return true;
                    case 8:
                        if (medium != 4) {
                            throw Http2.ioException("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(medium));
                        }
                        long j = ((long) this.a.readInt()) & 2147483647L;
                        if (j == 0) {
                            throw Http2.ioException("windowSizeIncrement was 0", Long.valueOf(j));
                        }
                        handler.windowUpdate(i, j);
                        return true;
                    default:
                        this.a.skip(medium);
                        return true;
                }
            } catch (IOException unused) {
                return false;
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameReader
        public final void readConnectionPreface() throws IOException {
            if (this.c) {
                return;
            }
            kt ktVarD = this.a.d(Http2.CONNECTION_PREFACE.V());
            if (Http2.logger.isLoggable(Level.FINE)) {
                Http2.logger.fine(String.format("<< CONNECTION %s", ktVarD.l()));
            }
            if (!Http2.CONNECTION_PREFACE.equals(ktVarD)) {
                throw Http2.ioException("Expected a connection header but was %s", ktVarD.o0());
            }
        }
    }

    public static final class d implements FrameWriter {
        public final is a;
        public final boolean b;
        public final fs c;
        public final a.b d;
        public int e;
        public boolean f;

        public d(is isVar, boolean z) {
            this.a = isVar;
            this.b = z;
            fs fsVar = new fs();
            this.c = fsVar;
            this.d = new a.b(fsVar);
            this.e = 16384;
        }

        public final void a(int i, int i2, byte b, byte b2) {
            if (Http2.logger.isLoggable(Level.FINE)) {
                Http2.logger.fine(b.a(false, i, i2, b, b2));
            }
            int i3 = this.e;
            if (i2 > i3) {
                throw Http2.illegalArgument("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
            }
            if ((Integer.MIN_VALUE & i) != 0) {
                throw Http2.illegalArgument("reserved bit set: %s", Integer.valueOf(i));
            }
            Http2.writeMedium(this.a, i2);
            this.a.r(b & ExifInterface.MARKER);
            this.a.r(b2 & ExifInterface.MARKER);
            this.a.o(i & Integer.MAX_VALUE);
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void ackSettings(Settings settings) {
            if (this.f) {
                throw new IOException("closed");
            }
            this.e = settings.getMaxFrameSize(this.e);
            a(0, 0, (byte) 4, (byte) 1);
            this.a.flush();
        }

        public final void b(boolean z, int i, List<Header> list) throws IOException {
            if (this.f) {
                throw new IOException("closed");
            }
            if (this.c.b != 0) {
                throw new IllegalStateException();
            }
            this.d.b(list);
            long j = this.c.b;
            int iMin = (int) Math.min(this.e, j);
            long j2 = iMin;
            byte b = j == j2 ? (byte) 4 : (byte) 0;
            if (z) {
                b = (byte) (b | 1);
            }
            a(i, iMin, (byte) 1, b);
            this.a.write(this.c, j2);
            if (j > j2) {
                g(i, j - j2);
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() {
            this.f = true;
            this.a.close();
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void connectionPreface() {
            if (this.f) {
                throw new IOException("closed");
            }
            if (this.b) {
                if (Http2.logger.isLoggable(Level.FINE)) {
                    Http2.logger.fine(String.format(">> CONNECTION %s", Http2.CONNECTION_PREFACE.l()));
                }
                this.a.write(Http2.CONNECTION_PREFACE.n0());
                this.a.flush();
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void data(boolean z, int i, fs fsVar, int i2) {
            if (this.f) {
                throw new IOException("closed");
            }
            a(i, i2, (byte) 0, z ? (byte) 1 : (byte) 0);
            if (i2 > 0) {
                this.a.write(fsVar, i2);
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void flush() {
            if (this.f) {
                throw new IOException("closed");
            }
            this.a.flush();
        }

        public final void g(int i, long j) {
            while (j > 0) {
                int iMin = (int) Math.min(this.e, j);
                long j2 = iMin;
                j -= j2;
                a(i, iMin, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
                this.a.write(this.c, j2);
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void goAway(int i, ErrorCode errorCode, byte[] bArr) {
            if (this.f) {
                throw new IOException("closed");
            }
            if (errorCode.httpCode == -1) {
                throw Http2.illegalArgument("errorCode.httpCode == -1", new Object[0]);
            }
            a(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.a.o(i);
            this.a.o(errorCode.httpCode);
            if (bArr.length > 0) {
                this.a.write(bArr);
            }
            this.a.flush();
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void headers(int i, List<Header> list) {
            if (this.f) {
                throw new IOException("closed");
            }
            b(false, i, list);
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final int maxDataLength() {
            return this.e;
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void ping(boolean z, int i, int i2) {
            if (this.f) {
                throw new IOException("closed");
            }
            a(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.a.o(i);
            this.a.o(i2);
            this.a.flush();
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void pushPromise(int i, int i2, List<Header> list) {
            if (this.f) {
                throw new IOException("closed");
            }
            if (this.c.b != 0) {
                throw new IllegalStateException();
            }
            this.d.b(list);
            long j = this.c.b;
            int iMin = (int) Math.min(this.e - 4, j);
            long j2 = iMin;
            a(i, iMin + 4, (byte) 5, j == j2 ? (byte) 4 : (byte) 0);
            this.a.o(i2 & Integer.MAX_VALUE);
            this.a.write(this.c, j2);
            if (j > j2) {
                g(i, j - j2);
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void rstStream(int i, ErrorCode errorCode) {
            if (this.f) {
                throw new IOException("closed");
            }
            if (errorCode.spdyRstCode == -1) {
                throw new IllegalArgumentException();
            }
            a(i, 4, (byte) 3, (byte) 0);
            this.a.o(errorCode.httpCode);
            this.a.flush();
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void settings(Settings settings) {
            if (this.f) {
                throw new IOException("closed");
            }
            int i = 0;
            a(0, settings.size() * 6, (byte) 4, (byte) 0);
            while (i < 10) {
                if (settings.isSet(i)) {
                    this.a.n(i == 4 ? 3 : i == 7 ? 4 : i);
                    this.a.o(settings.get(i));
                }
                i++;
            }
            this.a.flush();
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void synReply(boolean z, int i, List<Header> list) {
            if (this.f) {
                throw new IOException("closed");
            }
            b(z, i, list);
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void synStream(boolean z, boolean z2, int i, int i2, List<Header> list) {
            if (z2) {
                throw new UnsupportedOperationException();
            }
            if (this.f) {
                throw new IOException("closed");
            }
            b(z, i, list);
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void windowUpdate(int i, long j) {
            if (this.f) {
                throw new IOException("closed");
            }
            if (j == 0 || j > 2147483647L) {
                throw Http2.illegalArgument("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
            }
            a(i, 4, (byte) 8, (byte) 0);
            this.a.o((int) j);
            this.a.flush();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IllegalArgumentException illegalArgument(String str, Object... objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IOException ioException(String str, Object... objArr) throws IOException {
        throw new IOException(String.format(str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int lengthWithoutPadding(int i, byte b2, short s) throws IOException {
        if ((b2 & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw ioException("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int readMedium(js jsVar) {
        return (jsVar.readByte() & ExifInterface.MARKER) | ((jsVar.readByte() & ExifInterface.MARKER) << 16) | ((jsVar.readByte() & ExifInterface.MARKER) << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void writeMedium(is isVar, int i) {
        isVar.r((i >>> 16) & 255);
        isVar.r((i >>> 8) & 255);
        isVar.r(i & 255);
    }

    @Override // com.squareup.okhttp.internal.spdy.Variant
    public Protocol getProtocol() {
        return Protocol.HTTP_2;
    }

    @Override // com.squareup.okhttp.internal.spdy.Variant
    public FrameReader newReader(js jsVar, boolean z) {
        return new c(jsVar, z);
    }

    @Override // com.squareup.okhttp.internal.spdy.Variant
    public FrameWriter newWriter(is isVar, boolean z) {
        return new d(isVar, z);
    }
}
