package com.microsoft.appcenter.crashes;

import android.annotation.SuppressLint;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.microsoft.appcenter.crashes.model.NativeException;
import com.microsoft.appcenter.utils.DeviceInfoHelper;
import defpackage.at0;
import defpackage.cq3;
import defpackage.g;
import defpackage.h;
import defpackage.h81;
import defpackage.hu0;
import defpackage.i;
import defpackage.j;
import defpackage.jb0;
import defpackage.js3;
import defpackage.jv1;
import defpackage.kb0;
import defpackage.ky0;
import defpackage.l2;
import defpackage.ma3;
import defpackage.n81;
import defpackage.ng0;
import defpackage.nz1;
import defpackage.oz;
import defpackage.oz1;
import defpackage.p44;
import defpackage.px3;
import defpackage.rk0;
import defpackage.th3;
import defpackage.tj1;
import defpackage.u83;
import defpackage.vs0;
import defpackage.ws0;
import defpackage.xg0;
import defpackage.xh0;
import defpackage.xs0;
import defpackage.ys0;
import defpackage.zs0;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Crashes extends h {
    public static final c n = new c();

    @SuppressLint({"StaticFieldLeak"})
    public static Crashes o;
    public final Map<String, jv1> c;
    public final Map<UUID, d> d;
    public final Map<UUID, d> e;
    public xh0 f;
    public Context g;
    public long h;
    public rk0 i;
    public cq3 j;
    public tj1 k;
    public a l;
    public boolean m;

    public class a implements ComponentCallbacks2 {
        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(@NonNull Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
            Crashes.n(80);
        }

        @Override // android.content.ComponentCallbacks2
        public final void onTrimMemory(int i) {
            Crashes.n(i);
        }
    }

    public interface b {
        void a();

        boolean b();
    }

    public static class c extends tj1 {
    }

    public static class d {
        public final nz1 a;
        public final p44 b;

        public d(nz1 nz1Var, p44 p44Var) {
            this.a = nz1Var;
            this.b = p44Var;
        }
    }

    public interface e {
    }

    public Crashes() {
        HashMap map = new HashMap();
        this.c = map;
        oz1 oz1Var = oz1.a;
        map.put("managedError", oz1Var);
        map.put("handledError", h81.a);
        ws0 ws0Var = ws0.a;
        map.put("errorAttachment", ws0Var);
        xh0 xh0Var = new xh0();
        this.f = xh0Var;
        xh0Var.a("managedError", oz1Var);
        this.f.a("errorAttachment", ws0Var);
        this.k = n;
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
    }

    @NonNull
    public static synchronized Crashes getInstance() {
        if (o == null) {
            o = new Crashes();
        }
        return o;
    }

    public static void n(int i) {
        SharedPreferences.Editor editorEdit = ma3.b.edit();
        editorEdit.putInt("com.microsoft.appcenter.crashes.memory", i);
        editorEdit.apply();
        String.format("The memory running level (%s) was saved.", Integer.valueOf(i));
    }

    public static void o(Crashes crashes, UUID uuid, Iterable iterable) {
        crashes.getClass();
        if (iterable == null) {
            uuid.toString();
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            vs0 vs0Var = (vs0) it.next();
            if (vs0Var != null) {
                UUID uuidRandomUUID = UUID.randomUUID();
                vs0Var.g = uuidRandomUUID;
                vs0Var.h = uuid;
                if ((uuidRandomUUID == null || uuid == null || vs0Var.i == null || vs0Var.k == null) ? false : true) {
                    if (vs0Var.k.length > 7340032) {
                        String.format(Locale.ENGLISH, "Discarding attachment with size above %d bytes: size=%d, fileName=%s.", 7340032, Integer.valueOf(vs0Var.k.length), vs0Var.j);
                    } else {
                        ((xg0) crashes.a).f(vs0Var, "groupErrors", 1);
                    }
                }
            }
        }
    }

    public static void x(Throwable th, Map<String, String> map, Iterable<vs0> iterable) {
        Crashes crashes = getInstance();
        synchronized (crashes) {
            com.microsoft.appcenter.crashes.d dVar = new com.microsoft.appcenter.crashes.d(th);
            synchronized (crashes) {
                crashes.l(new com.microsoft.appcenter.crashes.e(crashes, UUID.randomUUID(), js3.a().b(), dVar, at0.i(map), iterable));
            }
        }
    }

    @Override // defpackage.ra
    public final void c() {
    }

    @Override // defpackage.ra
    public final Map<String, jv1> d() {
        return this.c;
    }

    @Override // defpackage.h, defpackage.ra
    public final synchronized void g(@NonNull Context context, @NonNull oz ozVar, String str, String str2, boolean z) {
        this.g = context;
        if (!h()) {
            ky0.g(new File(at0.b().getAbsolutePath(), "minidump"));
        }
        super.g(context, ozVar, str, str2, z);
        if (h()) {
            r();
        }
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.LinkedHashMap, java.util.Map<java.util.UUID, com.microsoft.appcenter.crashes.Crashes$d>] */
    @Override // defpackage.h
    public final synchronized void k(boolean z) {
        q();
        if (z) {
            a aVar = new a();
            this.l = aVar;
            this.g.registerComponentCallbacks(aVar);
        } else {
            File[] fileArrListFiles = at0.b().listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    l2.c(file);
                    if (!file.delete()) {
                        file.toString();
                    }
                }
            }
            this.e.clear();
            this.g.unregisterComponentCallbacks(this.l);
            this.l = null;
            ma3.b("com.microsoft.appcenter.crashes.memory");
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.LinkedHashMap, java.util.Map<java.util.UUID, com.microsoft.appcenter.crashes.Crashes$d>] */
    @Nullable
    @VisibleForTesting
    public final p44 p(nz1 nz1Var) {
        UUID uuid = nz1Var.g;
        if (this.e.containsKey(uuid)) {
            p44 p44Var = ((d) this.e.get(uuid)).b;
            p44Var.f = nz1Var.f;
            return p44Var;
        }
        File fileH = at0.h(uuid, ".throwable");
        if (fileH == null) {
            return null;
        }
        String strL = fileH.length() > 0 ? ky0.l(fileH) : null;
        p44 p44Var2 = new p44();
        p44Var2.a = nz1Var.g.toString();
        p44Var2.b = nz1Var.m;
        p44Var2.c = strL;
        p44Var2.d = nz1Var.o;
        p44Var2.e = nz1Var.b;
        p44Var2.f = nz1Var.f;
        this.e.put(uuid, new d(nz1Var, p44Var2));
        return p44Var2;
    }

    public final void q() {
        String strL;
        boolean zH = h();
        this.h = zH ? System.currentTimeMillis() : -1L;
        if (!zH) {
            cq3 cq3Var = this.j;
            if (cq3Var != null) {
                Thread.setDefaultUncaughtExceptionHandler(cq3Var.a);
                this.j = null;
                return;
            }
            return;
        }
        cq3 cq3Var2 = new cq3();
        this.j = cq3Var2;
        cq3Var2.a = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(cq3Var2);
        File[] fileArrListFiles = at0.f().listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                File[] fileArrListFiles2 = file.listFiles(new jb0());
                if (fileArrListFiles2 != null && fileArrListFiles2.length != 0) {
                    for (File file2 : fileArrListFiles2) {
                        s(file2, file);
                    }
                }
            } else {
                s(file, file);
            }
        }
        File fileC = at0.c();
        while (fileC != null && fileC.length() == 0) {
            fileC.toString();
            fileC.delete();
            fileC = at0.c();
        }
        if (fileC != null && (strL = ky0.l(fileC)) != null) {
            try {
                p((nz1) this.f.b(strL, null));
            } catch (JSONException unused) {
            }
        }
        File[] fileArrListFiles3 = at0.f().listFiles(new zs0());
        if (fileArrListFiles3 == null || fileArrListFiles3.length == 0) {
            return;
        }
        for (File file3 : fileArrListFiles3) {
            ky0.g(file3);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void r() {
        File[] fileArrListFiles = at0.b().listFiles(new xs0());
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file : fileArrListFiles) {
            l2.c(file);
            String strL = ky0.l(file);
            if (strL != null) {
                try {
                    nz1 nz1Var = (nz1) this.f.b(strL, null);
                    UUID uuid = nz1Var.g;
                    if (p(nz1Var) == null) {
                        t(uuid);
                    } else {
                        this.k.getClass();
                        this.d.put(uuid, this.e.get(uuid));
                    }
                } catch (JSONException unused) {
                    l2.c(file);
                    file.delete();
                }
            }
        }
        int i = ma3.b.getInt("com.microsoft.appcenter.crashes.memory", -1);
        if (i == 5 || i == 10 || i != 15) {
        }
        ma3.b("com.microsoft.appcenter.crashes.memory");
        n81.a(new kb0(this, ma3.a("com.microsoft.appcenter.crashes.always.send", false)));
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.NavigableMap<java.lang.Long, u83$a>, java.util.TreeMap] */
    public final void s(File file, File file2) {
        UUID uuidFromString;
        u83.a aVar;
        String strL;
        l2.c(file);
        long jLastModified = file.lastModified();
        File file3 = new File(at0.g(), file.getName());
        hu0 hu0Var = new hu0();
        hu0Var.a = "minidump";
        hu0Var.f = "appcenter.ndk";
        hu0Var.g = file3.getPath();
        nz1 nz1Var = new nz1();
        nz1Var.q = hu0Var;
        nz1Var.b = new Date(jLastModified);
        nz1Var.n = Boolean.TRUE;
        rk0 rk0Var = null;
        if (file2.isDirectory()) {
            try {
                uuidFromString = UUID.fromString(file2.getName());
            } catch (IllegalArgumentException unused) {
                uuidFromString = null;
            }
        } else {
            uuidFromString = null;
        }
        if (uuidFromString == null) {
            uuidFromString = UUID.randomUUID();
        }
        nz1Var.g = uuidFromString;
        u83 u83VarA = u83.a();
        synchronized (u83VarA) {
            Map.Entry entryFloorEntry = u83VarA.a.floorEntry(Long.valueOf(jLastModified));
            aVar = entryFloorEntry != null ? (u83.a) entryFloorEntry.getValue() : null;
        }
        if (aVar == null || aVar.c > jLastModified) {
            nz1Var.o = nz1Var.b;
        } else {
            nz1Var.o = new Date(aVar.c);
        }
        nz1Var.h = 0;
        nz1Var.i = "";
        nz1Var.e = js3.a().b();
        try {
            File[] fileArrListFiles = file2.listFiles(new ys0());
            if (fileArrListFiles != null && fileArrListFiles.length != 0 && (strL = ky0.l(fileArrListFiles[0])) != null) {
                try {
                    rk0 rk0Var2 = new rk0();
                    rk0Var2.a(new JSONObject(strL));
                    rk0Var = rk0Var2;
                } catch (JSONException unused2) {
                }
            }
            if (rk0Var == null) {
                Context context = this.g;
                synchronized (this) {
                    if (this.i == null) {
                        this.i = DeviceInfoHelper.a(context);
                    }
                    rk0Var = this.i;
                }
                rk0Var.b = "appcenter.ndk";
            }
            nz1Var.f = rk0Var;
            v(new NativeException(), nz1Var);
            if (!file.renameTo(file3)) {
                throw new IOException("Failed to move file");
            }
        } catch (Exception unused3) {
            file.delete();
            t(nz1Var.g);
            file.toString();
        }
    }

    public final void t(UUID uuid) {
        File fileH = at0.h(uuid, ".json");
        if (fileH != null) {
            fileH.getName();
            fileH.delete();
        }
        u(uuid);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    public final void u(UUID uuid) {
        String strL;
        this.e.remove(uuid);
        Map<String, String> map = px3.a;
        if (uuid != null) {
            File fileA = px3.a(uuid);
            if (fileA.exists()) {
                ?? r1 = px3.a;
                if (((String) r1.get(uuid.toString())) == null) {
                    File fileA2 = px3.a(uuid);
                    if (fileA2.exists() && (strL = ky0.l(fileA2)) != null) {
                        r1.put(uuid.toString(), strL);
                    }
                }
                fileA.delete();
            }
        }
        File fileH = at0.h(uuid, ".throwable");
        if (fileH != null) {
            fileH.getName();
            fileH.delete();
        }
    }

    @NonNull
    public final UUID v(Throwable th, nz1 nz1Var) throws IOException {
        File fileB = at0.b();
        UUID uuid = nz1Var.g;
        String string = uuid.toString();
        File file = new File(fileB, th3.a(string, ".json"));
        ky0.m(file, this.f.c(nz1Var));
        file.toString();
        File file2 = new File(fileB, th3.a(string, ".throwable"));
        if (th != null) {
            try {
                ky0.m(file2, Log.getStackTraceString(th));
                file2.toString();
            } catch (StackOverflowError unused) {
                th = null;
                file2.delete();
            }
        }
        if (th == null) {
            if (!file2.createNewFile()) {
                throw new IOException(file2.getName());
            }
            file2.toString();
        }
        return uuid;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final UUID w(Thread thread, Throwable th, hu0 hu0Var) {
        ng0 ng0Var;
        Crashes crashes = getInstance();
        synchronized (crashes) {
            ng0Var = new ng0();
            g gVar = new g(ng0Var);
            synchronized (crashes) {
                i iVar = new i(ng0Var);
                if (!crashes.m(new j(gVar), iVar, iVar)) {
                    iVar.run();
                }
            }
            while (true) {
                try {
                    ng0Var.a.await();
                    break;
                } catch (InterruptedException unused) {
                }
            }
            if (((Boolean) ng0Var.b).booleanValue() || this.m) {
                return null;
            }
            this.m = true;
            return v(th, at0.a(this.g, thread, hu0Var, Thread.getAllStackTraces(), this.h));
        }
        while (true) {
            ng0Var.a.await();
            break;
            break;
        }
        if (((Boolean) ng0Var.b).booleanValue()) {
            return null;
        }
        this.m = true;
        return v(th, at0.a(this.g, thread, hu0Var, Thread.getAllStackTraces(), this.h));
    }
}
