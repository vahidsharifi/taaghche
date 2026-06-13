package com.squareup.okhttp.internal;

import com.squareup.okhttp.internal.io.FileSystem;
import defpackage.dc3;
import defpackage.fs;
import defpackage.hd3;
import defpackage.is;
import defpackage.ix0;
import defpackage.ll3;
import defpackage.p12;
import defpackage.sb2;
import defpackage.sq2;
import defpackage.th3;
import defpackage.tq2;
import defpackage.ze;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class DiskLruCache implements Closeable {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final long ANY_SEQUENCE_NUMBER = -1;
    private static final String CLEAN = "CLEAN";
    private static final String DIRTY = "DIRTY";
    public static final String JOURNAL_FILE = "journal";
    public static final String JOURNAL_FILE_BACKUP = "journal.bkp";
    public static final String JOURNAL_FILE_TEMP = "journal.tmp";
    public static final String MAGIC = "libcore.io.DiskLruCache";
    private static final String READ = "READ";
    private static final String REMOVE = "REMOVE";
    public static final String VERSION_1 = "1";
    private final int appVersion;
    private boolean closed;
    private final File directory;
    private final Executor executor;
    private final FileSystem fileSystem;
    private boolean hasJournalErrors;
    private boolean initialized;
    private final File journalFile;
    private final File journalFileBackup;
    private final File journalFileTmp;
    private is journalWriter;
    private long maxSize;
    private int redundantOpCount;
    private final int valueCount;
    public static final Pattern LEGAL_KEY_PATTERN = Pattern.compile("[a-z0-9_-]{1,120}");
    private static final dc3 NULL_SINK = new d();
    private long size = 0;
    private final LinkedHashMap<String, e> lruEntries = new LinkedHashMap<>(0, 0.75f, true);
    private long nextSequenceNumber = 0;
    private final Runnable cleanupRunnable = new a();

    public final class Editor {
        private boolean committed;
        private final e entry;
        private boolean hasErrors;
        private final boolean[] written;

        public class a extends ix0 {
            public a(dc3 dc3Var) {
                super(dc3Var);
            }

            @Override // defpackage.ix0
            public final void a() {
                synchronized (DiskLruCache.this) {
                    Editor.this.hasErrors = true;
                }
            }
        }

        public /* synthetic */ Editor(DiskLruCache diskLruCache, e eVar, a aVar) {
            this(eVar);
        }

        public void abort() {
            synchronized (DiskLruCache.this) {
                DiskLruCache.this.completeEdit(this, false);
            }
        }

        public void abortUnlessCommitted() {
            synchronized (DiskLruCache.this) {
                if (!this.committed) {
                    try {
                        DiskLruCache.this.completeEdit(this, false);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        public void commit() {
            synchronized (DiskLruCache.this) {
                if (this.hasErrors) {
                    DiskLruCache.this.completeEdit(this, false);
                    DiskLruCache.this.removeEntry(this.entry);
                } else {
                    DiskLruCache.this.completeEdit(this, true);
                }
                this.committed = true;
            }
        }

        public dc3 newSink(int i) {
            a aVar;
            synchronized (DiskLruCache.this) {
                e eVar = this.entry;
                if (eVar.f != this) {
                    throw new IllegalStateException();
                }
                if (!eVar.e) {
                    this.written[i] = true;
                }
                try {
                    aVar = new a(DiskLruCache.this.fileSystem.sink(eVar.d[i]));
                } catch (FileNotFoundException unused) {
                    return DiskLruCache.NULL_SINK;
                }
            }
            return aVar;
        }

        public hd3 newSource(int i) {
            synchronized (DiskLruCache.this) {
                e eVar = this.entry;
                if (eVar.f != this) {
                    throw new IllegalStateException();
                }
                if (!eVar.e) {
                    return null;
                }
                try {
                    return DiskLruCache.this.fileSystem.source(this.entry.c[i]);
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }
        }

        private Editor(e eVar) {
            this.entry = eVar;
            this.written = eVar.e ? null : new boolean[DiskLruCache.this.valueCount];
        }
    }

    public final class Snapshot implements Closeable {
        private final String key;
        private final long[] lengths;
        private final long sequenceNumber;
        private final hd3[] sources;

        public /* synthetic */ Snapshot(DiskLruCache diskLruCache, String str, long j, hd3[] hd3VarArr, long[] jArr, a aVar) {
            this(str, j, hd3VarArr, jArr);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (hd3 hd3Var : this.sources) {
                Util.closeQuietly(hd3Var);
            }
        }

        public Editor edit() {
            return DiskLruCache.this.edit(this.key, this.sequenceNumber);
        }

        public long getLength(int i) {
            return this.lengths[i];
        }

        public hd3 getSource(int i) {
            return this.sources[i];
        }

        public String key() {
            return this.key;
        }

        private Snapshot(String str, long j, hd3[] hd3VarArr, long[] jArr) {
            this.key = str;
            this.sequenceNumber = j;
            this.sources = hd3VarArr;
            this.lengths = jArr;
        }
    }

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (DiskLruCache.this) {
                if ((!DiskLruCache.this.initialized) || DiskLruCache.this.closed) {
                    return;
                }
                try {
                    DiskLruCache.this.trimToSize();
                    if (DiskLruCache.this.journalRebuildRequired()) {
                        DiskLruCache.this.rebuildJournal();
                        DiskLruCache.this.redundantOpCount = 0;
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public class b extends ix0 {
        public b(dc3 dc3Var) {
            super(dc3Var);
        }

        @Override // defpackage.ix0
        public final void a() {
            DiskLruCache.this.hasJournalErrors = true;
        }
    }

    public class c implements Iterator<Snapshot> {
        public final Iterator<e> a;
        public Snapshot b;
        public Snapshot c;

        public c() {
            this.a = new ArrayList(DiskLruCache.this.lruEntries.values()).iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.b != null) {
                return true;
            }
            synchronized (DiskLruCache.this) {
                if (DiskLruCache.this.closed) {
                    return false;
                }
                while (this.a.hasNext()) {
                    Snapshot snapshotB = this.a.next().b();
                    if (snapshotB != null) {
                        this.b = snapshotB;
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.Iterator
        public final Snapshot next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Snapshot snapshot = this.b;
            this.c = snapshot;
            this.b = null;
            return snapshot;
        }

        @Override // java.util.Iterator
        public final void remove() {
            Snapshot snapshot = this.c;
            if (snapshot == null) {
                throw new IllegalStateException("remove() before next()");
            }
            try {
                DiskLruCache.this.remove(snapshot.key);
            } catch (IOException unused) {
            } catch (Throwable th) {
                this.c = null;
                throw th;
            }
            this.c = null;
        }
    }

    public static class d implements dc3 {
        @Override // defpackage.dc3, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // defpackage.dc3, java.io.Flushable
        public final void flush() {
        }

        @Override // defpackage.dc3
        public final ll3 timeout() {
            return ll3.d;
        }

        @Override // defpackage.dc3
        public final void write(fs fsVar, long j) throws EOFException {
            fsVar.skip(j);
        }
    }

    public final class e {
        public final String a;
        public final long[] b;
        public final File[] c;
        public final File[] d;
        public boolean e;
        public Editor f;
        public long g;

        public e(String str) {
            this.a = str;
            this.b = new long[DiskLruCache.this.valueCount];
            this.c = new File[DiskLruCache.this.valueCount];
            this.d = new File[DiskLruCache.this.valueCount];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < DiskLruCache.this.valueCount; i++) {
                sb.append(i);
                this.c[i] = new File(DiskLruCache.this.directory, sb.toString());
                sb.append(".tmp");
                this.d[i] = new File(DiskLruCache.this.directory, sb.toString());
                sb.setLength(length);
            }
        }

        public final IOException a(String[] strArr) throws IOException {
            StringBuilder sbA = p12.a("unexpected journal line: ");
            sbA.append(Arrays.toString(strArr));
            throw new IOException(sbA.toString());
        }

        public final Snapshot b() {
            if (!Thread.holdsLock(DiskLruCache.this)) {
                throw new AssertionError();
            }
            hd3[] hd3VarArr = new hd3[DiskLruCache.this.valueCount];
            long[] jArr = (long[]) this.b.clone();
            for (int i = 0; i < DiskLruCache.this.valueCount; i++) {
                try {
                    hd3VarArr[i] = DiskLruCache.this.fileSystem.source(this.c[i]);
                } catch (FileNotFoundException unused) {
                    for (int i2 = 0; i2 < DiskLruCache.this.valueCount && hd3VarArr[i2] != null; i2++) {
                        Util.closeQuietly(hd3VarArr[i2]);
                    }
                    return null;
                }
            }
            return new Snapshot(DiskLruCache.this, this.a, this.g, hd3VarArr, jArr, null);
        }

        public final void c(is isVar) {
            for (long j : this.b) {
                isVar.r(32).S(j);
            }
        }
    }

    public DiskLruCache(FileSystem fileSystem, File file, int i, int i2, long j, Executor executor) {
        this.fileSystem = fileSystem;
        this.directory = file;
        this.appVersion = i;
        this.journalFile = new File(file, JOURNAL_FILE);
        this.journalFileTmp = new File(file, JOURNAL_FILE_TEMP);
        this.journalFileBackup = new File(file, JOURNAL_FILE_BACKUP);
        this.valueCount = i2;
        this.maxSize = j;
        this.executor = executor;
    }

    private synchronized void checkNotClosed() {
        if (isClosed()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void completeEdit(Editor editor, boolean z) {
        e eVar = editor.entry;
        if (eVar.f != editor) {
            throw new IllegalStateException();
        }
        if (z && !eVar.e) {
            for (int i = 0; i < this.valueCount; i++) {
                if (!editor.written[i]) {
                    editor.abort();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!this.fileSystem.exists(eVar.d[i])) {
                    editor.abort();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.valueCount; i2++) {
            File file = eVar.d[i2];
            if (!z) {
                this.fileSystem.delete(file);
            } else if (this.fileSystem.exists(file)) {
                File file2 = eVar.c[i2];
                this.fileSystem.rename(file, file2);
                long j = eVar.b[i2];
                long size = this.fileSystem.size(file2);
                eVar.b[i2] = size;
                this.size = (this.size - j) + size;
            }
        }
        this.redundantOpCount++;
        eVar.f = null;
        if (eVar.e || z) {
            eVar.e = true;
            this.journalWriter.C(CLEAN).r(32);
            this.journalWriter.C(eVar.a);
            eVar.c(this.journalWriter);
            this.journalWriter.r(10);
            if (z) {
                long j2 = this.nextSequenceNumber;
                this.nextSequenceNumber = 1 + j2;
                eVar.g = j2;
            }
        } else {
            this.lruEntries.remove(eVar.a);
            this.journalWriter.C(REMOVE).r(32);
            this.journalWriter.C(eVar.a);
            this.journalWriter.r(10);
        }
        this.journalWriter.flush();
        if (this.size > this.maxSize || journalRebuildRequired()) {
            this.executor.execute(this.cleanupRunnable);
        }
    }

    public static DiskLruCache create(FileSystem fileSystem, File file, int i, int i2, long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 > 0) {
            return new DiskLruCache(fileSystem, file, i, i2, j, new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), Util.threadFactory("OkHttp DiskLruCache", true)));
        }
        throw new IllegalArgumentException("valueCount <= 0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean journalRebuildRequired() {
        int i = this.redundantOpCount;
        return i >= 2000 && i >= this.lruEntries.size();
    }

    private is newJournalWriter() {
        b bVar = new b(this.fileSystem.appendingSink(this.journalFile));
        Logger logger = sb2.a;
        return new sq2(bVar);
    }

    private void processJournal() {
        this.fileSystem.delete(this.journalFileTmp);
        Iterator<e> it = this.lruEntries.values().iterator();
        while (it.hasNext()) {
            e next = it.next();
            int i = 0;
            if (next.f == null) {
                while (i < this.valueCount) {
                    this.size += next.b[i];
                    i++;
                }
            } else {
                next.f = null;
                while (i < this.valueCount) {
                    this.fileSystem.delete(next.c[i]);
                    this.fileSystem.delete(next.d[i]);
                    i++;
                }
                it.remove();
            }
        }
    }

    private void readJournal() {
        hd3 hd3VarSource = this.fileSystem.source(this.journalFile);
        Logger logger = sb2.a;
        tq2 tq2Var = new tq2(hd3VarSource);
        try {
            String strK = tq2Var.K();
            String strK2 = tq2Var.K();
            String strK3 = tq2Var.K();
            String strK4 = tq2Var.K();
            String strK5 = tq2Var.K();
            if (!MAGIC.equals(strK) || !"1".equals(strK2) || !Integer.toString(this.appVersion).equals(strK3) || !Integer.toString(this.valueCount).equals(strK4) || !"".equals(strK5)) {
                throw new IOException("unexpected journal header: [" + strK + ", " + strK2 + ", " + strK4 + ", " + strK5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    readJournalLine(tq2Var.K());
                    i++;
                } catch (EOFException unused) {
                    this.redundantOpCount = i - this.lruEntries.size();
                    if (tq2Var.q()) {
                        this.journalWriter = newJournalWriter();
                    } else {
                        rebuildJournal();
                    }
                    Util.closeQuietly(tq2Var);
                    return;
                }
            }
        } catch (Throwable th) {
            Util.closeQuietly(tq2Var);
            throw th;
        }
    }

    private void readJournalLine(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException(th3.a("unexpected journal line: ", str));
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith(REMOVE)) {
                this.lruEntries.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        e eVar = this.lruEntries.get(strSubstring);
        if (eVar == null) {
            eVar = new e(strSubstring);
            this.lruEntries.put(strSubstring, eVar);
        }
        a aVar = null;
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith(CLEAN)) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith(DIRTY)) {
                eVar.f = new Editor(this, eVar, aVar);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith(READ)) {
                    throw new IOException(th3.a("unexpected journal line: ", str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        eVar.e = true;
        eVar.f = null;
        if (strArrSplit.length != DiskLruCache.this.valueCount) {
            eVar.a(strArrSplit);
            throw null;
        }
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            try {
                eVar.b[i2] = Long.parseLong(strArrSplit[i2]);
            } catch (NumberFormatException unused) {
                eVar.a(strArrSplit);
                throw null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void rebuildJournal() {
        is isVar = this.journalWriter;
        if (isVar != null) {
            isVar.close();
        }
        dc3 dc3VarSink = this.fileSystem.sink(this.journalFileTmp);
        Logger logger = sb2.a;
        sq2 sq2Var = new sq2(dc3VarSink);
        try {
            sq2Var.C(MAGIC);
            sq2Var.r(10);
            sq2Var.C("1");
            sq2Var.r(10);
            sq2Var.S(this.appVersion);
            sq2Var.r(10);
            sq2Var.S(this.valueCount);
            sq2Var.r(10);
            sq2Var.r(10);
            for (e eVar : this.lruEntries.values()) {
                if (eVar.f != null) {
                    sq2Var.C(DIRTY);
                    sq2Var.r(32);
                    sq2Var.C(eVar.a);
                    sq2Var.r(10);
                } else {
                    sq2Var.C(CLEAN);
                    sq2Var.r(32);
                    sq2Var.C(eVar.a);
                    eVar.c(sq2Var);
                    sq2Var.r(10);
                }
            }
            sq2Var.close();
            if (this.fileSystem.exists(this.journalFile)) {
                this.fileSystem.rename(this.journalFile, this.journalFileBackup);
            }
            this.fileSystem.rename(this.journalFileTmp, this.journalFile);
            this.fileSystem.delete(this.journalFileBackup);
            this.journalWriter = newJournalWriter();
            this.hasJournalErrors = false;
        } catch (Throwable th) {
            sq2Var.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean removeEntry(e eVar) {
        Editor editor = eVar.f;
        if (editor != null) {
            editor.hasErrors = true;
        }
        for (int i = 0; i < this.valueCount; i++) {
            this.fileSystem.delete(eVar.c[i]);
            long j = this.size;
            long[] jArr = eVar.b;
            this.size = j - jArr[i];
            jArr[i] = 0;
        }
        this.redundantOpCount++;
        this.journalWriter.C(REMOVE).r(32).C(eVar.a).r(10);
        this.lruEntries.remove(eVar.a);
        if (journalRebuildRequired()) {
            this.executor.execute(this.cleanupRunnable);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trimToSize() {
        while (this.size > this.maxSize) {
            removeEntry(this.lruEntries.values().iterator().next());
        }
    }

    private void validateKey(String str) {
        if (!LEGAL_KEY_PATTERN.matcher(str).matches()) {
            throw new IllegalArgumentException(ze.d("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\""));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.initialized && !this.closed) {
            for (e eVar : (e[]) this.lruEntries.values().toArray(new e[this.lruEntries.size()])) {
                Editor editor = eVar.f;
                if (editor != null) {
                    editor.abort();
                }
            }
            trimToSize();
            this.journalWriter.close();
            this.journalWriter = null;
            this.closed = true;
            return;
        }
        this.closed = true;
    }

    public void delete() {
        close();
        this.fileSystem.deleteContents(this.directory);
    }

    public Editor edit(String str) {
        return edit(str, -1L);
    }

    public synchronized void evictAll() {
        initialize();
        for (e eVar : (e[]) this.lruEntries.values().toArray(new e[this.lruEntries.size()])) {
            removeEntry(eVar);
        }
    }

    public synchronized void flush() {
        if (this.initialized) {
            checkNotClosed();
            trimToSize();
            this.journalWriter.flush();
        }
    }

    public synchronized Snapshot get(String str) {
        initialize();
        checkNotClosed();
        validateKey(str);
        e eVar = this.lruEntries.get(str);
        if (eVar != null && eVar.e) {
            Snapshot snapshotB = eVar.b();
            if (snapshotB == null) {
                return null;
            }
            this.redundantOpCount++;
            this.journalWriter.C(READ).r(32).C(str).r(10);
            if (journalRebuildRequired()) {
                this.executor.execute(this.cleanupRunnable);
            }
            return snapshotB;
        }
        return null;
    }

    public File getDirectory() {
        return this.directory;
    }

    public synchronized long getMaxSize() {
        return this.maxSize;
    }

    public void initialize() {
        if (this.initialized) {
            return;
        }
        if (this.fileSystem.exists(this.journalFileBackup)) {
            if (this.fileSystem.exists(this.journalFile)) {
                this.fileSystem.delete(this.journalFileBackup);
            } else {
                this.fileSystem.rename(this.journalFileBackup, this.journalFile);
            }
        }
        if (this.fileSystem.exists(this.journalFile)) {
            try {
                readJournal();
                processJournal();
                this.initialized = true;
                return;
            } catch (IOException e2) {
                Platform platform = Platform.get();
                StringBuilder sbA = p12.a("DiskLruCache ");
                sbA.append(this.directory);
                sbA.append(" is corrupt: ");
                sbA.append(e2.getMessage());
                sbA.append(", removing");
                platform.logW(sbA.toString());
                delete();
                this.closed = false;
            }
        }
        rebuildJournal();
        this.initialized = true;
    }

    public synchronized boolean isClosed() {
        return this.closed;
    }

    public synchronized boolean remove(String str) {
        initialize();
        checkNotClosed();
        validateKey(str);
        e eVar = this.lruEntries.get(str);
        if (eVar == null) {
            return false;
        }
        return removeEntry(eVar);
    }

    public synchronized void setMaxSize(long j) {
        this.maxSize = j;
        if (this.initialized) {
            this.executor.execute(this.cleanupRunnable);
        }
    }

    public synchronized long size() {
        initialize();
        return this.size;
    }

    public synchronized Iterator<Snapshot> snapshots() {
        initialize();
        return new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized Editor edit(String str, long j) {
        initialize();
        checkNotClosed();
        validateKey(str);
        e eVar = this.lruEntries.get(str);
        a aVar = null;
        if (j != -1 && (eVar == null || eVar.g != j)) {
            return null;
        }
        if (eVar != null && eVar.f != null) {
            return null;
        }
        this.journalWriter.C(DIRTY).r(32).C(str).r(10);
        this.journalWriter.flush();
        if (this.hasJournalErrors) {
            return null;
        }
        if (eVar == null) {
            eVar = new e(str);
            this.lruEntries.put(str, eVar);
        }
        Editor editor = new Editor(this, eVar, aVar);
        eVar.f = editor;
        return editor;
    }
}
