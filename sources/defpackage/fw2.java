package defpackage;

import com.google.android.exoplayer2.util.FileTypes;
import defpackage.d21;
import defpackage.k52;
import defpackage.tf1;
import defpackage.yv2;
import defpackage.z81;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class fw2 {
    public static final char[] l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final Pattern m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    public final String a;
    public final tf1 b;
    public String c;
    public tf1.a d;
    public final yv2.a e = new yv2.a();
    public final z81.a f;
    public g22 g;
    public final boolean h;
    public k52.a i;
    public d21.a j;
    public dw2 k;

    public static class a extends dw2 {
        public final dw2 a;
        public final g22 b;

        public a(dw2 dw2Var, g22 g22Var) {
            this.a = dw2Var;
            this.b = g22Var;
        }

        @Override // defpackage.dw2
        public final long a() {
            return this.a.a();
        }

        @Override // defpackage.dw2
        public final g22 b() {
            return this.b;
        }

        @Override // defpackage.dw2
        public final void d(is isVar) {
            this.a.d(isVar);
        }
    }

    public fw2(String str, tf1 tf1Var, String str2, z81 z81Var, g22 g22Var, boolean z, boolean z2, boolean z3) {
        this.a = str;
        this.b = tf1Var;
        this.c = str2;
        this.g = g22Var;
        this.h = z;
        if (z81Var != null) {
            this.f = z81Var.e();
        } else {
            this.f = new z81.a();
        }
        if (z2) {
            this.j = new d21.a();
        } else if (z3) {
            k52.a aVar = new k52.a();
            this.i = aVar;
            aVar.c(k52.f);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    public final void a(String str, String str2, boolean z) {
        if (z) {
            d21.a aVar = this.j;
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            aVar.a.add(tf1.c(str, true));
            aVar.b.add(tf1.c(str2, true));
            return;
        }
        d21.a aVar2 = this.j;
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        aVar2.a.add(tf1.c(str, false));
        aVar2.b.add(tf1.c(str2, false));
    }

    public final void b(String str, String str2) {
        if (!FileTypes.HEADER_CONTENT_TYPE.equalsIgnoreCase(str)) {
            this.f.a(str, str2);
            return;
        }
        try {
            this.g = g22.b(str2);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(th3.a("Malformed content type: ", str2), e);
        }
    }

    public final void c(String str, String str2, boolean z) {
        String str3 = this.c;
        if (str3 != null) {
            tf1.a aVarM = this.b.m(str3);
            this.d = aVarM;
            if (aVarM == null) {
                StringBuilder sbA = p12.a("Malformed URL. Base: ");
                sbA.append(this.b);
                sbA.append(", Relative: ");
                sbA.append(this.c);
                throw new IllegalArgumentException(sbA.toString());
            }
            this.c = null;
        }
        if (z) {
            this.d.a(str, str2);
            return;
        }
        tf1.a aVar = this.d;
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (aVar.g == null) {
            aVar.g = new ArrayList();
        }
        aVar.g.add(tf1.b(str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true));
        aVar.g.add(str2 != null ? tf1.b(str2, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true) : null);
    }
}
