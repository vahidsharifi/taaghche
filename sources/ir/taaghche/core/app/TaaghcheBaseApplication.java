package ir.taaghche.core.app;

import android.provider.Settings;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.multidex.MultiDexApplication;
import defpackage.my0;
import defpackage.p12;
import defpackage.pa;
import defpackage.pd;
import defpackage.st0;
import ir.taaghche.core.utils.StorageNotFoundException;
import ir.taaghche.native_libs.epub_engine.Epub;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class TaaghcheBaseApplication extends MultiDexApplication {
    public static String a = null;
    public static int b = -1;
    public static boolean c = false;

    public final void b() {
        c();
        AppCompatDelegate.setDefaultNightMode(1);
        try {
            String string = Settings.Secure.getString(getApplicationContext().getContentResolver(), "android_id");
            a = string;
            if (string == null) {
                string = "UnKnown";
            }
            a = string;
        } catch (Throwable unused) {
            StringBuilder sbA = p12.a("TaaghcheBaseApplication:ANDROID_ID:");
            sbA.append(a);
            pa.c(sbA.toString());
            a = "UnKNown";
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0031 -> B:50:0x003a). Please report as a decompilation issue!!! */
    public final void c() {
        String strD;
        String strK = "";
        pa.c("TaaghcheBaseApplication:initNativeLibrary");
        try {
            if (new File(my0.j(this)).exists()) {
                my0.m(my0.j(this), my0.k(this));
            } else {
                pd.a(this, getFilesDir().getAbsolutePath());
            }
        } catch (StorageNotFoundException | IOException e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
        }
        try {
            if (new File(my0.f(this)).exists()) {
                my0.m(my0.f(this), my0.g(this));
            }
        } catch (StorageNotFoundException | IOException e2) {
            pa.d(e2);
            pa.i(e2);
            e2.printStackTrace();
        }
        try {
            if (new File(my0.h(this)).exists()) {
                my0.m(my0.h(this), my0.i(this));
            }
        } catch (StorageNotFoundException | IOException e3) {
            pa.d(e3);
            pa.i(e3);
            e3.printStackTrace();
        }
        try {
            strD = my0.d(this);
        } catch (StorageNotFoundException e4) {
            e = e4;
            strD = "";
        }
        try {
            strK = my0.k(this);
        } catch (StorageNotFoundException e5) {
            e = e5;
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
        }
        try {
            st0.b(new FileInputStream(strK));
        } catch (FileNotFoundException e6) {
            pa.d(e6);
            pa.i(e6);
            e6.printStackTrace();
        }
        pa.c("TaaghcheBaseApplication:initNativeLibrary:dumpPath=" + strD);
        pa.c("TaaghcheBaseApplication:initNativeLibrary:indexPath=" + strK);
        Epub.l(strD, strK);
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
    }
}
