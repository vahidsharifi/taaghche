package defpackage;

import com.google.android.gms.internal.measurement.zziy;
import com.google.android.gms.measurement.internal.zzaa;
import com.google.firebase.perf.FirebasePerformance;
import defpackage.aa0;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public final class m80 implements ta2 {
    public static zzaa a;

    public static dj0 a(xa0 xa0Var, qa0 qa0Var, m41 m41Var, int i) {
        if ((i & 1) != 0) {
            qa0Var = yp0.a;
        }
        int i2 = (i & 2) != 0 ? 1 : 0;
        qa0 qa0VarC = sa0.c(xa0Var, qa0Var);
        if (i2 == 0) {
            throw null;
        }
        ej0 eq1Var = i2 == 2 ? new eq1(qa0VarC, m41Var) : new ej0(qa0VarC, true);
        eq1Var.d0(i2, eq1Var, m41Var);
        return eq1Var;
    }

    public static boolean b(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static final boolean c(int i) {
        return i == 1 || i == 2;
    }

    public static final um1 d(xa0 xa0Var, qa0 qa0Var, int i, m41 m41Var) {
        qa0 qa0VarC = sa0.c(xa0Var, qa0Var);
        if (i == 0) {
            throw null;
        }
        le3 iq1Var = i == 2 ? new iq1(qa0VarC, m41Var) : new le3(qa0VarC, true);
        iq1Var.d0(i, iq1Var, m41Var);
        return iq1Var;
    }

    public static /* synthetic */ um1 f(xa0 xa0Var, qa0 qa0Var, int i, m41 m41Var, int i2) {
        if ((i2 & 1) != 0) {
            qa0Var = yp0.a;
        }
        if ((i2 & 2) != 0) {
            i = 1;
        }
        return d(xa0Var, qa0Var, i, m41Var);
    }

    public static boolean g(String str) {
        return (str.equals("GET") || str.equals(FirebasePerformance.HttpMethod.HEAD)) ? false : true;
    }

    public static final void h(ml0 ml0Var, x90 x90Var, boolean z) {
        Object objK = ml0Var.k();
        Throwable thE = ml0Var.e(objK);
        Object objK2 = thE != null ? jk2.k(thE) : ml0Var.f(objK);
        if (!z) {
            x90Var.resumeWith(objK2);
            return;
        }
        kl0 kl0Var = (kl0) x90Var;
        x90<T> x90Var2 = kl0Var.e;
        Object obj = kl0Var.g;
        qa0 context = x90Var2.getContext();
        Object objC = tk3.c(context, obj);
        gq3<?> gq3VarD = objC != tk3.a ? sa0.d(x90Var2, context, objC) : null;
        try {
            kl0Var.e.resumeWith(objK2);
        } finally {
            if (gq3VarD == null || gq3VarD.e0()) {
                tk3.a(context, objC);
            }
        }
    }

    public static Object i(m41 m41Var) throws Throwable {
        yp0 yp0Var = yp0.a;
        Thread threadCurrentThread = Thread.currentThread();
        aa0.a aVar = aa0.a.a;
        uk3 uk3Var = uk3.a;
        yt0 yt0VarA = uk3.a();
        qa0 qa0VarA = sa0.a(yp0Var, yt0VarA, true);
        fi0 fi0Var = ql0.a;
        if (qa0VarA != fi0Var && qa0VarA.get(aVar) == null) {
            qa0VarA = qa0VarA.plus(fi0Var);
        }
        em emVar = new em(qa0VarA, threadCurrentThread, yt0VarA);
        emVar.d0(1, emVar, m41Var);
        yt0 yt0Var = emVar.d;
        if (yt0Var != null) {
            int i = yt0.d;
            yt0Var.c0(false);
        }
        while (!Thread.interrupted()) {
            try {
                yt0 yt0Var2 = emVar.d;
                long jE0 = yt0Var2 != null ? yt0Var2.e0() : Long.MAX_VALUE;
                if (emVar.X()) {
                    Object objG = a90.g(emVar.C());
                    u60 u60Var = objG instanceof u60 ? (u60) objG : null;
                    if (u60Var == null) {
                        return objG;
                    }
                    throw u60Var.a;
                }
                LockSupport.parkNanos(emVar, jE0);
            } finally {
                yt0 yt0Var3 = emVar.d;
                if (yt0Var3 != null) {
                    int i2 = yt0.d;
                    yt0Var3.N(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        emVar.n(interruptedException);
        throw interruptedException;
    }

    public static final Object j(m23 m23Var, Object obj, m41 m41Var) throws Throwable {
        Object u60Var;
        Object objJ;
        try {
            qp3.b(m41Var, 2);
            u60Var = m41Var.mo4invoke(obj, m23Var);
        } catch (Throwable th) {
            u60Var = new u60(th);
        }
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        if (u60Var == ya0Var || (objJ = m23Var.J(u60Var)) == a90.e) {
            return ya0Var;
        }
        if (objJ instanceof u60) {
            throw ((u60) objJ).a;
        }
        return a90.g(objJ);
    }

    public static final Object k(qa0 qa0Var, m41 m41Var, x90 x90Var) {
        qa0 context = x90Var.getContext();
        qa0 qa0VarPlus = !sa0.b(qa0Var) ? context.plus(qa0Var) : sa0.a(context, qa0Var, false);
        l.e(qa0VarPlus);
        if (qa0VarPlus == context) {
            m23 m23Var = new m23(qa0VarPlus, x90Var);
            return j(m23Var, m23Var, m41Var);
        }
        aa0.a aVar = aa0.a.a;
        if (!kb.a(qa0VarPlus.get(aVar), context.get(aVar))) {
            ll0 ll0Var = new ll0(qa0VarPlus, x90Var);
            fp0.w(m41Var, ll0Var, ll0Var);
            return ll0Var.e0();
        }
        gq3 gq3Var = new gq3(qa0VarPlus, x90Var);
        Object objC = tk3.c(qa0VarPlus, null);
        try {
            return j(gq3Var, gq3Var, m41Var);
        } finally {
            tk3.a(qa0VarPlus, objC);
        }
    }

    public static String l(zziy zziyVar) {
        StringBuilder sb = new StringBuilder(zziyVar.zzd());
        for (int i = 0; i < zziyVar.zzd(); i++) {
            byte bZza = zziyVar.zza(i);
            if (bZza == 34) {
                sb.append("\\\"");
            } else if (bZza == 39) {
                sb.append("\\'");
            } else if (bZza != 92) {
                switch (bZza) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bZza < 32 || bZza > 126) {
                            sb.append('\\');
                            sb.append((char) (((bZza >>> 6) & 3) + 48));
                            sb.append((char) (((bZza >>> 3) & 7) + 48));
                            sb.append((char) ((bZza & 7) + 48));
                        } else {
                            sb.append((char) bZza);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    @Override // defpackage.ta2
    public Object e() {
        return new ot1();
    }
}
