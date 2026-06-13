package defpackage;

import androidx.annotation.Nullable;
import androidx.renderscript.ScriptIntrinsicBLAS;
import java.util.Date;
import nene.downloadmanager.exceptions.downloadfail.NeneDownloadFailException;

/* JADX INFO: loaded from: classes3.dex */
public final class xm0 implements wm0 {
    public final int a;
    public String b;
    public String c;
    public String d;
    public Object e;
    public int f;
    public int g;
    public long h;
    public long i;
    public long j;
    public NeneDownloadFailException k;

    static {
        f72.b("DownloadItem");
    }

    public xm0(String str, String str2, String str3, Object obj) {
        this.f = 190;
        this.g = 191;
        this.h = -1L;
        this.i = 0L;
        this.j = -1L;
        int i = oq3.a;
        oq3.a = i + 1;
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = obj;
    }

    @Override // defpackage.wm0
    public final NeneDownloadFailException a() {
        return this.k;
    }

    @Override // defpackage.wm0
    public final long b() {
        return this.i;
    }

    @Override // defpackage.wm0
    public final String c() {
        return this.b;
    }

    @Override // defpackage.wm0
    public final long d() {
        return this.h;
    }

    @Override // defpackage.wm0
    public final Object e() {
        return this.e;
    }

    @Override // defpackage.wm0
    public final String f() {
        return this.c;
    }

    @Override // defpackage.wm0
    public final int g() {
        return this.g;
    }

    @Override // defpackage.wm0
    public final int getId() {
        return this.a;
    }

    @Override // defpackage.wm0
    public final String getKey() {
        return this.d;
    }

    @Override // defpackage.wm0
    public final int getStatus() {
        return this.f;
    }

    public final boolean h(int i, @Nullable String str) {
        int i2 = this.f;
        if (i2 == 190) {
            return true;
        }
        if (i2 == 150) {
            if (i == 110) {
                return true;
            }
        } else if (i2 == 100) {
            if (i == 120 || i == 150 || i == 140 || i == 130 || i == 110) {
                return true;
            }
        } else if (i2 == 130) {
            if (i == 110) {
                return true;
            }
        } else if (i2 == 140) {
            if (i == 150) {
                return true;
            }
        } else if (i2 == 120) {
            if (i == 150 || i == 110) {
                return true;
            }
        } else if (i2 == 110 && (i == 120 || i == 150 || i == 100)) {
            return true;
        }
        e72.c(i2);
        e72.c(i);
        toString();
        return false;
    }

    public final void i(int i) {
        int i2 = this.g;
        if (i2 != 191 && (i2 != 101 ? i2 != 102 ? i2 != 103 ? i2 != 131 || (i != 131 && i != 1311 && i != 132 && i != 133 && i != 1331 && i != 1332 && i != 1333 && i != 1334 && i != 1335 && i != 134 && i != 1341 && i != 135 && i != 1351 && i != 136 && i != 137) : i != 102 && i != 104 : i != 103 && i != 104 : i != 102 && i != 104)) {
            e72.a(i2);
            e72.a(i);
            toString();
        }
        this.g = i;
    }

    public final void j(int i) {
        h(i, "DownloadItem.setStatus");
        this.f = i;
        if (i == 100) {
            this.g = 101;
            return;
        }
        if (i == 110) {
            this.g = 111;
            return;
        }
        if (i == 120) {
            this.g = 121;
            return;
        }
        if (i == 130) {
            this.g = ScriptIntrinsicBLAS.NON_UNIT;
            return;
        }
        if (i == 140) {
            this.g = ScriptIntrinsicBLAS.LEFT;
        } else if (i == 150) {
            this.g = 151;
        } else {
            if (i != 190) {
                return;
            }
            this.g = 191;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("[");
        sb.append(this.a);
        sb.append(" key=");
        sb.append(this.d);
        sb.append(" tag=");
        sb.append(this.e);
        String strC = e72.c(this.f);
        sb.append(" ");
        sb.append(strC);
        String strA = e72.a(this.g);
        if (!strA.equals(strC)) {
            i0.c(sb, "(", strA, ")");
        }
        sb.append(" ");
        sb.append(this.i);
        sb.append("/");
        sb.append(this.h);
        sb.append("(");
        long j = this.h;
        sb.append(j > 0 ? (this.i * 100) / j : 0L);
        sb.append("%)");
        sb.append(" url=");
        String str = this.b;
        if (str == null) {
            sb.append("<not set>");
        } else {
            sb.append(str);
        }
        sb.append(" file=");
        String str2 = this.c;
        if (str2 == null) {
            sb.append("<not set>");
        } else {
            sb.append(this.c.substring(str2.lastIndexOf("/") + 1));
        }
        sb.append(" time=");
        sb.append(new Date(this.j).toString());
        sb.append("]");
        return sb.toString();
    }

    public xm0(int i, String str, String str2, String str3, Object obj, int i2, int i3, long j, long j2, long j3) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = obj;
        this.f = i2;
        this.g = i3;
        this.h = j;
        this.i = j2;
        this.j = j3;
    }

    public xm0(xm0 xm0Var) {
        this.f = 190;
        this.g = 191;
        this.h = -1L;
        this.i = 0L;
        this.j = -1L;
        this.a = xm0Var.a;
        this.b = xm0Var.b;
        this.c = xm0Var.c;
        this.d = xm0Var.d;
        this.e = xm0Var.e;
        this.f = xm0Var.f;
        this.g = xm0Var.g;
        this.h = xm0Var.h;
        this.i = xm0Var.i;
        this.j = xm0Var.j;
    }
}
