package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Base64;
import defpackage.eh;
import defpackage.mo3;
import defpackage.t03;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class l80 implements ta2, t03.a {
    public static io a = null;
    public static final l80 b = new l80();
    public static int c = 16;

    public static void a(String str) {
        io ioVar = a;
        if (ioVar != null) {
            Bundle bundle = new Bundle();
            bundle.putString("type", str);
            ioVar.c("booklist_click_view", bundle);
        }
    }

    public static void b(String str) {
        io ioVar = a;
        if (ioVar != null) {
            ioVar.getClass();
            if (str == null) {
                ioVar.c("booklist_open", null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("type", str);
            ioVar.c("booklist_open", bundle);
        }
    }

    public static Object c(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    public static final void d(Closeable closeable, Throwable th) throws IOException {
        if (th == null) {
            closeable.close();
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th2) {
            nu.a(th, th2);
        }
    }

    public static final void f(tu tuVar, ul0 ul0Var) {
        ((uu) tuVar).i(new wl0(ul0Var));
    }

    public static float g(float f, float f2, float f3, float f4) {
        return (float) Math.hypot(f3 - f, f4 - f2);
    }

    public static float h(float f, float f2, float f3, float f4) {
        float fG = g(f, f2, 0.0f, 0.0f);
        float fG2 = g(f, f2, f3, 0.0f);
        float fG3 = g(f, f2, f3, f4);
        float fG4 = g(f, f2, 0.0f, f4);
        return (fG <= fG2 || fG <= fG3 || fG <= fG4) ? (fG2 <= fG3 || fG2 <= fG4) ? fG3 > fG4 ? fG3 : fG4 : fG2 : fG;
    }

    public static int i(Context context, float f) {
        if (f <= 0.0f) {
            return 0;
        }
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static String j(int i) {
        if (i > 99) {
            return tf3.b(String.valueOf(i / 10));
        }
        if (i > 9) {
            return tf3.a(i);
        }
        return tf3.b("0") + tf3.a(i);
    }

    public static String k(int i) {
        if (i >= 10) {
            return tf3.b(String.valueOf(i));
        }
        return tf3.b("0") + tf3.a(i);
    }

    public static final ta0 l(Executor executor) {
        if (executor instanceof ol0) {
        }
        return new qu0(executor);
    }

    public static final uu m(x90 x90Var) {
        if (!(x90Var instanceof kl0)) {
            return new uu(x90Var, 1);
        }
        uu uuVarM = ((kl0) x90Var).m();
        if (uuVarM != null) {
            if (!uuVarM.A()) {
                uuVarM = null;
            }
            if (uuVarM != null) {
                return uuVarM;
            }
        }
        return new uu(x90Var, 2);
    }

    public static float n(float f, float f2, float f3) {
        return (f3 * f2) + ((1.0f - f3) * f);
    }

    @Override // t03.a
    public Object apply(Object obj) {
        Cursor cursor = (Cursor) obj;
        nq0 nq0Var = t03.e;
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            mo3.a aVarA = mo3.a();
            aVarA.b(cursor.getString(1));
            aVarA.c(wk2.b(cursor.getInt(2)));
            String string = cursor.getString(3);
            eh.a aVar = (eh.a) aVarA;
            aVar.b = string == null ? null : Base64.decode(string, 0);
            arrayList.add(aVar.a());
        }
        return arrayList;
    }

    @Override // defpackage.ta2
    public Object e() {
        return new ConcurrentHashMap();
    }
}
