package com.squareup.okhttp;

import com.google.android.exoplayer2.util.FileTypes;
import com.squareup.okhttp.Headers;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.internal.DiskLruCache;
import com.squareup.okhttp.internal.InternalCache;
import com.squareup.okhttp.internal.Util;
import com.squareup.okhttp.internal.http.CacheRequest;
import com.squareup.okhttp.internal.http.CacheStrategy;
import com.squareup.okhttp.internal.http.HttpMethod;
import com.squareup.okhttp.internal.http.OkHeaders;
import com.squareup.okhttp.internal.http.StatusLine;
import com.squareup.okhttp.internal.io.FileSystem;
import defpackage.dc3;
import defpackage.fs;
import defpackage.hd3;
import defpackage.is;
import defpackage.j21;
import defpackage.js;
import defpackage.k21;
import defpackage.kt;
import defpackage.sb2;
import defpackage.sq2;
import defpackage.tq2;
import fs.b;
import java.io.File;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class Cache {
    private static final int ENTRY_BODY = 1;
    private static final int ENTRY_COUNT = 2;
    private static final int ENTRY_METADATA = 0;
    private static final int VERSION = 201105;
    private final DiskLruCache cache;
    private int hitCount;
    public final InternalCache internalCache = new a();
    private int networkCount;
    private int requestCount;
    private int writeAbortCount;
    private int writeSuccessCount;

    public class a implements InternalCache {
        public a() {
        }

        @Override // com.squareup.okhttp.internal.InternalCache
        public final Response get(Request request) {
            return Cache.this.get(request);
        }

        @Override // com.squareup.okhttp.internal.InternalCache
        public final CacheRequest put(Response response) {
            return Cache.this.put(response);
        }

        @Override // com.squareup.okhttp.internal.InternalCache
        public final void remove(Request request) {
            Cache.this.remove(request);
        }

        @Override // com.squareup.okhttp.internal.InternalCache
        public final void trackConditionalCacheHit() {
            Cache.this.trackConditionalCacheHit();
        }

        @Override // com.squareup.okhttp.internal.InternalCache
        public final void trackResponse(CacheStrategy cacheStrategy) {
            Cache.this.trackResponse(cacheStrategy);
        }

        @Override // com.squareup.okhttp.internal.InternalCache
        public final void update(Response response, Response response2) {
            Cache.this.update(response, response2);
        }
    }

    public class b implements Iterator<String> {
        public final Iterator<DiskLruCache.Snapshot> a;
        public String b;
        public boolean c;

        public b(Cache cache) {
            this.a = cache.cache.snapshots();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.b != null) {
                return true;
            }
            this.c = false;
            while (this.a.hasNext()) {
                DiskLruCache.Snapshot next = this.a.next();
                try {
                    hd3 source = next.getSource(0);
                    Logger logger = sb2.a;
                    this.b = new tq2(source).K();
                    return true;
                } catch (IOException unused) {
                } finally {
                    next.close();
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public final String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.b;
            this.b = null;
            this.c = true;
            return str;
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.c) {
                throw new IllegalStateException("remove() before next()");
            }
            this.a.remove();
        }
    }

    public final class c implements CacheRequest {
        public final DiskLruCache.Editor a;
        public dc3 b;
        public boolean c;
        public a d;

        public class a extends j21 {
            public final /* synthetic */ DiskLruCache.Editor b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(dc3 dc3Var, DiskLruCache.Editor editor) {
                super(dc3Var);
                this.b = editor;
            }

            @Override // defpackage.j21, defpackage.dc3, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                synchronized (Cache.this) {
                    c cVar = c.this;
                    if (cVar.c) {
                        return;
                    }
                    cVar.c = true;
                    Cache.access$808(Cache.this);
                    super.close();
                    this.b.commit();
                }
            }
        }

        public c(DiskLruCache.Editor editor) {
            this.a = editor;
            dc3 dc3VarNewSink = editor.newSink(1);
            this.b = dc3VarNewSink;
            this.d = new a(dc3VarNewSink, editor);
        }

        @Override // com.squareup.okhttp.internal.http.CacheRequest
        public final void abort() {
            synchronized (Cache.this) {
                if (this.c) {
                    return;
                }
                this.c = true;
                Cache.access$908(Cache.this);
                Util.closeQuietly(this.b);
                try {
                    this.a.abort();
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.squareup.okhttp.internal.http.CacheRequest
        public final dc3 body() {
            return this.d;
        }
    }

    public static class d extends ResponseBody {
        public final DiskLruCache.Snapshot a;
        public final tq2 b;
        public final String c;
        public final String d;

        public class a extends k21 {
            public final /* synthetic */ DiskLruCache.Snapshot b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(hd3 hd3Var, DiskLruCache.Snapshot snapshot) {
                super(hd3Var);
                this.b = snapshot;
            }

            @Override // defpackage.k21, defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                this.b.close();
                super.close();
            }
        }

        public d(DiskLruCache.Snapshot snapshot, String str, String str2) {
            this.a = snapshot;
            this.c = str;
            this.d = str2;
            a aVar = new a(snapshot.getSource(1), snapshot);
            Logger logger = sb2.a;
            this.b = new tq2(aVar);
        }

        @Override // com.squareup.okhttp.ResponseBody
        public final long contentLength() {
            try {
                String str = this.d;
                if (str != null) {
                    return Long.parseLong(str);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // com.squareup.okhttp.ResponseBody
        public final MediaType contentType() {
            String str = this.c;
            if (str != null) {
                return MediaType.parse(str);
            }
            return null;
        }

        @Override // com.squareup.okhttp.ResponseBody
        public final js source() {
            return this.b;
        }
    }

    public Cache(File file, long j) {
        this.cache = DiskLruCache.create(FileSystem.SYSTEM, file, VERSION, 2, j);
    }

    private void abortQuietly(DiskLruCache.Editor editor) {
        if (editor != null) {
            try {
                editor.abort();
            } catch (IOException unused) {
            }
        }
    }

    public static /* synthetic */ int access$808(Cache cache) {
        int i = cache.writeSuccessCount;
        cache.writeSuccessCount = i + 1;
        return i;
    }

    public static /* synthetic */ int access$908(Cache cache) {
        int i = cache.writeAbortCount;
        cache.writeAbortCount = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CacheRequest put(Response response) {
        DiskLruCache.Editor editorEdit;
        String strMethod = response.request().method();
        if (HttpMethod.invalidatesCache(response.request().method())) {
            try {
                remove(response.request());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!strMethod.equals("GET") || OkHeaders.hasVaryAll(response)) {
            return null;
        }
        e eVar = new e(response);
        try {
            editorEdit = this.cache.edit(urlToKey(response.request()));
            if (editorEdit == null) {
                return null;
            }
            try {
                eVar.c(editorEdit);
                return new c(editorEdit);
            } catch (IOException unused2) {
                abortQuietly(editorEdit);
                return null;
            }
        } catch (IOException unused3) {
            editorEdit = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int readInt(js jsVar) throws IOException {
        try {
            long jZ = jsVar.z();
            String strK = jsVar.K();
            if (jZ >= 0 && jZ <= 2147483647L && strK.isEmpty()) {
                return (int) jZ;
            }
            throw new IOException("expected an int but was \"" + jZ + strK + "\"");
        } catch (NumberFormatException e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void remove(Request request) {
        this.cache.remove(urlToKey(request));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void trackConditionalCacheHit() {
        this.hitCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void trackResponse(CacheStrategy cacheStrategy) {
        this.requestCount++;
        if (cacheStrategy.networkRequest != null) {
            this.networkCount++;
        } else if (cacheStrategy.cacheResponse != null) {
            this.hitCount++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void update(Response response, Response response2) {
        e eVar = new e(response2);
        DiskLruCache.Editor editorEdit = null;
        try {
            editorEdit = ((d) response.body()).a.edit();
            if (editorEdit != null) {
                eVar.c(editorEdit);
                editorEdit.commit();
            }
        } catch (IOException unused) {
            abortQuietly(editorEdit);
        }
    }

    private static String urlToKey(Request request) {
        return Util.md5Hex(request.urlString());
    }

    public void close() {
        this.cache.close();
    }

    public void delete() {
        this.cache.delete();
    }

    public void evictAll() {
        this.cache.evictAll();
    }

    public void flush() {
        this.cache.flush();
    }

    public Response get(Request request) {
        try {
            DiskLruCache.Snapshot snapshot = this.cache.get(urlToKey(request));
            if (snapshot == null) {
                return null;
            }
            try {
                boolean z = false;
                e eVar = new e(snapshot.getSource(0));
                String str = eVar.g.get(FileTypes.HEADER_CONTENT_TYPE);
                String str2 = eVar.g.get("Content-Length");
                Response responseBuild = new Response.Builder().request(new Request.Builder().url(eVar.a).method(eVar.c, null).headers(eVar.b).build()).protocol(eVar.d).code(eVar.e).message(eVar.f).headers(eVar.g).body(new d(snapshot, str, str2)).handshake(eVar.h).build();
                if (eVar.a.equals(request.urlString()) && eVar.c.equals(request.method()) && OkHeaders.varyMatches(responseBuild, eVar.b, request)) {
                    z = true;
                }
                if (z) {
                    return responseBuild;
                }
                Util.closeQuietly(responseBuild.body());
                return null;
            } catch (IOException unused) {
                Util.closeQuietly(snapshot);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    public File getDirectory() {
        return this.cache.getDirectory();
    }

    public synchronized int getHitCount() {
        return this.hitCount;
    }

    public long getMaxSize() {
        return this.cache.getMaxSize();
    }

    public synchronized int getNetworkCount() {
        return this.networkCount;
    }

    public synchronized int getRequestCount() {
        return this.requestCount;
    }

    public long getSize() {
        return this.cache.size();
    }

    public synchronized int getWriteAbortCount() {
        return this.writeAbortCount;
    }

    public synchronized int getWriteSuccessCount() {
        return this.writeSuccessCount;
    }

    public boolean isClosed() {
        return this.cache.isClosed();
    }

    public Iterator<String> urls() {
        return new b(this);
    }

    public static final class e {
        public final String a;
        public final Headers b;
        public final String c;
        public final Protocol d;
        public final int e;
        public final String f;
        public final Headers g;
        public final Handshake h;

        public e(hd3 hd3Var) {
            try {
                Logger logger = sb2.a;
                tq2 tq2Var = new tq2(hd3Var);
                this.a = tq2Var.K();
                this.c = tq2Var.K();
                Headers.Builder builder = new Headers.Builder();
                int i = Cache.readInt(tq2Var);
                for (int i2 = 0; i2 < i; i2++) {
                    builder.addLenient(tq2Var.K());
                }
                this.b = builder.build();
                StatusLine statusLine = StatusLine.parse(tq2Var.K());
                this.d = statusLine.protocol;
                this.e = statusLine.code;
                this.f = statusLine.message;
                Headers.Builder builder2 = new Headers.Builder();
                int i3 = Cache.readInt(tq2Var);
                for (int i4 = 0; i4 < i3; i4++) {
                    builder2.addLenient(tq2Var.K());
                }
                this.g = builder2.build();
                if (this.a.startsWith("https://")) {
                    String strK = tq2Var.K();
                    if (strK.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strK + "\"");
                    }
                    this.h = Handshake.get(tq2Var.K(), a(tq2Var), a(tq2Var));
                } else {
                    this.h = null;
                }
            } finally {
                hd3Var.close();
            }
        }

        public final List<Certificate> a(js jsVar) throws IOException {
            int i = Cache.readInt(jsVar);
            if (i == -1) {
                return Collections.emptyList();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    String strK = ((tq2) jsVar).K();
                    fs fsVar = new fs();
                    fsVar.l0(kt.b(strK));
                    arrayList.add(certificateFactory.generateCertificate(fsVar.new b()));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        public final void b(is isVar, List<Certificate> list) throws IOException {
            try {
                sq2 sq2Var = (sq2) isVar;
                sq2Var.S(list.size());
                sq2Var.r(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    sq2Var.C(kt.y(list.get(i).getEncoded()).a());
                    sq2Var.r(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        public final void c(DiskLruCache.Editor editor) throws IOException {
            dc3 dc3VarNewSink = editor.newSink(0);
            Logger logger = sb2.a;
            sq2 sq2Var = new sq2(dc3VarNewSink);
            sq2Var.C(this.a);
            sq2Var.r(10);
            sq2Var.C(this.c);
            sq2Var.r(10);
            sq2Var.S(this.b.size());
            sq2Var.r(10);
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                sq2Var.C(this.b.name(i));
                sq2Var.C(": ");
                sq2Var.C(this.b.value(i));
                sq2Var.r(10);
            }
            sq2Var.C(new StatusLine(this.d, this.e, this.f).toString());
            sq2Var.r(10);
            sq2Var.S(this.g.size());
            sq2Var.r(10);
            int size2 = this.g.size();
            for (int i2 = 0; i2 < size2; i2++) {
                sq2Var.C(this.g.name(i2));
                sq2Var.C(": ");
                sq2Var.C(this.g.value(i2));
                sq2Var.r(10);
            }
            if (this.a.startsWith("https://")) {
                sq2Var.r(10);
                sq2Var.C(this.h.cipherSuite());
                sq2Var.r(10);
                b(sq2Var, this.h.peerCertificates());
                b(sq2Var, this.h.localCertificates());
            }
            sq2Var.close();
        }

        public e(Response response) {
            this.a = response.request().urlString();
            this.b = OkHeaders.varyHeaders(response);
            this.c = response.request().method();
            this.d = response.protocol();
            this.e = response.code();
            this.f = response.message();
            this.g = response.headers();
            this.h = response.handshake();
        }
    }
}
