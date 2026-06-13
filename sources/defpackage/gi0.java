package defpackage;

import defpackage.ei3;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class gi0 implements w13 {
    public static final Logger f = Logger.getLogger(ro3.class.getName());
    public final jx3 a;
    public final Executor b;
    public final rh c;
    public final cu0 d;
    public final ei3 e;

    public gi0(Executor executor, rh rhVar, jx3 jx3Var, cu0 cu0Var, ei3 ei3Var) {
        this.b = executor;
        this.c = rhVar;
        this.a = jx3Var;
        this.d = cu0Var;
        this.e = ei3Var;
    }

    @Override // defpackage.w13
    public final void a(final mo3 mo3Var, final vt0 vt0Var, final uo3 uo3Var) {
        this.b.execute(new Runnable(this, mo3Var, uo3Var, vt0Var) { // from class: di0
            public final gi0 a;
            public final mo3 b;
            public final uo3 c;
            public final vt0 d;

            {
                this.a = this;
                this.b = mo3Var;
                this.c = uo3Var;
                this.d = vt0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                final gi0 gi0Var = this.a;
                final mo3 mo3Var2 = this.b;
                uo3 uo3Var2 = this.c;
                vt0 vt0Var2 = this.d;
                Logger logger = gi0.f;
                try {
                    lo3 lo3Var = gi0Var.c.get(mo3Var2.b());
                    if (lo3Var == null) {
                        String str = String.format("Transport backend '%s' is not registered", mo3Var2.b());
                        gi0.f.warning(str);
                        uo3Var2.onSchedule(new IllegalArgumentException(str));
                    } else {
                        final vt0 vt0VarB = lo3Var.b(vt0Var2);
                        gi0Var.e.a(new ei3.a(gi0Var, mo3Var2, vt0VarB) { // from class: ei0
                            public final gi0 a;
                            public final mo3 b;
                            public final vt0 c;

                            {
                                this.a = gi0Var;
                                this.b = mo3Var2;
                                this.c = vt0VarB;
                            }

                            @Override // ei3.a
                            public final Object execute() {
                                gi0 gi0Var2 = this.a;
                                mo3 mo3Var3 = this.b;
                                gi0Var2.d.L(mo3Var3, this.c);
                                gi0Var2.a.a(mo3Var3, 1);
                                return null;
                            }
                        });
                        uo3Var2.onSchedule(null);
                    }
                } catch (Exception e) {
                    Logger logger2 = gi0.f;
                    StringBuilder sbA = p12.a("Error scheduling event ");
                    sbA.append(e.getMessage());
                    logger2.warning(sbA.toString());
                    uo3Var2.onSchedule(e);
                }
            }
        });
    }
}
