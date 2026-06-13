package defpackage;

import defpackage.ay0;
import defpackage.wo3;
import defpackage.zw1;
import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class z71 {
    public lu0 a = lu0.c;
    public zw1.a b = zw1.a;
    public ay0.a c = ay0.a;
    public final Map<Type, xi1<?>> d = new HashMap();
    public final List<ip3> e = new ArrayList();
    public final List<ip3> f = new ArrayList();
    public int g = 2;
    public int h = 2;
    public boolean i = true;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<ip3>] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<ip3>] */
    public final y71 a() {
        ArrayList arrayList = new ArrayList(this.f.size() + this.e.size() + 3);
        arrayList.addAll(this.e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        int i = this.g;
        int i2 = this.h;
        if (i != 2 && i2 != 2) {
            bh0 bh0Var = new bh0(Date.class, i, i2);
            bh0 bh0Var2 = new bh0(Timestamp.class, i, i2);
            bh0 bh0Var3 = new bh0(java.sql.Date.class, i, i2);
            hp3<Class> hp3Var = kp3.a;
            arrayList.add(new mp3(Date.class, bh0Var));
            arrayList.add(new mp3(Timestamp.class, bh0Var2));
            arrayList.add(new mp3(java.sql.Date.class, bh0Var3));
        }
        return new y71(this.a, this.c, this.d, this.i, this.b, this.e, this.f, arrayList);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final z71 b(Type type, Object obj) {
        boolean z = obj instanceof nn1;
        ky0.b(z || (obj instanceof gn1) || (obj instanceof xi1) || (obj instanceof hp3));
        if (obj instanceof xi1) {
            this.d.put(type, (xi1) obj);
        }
        if (z || (obj instanceof gn1)) {
            rp3 rp3Var = new rp3(type);
            this.e.add(new wo3.b(obj, rp3Var, rp3Var.b == rp3Var.a));
        }
        if (obj instanceof hp3) {
            List<ip3> list = this.e;
            hp3<Class> hp3Var = kp3.a;
            list.add(new lp3(new rp3(type), (hp3) obj));
        }
        return this;
    }
}
