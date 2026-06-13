package defpackage;

import fs.a;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class b81<T> implements da0<T, dw2> {
    public static final g22 c = g22.b("application/json; charset=UTF-8");
    public static final Charset d = Charset.forName("UTF-8");
    public final y71 a;
    public final hp3<T> b;

    public b81(y71 y71Var, hp3<T> hp3Var) {
        this.a = y71Var;
        this.b = hp3Var;
    }

    @Override // defpackage.da0
    public final dw2 convert(Object obj) throws IOException {
        fs fsVar = new fs();
        rn1 rn1VarG = this.a.g(new OutputStreamWriter(fsVar.new a(), d));
        this.b.b(rn1VarG, obj);
        rn1VarG.close();
        return new aw2(c, fsVar.Z());
    }
}
