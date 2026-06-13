package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class w53 {
    public final int a;
    public final String b;
    public final long c;
    public final long d;
    public long e;
    public final String f;
    public long g;
    public String h;
    public String i;

    static {
        f72.b("SegmentInfo");
    }

    public w53(int i, String str, String str2, long j, long j2, String str3, String str4) {
        this.e = -1L;
        this.g = -1L;
        TextUtils.isEmpty(str);
        TextUtils.isEmpty(str2);
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = j2;
        String str5 = jy0.a;
        TextUtils.isEmpty(str2);
        this.f = str2 + ".part-" + j;
        this.h = str3;
        this.i = str4;
    }

    public static ArrayList<w53> a(int i, String str, String str2, long j, String str3, String str4) {
        long j2;
        TextUtils.isEmpty(str2);
        int i2 = 1;
        if (i == 1) {
            ArrayList<w53> arrayList = new ArrayList<>(1);
            arrayList.add(new w53(1, str, str2, 0L, j > 0 ? j - 1 : 4611686018427387903L, str3, str4));
            return arrayList;
        }
        if (j <= 0) {
            ArrayList<w53> arrayList2 = new ArrayList<>(1);
            arrayList2.add(new w53(1, str, str2, 0L, 511999L, str3, str4));
            return arrayList2;
        }
        long j3 = 512000;
        if (j <= 512000) {
            ArrayList<w53> arrayList3 = new ArrayList<>(1);
            arrayList3.add(new w53(1, str, str2, 0L, j - 1, str3, str4));
            return arrayList3;
        }
        long j4 = j - 512000;
        int i3 = i - 1;
        while (true) {
            if (i3 <= 0) {
                break;
            }
            if (j4 >= ((long) i3) * 512000) {
                i2 = i3;
                break;
            }
            i3--;
        }
        ArrayList<w53> arrayList4 = new ArrayList<>(i2 + 1);
        arrayList4.add(new w53(1, str, str2, 0L, 511999L, str3, str4));
        long j5 = i2;
        long j6 = j4 / j5;
        long j7 = j4 % j5;
        int i4 = 0;
        while (true) {
            long j8 = j3;
            if (i4 >= i2) {
                return arrayList4;
            }
            if (j7 > 0) {
                j2 = j6 + 1;
                j7--;
            } else {
                j2 = j6;
            }
            j3 = j8 + j2;
            arrayList4.add(new w53(i4 + 2, str, str2, j8, j3 - 1, str3, str4));
            i4++;
        }
    }

    public final long b() {
        long j = this.e;
        return j >= 0 ? j : this.d;
    }

    public final long c() {
        return (this.d - this.c) + 1;
    }

    public final long d() {
        return (this.e - this.c) + 1;
    }

    public final boolean e() {
        return (b() - (this.c + this.g)) + 1 <= 0;
    }

    public final void f(long j) {
        if (this.e >= 0) {
            int i = (j > d() ? 1 : (j == d() ? 0 : -1));
        }
        this.g = j;
    }

    public final void g(long j) {
        long j2 = this.c;
        long j3 = this.d;
        long j4 = this.e;
        if (j4 >= 0) {
            int i = (j4 > j ? 1 : (j4 == j ? 0 : -1));
        }
        if (j2 > 0) {
            int i2 = (j > j3 ? 1 : (j == j3 ? 0 : -1));
        }
        this.e = j;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("[sourceUrl: ");
        sbA.append(this.b);
        sbA.append(", destinationFilePath: ");
        sbA.append(this.f);
        sbA.append(", segmentStartByte: ");
        sbA.append(this.c);
        sbA.append(", segmentEndByte: ");
        sbA.append(this.d);
        sbA.append(", segmentRealEndByte: ");
        sbA.append(this.e);
        sbA.append(", localFileLength: ");
        sbA.append(this.g);
        sbA.append(", SegmentLength: ");
        sbA.append(c());
        sbA.append("]");
        return sbA.toString();
    }

    public w53(w53 w53Var) {
        this.e = -1L;
        this.g = -1L;
        this.a = w53Var.a;
        this.b = w53Var.b;
        this.c = w53Var.c;
        this.d = w53Var.d;
        this.e = w53Var.e;
        this.f = w53Var.f;
        this.g = w53Var.g;
        this.h = w53Var.h;
        this.i = w53Var.i;
    }
}
