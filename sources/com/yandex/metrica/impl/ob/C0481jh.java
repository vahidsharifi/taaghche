package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0407gh;
import defpackage.p12;
import defpackage.s31;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0481jh extends C0407gh {

    @NonNull
    private String m;

    @NonNull
    private String n;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jh$a */
    public static abstract class a<T extends C0481jh, A extends C0407gh.a> extends C0407gh.b<T, A> {
        private final Zn c;

        public a(@NonNull Context context, @NonNull String str) {
            this(context, str, new Zn());
        }

        @NonNull
        public T a(@NonNull C0407gh.c<A> cVar) {
            T tA = a();
            tA.a(C0289c0.a());
            C0790w2 c0790w2A = P0.i().p().a();
            tA.a(c0790w2A);
            tA.a(cVar.a);
            String str = cVar.b.a;
            if (str == null) {
                str = c0790w2A.a() != null ? c0790w2A.a().a : null;
            }
            tA.c(str);
            String str2 = this.b;
            String strA = cVar.b.b;
            Context context = this.a;
            if (TextUtils.isEmpty(strA)) {
                strA = U2.a(context, str2);
            }
            tA.b(strA);
            String str3 = this.b;
            String strValueOf = cVar.b.c;
            Context context2 = this.a;
            if (TextUtils.isEmpty(strValueOf)) {
                strValueOf = String.valueOf(U2.b(context2, str3));
            }
            tA.a(strValueOf);
            tA.e(this.b);
            tA.a(P0.i().t().a(this.a));
            tA.a(P0.i().b().a());
            List<String> listA = C0615p1.a(this.a).a();
            tA.d(listA.isEmpty() ? null : listA.get(0));
            T t = tA;
            String packageName = this.a.getPackageName();
            ApplicationInfo applicationInfoA = this.c.a(this.a, this.b, 0);
            if (applicationInfoA != null) {
                t.f((applicationInfoA.flags & 2) != 0 ? "1" : "0");
                t.g((applicationInfoA.flags & 1) == 0 ? "0" : "1");
            } else if (TextUtils.equals(packageName, this.b)) {
                t.f((this.a.getApplicationInfo().flags & 2) != 0 ? "1" : "0");
                t.g((this.a.getApplicationInfo().flags & 1) == 0 ? "0" : "1");
            } else {
                t.f("0");
                t.g("0");
            }
            return t;
        }

        public a(@NonNull Context context, @NonNull String str, @NonNull Zn zn) {
            super(context, str);
            this.c = zn;
        }
    }

    @NonNull
    public String A() {
        return this.m;
    }

    public String B() {
        return this.n;
    }

    public void f(@NonNull String str) {
        this.m = str;
    }

    public void g(@NonNull String str) {
        this.n = str;
    }

    public String toString() {
        StringBuilder sbA = p12.a("CoreRequestConfig{mAppDebuggable='");
        s31.b(sbA, this.m, '\'', ", mAppSystem='");
        s31.b(sbA, this.n, '\'', "} ");
        sbA.append(super.toString());
        return sbA.toString();
    }
}
