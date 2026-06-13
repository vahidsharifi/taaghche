package defpackage;

import ir.taaghche.native_libs.StringPairVector;
import ir.taaghche.native_libs.epub_engine.Epub;
import ir.taaghche.native_libs.native_libsJNI;

/* JADX INFO: loaded from: classes3.dex */
public final class ib3 extends qi {
    public ib3(Epub epub) {
        super(epub, 2);
    }

    @Override // defpackage.qi
    public final xd f(String str, int i, long j) {
        Epub epub = (Epub) this.b;
        epub.getClass();
        return new xd(new StringPairVector(native_libsJNI.F5d35e504f118ebd105df94471380a7f7(epub.a, epub, str, j)), str, i, j);
    }
}
