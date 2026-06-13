package nene.downloadmanager.core;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.core.util.Pair;
import defpackage.ad0;
import defpackage.bn0;
import defpackage.ca2;
import defpackage.cg1;
import defpackage.dz;
import defpackage.e72;
import defpackage.f72;
import defpackage.gn0;
import defpackage.h82;
import defpackage.he0;
import defpackage.hn0;
import defpackage.id0;
import defpackage.ik2;
import defpackage.j80;
import defpackage.jd0;
import defpackage.jy0;
import defpackage.ka3;
import defpackage.la3;
import defpackage.nm0;
import defpackage.o7;
import defpackage.pm0;
import defpackage.th3;
import defpackage.wm0;
import defpackage.xb2;
import defpackage.xm0;
import defpackage.ym0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;
import nene.downloadmanager.core.DownloaderService;
import nene.downloadmanager.exceptions.NeneRuntimeException;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements cg1 {
    public static final String o = f72.b("DataManager");
    public final h82 a;
    public final pm0 b;
    public ym0 c;
    public o7 d;
    public dz e;
    public Queue<Pair<xm0, Integer>> f;
    public id0 g;
    public bn0 h;
    public j80 i;
    public xb2 j;
    public gn0 k;
    public int l;
    public ServiceConnectionC0162a m;
    public boolean n;

    /* JADX INFO: renamed from: nene.downloadmanager.core.a$a, reason: collision with other inner class name */
    public class ServiceConnectionC0162a implements ServiceConnection {
        public DownloaderService.a a;

        public ServiceConnectionC0162a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            a aVar = a.this;
            int i = aVar.l;
            String str = a.o;
            aVar.l = 3;
            this.a = (DownloaderService.a) iBinder;
            if (aVar.d.e() == 0) {
                a.this.d();
                return;
            }
            DownloaderService.a aVar2 = this.a;
            a aVar3 = a.this;
            xb2 xb2Var = aVar3.j;
            List listE = aVar3.c.e();
            DownloaderService downloaderService = DownloaderService.this;
            int i2 = downloaderService.c;
            if (xb2Var == null) {
                String str2 = DownloaderService.d;
                return;
            }
            if (i2 == 0) {
                try {
                    ca2 ca2Var = (ca2) xb2Var;
                    wm0 wm0Var = (wm0) listE.get(0);
                    downloaderService.startForeground(-1, ca2Var.g.n(wm0Var) ? ca2Var.f(-1) : ca2Var.c(((he0) ca2Var.f.c).p(ca2Var.g.e(wm0Var).intValue()), wm0Var, true));
                    DownloaderService.this.c++;
                } catch (Exception unused) {
                    aVar2.a(xb2Var);
                }
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            String str = a.o;
            a aVar = a.this;
            aVar.l = 0;
            o7 o7Var = aVar.d;
            int size = ((SparseArray) o7Var.a).size();
            for (int i = 0; i < size; i++) {
                hn0 hn0Var = (hn0) ((SparseArray) o7Var.a).valueAt(i);
                hn0Var.k = 300;
                hn0Var.b();
            }
            ((SparseArray) o7Var.a).clear();
            this.a = null;
            throw new NeneRuntimeException("Download service disconnected");
        }
    }

    public a(String str, xb2 xb2Var, pm0 pm0Var, gn0 gn0Var) {
        List<xm0> arrayList;
        j80 j80Var = j80.f;
        this.l = 0;
        this.m = new ServiceConnectionC0162a();
        this.n = true;
        this.a = new h82();
        this.h = null;
        this.i = j80Var;
        this.b = pm0Var;
        this.k = gn0Var;
        String strA = str != null ? th3.a(str, "_PREFERENCES") : null;
        int i = ka3.b;
        ka3 la3Var = TextUtils.isEmpty(strA) ? new la3() : new ka3(strA);
        Context context = e72.a;
        String str2 = id0.b;
        id0 jd0Var = TextUtils.isEmpty(str) ? new jd0(context) : new id0(context, str);
        this.g = jd0Var;
        try {
            arrayList = jd0Var.y();
        } catch (Exception e) {
            this.g.a();
            la3Var.a(false);
            f72.g(o, "Error in reading database, delete all data in DB and SharedPreferences", e);
            arrayList = new ArrayList<>();
        }
        if (this.g.a) {
            la3Var.a(true);
        }
        this.c = new ym0(la3Var, arrayList);
        this.d = new o7();
        this.e = new dz();
        this.f = new ArrayDeque(2);
        this.j = xb2Var;
        ym0 ym0Var = this.c;
        id0 id0Var = this.g;
        ListIterator<xm0> listIterator = ym0Var.b.listIterator(0);
        while (listIterator.hasNext()) {
            xm0 next = listIterator.next();
            if (next.f == 100) {
                next.j(110);
                id0Var.N(next);
            }
        }
        c();
        if (f72.c(0)) {
            this.c.toString();
        }
    }

    public final boolean a(xm0 xm0Var) {
        if (!xm0Var.h(150, "cancelDownload")) {
            return false;
        }
        if (xm0Var.f == 100) {
            this.d.d(xm0Var, true);
        }
        if (xm0Var.c != null) {
            jy0.d().c(xm0Var.c, true);
        }
        xm0Var.i = 0L;
        xm0Var.h = -1L;
        xm0Var.j(150);
        this.c.f(xm0Var, 300);
        f(xm0Var, 251);
        c();
        return true;
    }

    public final void b(xm0 xm0Var, int i) {
        switch (i) {
            case 250:
                this.g.E(xm0Var);
                break;
            case 251:
                this.g.N(xm0Var);
                break;
            case 252:
                this.g.b(xm0Var);
                break;
            default:
                throw new NeneRuntimeException(ad0.d("infoChangeType is not valid: ", i));
        }
        if (this.n) {
            Iterator<nm0> it = this.e.a.iterator();
            while (it.hasNext()) {
                it.next().n0(xm0Var, i);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayDeque, java.util.Queue<androidx.core.util.Pair<xm0, java.lang.Integer>>] */
    public final void c() {
        List<xm0> listSubList;
        ym0 ym0Var = this.c;
        int size = this.a.b;
        if (ym0Var.b.isEmpty()) {
            listSubList = Collections.emptyList();
        } else {
            if (size > ym0Var.b.size()) {
                size = ym0Var.b.size();
            }
            listSubList = ym0Var.b.subList(0, size);
        }
        if (listSubList.isEmpty() || !(listSubList.get(0).f == 110 || listSubList.get(0).f == 100)) {
            d();
        } else {
            for (xm0 xm0Var : listSubList) {
                int i = xm0Var.f;
                if (i != 100) {
                    if (i != 110) {
                        break;
                    }
                    xm0Var.j(100);
                    f(xm0Var, 251);
                    if (this.l == 0) {
                        this.l = 2;
                        e72.a.bindService(new Intent(e72.a, (Class<?>) DownloaderService.class), this.m, 1);
                    }
                    hn0 hn0Var = new hn0(this, this.a, xm0Var, this.h, this.i, this.k);
                    o7 o7Var = this.d;
                    o7Var.getClass();
                    if (((SparseArray) o7Var.a).get(xm0Var.a) != null) {
                        throw new IllegalArgumentException("downloader is null or download already exist in DownloaderContainer. downloadItem = [" + xm0Var + "], downloader = [" + hn0Var + "]");
                    }
                    ((SparseArray) o7Var.a).put(xm0Var.a, hn0Var);
                    int i2 = hn0Var.f.f;
                    hn0Var.k = 100;
                    hn0Var.j(101);
                    ik2 ik2Var = new ik2(hn0Var, new xm0(hn0Var.f), hn0Var.c, hn0Var.a.a);
                    ik2Var.d(hn0Var.a.c, new Void[0]);
                    hn0Var.h = ik2Var;
                }
            }
        }
        while (true) {
            Pair pair = (Pair) this.f.poll();
            if (pair == null) {
                return;
            } else {
                b((xm0) pair.first, ((Integer) pair.second).intValue());
            }
        }
    }

    public final void d() {
        this.d.e();
        if (this.l == 3) {
            ServiceConnectionC0162a serviceConnectionC0162a = this.m;
            DownloaderService.a aVar = serviceConnectionC0162a.a;
            if (aVar != null) {
                a aVar2 = a.this;
                if (aVar2.l != 0) {
                    aVar.a(aVar2.j);
                }
            }
            this.l = 0;
            e72.a.unbindService(this.m);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.HashMap, java.util.Map<java.lang.Integer, xm0>] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.HashMap, java.util.Map<java.lang.String, xm0>] */
    public final void e(xm0 xm0Var) {
        if (xm0Var.f == 100) {
            this.d.d(xm0Var, true);
        }
        if (xm0Var.c != null) {
            jy0.d().c(xm0Var.c, false);
        }
        ym0 ym0Var = this.c;
        ListIterator<xm0> listIteratorD = ym0Var.d(xm0Var);
        listIteratorD.previous();
        listIteratorD.remove();
        String str = xm0Var.d;
        if (str != null) {
        }
        ym0Var.g();
        f(xm0Var, 252);
        c();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void f(xm0 xm0Var, int i) {
        for (Pair<xm0, Integer> pair : this.f) {
            if (pair.first == xm0Var && (((Integer) pair.second).intValue() == i || i != 252)) {
                return;
            }
        }
        this.f.add(Pair.create(xm0Var, Integer.valueOf(i)));
    }
}
