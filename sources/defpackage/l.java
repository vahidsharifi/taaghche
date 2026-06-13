package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import com.google.android.gms.internal.clearcut.zzbb;
import defpackage.um1;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements e44 {
    public static final di3 a = new di3("EMPTY");
    public static final di3 b = new di3("OFFER_SUCCESS");
    public static final di3 c = new di3("OFFER_FAILED");
    public static final di3 d = new di3("POLL_FAILED");
    public static final di3 e = new di3("ENQUEUE_FAILED");
    public static final di3 f = new di3("ON_CLOSE_HANDLER_INVOKED");
    public static g51 g;

    public /* synthetic */ l() {
    }

    public static q60 b() {
        return new wm1(null);
    }

    public static final void c(qa0 qa0Var, CancellationException cancellationException) {
        int i = um1.w;
        um1 um1Var = (um1) qa0Var.get(um1.b.a);
        if (um1Var != null) {
            um1Var.a(cancellationException);
        }
    }

    public static int d(Context context, float f2) {
        return (int) TypedValue.applyDimension(1, f2, context.getResources().getDisplayMetrics());
    }

    public static final void e(qa0 qa0Var) {
        int i = um1.w;
        um1 um1Var = (um1) qa0Var.get(um1.b.a);
        if (um1Var != null) {
            f(um1Var);
        }
    }

    public static final void f(um1 um1Var) {
        if (!um1Var.isActive()) {
            throw um1Var.x();
        }
    }

    public static boolean g(yd3... yd3VarArr) {
        for (yd3 yd3Var : yd3VarArr) {
            if (yd3Var.isRunning()) {
                return true;
            }
        }
        return false;
    }

    public static final Object h(Object obj) {
        return obj instanceof u60 ? jk2.k(((u60) obj).a) : obj;
    }

    public static void i(yd3... yd3VarArr) {
        for (yd3 yd3Var : yd3VarArr) {
            yd3Var.start();
        }
    }

    public static void j(yd3... yd3VarArr) {
        for (yd3 yd3Var : yd3VarArr) {
            yd3Var.stop();
        }
    }

    public static void k(String str) {
        g51 g51Var = g;
        if (g51Var != null) {
            Bundle bundle = new Bundle();
            bundle.putString("type", str);
            g51Var.c("tg_charge_success", bundle);
        }
    }

    public static final Object l(Object obj, y31 y31Var) {
        Throwable thA = ay2.a(obj);
        return thA == null ? y31Var != null ? new v60(obj, y31Var) : obj : new u60(thA);
    }

    public static final Object m(qa0 qa0Var, Object obj, Object obj2, m41 m41Var, x90 x90Var) {
        Object objC = tk3.c(qa0Var, obj2);
        try {
            ie3 ie3Var = new ie3(x90Var, qa0Var);
            qp3.b(m41Var, 2);
            Object objMo4invoke = m41Var.mo4invoke(obj, ie3Var);
            tk3.a(qa0Var, objC);
            if (objMo4invoke == ya0.COROUTINE_SUSPENDED) {
                kb.f(x90Var, "frame");
            }
            return objMo4invoke;
        } catch (Throwable th) {
            tk3.a(qa0Var, objC);
            throw th;
        }
    }

    public static String n(zzbb zzbbVar) {
        String str;
        r70 r70Var = new r70(zzbbVar);
        StringBuilder sb = new StringBuilder(zzbbVar.size());
        for (int i = 0; i < ((zzbb) r70Var.a).size(); i++) {
            int iZzj = ((zzbb) r70Var.a).zzj(i);
            if (iZzj == 34) {
                str = "\\\"";
            } else if (iZzj == 39) {
                str = "\\'";
            } else if (iZzj != 92) {
                switch (iZzj) {
                    case 7:
                        str = "\\a";
                        break;
                    case 8:
                        str = "\\b";
                        break;
                    case 9:
                        str = "\\t";
                        break;
                    case 10:
                        str = "\\n";
                        break;
                    case 11:
                        str = "\\v";
                        break;
                    case 12:
                        str = "\\f";
                        break;
                    case 13:
                        str = "\\r";
                        break;
                    default:
                        if (iZzj < 32 || iZzj > 126) {
                            sb.append('\\');
                            sb.append((char) (((iZzj >>> 6) & 3) + 48));
                            sb.append((char) (((iZzj >>> 3) & 7) + 48));
                            iZzj = (iZzj & 7) + 48;
                        }
                        sb.append((char) iZzj);
                        continue;
                        break;
                }
            } else {
                str = "\\\\";
            }
            sb.append(str);
        }
        return sb.toString();
    }

    @Override // defpackage.e44
    public byte[] a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    public /* synthetic */ l(ct4 ct4Var) {
    }
}
