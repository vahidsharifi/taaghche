package defpackage;

import android.app.Application;
import android.content.SharedPreferences;
import defpackage.hy2;
import ir.taaghche.apiprovider.di.ApiUrl;
import ir.taaghche.core.app.TaaghcheBaseApplication;
import ir.taaghche.native_libs.epub_engine.Epub;
import ir.taaghche.native_libs.native_libsJNI;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class v8 implements ul2 {
    public static ph1 a(da daVar, hy2 hy2Var) {
        return (ph1) rc.a(daVar, hy2Var, "retrofit", ph1.class, "retrofit.create(InAppPurchaseService::class.java)");
    }

    public static hy2 b(l lVar, qb2 qb2Var, i03 i03Var, a81 a81Var, ApiUrl apiUrl) {
        lVar.getClass();
        kb.f(qb2Var, "client");
        kb.f(i03Var, "rxConverter");
        kb.f(a81Var, "gson");
        hy2.b bVar = new hy2.b();
        bVar.c(apiUrl.getLibraryCategory() + '/');
        bVar.a(i03Var);
        return gr.b(bVar, a81Var, qb2Var);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    public static dr2 c(xv2 xv2Var, Application application, g60 g60Var) {
        xv2Var.getClass();
        try {
            int iE = g60Var.e();
            Epub epub = Epub.d;
            return new ci0(application, iE, native_libsJNI.Fc8adeff88116ec71e99dcb66db9027f3(""));
        } catch (Exception e) {
            boolean z = application instanceof TaaghcheBaseApplication;
            if (z) {
                ma0.i(application, g60Var.f(), TaaghcheBaseApplication.b, TaaghcheBaseApplication.c);
                pa.g("AndroidId:" + TaaghcheBaseApplication.a);
            }
            pa.d(e);
            pa.i(e);
            g60Var.getClass();
            try {
                File externalFilesDir = application.getExternalFilesDir(null);
                if (externalFilesDir != null) {
                    my0.a(externalFilesDir);
                }
                File filesDir = application.getFilesDir();
                if (filesDir != null) {
                    my0.a(filesDir.getParentFile());
                }
                SharedPreferences sharedPreferences = g60Var.a;
                if (sharedPreferences != null) {
                    sharedPreferences.edit().clear().commit();
                }
                ?? r0 = g60Var.c;
                if (r0 != 0) {
                    r0.clear();
                }
                Epub epub2 = Epub.d;
                Epub.aeb(Epub.class);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            g60Var.y(true);
            if (z) {
                ((TaaghcheBaseApplication) application).c();
            }
            Epub epub3 = Epub.d;
            return new ci0(application, -1, native_libsJNI.Fc8adeff88116ec71e99dcb66db9027f3(""));
        }
    }

    public static nq2 d(da daVar, hy2 hy2Var) {
        return (nq2) rc.a(daVar, hy2Var, "retrofit", nq2.class, "retrofit.create(ReadingTimeService::class.java)");
    }

    public static hy2 e(l lVar, qb2 qb2Var, i03 i03Var, a81 a81Var, ApiUrl apiUrl) {
        lVar.getClass();
        kb.f(qb2Var, "client");
        kb.f(i03Var, "rxConverter");
        kb.f(a81Var, "gson");
        hy2.b bVar = new hy2.b();
        bVar.c("http://search.taaghche.ir/api/search/");
        bVar.a(i03Var);
        bVar.b(a81Var);
        bVar.e(qb2Var);
        return bVar.d();
    }
}
