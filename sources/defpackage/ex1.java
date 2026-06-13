package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.WorkerThread;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class ex1 {
    public static final Map<String, sx1<cx1>> a = new HashMap();

    public class a implements nx1<cx1> {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [java.util.HashMap, java.util.Map<java.lang.String, sx1<cx1>>] */
        @Override // defpackage.nx1
        public final void onResult(cx1 cx1Var) {
            ex1.a.remove(this.a);
        }
    }

    public class b implements nx1<Throwable> {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [java.util.HashMap, java.util.Map<java.lang.String, sx1<cx1>>] */
        @Override // defpackage.nx1
        public final void onResult(Throwable th) {
            ex1.a.remove(this.a);
        }
    }

    public class c implements Callable<qx1<cx1>> {
        public final /* synthetic */ cx1 a;

        public c(cx1 cx1Var) {
            this.a = cx1Var;
        }

        @Override // java.util.concurrent.Callable
        public final qx1<cx1> call() {
            return new qx1<>(this.a);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.HashMap, java.util.Map<java.lang.String, sx1<cx1>>] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.HashMap, java.util.Map<java.lang.String, sx1<cx1>>] */
    public static sx1<cx1> a(@Nullable String str, Callable<qx1<cx1>> callable) {
        cx1 cx1Var;
        if (str == null) {
            cx1Var = null;
        } else {
            dx1 dx1Var = dx1.b;
            dx1Var.getClass();
            cx1Var = dx1Var.a.get(str);
        }
        if (cx1Var != null) {
            return new sx1<>(new c(cx1Var));
        }
        if (str != null) {
            ?? r0 = a;
            if (r0.containsKey(str)) {
                return (sx1) r0.get(str);
            }
        }
        sx1<cx1> sx1Var = new sx1<>(callable);
        if (str != null) {
            sx1Var.b(new a(str));
            sx1Var.a(new b(str));
            a.put(str, sx1Var);
        }
        return sx1Var;
    }

    @WorkerThread
    public static qx1<cx1> b(InputStream inputStream, @Nullable String str) {
        try {
            tq2 tq2Var = new tq2(sb2.g(inputStream));
            String[] strArr = com.airbnb.lottie.parser.moshi.a.e;
            return c(new com.airbnb.lottie.parser.moshi.b(tq2Var), str, true);
        } finally {
            ys3.b(inputStream);
        }
    }

    public static qx1<cx1> c(com.airbnb.lottie.parser.moshi.a aVar, @Nullable String str, boolean z) {
        try {
            try {
                cx1 cx1VarA = jx1.a(aVar);
                if (str != null) {
                    dx1 dx1Var = dx1.b;
                    dx1Var.getClass();
                    dx1Var.a.put(str, cx1VarA);
                }
                qx1<cx1> qx1Var = new qx1<>(cx1VarA);
                if (z) {
                    ys3.b(aVar);
                }
                return qx1Var;
            } catch (Exception e) {
                qx1<cx1> qx1Var2 = new qx1<>(e);
                if (z) {
                    ys3.b(aVar);
                }
                return qx1Var2;
            }
        } catch (Throwable th) {
            if (z) {
                ys3.b(aVar);
            }
            throw th;
        }
    }

    @WorkerThread
    public static qx1<cx1> d(ZipInputStream zipInputStream, @Nullable String str) {
        try {
            return e(zipInputStream, str);
        } finally {
            ys3.b(zipInputStream);
        }
    }

    @WorkerThread
    public static qx1<cx1> e(ZipInputStream zipInputStream, @Nullable String str) {
        mx1 next;
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            cx1 cx1Var = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    tq2 tq2Var = new tq2(sb2.g(zipInputStream));
                    String[] strArr = com.airbnb.lottie.parser.moshi.a.e;
                    cx1Var = c(new com.airbnb.lottie.parser.moshi.b(tq2Var), null, false).a;
                } else if (name.contains(".png") || name.contains(".webp")) {
                    map.put(name.split("/")[r1.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (cx1Var == null) {
                return new qx1<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                Iterator<mx1> it = cx1Var.d.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next.c.equals(str2)) {
                        break;
                    }
                }
                if (next != null) {
                    next.d = ys3.f((Bitmap) entry.getValue(), next.a, next.b);
                }
            }
            for (Map.Entry<String, mx1> entry2 : cx1Var.d.entrySet()) {
                if (entry2.getValue().d == null) {
                    StringBuilder sbA = p12.a("There is no image for ");
                    sbA.append(entry2.getValue().c);
                    return new qx1<>((Throwable) new IllegalStateException(sbA.toString()));
                }
            }
            if (str != null) {
                dx1 dx1Var = dx1.b;
                dx1Var.getClass();
                dx1Var.a.put(str, cx1Var);
            }
            return new qx1<>(cx1Var);
        } catch (IOException e) {
            return new qx1<>((Throwable) e);
        }
    }

    public static String f(Context context, @RawRes int i) {
        StringBuilder sbA = p12.a("rawRes");
        sbA.append((context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_");
        sbA.append(i);
        return sbA.toString();
    }
}
