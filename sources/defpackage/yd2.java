package defpackage;

import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class yd2 {
    public CharSequence a;
    public ak2 b;
    public ak2 c;
    public int d;
    public ArrayList<cm> e;
    public ArrayList<Integer> f;
    public int g;

    public yd2(int i, long j, int i2) {
        this(i, j, i2, j, i2);
    }

    public final cm a(int i) {
        return this.e.get(i);
    }

    public final int b() {
        return this.e.size();
    }

    public final cm c() {
        return this.e.get(r0.size() - 1);
    }

    public final int d() {
        xd xdVar = c().b;
        if (xdVar.h) {
            return xdVar.b(this.c.c - 1);
        }
        return -1;
    }

    public final int e(int i) {
        return this.f.get(i).intValue();
    }

    public final cm f() {
        return this.e.get(0);
    }

    public final int g() {
        xd xdVar = f().b;
        if (xdVar.h) {
            return xdVar.c(this.b.c);
        }
        return -1;
    }

    @NonNull
    public final String toString() {
        StringBuilder sbA = p12.a("topPosition: {chapterIndex=");
        sbA.append(this.b.a);
        sbA.append(", atomId=");
        sbA.append(this.b.b);
        sbA.append(", startOffset=");
        sbA.append(this.b.c);
        sbA.append("}, bottomPosition: {chapterIndex");
        sbA.append(this.c.a);
        sbA.append(", atomId=");
        sbA.append(this.c.b);
        sbA.append(", startOffset=");
        return o12.a(sbA, this.c.c, "}");
    }

    public yd2(int i) {
        this(i, 0L, 0, 0L, 0);
    }

    public yd2(int i, long j, int i2, long j2, int i3) {
        this.e = new ArrayList<>();
        this.f = new ArrayList<>();
        this.a = null;
        this.b = new ak2(i, j, i2);
        this.c = new ak2(i, j2, i3);
        this.g = i;
    }
}
