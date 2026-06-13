package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ld3 {
    public final String a;
    public final int b;
    public final String c;
    public boolean d;
    public final String e;

    public ld3(String str, int i, String str2, boolean z) {
        this.a = str;
        this.b = i;
        String strD = ze.d("&", str, ";");
        if (str2 != null) {
            this.c = str2;
        } else {
            this.c = strD;
        }
        if (z) {
            this.e = String.valueOf((char) i);
        } else {
            this.e = strD;
        }
        this.d = z;
    }
}
