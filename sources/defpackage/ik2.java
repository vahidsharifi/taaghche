package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import nene.downloadmanager.downloader.async.AsyncTaskCanceledException;
import nene.downloadmanager.exceptions.downloadfail.NeneDownloadFailException;
import nene.downloadmanager.exceptions.downloadfail.NeneNetworkException;
import nene.downloadmanager.exceptions.downloadfail.NenePreProcessErrorException;
import nene.downloadmanager.exceptions.downloadfail.NenePreProcessNoCategoryException;
import nene.downloadmanager.exceptions.downloadfail.NeneStorageException;

/* JADX INFO: loaded from: classes3.dex */
public final class ik2 extends c82<Void, Void, Void> {
    public final a i;
    public final bn0 j;
    public final int k;
    public final xm0 l;
    public ArrayList<w53> m;

    public interface a {
    }

    static {
        f72.b("PreProcessAsyncTask");
    }

    public ik2(a aVar, xm0 xm0Var, bn0 bn0Var, int i) {
        this.i = aVar;
        this.l = xm0Var;
        this.j = bn0Var;
        this.k = i;
    }

    @Override // defpackage.c82
    public final Void c(Void[] voidArr) {
        try {
            l();
            m();
            k();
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
        hn0Var.h = null;
        hn0Var.i();
    }

    @Override // defpackage.c82
    public final void g(Void r9) {
        Exception exc = this.a;
        if (exc != null) {
            a aVar = this.i;
            NeneDownloadFailException neneDownloadFailExceptionA = NeneDownloadFailException.a(exc);
            hn0 hn0Var = (hn0) aVar;
            hn0Var.h = null;
            hn0Var.d(neneDownloadFailExceptionA);
            return;
        }
        a aVar2 = this.i;
        xm0 xm0Var = this.l;
        ArrayList<w53> arrayList = this.m;
        hn0 hn0Var2 = (hn0) aVar2;
        int i = hn0Var2.f.a;
        int i2 = xm0Var.a;
        arrayList.size();
        xm0 xm0Var2 = hn0Var2.f;
        int i3 = xm0Var2.g;
        hn0Var2.h = null;
        xm0Var2.b = xm0Var.b;
        xm0Var2.c = xm0Var.c;
        long j = xm0Var.i;
        xm0Var2.i = j;
        long j2 = xm0Var.h;
        xm0Var2.h = j2;
        xm0Var2.e = xm0Var.e;
        if (j2 < 0 || j != j2) {
            hn0Var2.j(102);
            Iterator<w53> it = arrayList.iterator();
            while (it.hasNext()) {
                hn0Var2.a(it.next(), false);
            }
            return;
        }
        Iterator<w53> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            hn0Var2.a(it2.next(), true);
        }
        hn0Var2.c();
    }

    public final void k() throws NeneStorageException, AsyncTaskCanceledException {
        b();
        File file = new File(this.l.c);
        File parentFile = file.getParentFile();
        if (!parentFile.exists() && !parentFile.mkdirs()) {
            throw new NeneStorageException("Couldn't create dir: " + parentFile);
        }
        xm0 xm0Var = this.l;
        int i = hn0.r;
        long j = xm0Var.h;
        long j2 = 0;
        if (j < 0) {
            ArrayList<w53> arrayListA = w53.a(this.k, xm0Var.b, xm0Var.c, -1L, xm0Var.d, (String) xm0Var.e);
            this.m = arrayListA;
            arrayListA.size();
            w53 w53Var = this.m.get(0);
            String str = w53Var.f;
            int i2 = g82.a;
            g82.b(new File(str));
            w53Var.f(0L);
            g82.b(file);
        } else {
            ArrayList<w53> arrayListA2 = w53.a(this.k, xm0Var.b, xm0Var.c, j, xm0Var.d, (String) xm0Var.e);
            this.m = arrayListA2;
            for (w53 w53Var2 : arrayListA2) {
                File file2 = new File(w53Var2.f);
                if (file2.exists() && !file2.isFile()) {
                    g82.b(file2);
                }
                w53Var2.f(file2.length());
                w53Var2.g(w53Var2.d);
                j2 += w53Var2.g;
            }
        }
        if (file.exists()) {
            j2 = this.l.h;
        }
        if (this.l.i != j2) {
            xm0 xm0Var2 = this.l;
            long j3 = xm0Var2.i;
            xm0Var2.i = j2;
        }
    }

    public final void l() throws AsyncTaskCanceledException {
        if (this.l.c == null) {
            return;
        }
        jy0 jy0VarD = jy0.d();
        boolean zF = false;
        long j = 0;
        while (!zF) {
            b();
            j++;
            try {
                zF = jy0VarD.f(this.l.c, 100L);
            } catch (InterruptedException unused) {
                e();
            }
            if (!zF) {
                long j2 = j % 10;
            }
        }
    }

    public final void m() throws NenePreProcessErrorException, AsyncTaskCanceledException, NeneNetworkException {
        b();
        bn0 bn0Var = this.j;
        if (bn0Var == null) {
            return;
        }
        try {
            bn0Var.a();
            StringBuilder sbA = p12.a("Pre-process returned null, URL: ");
            sbA.append(this.l);
            throw new NenePreProcessErrorException(sbA.toString());
        } catch (InterruptedException e) {
            b();
            throw new NenePreProcessErrorException("Pre-process thread interrupted but is not canceled", e);
        } catch (NeneNetworkException e2) {
            throw e2;
        } catch (NenePreProcessErrorException e3) {
        } catch (NenePreProcessNoCategoryException e4) {
        } catch (NeneStorageException e5) {
        } catch (Exception e6) {
            throw new NenePreProcessErrorException("Something is wrong with this pre-processor!", e6);
        }
    }
}
