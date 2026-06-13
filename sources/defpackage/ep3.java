package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ep3 {
    public static ep3 d;
    public long a;
    public long b;
    public int c;

    public final void a(long j, double d2, double d3) {
        float f = (j - 946728000000L) / 8.64E7f;
        double d4 = (0.01720197f * f) + 6.24006f;
        double dSin = Math.sin(d4) * 0.03341960161924362d;
        Double.isNaN(d4);
        double dSin2 = (Math.sin(r4 * 3.0f) * 5.236000106378924E-6d) + (Math.sin(2.0f * r4) * 3.4906598739326E-4d) + dSin + d4 + 1.796593063d + 3.141592653589793d;
        Double.isNaN(f - 9.0E-4f);
        double dRound = Math.round(r11 - r9) + 9.0E-4f;
        Double.isNaN(dRound);
        double dSin3 = (Math.sin(2.0d * dSin2) * (-0.0069d)) + (Math.sin(d4) * 0.0053d) + dRound + ((-d3) / 360.0d);
        double dAsin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(dSin2));
        double d5 = 0.01745329238474369d * d2;
        double dSin4 = (Math.sin(-0.10471975803375244d) - (Math.sin(dAsin) * Math.sin(d5))) / (Math.cos(dAsin) * Math.cos(d5));
        if (dSin4 >= 1.0d) {
            this.c = 1;
            this.a = -1L;
            this.b = -1L;
            return;
        }
        if (dSin4 <= -1.0d) {
            this.c = 0;
            this.a = -1L;
            this.b = -1L;
            return;
        }
        double dAcos = (float) (Math.acos(dSin4) / 6.283185307179586d);
        Double.isNaN(dAcos);
        this.a = Math.round((dSin3 + dAcos) * 8.64E7d) + 946728000000L;
        Double.isNaN(dAcos);
        long jRound = Math.round((dSin3 - dAcos) * 8.64E7d) + 946728000000L;
        this.b = jRound;
        if (jRound >= j || this.a <= j) {
            this.c = 1;
        } else {
            this.c = 0;
        }
    }
}
