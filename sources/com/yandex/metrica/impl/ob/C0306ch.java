package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.yandex.metrica.impl.ob.Ig;
import defpackage.g50;
import defpackage.jk2;
import defpackage.qe2;
import io.adtrace.sdk.Constants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ch, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0306ch {
    private final Im<Ig.a, Integer> a;
    private final long b;
    private final String c;
    private final String d;
    private final Context e;
    private final Zn f;
    private final W0 g;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ch$a */
    public static final class a<T> implements Comparator<T> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return jk2.h((Comparable) ((qe2) t).b, (Comparable) ((qe2) t2).b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ch$b */
    public static final class b<T> implements Comparator<Ig> {
        public b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final int compare(Ig ig, Ig ig2) {
            long j = ig.c - ig2.c;
            int i = j < 0 ? -1 : j > 0 ? 1 : 0;
            if (i != 0) {
                return i;
            }
            int iIntValue = ((Number) C0306ch.this.a.a(ig.d)).intValue();
            Object objA = C0306ch.this.a.a(ig2.d);
            defpackage.kb.e(objA, "sourcePriorities[second.source]");
            return iIntValue - ((Number) objA).intValue();
        }
    }

    public C0306ch(Context context, Zn zn, W0 w0) {
        this.e = context;
        this.f = zn;
        this.g = w0;
        Im<Ig.a, Integer> im = new Im<>(0);
        im.a(Ig.a.HMS, 1);
        im.a(Ig.a.GP, 2);
        this.a = im;
        this.b = TimeUnit.DAYS.toSeconds(1L);
        this.c = "com.android.vending";
        this.d = "com.huawei.appmarket";
    }

    private final JSONObject c(Ig ig) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put(Constants.REFERRER, ig.a).put("install_timestamp_seconds", ig.c).put("click_timestamp_seconds", ig.b).put("source", ig.d.a);
        defpackage.kb.e(jSONObjectPut, "JSONObject()\n           …eferrerInfo.source.value)");
        return jSONObjectPut;
    }

    public final boolean b(Ig ig) {
        String str = ig != null ? ig.a : null;
        return !(str == null || str.length() == 0);
    }

    public final boolean a(Ig ig) {
        if (ig == null) {
            return false;
        }
        Zn zn = this.f;
        Context context = this.e;
        String packageName = context.getPackageName();
        zn.getClass();
        String strA = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            strA = U2.a(30) ? C0261ao.a(packageManager, packageName) : packageManager.getInstallerPackageName(packageName);
        } catch (Throwable unused) {
        }
        int iOrdinal = ig.d.ordinal();
        if (iOrdinal == 1) {
            return defpackage.kb.a(this.c, strA);
        }
        if (iOrdinal != 2) {
            return false;
        }
        return defpackage.kb.a(this.d, strA);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0306ch(Context context, Zn zn, W0 w0, int i) {
        W0 w0A = null;
        Zn zn2 = (i & 2) != 0 ? new Zn() : null;
        if ((i & 4) != 0) {
            w0A = Rh.a();
            defpackage.kb.e(w0A, "YandexMetricaSelfReportFacade.getReporter()");
        }
        this(context, zn2, w0A);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Ig a(List<Ig> list) {
        Ig ig = null;
        if (list.isEmpty()) {
            return null;
        }
        if (list.size() == 1) {
            return list.get(0);
        }
        Zn zn = this.f;
        Context context = this.e;
        PackageInfo packageInfoB = zn.b(context, context.getPackageName(), 0);
        if (packageInfoB != null) {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(packageInfoB.firstInstallTime);
            a aVar = new a();
            Iterator<T> it = list.iterator();
            if (it.hasNext()) {
                Ig ig2 = (Ig) it.next();
                qe2 qe2Var = new qe2(ig2, Long.valueOf(Math.abs(ig2.c - seconds)));
                while (it.hasNext()) {
                    Ig ig3 = (Ig) it.next();
                    qe2 qe2Var2 = new qe2(ig3, Long.valueOf(Math.abs(ig3.c - seconds)));
                    if (aVar.compare(qe2Var, qe2Var2) > 0) {
                        qe2Var = qe2Var2;
                    }
                }
                Ig ig4 = (Ig) qe2Var.a;
                if (((Number) qe2Var.b).longValue() < this.b) {
                    ig = ig4;
                }
            } else {
                throw new NoSuchElementException();
            }
        }
        if (ig == null) {
            b bVar = new b();
            Iterator<T> it2 = list.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            Ig ig5 = (Ig) it2.next();
            while (it2.hasNext()) {
                Ig ig6 = (Ig) it2.next();
                if (bVar.compare(ig5, ig6) < 0) {
                    ig5 = ig6;
                }
            }
            ig = ig5;
        }
        this.g.reportEvent("several_filled_referrers", a(list, ig, packageInfoB).toString());
        return ig;
    }

    private final JSONObject a(List<Ig> list, Ig ig, PackageInfo packageInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList = new ArrayList(g50.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(c((Ig) it.next()));
        }
        JSONObject jSONObjectPutOpt = jSONObject.put("candidates", Bm.b((List<?>) arrayList)).put("chosen", c(ig)).putOpt("install_time", packageInfo != null ? Long.valueOf(packageInfo.firstInstallTime) : null);
        defpackage.kb.e(jSONObjectPutOpt, "JSONObject()\n           …geInfo?.firstInstallTime)");
        return jSONObjectPutOpt;
    }
}
