package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0556mh;
import com.yandex.metrica.impl.ob.C0593o4.b;
import com.yandex.metrica.impl.ob.X3;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.p4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0618p4 extends C0394g4 {
    private final Cn m;

    public C0618p4(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull X3.a aVar, @NonNull Zi zi, @NonNull Ti ti, @NonNull C0556mh.e eVar, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, int i, @NonNull Cn cn, @NonNull C0590o1 c0590o1) {
        super(context, c0293c4, aVar, zi, ti, eVar, interfaceExecutorC0786vn, i, c0590o1);
        this.m = cn;
    }

    @NonNull
    public V7 a(@NonNull Q7 q7, @NonNull N7<String> n7, @NonNull J9 j9) {
        return new V7(this.c, new L0(), q7, n7, P0.i().s().f(), j9);
    }

    @NonNull
    public N7<String> b(@NonNull C0593o4 c0593o4) {
        return new T7(c0593o4);
    }

    @NonNull
    public Yg c(@NonNull C0593o4 c0593o4) {
        return new Yg(new Qg(c0593o4), c0593o4.new b(), c0593o4);
    }

    @NonNull
    public Q7 e() {
        return new Q7(new K7(O7.BREAKPAD, null), new P7(new C0820x7()));
    }

    @NonNull
    public C0841y3 a(@NonNull C0593o4 c0593o4) {
        return new C0841y3(this.c, this.m.b(), this.m.k(), C0871z3.a(), new C0791w3(this.c), new C0766v3(c0593o4, P0.i().s().f()), P0.i().c(), new C0816x3());
    }
}
