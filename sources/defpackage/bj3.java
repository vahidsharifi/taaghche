package defpackage;

import ir.taaghche.native_libs.StringPair;
import ir.taaghche.native_libs.StringPairVector;
import ir.taaghche.native_libs.epub_engine.Epub;
import ir.taaghche.native_libs.native_libsJNI;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class bj3 {
    public String a;
    public String b;
    public long c;
    public LinkedHashMap<String, String> d;
    public HashMap<String, String> e;
    public String f;

    public bj3(String str, long j) {
        this.e = null;
        this.c = j;
        this.f = str;
        Epub epub = Epub.d;
        if (native_libsJNI.Fc6dd8d0217dad2aa9f5333e5b3b7cb65(epub.a, epub, str, j) == 0) {
            return;
        }
        Epub epub2 = Epub.d;
        String strF71ab5bfeb951f157d71bbd9df65a1e07 = native_libsJNI.F71ab5bfeb951f157d71bbd9df65a1e07(epub2.a, epub2, str, j);
        this.b = strF71ab5bfeb951f157d71bbd9df65a1e07;
        if (strF71ab5bfeb951f157d71bbd9df65a1e07 != null) {
            this.b = strF71ab5bfeb951f157d71bbd9df65a1e07.replace("\n", " ").replaceAll("[\u200a\u200b\u200d\u200e\u200f]", "\u200c");
        }
        this.a = Epub.d.g(str, j);
        this.d = new LinkedHashMap<>();
    }

    public final String a(String str) {
        if (this.e == null) {
            this.e = new HashMap<>();
            Epub epub = Epub.d;
            String str2 = this.f;
            long j = this.c;
            epub.getClass();
            StringPairVector stringPairVector = new StringPairVector(native_libsJNI.Fb46e099974e7075608e414b207fecbb1(epub.a, epub, str2, j));
            for (int i = 0; i < native_libsJNI.F382db7930a98d3b271d55a0960bd6129(stringPairVector.a, stringPairVector); i++) {
                StringPair stringPair = new StringPair(native_libsJNI.F190020014741693e2e2a29cc260c41f0(stringPairVector.a, stringPairVector, i));
                this.e.put(stringPair.a(), stringPair.b());
            }
        }
        try {
            return this.e.get(str);
        } catch (Exception e) {
            System.out.format("No Attrib Found %s\n", e.getMessage());
            return "";
        }
    }

    public final int b() {
        String str = this.b;
        if (str == null) {
            return 0;
        }
        return str.length();
    }

    public final boolean c() {
        String str = this.b;
        return str != null && str.equals("\n");
    }

    public final boolean d() {
        return "img".equals(this.a) || "image".equals(this.a);
    }

    public bj3(String str) {
        this.e = null;
        this.b = "\n";
        this.f = str;
        this.d = new LinkedHashMap<>();
    }

    public bj3(String str, long j, int i, int i2) {
        this.e = null;
        this.c = j;
        this.f = str;
        Epub epub = Epub.d;
        if (native_libsJNI.Fc6dd8d0217dad2aa9f5333e5b3b7cb65(epub.a, epub, str, j) == 0) {
            return;
        }
        Epub epub2 = Epub.d;
        String strF5e715b8b3d1cf6604e66e793d922afe7 = native_libsJNI.F5e715b8b3d1cf6604e66e793d922afe7(epub2.a, epub2, str, j, i, i2);
        this.b = strF5e715b8b3d1cf6604e66e793d922afe7;
        if (strF5e715b8b3d1cf6604e66e793d922afe7 != null) {
            this.b = strF5e715b8b3d1cf6604e66e793d922afe7.replace("\n", " ").replaceAll("[\u200a\u200b\u200d\u200e\u200f]", "\u200c");
        }
        this.a = Epub.d.g(str, j);
        this.d = new LinkedHashMap<>();
    }
}
