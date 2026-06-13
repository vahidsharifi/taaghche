package defpackage;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.b;
import com.bumptech.glide.c;
import defpackage.e80;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ow2 implements ComponentCallbacks2, xs1 {
    public static final sw2 l;
    public final com.bumptech.glide.a a;
    public final Context b;
    public final us1 c;

    @GuardedBy("this")
    public final uw2 d;

    @GuardedBy("this")
    public final rw2 e;

    @GuardedBy("this")
    public final nj3 f;
    public final a g;
    public final Handler h;
    public final e80 i;
    public final CopyOnWriteArrayList<nw2<Object>> j;

    @GuardedBy("this")
    public sw2 k;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ow2 ow2Var = ow2.this;
            ow2Var.c.c(ow2Var);
        }
    }

    public class b implements e80.a {

        @GuardedBy("RequestManager.this")
        public final uw2 a;

        public b(@NonNull uw2 uw2Var) {
            this.a = uw2Var;
        }
    }

    static {
        sw2 sw2VarE = new sw2().e(Bitmap.class);
        sw2VarE.y = true;
        l = sw2VarE;
        new sw2().e(f61.class).y = true;
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList, java.util.List<ow2>] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.ArrayList, java.util.List<ow2>] */
    public ow2(@NonNull com.bumptech.glide.a aVar, @NonNull us1 us1Var, @NonNull rw2 rw2Var, @NonNull Context context) {
        sw2 sw2Var;
        uw2 uw2Var = new uw2();
        f80 f80Var = aVar.g;
        this.f = new nj3();
        a aVar2 = new a();
        this.g = aVar2;
        Handler handler = new Handler(Looper.getMainLooper());
        this.h = handler;
        this.a = aVar;
        this.c = us1Var;
        this.e = rw2Var;
        this.d = uw2Var;
        this.b = context;
        Context applicationContext = context.getApplicationContext();
        b bVar = new b(uw2Var);
        ((zg0) f80Var).getClass();
        e80 yg0Var = ContextCompat.checkSelfPermission(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0 ? new yg0(applicationContext, bVar) : new fa2();
        this.i = yg0Var;
        if (ns3.g()) {
            handler.post(aVar2);
        } else {
            us1Var.c(this);
        }
        us1Var.c(yg0Var);
        this.j = new CopyOnWriteArrayList<>(aVar.c.e);
        c cVar = aVar.c;
        synchronized (cVar) {
            if (cVar.j == null) {
                ((b.a) cVar.d).getClass();
                sw2 sw2Var2 = new sw2();
                sw2Var2.y = true;
                cVar.j = sw2Var2;
            }
            sw2Var = cVar.j;
        }
        synchronized (this) {
            sw2 sw2VarD = sw2Var.clone();
            sw2VarD.c();
            this.k = sw2VarD;
        }
        synchronized (aVar.h) {
            if (aVar.h.contains(this)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            aVar.h.add(this);
        }
    }

    @NonNull
    @CheckResult
    public final ew2<Bitmap> b() {
        return new ew2(this.a, this, Bitmap.class, this.b).x(l);
    }

    @NonNull
    @CheckResult
    public final ew2<Drawable> c() {
        return new ew2<>(this.a, this, Drawable.class, this.b);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<ow2>] */
    public final void k(@Nullable mj3<?> mj3Var) {
        boolean z;
        if (mj3Var == null) {
            return;
        }
        boolean zQ = q(mj3Var);
        zv2 zv2VarI = mj3Var.i();
        if (zQ) {
            return;
        }
        com.bumptech.glide.a aVar = this.a;
        synchronized (aVar.h) {
            Iterator it = aVar.h.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (((ow2) it.next()).q(mj3Var)) {
                    z = true;
                    break;
                }
            }
        }
        if (z || zv2VarI == null) {
            return;
        }
        mj3Var.d(null);
        zv2VarI.clear();
    }

    @NonNull
    @CheckResult
    public final ew2<Drawable> l(@Nullable File file) {
        ew2<Drawable> ew2VarC = c();
        ew2VarC.K = file;
        ew2VarC.M = true;
        return ew2VarC;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @NonNull
    @CheckResult
    public final ew2<Drawable> m(@Nullable @DrawableRes @RawRes Integer num) {
        PackageInfo packageInfo;
        ew2<Drawable> ew2VarC = c();
        ew2VarC.K = num;
        ew2VarC.M = true;
        Context context = ew2VarC.F;
        ConcurrentMap<String, fo1> concurrentMap = vc.a;
        String packageName = context.getPackageName();
        fo1 fo1VarPutIfAbsent = vc.a.get(packageName);
        if (fo1VarPutIfAbsent == null) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
                context.getPackageName();
                packageInfo = null;
            }
            ua2 ua2Var = new ua2(packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString());
            fo1VarPutIfAbsent = vc.a.putIfAbsent(packageName, ua2Var);
            if (fo1VarPutIfAbsent == null) {
                fo1VarPutIfAbsent = ua2Var;
            }
        }
        return ew2VarC.x(new sw2().q(new t5(context.getResources().getConfiguration().uiMode & 48, fo1VarPutIfAbsent)));
    }

    @NonNull
    @CheckResult
    public final ew2<Drawable> n(@Nullable String str) {
        ew2<Drawable> ew2VarC = c();
        ew2VarC.K = str;
        ew2VarC.M = true;
        return ew2VarC;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.ArrayList, java.util.List<zv2>] */
    public final synchronized void o() {
        uw2 uw2Var = this.d;
        uw2Var.c = true;
        for (zv2 zv2Var : (ArrayList) ns3.e(uw2Var.a)) {
            if (zv2Var.isRunning()) {
                zv2Var.pause();
                uw2Var.b.add(zv2Var);
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.ArrayList, java.util.List<zv2>] */
    @Override // defpackage.xs1
    public final synchronized void onDestroy() {
        this.f.onDestroy();
        Iterator it = ((ArrayList) ns3.e(this.f.a)).iterator();
        while (it.hasNext()) {
            k((mj3) it.next());
        }
        this.f.a.clear();
        uw2 uw2Var = this.d;
        Iterator it2 = ((ArrayList) ns3.e(uw2Var.a)).iterator();
        while (it2.hasNext()) {
            uw2Var.a((zv2) it2.next());
        }
        uw2Var.b.clear();
        this.c.b(this);
        this.c.b(this.i);
        this.h.removeCallbacks(this.g);
        this.a.d(this);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // defpackage.xs1
    public final synchronized void onStart() {
        p();
        this.f.onStart();
    }

    @Override // defpackage.xs1
    public final synchronized void onStop() {
        o();
        this.f.onStop();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<zv2>] */
    public final synchronized void p() {
        uw2 uw2Var = this.d;
        uw2Var.c = false;
        for (zv2 zv2Var : (ArrayList) ns3.e(uw2Var.a)) {
            if (!zv2Var.d() && !zv2Var.isRunning()) {
                zv2Var.c();
            }
        }
        uw2Var.b.clear();
    }

    public final synchronized boolean q(@NonNull mj3<?> mj3Var) {
        zv2 zv2VarI = mj3Var.i();
        if (zv2VarI == null) {
            return true;
        }
        if (!this.d.a(zv2VarI)) {
            return false;
        }
        this.f.a.remove(mj3Var);
        mj3Var.d(null);
        return true;
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.d + ", treeNode=" + this.e + "}";
    }
}
