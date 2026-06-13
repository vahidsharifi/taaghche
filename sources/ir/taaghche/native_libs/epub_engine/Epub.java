package ir.taaghche.native_libs.epub_engine;

import ir.taaghche.native_libs.StringVector;
import ir.taaghche.native_libs.ePUB;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Epub extends ePUB implements Serializable {
    public static Epub d;
    public StringVector c;

    static {
        System.out.println(System.getProperty("java.library.path"));
        System.loadLibrary("native_libs");
        d = null;
    }

    public Epub(String str, String str2, String str3) {
        super(str, str2, str3);
        this.c = null;
    }

    public static native void aea(Class cls, String str, String str2);

    public static native void aeb(Class cls);

    public static void l(String str, String str2) {
        aea(Epub.class, str, str2);
    }

    public final void finalize() {
        a();
    }

    public final int h(String str) {
        if (this.c == null) {
            this.c = d.c();
        }
        int i = -1;
        for (int i2 = 0; i2 < this.c.b(); i2++) {
            if (str.equals(this.c.a(i2))) {
                i = i2;
            }
        }
        return i;
    }

    public final String i(int i) {
        if (this.c == null) {
            this.c = d.c();
        }
        return this.c.a(i);
    }

    public final boolean j() {
        return this.a == 0;
    }
}
