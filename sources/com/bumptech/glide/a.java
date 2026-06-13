package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.data.c;
import com.bumptech.glide.load.engine.g;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import defpackage.ct;
import defpackage.d22;
import defpackage.dt;
import defpackage.dx2;
import defpackage.e22;
import defpackage.e61;
import defpackage.et;
import defpackage.ey0;
import defpackage.f22;
import defpackage.f61;
import defpackage.f80;
import defpackage.ft;
import defpackage.g61;
import defpackage.gt;
import defpackage.gx2;
import defpackage.h61;
import defpackage.hd0;
import defpackage.ht;
import defpackage.i22;
import defpackage.iy0;
import defpackage.j22;
import defpackage.jk2;
import defpackage.jn0;
import defpackage.jt3;
import defpackage.kd;
import defpackage.kf3;
import defpackage.kq3;
import defpackage.l2;
import defpackage.lf3;
import defpackage.lq3;
import defpackage.m61;
import defpackage.mf1;
import defpackage.mf3;
import defpackage.mq0;
import defpackage.mq3;
import defpackage.ns3;
import defpackage.nw2;
import defpackage.on0;
import defpackage.ow2;
import defpackage.p12;
import defpackage.qw2;
import defpackage.qz1;
import defpackage.r61;
import defpackage.rd;
import defpackage.s61;
import defpackage.sf1;
import defpackage.sf3;
import defpackage.sj1;
import defpackage.sl;
import defpackage.t61;
import defpackage.tl;
import defpackage.tr3;
import defpackage.tu0;
import defpackage.ul;
import defpackage.vl;
import defpackage.vm2;
import defpackage.vx1;
import defpackage.wl;
import defpackage.wr3;
import defpackage.wx1;
import defpackage.xx1;
import defpackage.ye2;
import defpackage.yg1;
import defpackage.yl;
import defpackage.yr3;
import defpackage.yw2;
import defpackage.zg0;
import defpackage.zl;
import defpackage.zx1;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ComponentCallbacks2 {
    public static volatile a i;
    public static volatile boolean j;
    public final yl a;
    public final i22 b;
    public final c c;
    public final Registry d;
    public final kd e;
    public final qw2 f;
    public final f80 g;
    public final List<ow2> h = new ArrayList();

    /* JADX INFO: renamed from: com.bumptech.glide.a$a, reason: collision with other inner class name */
    public interface InterfaceC0061a {
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public a(@NonNull Context context, @NonNull g gVar, @NonNull i22 i22Var, @NonNull yl ylVar, @NonNull kd kdVar, @NonNull qw2 qw2Var, @NonNull f80 f80Var, int i2, @NonNull InterfaceC0061a interfaceC0061a, @NonNull Map map, @NonNull List list) {
        this.a = ylVar;
        this.e = kdVar;
        this.b = i22Var;
        this.f = qw2Var;
        this.g = f80Var;
        Resources resources = context.getResources();
        Registry registry = new Registry();
        this.d = registry;
        DefaultImageHeaderParser defaultImageHeaderParser = new DefaultImageHeaderParser();
        yg1 yg1Var = registry.g;
        synchronized (yg1Var) {
            yg1Var.a.add(defaultImageHeaderParser);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 27) {
            tu0 tu0Var = new tu0();
            yg1 yg1Var2 = registry.g;
            synchronized (yg1Var2) {
                yg1Var2.a.add(tu0Var);
            }
        }
        List<ImageHeaderParser> listE = registry.e();
        gt gtVar = new gt(context, listE, ylVar, kdVar);
        jt3 jt3Var = new jt3(ylVar, new jt3.g());
        jn0 jn0Var = new jn0(registry.e(), resources.getDisplayMetrics(), ylVar, kdVar);
        dt dtVar = new dt(jn0Var);
        kf3 kf3Var = new kf3(jn0Var, kdVar);
        dx2 dx2Var = new dx2(context);
        gx2.c cVar = new gx2.c(resources);
        gx2.d dVar = new gx2.d(resources);
        gx2.b bVar = new gx2.b(resources);
        gx2.a aVar = new gx2.a(resources);
        wl wlVar = new wl(kdVar);
        sl slVar = new sl();
        g61 g61Var = new g61();
        ContentResolver contentResolver = context.getContentResolver();
        et etVar = new et();
        mq0 mq0Var = registry.b;
        synchronized (mq0Var) {
            mq0Var.a.add(new mq0.a<>(ByteBuffer.class, etVar));
        }
        lf3 lf3Var = new lf3(kdVar);
        mq0 mq0Var2 = registry.b;
        synchronized (mq0Var2) {
            mq0Var2.a.add(new mq0.a<>(InputStream.class, lf3Var));
        }
        registry.d("Bitmap", ByteBuffer.class, Bitmap.class, dtVar);
        registry.d("Bitmap", InputStream.class, Bitmap.class, kf3Var);
        if (ParcelFileDescriptorRewinder.c()) {
            registry.d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new ye2(jn0Var));
        }
        registry.d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, jt3Var);
        registry.d("Bitmap", AssetFileDescriptor.class, Bitmap.class, new jt3(ylVar, new jt3.c()));
        mq3.a<?> aVar2 = mq3.a.a;
        registry.b(Bitmap.class, Bitmap.class, aVar2);
        registry.d("Bitmap", Bitmap.class, Bitmap.class, new kq3());
        registry.a(Bitmap.class, wlVar);
        registry.d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new tl(resources, dtVar));
        registry.d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new tl(resources, kf3Var));
        registry.d("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new tl(resources, jt3Var));
        registry.a(BitmapDrawable.class, new ul(ylVar, wlVar));
        registry.d("Gif", InputStream.class, f61.class, new mf3(listE, gtVar, kdVar));
        registry.d("Gif", ByteBuffer.class, f61.class, gtVar);
        registry.a(f61.class, new h61());
        registry.b(e61.class, e61.class, aVar2);
        registry.d("Bitmap", e61.class, Bitmap.class, new m61(ylVar));
        registry.d("legacy_append", Uri.class, Drawable.class, dx2Var);
        registry.d("legacy_append", Uri.class, Bitmap.class, new yw2(dx2Var, ylVar));
        registry.g(new ht.a());
        registry.b(File.class, ByteBuffer.class, new ft.b());
        registry.b(File.class, InputStream.class, new iy0.e());
        registry.d("legacy_append", File.class, File.class, new ey0());
        registry.b(File.class, ParcelFileDescriptor.class, new iy0.b());
        registry.b(File.class, File.class, aVar2);
        registry.g(new c.a(kdVar));
        if (ParcelFileDescriptorRewinder.c()) {
            registry.g(new ParcelFileDescriptorRewinder.a());
        }
        Class cls = Integer.TYPE;
        registry.b(cls, InputStream.class, cVar);
        registry.b(cls, ParcelFileDescriptor.class, bVar);
        registry.b(Integer.class, InputStream.class, cVar);
        registry.b(Integer.class, ParcelFileDescriptor.class, bVar);
        registry.b(Integer.class, Uri.class, dVar);
        registry.b(cls, AssetFileDescriptor.class, aVar);
        registry.b(Integer.class, AssetFileDescriptor.class, aVar);
        registry.b(cls, Uri.class, dVar);
        registry.b(String.class, InputStream.class, new hd0.c());
        registry.b(Uri.class, InputStream.class, new hd0.c());
        registry.b(String.class, InputStream.class, new sf3.c());
        registry.b(String.class, ParcelFileDescriptor.class, new sf3.b());
        registry.b(String.class, AssetFileDescriptor.class, new sf3.a());
        registry.b(Uri.class, InputStream.class, new sf1.a());
        registry.b(Uri.class, InputStream.class, new rd.c(context.getAssets()));
        registry.b(Uri.class, ParcelFileDescriptor.class, new rd.b(context.getAssets()));
        registry.b(Uri.class, InputStream.class, new e22.a(context));
        registry.b(Uri.class, InputStream.class, new f22.a(context));
        if (i3 >= 29) {
            registry.b(Uri.class, InputStream.class, new vm2.c(context));
            registry.b(Uri.class, ParcelFileDescriptor.class, new vm2.b(context));
        }
        registry.b(Uri.class, InputStream.class, new tr3.d(contentResolver));
        registry.b(Uri.class, ParcelFileDescriptor.class, new tr3.b(contentResolver));
        registry.b(Uri.class, AssetFileDescriptor.class, new tr3.a(contentResolver));
        registry.b(Uri.class, InputStream.class, new yr3.a());
        registry.b(URL.class, InputStream.class, new wr3.a());
        registry.b(Uri.class, File.class, new d22.a(context));
        registry.b(t61.class, InputStream.class, new mf1.a());
        registry.b(byte[].class, ByteBuffer.class, new ct.a());
        registry.b(byte[].class, InputStream.class, new ct.d());
        registry.b(Uri.class, Uri.class, aVar2);
        registry.b(Drawable.class, Drawable.class, aVar2);
        registry.d("legacy_append", Drawable.class, Drawable.class, new lq3());
        registry.h(Bitmap.class, BitmapDrawable.class, new vl(resources));
        registry.h(Bitmap.class, byte[].class, slVar);
        registry.h(Drawable.class, byte[].class, new on0(ylVar, slVar, g61Var));
        registry.h(f61.class, byte[].class, g61Var);
        if (i3 >= 23) {
            jt3 jt3Var2 = new jt3(ylVar, new jt3.d());
            registry.c(ByteBuffer.class, Bitmap.class, jt3Var2);
            registry.c(ByteBuffer.class, BitmapDrawable.class, new tl(resources, jt3Var2));
        }
        this.c = new c(context, kdVar, registry, new jk2(), interfaceC0061a, map, list, gVar, i2);
    }

    @GuardedBy("Glide.class")
    public static void a(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        if (j) {
            throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
        }
        j = true;
        b bVar = new b();
        Context applicationContext = context.getApplicationContext();
        Collections.emptyList();
        ArrayList<s61> arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
            if (applicationInfo.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    l2.c(applicationInfo.metaData);
                }
                for (String str : applicationInfo.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                        arrayList.add(qz1.a(str));
                    }
                }
            }
            if (generatedAppGlideModule != null && !generatedAppGlideModule.c().isEmpty()) {
                Set<Class<?>> setC = generatedAppGlideModule.c();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    s61 s61Var = (s61) it.next();
                    if (setC.contains(s61Var.getClass())) {
                        if (Log.isLoggable("Glide", 3)) {
                            s61Var.toString();
                        }
                        it.remove();
                    }
                }
            }
            if (Log.isLoggable("Glide", 3)) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((s61) it2.next()).getClass().toString();
                }
            }
            bVar.m = null;
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ((s61) it3.next()).a(applicationContext, bVar);
            }
            if (bVar.f == null) {
                int iA = r61.a();
                if (TextUtils.isEmpty("source")) {
                    throw new IllegalArgumentException("Name must be non-null and non-empty, but given: source");
                }
                bVar.f = new r61(new ThreadPoolExecutor(iA, iA, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new r61.a("source", false)));
            }
            if (bVar.g == null) {
                int i2 = r61.c;
                if (TextUtils.isEmpty("disk-cache")) {
                    throw new IllegalArgumentException("Name must be non-null and non-empty, but given: disk-cache");
                }
                bVar.g = new r61(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new r61.a("disk-cache", true)));
            }
            if (bVar.n == null) {
                int i3 = r61.a() >= 4 ? 2 : 1;
                if (TextUtils.isEmpty("animation")) {
                    throw new IllegalArgumentException("Name must be non-null and non-empty, but given: animation");
                }
                bVar.n = new r61(new ThreadPoolExecutor(i3, i3, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new r61.a("animation", true)));
            }
            if (bVar.i == null) {
                bVar.i = new j22(new j22.a(applicationContext));
            }
            if (bVar.j == null) {
                bVar.j = new zg0();
            }
            if (bVar.c == null) {
                int i4 = bVar.i.a;
                if (i4 > 0) {
                    bVar.c = new wx1(i4);
                } else {
                    bVar.c = new zl();
                }
            }
            if (bVar.d == null) {
                bVar.d = new vx1(bVar.i.d);
            }
            if (bVar.e == null) {
                bVar.e = new zx1(bVar.i.b);
            }
            if (bVar.h == null) {
                bVar.h = new sj1(applicationContext);
            }
            if (bVar.b == null) {
                bVar.b = new g(bVar.e, bVar.h, bVar.g, bVar.f, new r61(new ThreadPoolExecutor(0, Integer.MAX_VALUE, r61.b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new r61.a("source-unlimited", false))), bVar.n);
            }
            List<nw2<Object>> list = bVar.o;
            if (list == null) {
                bVar.o = Collections.emptyList();
            } else {
                bVar.o = Collections.unmodifiableList(list);
            }
            a aVar = new a(applicationContext, bVar.b, bVar.e, bVar.c, bVar.d, new qw2(bVar.m), bVar.j, bVar.k, bVar.l, bVar.a, bVar.o);
            for (s61 s61Var2 : arrayList) {
                try {
                    s61Var2.b(applicationContext, aVar, aVar.d);
                } catch (AbstractMethodError e) {
                    StringBuilder sbA = p12.a("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ");
                    sbA.append(s61Var2.getClass().getName());
                    throw new IllegalStateException(sbA.toString(), e);
                }
            }
            applicationContext.registerComponentCallbacks(aVar);
            i = aVar;
            j = false;
        } catch (PackageManager.NameNotFoundException e2) {
            throw new RuntimeException("Unable to find metadata to parse GlideModules", e2);
        }
    }

    @NonNull
    public static a b(@NonNull Context context) {
        if (i == null) {
            GeneratedAppGlideModule generatedAppGlideModule = null;
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
            } catch (IllegalAccessException e) {
                c(e);
                throw null;
            } catch (InstantiationException e2) {
                c(e2);
                throw null;
            } catch (NoSuchMethodException e3) {
                c(e3);
                throw null;
            } catch (InvocationTargetException e4) {
                c(e4);
                throw null;
            }
            synchronized (a.class) {
                if (i == null) {
                    a(context, generatedAppGlideModule);
                }
            }
        }
        return i;
    }

    public static void c(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    @NonNull
    public static ow2 e(@NonNull Context context) {
        if (context != null) {
            return b(context).f.c(context);
        }
        throw new NullPointerException("You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<ow2>] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList, java.util.List<ow2>] */
    public final void d(ow2 ow2Var) {
        synchronized (this.h) {
            if (!this.h.contains(ow2Var)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            this.h.remove(ow2Var);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        ns3.a();
        ((xx1) this.b).e(0L);
        this.a.d();
        this.e.d();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<ow2>] */
    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        long j2;
        ns3.a();
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((ow2) it.next()).getClass();
        }
        zx1 zx1Var = (zx1) this.b;
        zx1Var.getClass();
        if (i2 >= 40) {
            zx1Var.e(0L);
        } else if (i2 >= 20 || i2 == 15) {
            synchronized (zx1Var) {
                j2 = zx1Var.b;
            }
            zx1Var.e(j2 / 2);
        }
        this.a.c(i2);
        this.e.c(i2);
    }
}
