package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0344e4;
import com.yandex.metrica.impl.ob.C0556mh;
import com.yandex.metrica.impl.ob.C0742u4;
import com.yandex.metrica.impl.ob.C0769v6;
import com.yandex.metrica.impl.ob.X3;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0394g4 {

    @NonNull
    private final b a;

    @NonNull
    private final c b;

    @NonNull
    public final Context c;

    @NonNull
    private final C0293c4 d;

    @NonNull
    private final X3.a e;

    @NonNull
    private final Zi f;

    @NonNull
    public final Ti g;

    @NonNull
    private final C0556mh.e h;

    @NonNull
    private final C0612on i;

    @NonNull
    private final InterfaceExecutorC0786vn j;

    @NonNull
    private final C0590o1 k;
    private final int l;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g4$a */
    public class a implements C0742u4.a {
        public final /* synthetic */ C0541m2 a;

        public a(C0394g4 c0394g4, C0541m2 c0541m2) {
            this.a = c0541m2;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g4$b */
    public static class b {

        @Nullable
        private final String a;

        public b(@Nullable String str) {
            this.a = str;
        }

        public Am a() {
            return Cm.a(this.a);
        }

        public Lm b() {
            return Cm.b(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g4$c */
    public static class c {

        @NonNull
        private final C0293c4 a;

        @NonNull
        private final Ta b;

        public c(@NonNull Context context, @NonNull C0293c4 c0293c4) {
            this(c0293c4, Ta.a(context));
        }

        @NonNull
        public J9 a() {
            return new J9(this.b.b(this.a));
        }

        @NonNull
        public H9 b() {
            return new H9(this.b.b(this.a));
        }

        @VisibleForTesting
        public c(@NonNull C0293c4 c0293c4, @NonNull Ta ta) {
            this.a = c0293c4;
            this.b = ta;
        }
    }

    public C0394g4(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull X3.a aVar, @NonNull Zi zi, @NonNull Ti ti, @NonNull C0556mh.e eVar, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, int i, @NonNull C0590o1 c0590o1) {
        this(context, c0293c4, aVar, zi, ti, eVar, interfaceExecutorC0786vn, new C0612on(), i, new b(aVar.d), new c(context, c0293c4), c0590o1);
    }

    @NonNull
    public C0396g6 a() {
        return new C0396g6(this.c, this.d, this.l);
    }

    @NonNull
    public b b() {
        return this.a;
    }

    @NonNull
    public c c() {
        return this.b;
    }

    @NonNull
    public C0344e4.b d(@NonNull C0369f4 c0369f4) {
        return new C0344e4.b(c0369f4);
    }

    @NonNull
    public C0541m2<C0369f4> e(@NonNull C0369f4 c0369f4) {
        C0541m2<C0369f4> c0541m2 = new C0541m2<>(c0369f4, this.f.a(), this.j);
        this.k.a(c0541m2);
        return c0541m2;
    }

    @VisibleForTesting
    public C0394g4(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull X3.a aVar, @NonNull Zi zi, @NonNull Ti ti, @NonNull C0556mh.e eVar, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull C0612on c0612on, int i, @NonNull b bVar, @NonNull c cVar, @NonNull C0590o1 c0590o1) {
        this.c = context;
        this.d = c0293c4;
        this.e = aVar;
        this.f = zi;
        this.g = ti;
        this.h = eVar;
        this.j = interfaceExecutorC0786vn;
        this.i = c0612on;
        this.l = i;
        this.a = bVar;
        this.b = cVar;
        this.k = c0590o1;
    }

    @NonNull
    public C0717t4 a(@NonNull C0369f4 c0369f4) {
        return new C0717t4(new C0556mh.c(c0369f4, this.h), this.g, new C0556mh.a(this.e));
    }

    @NonNull
    public C0721t8 b(@NonNull C0369f4 c0369f4) {
        return new C0721t8(c0369f4, Ta.a(this.c).c(this.d), new C0696s8(c0369f4.s()));
    }

    @NonNull
    public C0320d5 c(@NonNull C0369f4 c0369f4) {
        return new C0320d5(c0369f4);
    }

    @NonNull
    public J8 d() {
        return P0.i().y().a(this.d);
    }

    @NonNull
    public C0769v6 a(@NonNull C0369f4 c0369f4, @NonNull J8 j8, @NonNull C0769v6.a aVar) {
        return new C0769v6(c0369f4, new C0744u6(j8), aVar);
    }

    @NonNull
    public C0742u4 a(@NonNull J9 j9, @NonNull J8 j8, @NonNull C0769v6 c0769v6, @NonNull C0721t8 c0721t8, @NonNull A a2, @NonNull C0541m2 c0541m2) {
        return new C0742u4(j9, j8, c0769v6, c0721t8, a2, this.i, this.l, new a(this, c0541m2), new C0444i4(j8, new F9(j8)), new Qm());
    }

    @NonNull
    public C0395g5<AbstractC0693s5, C0369f4> a(@NonNull C0369f4 c0369f4, @NonNull C0320d5 c0320d5) {
        return new C0395g5<>(c0320d5, c0369f4);
    }

    @NonNull
    public Vb a(@NonNull C0721t8 c0721t8) {
        return new Vb(c0721t8);
    }

    @NonNull
    public C0249ac a(@NonNull C0721t8 c0721t8, @NonNull C0717t4 c0717t4) {
        return new C0249ac(c0721t8, c0717t4);
    }

    @NonNull
    public Yb a(@NonNull List<Wb> list, @NonNull Zb zb) {
        return new Yb(list, zb);
    }

    @NonNull
    public P a(@NonNull J9 j9) {
        return new P(this.c, j9);
    }
}
