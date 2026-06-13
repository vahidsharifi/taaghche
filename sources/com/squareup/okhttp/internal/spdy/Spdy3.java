package com.squareup.okhttp.internal.spdy;

import androidx.core.view.ViewCompat;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.internal.Util;
import com.squareup.okhttp.internal.spdy.FrameReader;
import defpackage.ad0;
import defpackage.fj0;
import defpackage.fs;
import defpackage.g72;
import defpackage.is;
import defpackage.js;
import defpackage.kt;
import defpackage.sb2;
import defpackage.sq2;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.ProtocolException;
import java.util.List;
import java.util.logging.Logger;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes2.dex */
public final class Spdy3 implements Variant {
    public static final byte[] DICTIONARY;
    public static final int FLAG_FIN = 1;
    public static final int FLAG_UNIDIRECTIONAL = 2;
    public static final int TYPE_DATA = 0;
    public static final int TYPE_GOAWAY = 7;
    public static final int TYPE_HEADERS = 8;
    public static final int TYPE_PING = 6;
    public static final int TYPE_RST_STREAM = 3;
    public static final int TYPE_SETTINGS = 4;
    public static final int TYPE_SYN_REPLY = 2;
    public static final int TYPE_SYN_STREAM = 1;
    public static final int TYPE_WINDOW_UPDATE = 9;
    public static final int VERSION = 3;

    public static final class a implements FrameReader {
        public final js a;
        public final boolean b;
        public final g72 c;

        public a(js jsVar, boolean z) {
            this.a = jsVar;
            this.c = new g72(jsVar);
            this.b = z;
        }

