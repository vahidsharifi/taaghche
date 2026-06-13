package androidx.core.provider;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LruCache;
import androidx.collection.SimpleArrayMap;
import androidx.core.util.Consumer;
import defpackage.hw2;
import defpackage.jw2;
import defpackage.lu;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final LruCache<String, Typeface> a = new LruCache<>(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;

    @GuardedBy("LOCK")
    public static final SimpleArrayMap<String, ArrayList<Consumer<d>>> d;

    public class a implements Consumer<d> {
        public final /* synthetic */ androidx.core.provider.c a;

        public a(androidx.core.provider.c cVar) {
            this.a = cVar;
        }

        @Override // androidx.core.util.Consumer
        public final void accept(d dVar) {
            d dVar2 = dVar;
            if (dVar2 == null) {
                dVar2 = new d(-3);
            }
            this.a.a(dVar2);
        }
    }

    public class b implements Callable<d> {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ FontRequest c;
        public final /* synthetic */ int d;

        public b(String str, Context context, FontRequest fontRequest, int i) {
            this.a = str;
            this.b = context;
            this.c = fontRequest;
            this.d = i;
        }

        @Override // java.util.concurrent.Callable
        public final d call() {
            try {
                return f.b(this.a, this.b, this.c, this.d);
            } catch (Throwable unused) {
                return new d(-3);
            }
        }
    }

    public class c implements Consumer<d> {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // androidx.core.util.Consumer
        public final void accept(d dVar) {
            d dVar2 = dVar;
            synchronized (f.c) {
                SimpleArrayMap<String, ArrayList<Consumer<d>>> simpleArrayMap = f.d;
                ArrayList<Consumer<d>> arrayList = simpleArrayMap.get(this.a);
                if (arrayList == null) {
                    return;
                }
                simpleArrayMap.remove(this.a);
                for (int i = 0; i < arrayList.size(); i++) {
                    arrayList.get(i).accept(dVar2);
                }
            }
        }
    }

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new hw2());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new SimpleArrayMap<>();
    }

    public static String a(@NonNull FontRequest fontRequest, int i) {
        return fontRequest.getId() + "-" + i;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003f  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.core.provider.f.d b(@androidx.annotation.NonNull java.lang.String r7, @androidx.annotation.NonNull android.content.Context r8, @androidx.annotation.NonNull androidx.core.provider.FontRequest r9, int r10) {
        /*
            androidx.collection.LruCache<java.lang.String, android.graphics.Typeface> r0 = androidx.core.provider.f.a
            java.lang.Object r0 = r0.get(r7)
            android.graphics.Typeface r0 = (android.graphics.Typeface) r0
            if (r0 == 0) goto L10
            androidx.core.provider.f$d r7 = new androidx.core.provider.f$d
            r7.<init>(r0)
            return r7
        L10:
            r0 = 0
            androidx.core.provider.FontsContractCompat$FontFamilyResult r9 = androidx.core.provider.d.a(r8, r9, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6b
            int r1 = r9.getStatusCode()
            r2 = 1
            r3 = -3
            if (r1 == 0) goto L26
            int r1 = r9.getStatusCode()
            if (r1 == r2) goto L24
            goto L3f
        L24:
            r1 = -2
            goto L48
        L26:
            androidx.core.provider.FontsContractCompat$FontInfo[] r1 = r9.getFonts()
            r4 = 0
            if (r1 == 0) goto L47
            int r5 = r1.length
            if (r5 != 0) goto L31
            goto L47
        L31:
            int r2 = r1.length
            r5 = 0
        L33:
            if (r5 >= r2) goto L46
            r6 = r1[r5]
            int r6 = r6.getResultCode()
            if (r6 == 0) goto L43
            if (r6 >= 0) goto L41
        L3f:
            r1 = -3
            goto L48
        L41:
            r1 = r6
            goto L48
        L43:
            int r5 = r5 + 1
            goto L33
        L46:
            r2 = 0
        L47:
            r1 = r2
        L48:
            if (r1 == 0) goto L50
            androidx.core.provider.f$d r7 = new androidx.core.provider.f$d
            r7.<init>(r1)
            return r7
        L50:
            androidx.core.provider.FontsContractCompat$FontInfo[] r9 = r9.getFonts()
            android.graphics.Typeface r8 = androidx.core.graphics.TypefaceCompat.createFromFontInfo(r8, r0, r9, r10)
            if (r8 == 0) goto L65
            androidx.collection.LruCache<java.lang.String, android.graphics.Typeface> r9 = androidx.core.provider.f.a
            r9.put(r7, r8)
            androidx.core.provider.f$d r7 = new androidx.core.provider.f$d
            r7.<init>(r8)
            return r7
        L65:
            androidx.core.provider.f$d r7 = new androidx.core.provider.f$d
            r7.<init>(r3)
            return r7
        L6b:
            androidx.core.provider.f$d r7 = new androidx.core.provider.f$d
            r8 = -1
            r7.<init>(r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.provider.f.b(java.lang.String, android.content.Context, androidx.core.provider.FontRequest, int):androidx.core.provider.f$d");
    }

    public static Typeface c(@NonNull Context context, @NonNull FontRequest fontRequest, int i, @Nullable Executor executor, @NonNull androidx.core.provider.c cVar) {
        String strA = a(fontRequest, i);
        Typeface typeface = a.get(strA);
        if (typeface != null) {
            cVar.b.post(new androidx.core.provider.a(cVar.a, typeface));
            return typeface;
        }
        a aVar = new a(cVar);
        synchronized (c) {
            SimpleArrayMap<String, ArrayList<Consumer<d>>> simpleArrayMap = d;
            ArrayList<Consumer<d>> arrayList = simpleArrayMap.get(strA);
            if (arrayList != null) {
                arrayList.add(aVar);
                return null;
            }
            ArrayList<Consumer<d>> arrayList2 = new ArrayList<>();
            arrayList2.add(aVar);
            simpleArrayMap.put(strA, arrayList2);
            b bVar = new b(strA, context, fontRequest, i);
            if (executor == null) {
                executor = b;
            }
            executor.execute(new jw2(lu.b(), bVar, new c(strA)));
            return null;
        }
    }

    public static final class d {
        public final Typeface a;
        public final int b;

        public d(int i) {
            this.a = null;
            this.b = i;
        }

        @SuppressLint({"WrongConstant"})
        public d(@NonNull Typeface typeface) {
            this.a = typeface;
            this.b = 0;
        }
    }
}
