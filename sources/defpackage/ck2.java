package defpackage;

import androidx.exifinterface.media.ExifInterface;
import defpackage.rm0;
import io.adtrace.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import nene.downloadmanager.downloader.async.AsyncTaskCanceledException;
import nene.downloadmanager.exceptions.downloadfail.NeneDownloadFailException;
import nene.downloadmanager.exceptions.downloadfail.NeneIntegrityException;
import nene.downloadmanager.exceptions.downloadfail.NeneNetworkException;
import nene.downloadmanager.exceptions.downloadfail.NeneNoCategoryException;
import nene.downloadmanager.exceptions.downloadfail.NenePostProcessErrorException;
import nene.downloadmanager.exceptions.downloadfail.NenePostProcessNoCategoryException;
import nene.downloadmanager.exceptions.downloadfail.NeneStorageException;

/* JADX INFO: loaded from: classes3.dex */
public final class ck2 extends c82<Void, Void, Void> {
    public static final String o = f72.b("PostProcessAsyncTask");
    public a i;
    public ArrayList<w53> j;
    public j80 k;
    public wm0 l;
    public String m;
    public gn0 n;

    public interface a {
    }

    public ck2(a aVar, wm0 wm0Var, String str, ArrayList<w53> arrayList, j80 j80Var, gn0 gn0Var) {
        this.i = aVar;
        this.l = wm0Var;
        this.m = str;
        this.j = arrayList;
        this.k = j80Var;
        this.n = gn0Var;
    }

    @Override // defpackage.c82
    public final Void c(Void[] voidArr) throws Throwable {
        try {
            k();
            l();
            m();
            return null;
        } catch (AsyncTaskCanceledException unused) {
            e();
            return null;
        } catch (NeneDownloadFailException e) {
            this.a = e;
            return null;
        } catch (Exception e2) {
            this.a = new NeneDownloadFailException("Unexpected error", e2);
            return null;
        }
    }

    @Override // defpackage.c82
    public final void f(Void r2) {
        hn0 hn0Var = (hn0) this.i;
        hn0Var.i = null;
        hn0Var.i();
    }

    @Override // defpackage.c82
    public final void g(Void r5) {
        Exception exc = this.a;
        if (exc != null) {
            a aVar = this.i;
            NeneDownloadFailException neneDownloadFailExceptionA = NeneDownloadFailException.a(exc);
            hn0 hn0Var = (hn0) aVar;
            hn0Var.i = null;
            hn0Var.d(neneDownloadFailExceptionA);
            return;
        }
        hn0 hn0Var2 = (hn0) this.i;
        xm0 xm0Var = hn0Var2.f;
        int i = xm0Var.g;
        hn0Var2.i = null;
        nene.downloadmanager.core.a aVar2 = (nene.downloadmanager.core.a) hn0Var2.b;
        aVar2.d.d(xm0Var, false);
        xm0Var.j(140);
        aVar2.c.f(xm0Var, 300);
        aVar2.f(xm0Var, 251);
        aVar2.c();
        hn0Var2.i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.StringBuilder] */
    public final void k() throws Throwable {
        IOException e;
        b();
        File file = new File(this.l.f());
        boolean z = false;
        ?? file2 = new File(this.j.get(0).f);
        Closeable closeable = null;
        try {
            try {
                if (file2.exists()) {
                    if (file.exists()) {
                        g82.b(file);
                    }
                    if (!file2.renameTo(file)) {
                        throw new NeneStorageException("Failed to rename file '" + file2.getPath() + "' to '" + file.getPath() + '\'');
                    }
                    file2.getName();
                    file.getName();
                    z = true;
                } else if (!file.exists()) {
                    throw new NeneNoCategoryException("First downloaded segment is missing, " + file2);
                }
                file2 = new RandomAccessFile(file, "rw");
            } catch (Throwable th) {
                th = th;
                closeable = null;
            }
            try {
                FileChannel channel = file2.getChannel();
                for (int i = 1; i < this.j.size(); i++) {
                    w53 w53Var = this.j.get(i);
                    b();
                    File file3 = new File(w53Var.f);
                    if (!file3.exists()) {
                        file3.getName();
                    } else {
                        if (channel.size() < w53Var.c) {
                            throw new NeneNoCategoryException("Final file size is not valid, Final file size: " + channel.size() + ", Next segment: " + w53Var + ", Final file: " + file);
                        }
                        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "r");
                        try {
                            FileChannel channel2 = randomAccessFile.getChannel();
                            channel2.size();
                            channel.transferFrom(channel2, w53Var.c, channel2.size());
                            file3.getName();
                            randomAccessFile.close();
                            g82.b(file3);
                            z = true;
                        } catch (IOException e2) {
                            e = e2;
                            throw new NeneStorageException("Exception when building final file: " + file, e);
                        }
                    }
                }
                if (z && channel.size() != this.l.b()) {
                    if (this.n != null) {
                        long jAbs = Math.abs(channel.size() - this.l.b());
                        gn0 gn0Var = this.n;
                        this.l.getKey();
                        if (jAbs <= ((rm0.b) gn0Var).b((String) this.l.e())) {
                        }
                    }
                    throw new NeneNoCategoryException("Created file size is not valid, File size: " + channel.size() + ", Expected size: " + this.l.b() + "File: " + file);
                }
                file2.close();
                int i2 = g82.a;
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th2) {
                th = th2;
                g82.a(closeable);
                g82.a(file2);
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
        } catch (Throwable th3) {
            th = th3;
            file2 = 0;
        }
    }

    public final void l() throws NeneStorageException, NeneIntegrityException, AsyncTaskCanceledException {
        int i;
        b();
        if (this.m == null) {
            return;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(Constants.MD5);
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(this.l.f()));
            byte[] bArr = new byte[1024];
            while (true) {
                int i2 = bufferedInputStream.read(bArr);
                if (i2 == -1) {
                    break;
                } else {
                    messageDigest.update(bArr, 0, i2);
                }
            }
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                String hexString = Integer.toHexString(b & ExifInterface.MARKER);
                if (hexString.length() == 0) {
                    hexString = "00";
                }
                if (hexString.length() == 1) {
                    hexString = "0" + hexString;
                }
                sb.append(hexString);
            }
            bufferedInputStream.close();
            if (this.m.equalsIgnoreCase(sb.toString())) {
                return;
            }
            throw new NeneIntegrityException("Checksum doesn't match, Header checksum: " + this.m + ", File checksum: " + sb.toString() + ", URL: " + this.l.c());
        } catch (IOException e) {
            StringBuilder sbA = p12.a("Exception when checking file integrity: ");
            sbA.append(this.l.f());
            throw new NeneStorageException(sbA.toString(), e);
        } catch (NoSuchAlgorithmException e2) {
            f72.g(o, "Exception when checking file integrity with MD5 algorithm", e2);
        }
    }

    public final void m() throws AsyncTaskCanceledException, NenePostProcessErrorException {
        b();
        j80 j80Var = this.k;
        if (j80Var == null) {
            return;
        }
        try {
            j80Var.getClass();
            ArrayList<Integer> arrayList = rm0.h;
        } catch (InterruptedException e) {
            b();
            throw new NenePostProcessErrorException("Post-process thread interrupted but is not canceled", e);
        } catch (NeneIntegrityException e2) {
        } catch (NeneNetworkException e3) {
        } catch (NenePostProcessErrorException e4) {
            throw e4;
        } catch (NenePostProcessNoCategoryException e5) {
        } catch (NeneStorageException e6) {
        } catch (Exception e7) {
            throw new NenePostProcessErrorException("Something is wrong with this post-processor!", e7);
        }
    }
}