        public static IOException a(String str, Object... objArr) throws IOException {
            throw new IOException(String.format(str, objArr));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.c.c.close();
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameReader
        public final boolean nextFrame(FrameReader.Handler handler) throws IOException {
            try {
                int i = this.a.readInt();
                int i2 = this.a.readInt();
                boolean z = (Integer.MIN_VALUE & i) != 0;
                int i3 = (i2 & ViewCompat.MEASURED_STATE_MASK) >>> 24;
                int i4 = i2 & ViewCompat.MEASURED_SIZE_MASK;
                if (!z) {
                    handler.data((i3 & 1) != 0, i & Integer.MAX_VALUE, this.a, i4);
                    return true;
                }
                int i5 = (2147418112 & i) >>> 16;
                int i6 = i & 65535;
                if (i5 != 3) {
                    throw new ProtocolException(ad0.d("version != 3: ", i5));
                }
                switch (i6) {
                    case 1:
                        int i7 = this.a.readInt() & Integer.MAX_VALUE;
                        int i8 = this.a.readInt() & Integer.MAX_VALUE;
                        this.a.readShort();
                        handler.headers((i3 & 2) != 0, (i3 & 1) != 0, i7, i8, this.c.a(i4 - 10), HeadersMode.SPDY_SYN_STREAM);
                        return true;
                    case 2:
                        handler.headers(false, (i3 & 1) != 0, this.a.readInt() & Integer.MAX_VALUE, -1, this.c.a(i4 - 4), HeadersMode.SPDY_REPLY);
                        return true;
                    case 3:
                        if (i4 != 8) {
                            a("TYPE_RST_STREAM length: %d != 8", Integer.valueOf(i4));
                            throw null;
                        }
                        int i9 = this.a.readInt() & Integer.MAX_VALUE;
                        int i10 = this.a.readInt();
                        ErrorCode errorCodeFromSpdy3Rst = ErrorCode.fromSpdy3Rst(i10);
                        if (errorCodeFromSpdy3Rst != null) {
                            handler.rstStream(i9, errorCodeFromSpdy3Rst);
                            return true;
                        }
                        a("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i10));
                        throw null;
                    case 4:
                        int i11 = this.a.readInt();
                        if (i4 != (i11 * 8) + 4) {
                            a("TYPE_SETTINGS length: %d != 4 + 8 * %d", Integer.valueOf(i4), Integer.valueOf(i11));
                            throw null;
                        }
                        Settings settings = new Settings();
                        for (int i12 = 0; i12 < i11; i12++) {
                            int i13 = this.a.readInt();
                            settings.set(i13 & ViewCompat.MEASURED_SIZE_MASK, (i13 & ViewCompat.MEASURED_STATE_MASK) >>> 24, this.a.readInt());
                        }
                        handler.settings((i3 & 1) != 0, settings);
                        return true;
                    case 5:
                    default:
                        this.a.skip(i4);
                        return true;
                    case 6:
                        if (i4 != 4) {
                            a("TYPE_PING length: %d != 4", Integer.valueOf(i4));
                            throw null;
                        }
                        int i14 = this.a.readInt();
                        handler.ping(this.b == ((i14 & 1) == 1), i14, 0);
                        return true;
                    case 7:
                        if (i4 != 8) {
                            a("TYPE_GOAWAY length: %d != 8", Integer.valueOf(i4));
                            throw null;
                        }
                        int i15 = this.a.readInt() & Integer.MAX_VALUE;
                        int i16 = this.a.readInt();
                        ErrorCode errorCodeFromSpdyGoAway = ErrorCode.fromSpdyGoAway(i16);
                        if (errorCodeFromSpdyGoAway != null) {
                            handler.goAway(i15, errorCodeFromSpdyGoAway, kt.e);
                            return true;
                        }
                        a("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i16));
                        throw null;
                    case 8:
                        handler.headers(false, false, this.a.readInt() & Integer.MAX_VALUE, -1, this.c.a(i4 - 4), HeadersMode.SPDY_HEADERS);
                        return true;
                    case 9:
                        if (i4 != 8) {
                            a("TYPE_WINDOW_UPDATE length: %d != 8", Integer.valueOf(i4));
                            throw null;
                        }
                        int i17 = this.a.readInt() & Integer.MAX_VALUE;
                        long j = this.a.readInt() & Integer.MAX_VALUE;
                        if (j != 0) {
                            handler.windowUpdate(i17, j);
                            return true;
                        }
                        a("windowSizeIncrement was 0", Long.valueOf(j));
                        throw null;
                }
            } catch (IOException unused) {
                return false;
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameReader
        public final void readConnectionPreface() {
        }
    }

    public static final class b implements FrameWriter {
        public final is a;
        public final fs b;
        public final sq2 c;
        public final boolean d;
        public boolean e;

        public b(is isVar, boolean z) {
            this.a = isVar;
            this.d = z;
            Deflater deflater = new Deflater();
            deflater.setDictionary(Spdy3.DICTIONARY);
            fs fsVar = new fs();
            this.b = fsVar;
            fj0 fj0Var = new fj0(fsVar, deflater);
            Logger logger = sb2.a;
            this.c = new sq2(fj0Var);
        }

        public final void a(int i, int i2, fs fsVar, int i3) throws IOException {
            if (this.e) {
                throw new IOException("closed");
            }
            long j = i3;
            if (j > 16777215) {
                throw new IllegalArgumentException(ad0.d("FRAME_TOO_LARGE max size is 16Mib: ", i3));
            }
            this.a.o(i & Integer.MAX_VALUE);
            this.a.o(((i2 & 255) << 24) | (16777215 & i3));
            if (i3 > 0) {
                this.a.write(fsVar, j);
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final void ackSettings(Settings settings) {
        }

        public final void b(List<Header> list) {
            if (this.b.b != 0) {
                throw new IllegalStateException();
            }
            this.c.o(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                kt ktVar = list.get(i).name;
                this.c.o(ktVar.V());
                this.c.G(ktVar);
                kt ktVar2 = list.get(i).value;
                this.c.o(ktVar2.V());
                this.c.G(ktVar2);
            }
            this.c.flush();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() {
            this.e = true;
            Util.closeAll(this.a, this.c);
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void connectionPreface() {
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void data(boolean z, int i, fs fsVar, int i2) {
            a(i, z ? 1 : 0, fsVar, i2);
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void flush() {
            if (this.e) {
                throw new IOException("closed");
            }
            this.a.flush();
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void goAway(int i, ErrorCode errorCode, byte[] bArr) {
            if (this.e) {
                throw new IOException("closed");
            }
            if (errorCode.spdyGoAwayCode == -1) {
                throw new IllegalArgumentException("errorCode.spdyGoAwayCode == -1");
            }
            this.a.o(-2147287033);
            this.a.o(8);
            this.a.o(i);
            this.a.o(errorCode.spdyGoAwayCode);
            this.a.flush();
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void headers(int i, List<Header> list) {
            if (this.e) {
                throw new IOException("closed");
            }
            b(list);
            int i2 = (int) (this.b.b + 4);
            this.a.o(-2147287032);
            this.a.o((i2 & ViewCompat.MEASURED_SIZE_MASK) | 0);
            this.a.o(i & Integer.MAX_VALUE);
            this.a.v(this.b);
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final int maxDataLength() {
            return 16383;
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void ping(boolean z, int i, int i2) {
            if (this.e) {
                throw new IOException("closed");
            }
            if (z != (this.d != ((i & 1) == 1))) {
                throw new IllegalArgumentException("payload != reply");
            }
            this.a.o(-2147287034);
            this.a.o(4);
            this.a.o(i);
            this.a.flush();
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final void pushPromise(int i, int i2, List<Header> list) {
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void rstStream(int i, ErrorCode errorCode) {
            if (this.e) {
                throw new IOException("closed");
            }
            if (errorCode.spdyRstCode == -1) {
                throw new IllegalArgumentException();
            }
            this.a.o(-2147287037);
            this.a.o(8);
            this.a.o(i & Integer.MAX_VALUE);
            this.a.o(errorCode.spdyRstCode);
            this.a.flush();
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void settings(Settings settings) {
            if (this.e) {
                throw new IOException("closed");
            }
            int size = settings.size();
            this.a.o(-2147287036);
            this.a.o((((size * 8) + 4) & ViewCompat.MEASURED_SIZE_MASK) | 0);
            this.a.o(size);
            for (int i = 0; i <= 10; i++) {
                if (settings.isSet(i)) {
                    this.a.o(((settings.flags(i) & 255) << 24) | (i & ViewCompat.MEASURED_SIZE_MASK));
                    this.a.o(settings.get(i));
                }
            }
            this.a.flush();
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void synReply(boolean z, int i, List<Header> list) {
            if (this.e) {
                throw new IOException("closed");
            }
            b(list);
            int i2 = z ? 1 : 0;
            int i3 = (int) (this.b.b + 4);
            this.a.o(-2147287038);
            this.a.o(((i2 & 255) << 24) | (i3 & ViewCompat.MEASURED_SIZE_MASK));
            this.a.o(i & Integer.MAX_VALUE);
            this.a.v(this.b);
            this.a.flush();
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void synStream(boolean z, boolean z2, int i, int i2, List<Header> list) {
            if (this.e) {
                throw new IOException("closed");
            }
            b(list);
            int i3 = (int) (this.b.b + 10);
            int i4 = (z ? 1 : 0) | (z2 ? 2 : 0);
            this.a.o(-2147287039);
            this.a.o(((i4 & 255) << 24) | (i3 & ViewCompat.MEASURED_SIZE_MASK));
            this.a.o(i & Integer.MAX_VALUE);
            this.a.o(Integer.MAX_VALUE & i2);
            this.a.n(0);
            this.a.v(this.b);
            this.a.flush();
        }

        @Override // com.squareup.okhttp.internal.spdy.FrameWriter
        public final synchronized void windowUpdate(int i, long j) {
            if (this.e) {
                throw new IOException("closed");
            }
            if (j == 0 || j > 2147483647L) {
                throw new IllegalArgumentException("windowSizeIncrement must be between 1 and 0x7fffffff: " + j);
            }
            this.a.o(-2147287031);
            this.a.o(8);
            this.a.o(i);
            this.a.o((int) j);
            this.a.flush();
        }
    }

    static {
        try {
            DICTIONARY = "\u0000\u0000\u0000\u0007options\u0000\u0000\u0000\u0004head\u0000\u0000\u0000\u0004post\u0000\u0000\u0000\u0003put\u0000\u0000\u0000\u0006delete\u0000\u0000\u0000\u0005trace\u0000\u0000\u0000\u0006accept\u0000\u0000\u0000\u000eaccept-charset\u0000\u0000\u0000\u000faccept-encoding\u0000\u0000\u0000\u000faccept-language\u0000\u0000\u0000\raccept-ranges\u0000\u0000\u0000\u0003age\u0000\u0000\u0000\u0005allow\u0000\u0000\u0000\rauthorization\u0000\u0000\u0000\rcache-control\u0000\u0000\u0000\nconnection\u0000\u0000\u0000\fcontent-base\u0000\u0000\u0000\u0010content-encoding\u0000\u0000\u0000\u0010content-language\u0000\u0000\u0000\u000econtent-length\u0000\u0000\u0000\u0010content-location\u0000\u0000\u0000\u000bcontent-md5\u0000\u0000\u0000\rcontent-range\u0000\u0000\u0000\fcontent-type\u0000\u0000\u0000\u0004date\u0000\u0000\u0000\u0004etag\u0000\u0000\u0000\u0006expect\u0000\u0000\u0000\u0007expires\u0000\u0000\u0000\u0004from\u0000\u0000\u0000\u0004host\u0000\u0000\u0000\bif-match\u0000\u0000\u0000\u0011if-modified-since\u0000\u0000\u0000\rif-none-match\u0000\u0000\u0000\bif-range\u0000\u0000\u0000\u0013if-unmodified-since\u0000\u0000\u0000\rlast-modified\u0000\u0000\u0000\blocation\u0000\u0000\u0000\fmax-forwards\u0000\u0000\u0000\u0006pragma\u0000\u0000\u0000\u0012proxy-authenticate\u0000\u0000\u0000\u0013proxy-authorization\u0000\u0000\u0000\u0005range\u0000\u0000\u0000\u0007referer\u0000\u0000\u0000\u000bretry-after\u0000\u0000\u0000\u0006server\u0000\u0000\u0000\u0002te\u0000\u0000\u0000\u0007trailer\u0000\u0000\u0000\u0011transfer-encoding\u0000\u0000\u0000\u0007upgrade\u0000\u0000\u0000\nuser-agent\u0000\u0000\u0000\u0004vary\u0000\u0000\u0000\u0003via\u0000\u0000\u0000\u0007warning\u0000\u0000\u0000\u0010www-authenticate\u0000\u0000\u0000\u0006method\u0000\u0000\u0000\u0003get\u0000\u0000\u0000\u0006status\u0000\u0000\u0000\u0006200 OK\u0000\u0000\u0000\u0007version\u0000\u0000\u0000\bHTTP/1.1\u0000\u0000\u0000\u0003url\u0000\u0000\u0000\u0006public\u0000\u0000\u0000\nset-cookie\u0000\u0000\u0000\nkeep-alive\u0000\u0000\u0000\u0006origin100101201202205206300302303304305306307402405406407408409410411412413414415416417502504505203 Non-Authoritative Information204 No Content301 Moved Permanently400 Bad Request401 Unauthorized403 Forbidden404 Not Found500 Internal Server Error501 Not Implemented503 Service UnavailableJan Feb Mar Apr May Jun Jul Aug Sept Oct Nov Dec 00:00:00 Mon, Tue, Wed, Thu, Fri, Sat, Sun, GMTchunked,text/html,image/png,image/jpg,image/gif,application/xml,application/xhtml+xml,text/plain,text/javascript,publicprivatemax-age=gzip,deflate,sdchcharset=utf-8charset=iso-8859-1,utf-,*,enq=0.".getBytes(Util.UTF_8.name());
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }

    @Override // com.squareup.okhttp.internal.spdy.Variant
    public Protocol getProtocol() {
        return Protocol.SPDY_3;
    }

    @Override // com.squareup.okhttp.internal.spdy.Variant
    public FrameReader newReader(js jsVar, boolean z) {
        return new a(jsVar, z);
    }

    @Override // com.squareup.okhttp.internal.spdy.Variant
    public FrameWriter newWriter(is isVar, boolean z) {
        return new b(isVar, z);
    }
}
