package com.yandex.metrica.impl.ob;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.T1;
import defpackage.p12;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class K2 extends X1<C0755uh, C0862yj> {
    private final Vi o;

    @Nullable
    private C0862yj p;
    private Ki q;

    @NonNull
    private final C0581nh r;

    public K2(Vi vi, C0581nh c0581nh) {
        this(vi, c0581nh, new C0755uh(new C0531lh()), new J2());
    }

    @Override // com.yandex.metrica.impl.ob.T1
    @NonNull
    public String a() {
        StringBuilder sbA = p12.a("Startup task for component: ");
        sbA.append(this.o.a().toString());
        return sbA.toString();
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public void b(@Nullable Throwable th) {
        this.q = Ki.NETWORK;
    }

    @Override // com.yandex.metrica.impl.ob.T1
    @Nullable
    public Fi j() {
        return this.r.r();
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public boolean o() {
        a("Accept-Encoding", "encrypted");
        return this.o.d();
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public boolean r() {
        C0862yj c0862yjB = B();
        this.p = c0862yjB;
        boolean z = c0862yjB != null;
        if (!z) {
            this.q = Ki.PARSE;
        }
        return z;
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public void s() {
        super.s();
        this.q = Ki.NETWORK;
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public void t() {
        Map<String, List<String>> map;
        C0862yj c0862yj = this.p;
        if (c0862yj == null || (map = this.g) == null) {
            return;
        }
        this.o.a(c0862yj, this.r, map);
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public void y() {
        if (this.q == null) {
            this.q = Ki.UNKNOWN;
        }
        this.o.a(this.q);
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public boolean z() {
        return true;
    }

    @VisibleForTesting
    public K2(Vi vi, C0581nh c0581nh, @NonNull C0755uh c0755uh, @NonNull J2 j2) {
        super(j2, c0755uh);
        this.o = vi;
        this.r = c0581nh;
        a(c0581nh.J());
    }

    @Override // com.yandex.metrica.impl.ob.T1
    @Nullable
    public T1.a b() {
        return T1.a.STARTUP;
    }

    @Override // com.yandex.metrica.impl.ob.T1
    public void a(@NonNull Uri.Builder builder) {
        ((C0755uh) this.j).a(builder, this.r);
    }
}
