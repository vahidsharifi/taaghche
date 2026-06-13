package defpackage;

import ir.taaghche.native_libs.StringPairVector;
import ir.taaghche.native_libs.epub_engine.Epub;
import ir.taaghche.native_libs.native_libsJNI;

/* JADX INFO: loaded from: classes3.dex */
public final class d91 extends qi {
    public String c;

    public d91(Epub epub) {
        super(epub, 2);
    }

    @Override // defpackage.qi
    public final xd f(String str, int i, long j) {
        Epub epub = (Epub) this.b;
        String str2 = this.c;
        epub.getClass();
        return new xd(new StringPairVector(native_libsJNI.Fbecb9b3c2148ed9492bed2b5a870f872(epub.a, epub, str, j, str2)), str, i, j);
    }
}
