package defpackage;

import com.microsoft.appcenter.crashes.c;
import com.microsoft.appcenter.persistence.Persistence;
import defpackage.oz;
import defpackage.xg0;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class vg0 implements p83 {
    public final /* synthetic */ xg0.a a;
    public final /* synthetic */ String b;
    public final /* synthetic */ xg0 c;

    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [java.util.HashMap, java.util.Map<java.lang.String, java.util.List<gv1>>] */
        /* JADX WARN: Type inference failed for: r6v0, types: [java.util.HashMap, java.util.Map<java.lang.String, java.util.List<java.lang.Long>>] */
        /* JADX WARN: Type inference failed for: r7v2, types: [java.util.HashSet, java.util.Set<java.lang.Long>] */
        @Override // java.lang.Runnable
        public final void run() {
            vg0 vg0Var = vg0.this;
            xg0 xg0Var = vg0Var.c;
            xg0.a aVar = vg0Var.a;
            String str = vg0Var.b;
            xg0Var.getClass();
            List list = (List) aVar.e.remove(str);
            if (list != null) {
                Persistence persistence = xg0Var.f;
                String str2 = aVar.a;
                com.microsoft.appcenter.persistence.a aVar2 = (com.microsoft.appcenter.persistence.a) persistence;
                List<Long> list2 = (List) aVar2.c.remove(str2 + str);
                File fileI = aVar2.I(str2);
                if (list2 != null) {
                    for (Long l : list2) {
                        l2.c(l);
                        aVar2.x(fileI, l.longValue());
                        aVar2.d.remove(l);
                    }
                }
                oz.a aVar3 = aVar.g;
                if (aVar3 != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        com.microsoft.appcenter.crashes.b bVar = (com.microsoft.appcenter.crashes.b) aVar3;
                        bVar.c((gv1) it.next(), new c(bVar));
                    }
                }
                xg0Var.c(aVar);
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ Exception a;

        public b(Exception exc) {
            this.a = exc;
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [java.util.HashMap, java.util.Map<java.lang.String, java.util.List<gv1>>] */
        @Override // java.lang.Runnable
        public final void run() {
            vg0 vg0Var = vg0.this;
            xg0 xg0Var = vg0Var.c;
            xg0.a aVar = vg0Var.a;
            String str = vg0Var.b;
            Exception exc = this.a;
            xg0Var.getClass();
            String str2 = aVar.a;
            List list = (List) aVar.e.remove(str);
            if (list != null) {
                boolean zA = vf1.a(exc);
                if (zA) {
                    aVar.h = list.size() + aVar.h;
                } else {
                    oz.a aVar2 = aVar.g;
                    if (aVar2 != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((com.microsoft.appcenter.crashes.b) aVar2).b((gv1) it.next(), exc);
                        }
                    }
                }
                xg0Var.i(!zA, exc);
            }
        }
    }

    public vg0(xg0 xg0Var, xg0.a aVar, String str) {
        this.c = xg0Var;
        this.a = aVar;
        this.b = str;
    }

    @Override // defpackage.p83
    public final void a(qf1 qf1Var) {
        this.c.i.post(new a());
    }

    @Override // defpackage.p83
    public final void b(Exception exc) {
        this.c.i.post(new b(exc));
    }
}
