package defpackage;

import android.app.Activity;
import android.app.Service;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import defpackage.pz;
import defpackage.um1;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class ic {
    public static y23 a;
    public static kr1 b;

    public static pz a(int i, gs gsVar, int i2) {
        gs gsVar2 = gs.SUSPEND;
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            gsVar = gsVar2;
        }
        int i3 = 1;
        if (i == -2) {
            if (gsVar == gsVar2) {
                pz.t.getClass();
                i3 = pz.a.b;
            }
            return new gd(i3, gsVar, null);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? (i == 1 && gsVar == gs.DROP_OLDEST) ? new x70(null) : new gd(i, gsVar, null) : new nt1(null) : gsVar == gsVar2 ? new qv2(null) : new gd(1, gsVar, null);
        }
        if (gsVar == gsVar2) {
            return new x70(null);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
    }

    public static final xa0 b(qa0 qa0Var) {
        if (qa0Var.get(um1.b.a) == null) {
            qa0Var = qa0Var.plus(l.b());
        }
        return new w90(qa0Var);
    }

    public static void c(xa0 xa0Var) {
        um1 um1Var = (um1) xa0Var.getCoroutineContext().get(um1.b.a);
        if (um1Var != null) {
            um1Var.a(null);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + xa0Var).toString());
    }

    public static void d(Object obj, Class cls) {
        if (obj != null) {
            return;
        }
        throw new IllegalStateException(cls.getCanonicalName() + " must be set");
    }

    public static Object e(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    public static final Object f(m41 m41Var, x90 x90Var) {
        m23 m23Var = new m23(x90Var.getContext(), x90Var);
        return m80.j(m23Var, m23Var, m41Var);
    }

    public static fo1 g() {
        return new ua2(new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(Calendar.getInstance().getTime()));
    }

    public static String h(jt jtVar) {
        StringBuilder sb = new StringBuilder(jtVar.size());
        for (int i = 0; i < jtVar.size(); i++) {
            byte bA = jtVar.a(i);
            if (bA == 34) {
                sb.append("\\\"");
            } else if (bA == 39) {
                sb.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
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
                        if (bA < 32 || bA > 126) {
                            sb.append('\\');
                            sb.append((char) (((bA >>> 6) & 3) + 48));
                            sb.append((char) (((bA >>> 3) & 7) + 48));
                            sb.append((char) ((bA & 7) + 48));
                        } else {
                            sb.append((char) bA);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static void i(Activity activity) {
        if (activity == null) {
            throw new NullPointerException("activity");
        }
        ComponentCallbacks2 application = activity.getApplication();
        if (!(application instanceof r81)) {
            throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), r81.class.getCanonicalName()));
        }
        k(activity, (r81) application);
    }

    public static void j(Service service) {
        if (service == null) {
            throw new NullPointerException(NotificationCompat.CATEGORY_SERVICE);
        }
        ComponentCallbacks2 application = service.getApplication();
        if (!(application instanceof r81)) {
            throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), r81.class.getCanonicalName()));
        }
        k(service, (r81) application);
    }

    public static void k(Object obj, r81 r81Var) {
        r5<Object> r5VarE = r81Var.e();
        Class<?> cls = r81Var.getClass();
        if (r5VarE == null) {
            throw new NullPointerException("%s.androidInjector() returned null".replace("%s", cls.getCanonicalName()));
        }
        r5VarE.a();
    }

    public static void l(String str) {
        kr1 kr1Var = b;
        if (kr1Var != null) {
            Bundle bundle = new Bundle();
            bundle.putString("type", str);
            kr1Var.c("lb_bookmore_click", bundle);
        }
    }

    public static void m(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }
}
