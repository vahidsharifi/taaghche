package com.yandex.metrica.impl.ob;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.InterfaceC0656qh;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class T1<T extends InterfaceC0656qh> {
    private String a;
    private byte[] d;
    private int e;
    private byte[] f;
    public Map<String, List<String>> g;
    private List<String> i;

    @NonNull
    public final T j;

    @Nullable
    private Long k;

    @Nullable
    private Integer l;
    private int b = 1;
    private final Map<String, List<String>> c = new HashMap();
    private int h = -1;

    @NonNull
    private b m = b.EMPTY;

    public enum a {
        REPORT,
        LOCATION,
        STARTUP,
        DIAGNOSTIC
    }

    public enum b {
        EMPTY,
        PENDING,
        PREPARING,
        EXECUTING,
        SUCCESS,
        FAILED,
        SHOULD_NOT_EXECUTE,
        FINISHED,
        REMOVED
    }

    public T1(@NonNull T t) {
        this.j = t;
    }

    public boolean A() {
        b bVar = this.m;
        return (bVar == b.REMOVED || bVar == b.FINISHED || this.h + 1 >= this.i.size()) ? false : true;
    }

    public abstract void a(@NonNull Uri.Builder builder);

    public final void a(@Nullable Throwable th) {
        b bVar = b.FAILED;
        if (a(bVar)) {
            b(th);
            this.m = bVar;
        }
    }

    @NonNull
    public abstract a b();

    public abstract void b(@Nullable Throwable th);

    public void b(byte[] bArr) {
        this.f = bArr;
    }

    public List<String> c() {
        return this.i;
    }

    @NonNull
    public Yd d() {
        return new Zd(this.a);
    }

    public int e() {
        return this.b;
    }

    public Map<String, List<String>> f() {
        return this.c;
    }

    public byte[] g() {
        return this.d;
    }

    public int h() {
        return this.e;
    }

    public byte[] i() {
        return this.f;
    }

    @Nullable
    public Fi j() {
        return null;
    }

    @Nullable
    public Long k() {
        return this.k;
    }

    @Nullable
    public Integer l() {
        return this.l;
    }

    public boolean m() {
        return this.e == 400;
    }

    public final boolean n() {
        b bVar = b.PREPARING;
        if (!a(bVar)) {
            return false;
        }
        this.m = bVar;
        return o();
    }

    public abstract boolean o();

    public boolean p() {
        b bVar = b.EXECUTING;
        if (!a(bVar)) {
            return false;
        }
        this.m = bVar;
        int i = this.h + 1;
        this.h = i;
        Uri.Builder builderBuildUpon = Uri.parse(this.i.get(i)).buildUpon();
        a(builderBuildUpon);
        this.a = builderBuildUpon.build().toString();
        return true;
    }

    public final boolean q() {
        b bVar = b.SUCCESS;
        b bVar2 = b.FAILED;
        if (!a(bVar, bVar2)) {
            return false;
        }
        boolean zR = r();
        if (zR) {
            this.m = bVar;
        } else {
            this.m = bVar2;
        }
        return zR;
    }

    public abstract boolean r();

    public void s() {
        b bVar = b.SHOULD_NOT_EXECUTE;
        if (a(bVar)) {
            this.m = bVar;
        }
    }

    public abstract void t();

    public final boolean u() {
        b bVar = b.PENDING;
        if (!a(bVar)) {
            return false;
        }
        boolean zV = v();
        this.m = bVar;
        return zV;
    }

    public boolean v() {
        return true;
    }

    public void w() {
        b bVar = b.FINISHED;
        if (a(bVar)) {
            b bVar2 = this.m;
            if (bVar2 == b.SUCCESS) {
                t();
            } else if (bVar2 == b.FAILED || bVar2 == b.SHOULD_NOT_EXECUTE) {
                y();
            }
            this.m = bVar;
        }
    }

    public void x() {
        b bVar = b.REMOVED;
        if (a(bVar)) {
            this.m = bVar;
        }
    }

    public void y() {
    }

    public boolean z() {
        return false;
    }

    public void a(byte[] bArr) {
        this.b = 2;
        this.d = bArr;
    }

    public void a(int i) {
        this.e = i;
    }

    @NonNull
    public String a() {
        return getClass().getName();
    }

    public void a(List<String> list) {
        this.i = list;
    }

    public void a(@NonNull String str, @NonNull String... strArr) {
        this.c.put(str, Arrays.asList(strArr));
    }

    public void a(long j) {
        this.k = Long.valueOf(j);
        this.l = Integer.valueOf(C0439i.a(TimeUnit.MILLISECONDS.toSeconds(j)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:60:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(@androidx.annotation.NonNull com.yandex.metrica.impl.ob.T1.b... r9) {
        /*
            r8 = this;
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            com.yandex.metrica.impl.ob.T1$b r1 = r8.m
            int r2 = r9.length
            r3 = 0
            r4 = 0
        L7:
            if (r4 >= r2) goto L9c
            r5 = r9[r4]
            int r5 = r5.ordinal()
            r6 = 1
            switch(r5) {
                case 0: goto L8c;
                case 1: goto L80;
                case 2: goto L72;
                case 3: goto L5b;
                case 4: goto L4d;
                case 5: goto L4d;
                case 6: goto L72;
                case 7: goto L2a;
                case 8: goto L17;
                default: goto L13;
            }
        L13:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            goto L8d
        L17:
            com.yandex.metrica.impl.ob.T1$b r5 = com.yandex.metrica.impl.ob.T1.b.EMPTY
            if (r1 != r5) goto L1d
            goto L8c
        L1d:
            com.yandex.metrica.impl.ob.T1$b r5 = com.yandex.metrica.impl.ob.T1.b.REMOVED
            if (r1 == r5) goto L23
            r5 = 1
            goto L24
        L23:
            r5 = 0
        L24:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            goto L8d
        L2a:
            com.yandex.metrica.impl.ob.T1$b r5 = com.yandex.metrica.impl.ob.T1.b.SUCCESS
            if (r1 == r5) goto L4a
            com.yandex.metrica.impl.ob.T1$b r5 = com.yandex.metrica.impl.ob.T1.b.FAILED
            if (r1 == r5) goto L4a
            com.yandex.metrica.impl.ob.T1$b r5 = com.yandex.metrica.impl.ob.T1.b.SHOULD_NOT_EXECUTE
            if (r1 == r5) goto L4a
            com.yandex.metrica.impl.ob.T1$b r5 = com.yandex.metrica.impl.ob.T1.b.PENDING
            if (r1 == r5) goto L4a
            com.yandex.metrica.impl.ob.T1$b r5 = com.yandex.metrica.impl.ob.T1.b.PREPARING
            if (r1 == r5) goto L4a
            com.yandex.metrica.impl.ob.T1$b r5 = com.yandex.metrica.impl.ob.T1.b.EXECUTING
            if (r1 != r5) goto L43
            goto L4a
        L43:
            com.yandex.metrica.impl.ob.T1$b r5 = com.yandex.metrica.impl.ob.T1.b.REMOVED
            if (r1 != r5) goto L8c
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            goto L8d
        L4a:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            goto L8d
        L4d:
            com.yandex.metrica.impl.ob.T1$b r5 = com.yandex.metrica.impl.ob.T1.b.EXECUTING
            if (r1 != r5) goto L54
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            goto L8d
        L54:
            com.yandex.metrica.impl.ob.T1$b r5 = com.yandex.metrica.impl.ob.T1.b.REMOVED
            if (r1 != r5) goto L8c
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            goto L8d
        L5b:
            com.yandex.metrica.impl.ob.T1$b r5 = com.yandex.metrica.impl.ob.T1.b.PREPARING
            if (r1 == r5) goto L6f
            com.yandex.metrica.impl.ob.T1$b r5 = com.yandex.metrica.impl.ob.T1.b.SUCCESS
            if (r1 == r5) goto L6f
            com.yandex.metrica.impl.ob.T1$b r5 = com.yandex.metrica.impl.ob.T1.b.FAILED
            if (r1 != r5) goto L68
            goto L6f
        L68:
            com.yandex.metrica.impl.ob.T1$b r5 = com.yandex.metrica.impl.ob.T1.b.REMOVED
            if (r1 != r5) goto L8c
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            goto L8d
        L6f:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            goto L8d
        L72:
            com.yandex.metrica.impl.ob.T1$b r5 = com.yandex.metrica.impl.ob.T1.b.PENDING
            if (r1 != r5) goto L79
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            goto L8d
        L79:
            com.yandex.metrica.impl.ob.T1$b r5 = com.yandex.metrica.impl.ob.T1.b.REMOVED
            if (r1 != r5) goto L8c
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            goto L8d
        L80:
            com.yandex.metrica.impl.ob.T1$b r5 = com.yandex.metrica.impl.ob.T1.b.EMPTY
            if (r1 != r5) goto L86
            r5 = 1
            goto L87
        L86:
            r5 = 0
        L87:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            goto L8d
        L8c:
            r5 = 0
        L8d:
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            boolean r7 = r7.equals(r5)
            r6 = r6 ^ r7
            if (r6 == 0) goto L98
            r0 = r5
            goto L9c
        L98:
            int r4 = r4 + 1
            goto L7
        L9c:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            r9.equals(r0)
            boolean r9 = r9.equals(r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.T1.a(com.yandex.metrica.impl.ob.T1$b[]):boolean");
    }
}
