package defpackage;

import ir.taaghche.native_libs.epub_engine.Epub;
import ir.taaghche.native_libs.native_libsJNI;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public abstract class qi implements z7 {
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ qi(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.z7
    public final List b() {
        return (List) this.b;
    }

    @Override // defpackage.z7
    public final boolean c() {
        return ((List) this.b).isEmpty() || (((List) this.b).size() == 1 && ((oo1) ((List) this.b).get(0)).c());
    }

    public abstract zj2 d();

    public final zj2 e() {
        zj2 zj2Var = (zj2) ((Queue) this.b).poll();
        return zj2Var == null ? d() : zj2Var;
    }

    public abstract xd f(String str, int i, long j);

    public final xd g(String str) {
        String[] strArrSplit = str.split("#");
        Epub epub = (Epub) this.b;
        return f(strArrSplit[0], ((Epub) this.b).h(strArrSplit[0]), native_libsJNI.Fd53045898c82aca1fb0f007eba7cef3f(epub.a, epub, strArrSplit[0], strArrSplit[1]));
    }

    public final void h(zj2 zj2Var) {
        if (((Queue) this.b).size() < 20) {
            ((Queue) this.b).offer(zj2Var);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder();
                if (!((List) this.b).isEmpty()) {
                    sb.append("values=");
                    sb.append(Arrays.toString(((List) this.b).toArray()));
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public qi() {
        this.a = 1;
        char[] cArr = ns3.a;
        this.b = new ArrayDeque(20);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public qi(Object obj) {
        this(Collections.singletonList(new oo1(obj)), 0);
        this.a = 0;
    }
}
