package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class sx2 implements rx2 {
    public final w8 a;
    public final g60 b;
    public final rt0 c;
    public boolean d = false;
    public String e = "";
    public boolean f = false;
    public fh3 g;

    public sx2(w8 w8Var, g60 g60Var, rt0 rt0Var) {
        this.a = w8Var;
        this.b = g60Var;
        this.c = rt0Var;
    }

    @Override // defpackage.rx2
    public final void a(boolean z, boolean z2, ji3 ji3Var, ki3 ki3Var) {
        int i;
        if (ki3Var == null) {
            return;
        }
        boolean z3 = true;
        if (!ma0.m(ki3Var.message) && (i = ki3Var.status) != 8) {
            if (i == 3) {
                ji3Var.message = ki3Var.message;
            } else if (i != 4 || z) {
                this.f = true;
                String str = ki3Var.message;
                ji3Var.message = str;
                if (z2) {
                    this.c.d(new gb3(str));
                }
            }
        }
        int i2 = ki3Var.status;
        if (i2 == 0) {
            ji3Var.state = 0;
        } else if (i2 != 2) {
            if (i2 != 4) {
                if (i2 != 6) {
                    if (i2 == 16) {
                        this.c.d(new dp3());
                    } else if (i2 != 18) {
                        switch (i2) {
                            case 8:
                                this.c.d(new gr3(ki3Var.message, ki3Var.additionalData));
                                break;
                            case 9:
                                this.c.d(new ze3());
                                break;
                            case 10:
                                this.c.d(new bf3(Integer.parseInt(ki3Var.additionalData)));
                                break;
                            case 11:
                                this.c.d(new df3(ki3Var.additionalData));
                                break;
                            case 12:
                                this.d = true;
                                this.e = ki3Var.additionalData;
                                break;
                            case 13:
                                this.c.d(new cf3(ki3Var.additionalData));
                                break;
                            case 14:
                                this.g = (fh3) new y71().c(ki3Var.additionalData, fh3.class);
                                this.c.d(new ef3(ki3Var.additionalData));
                                break;
                        }
                    } else {
                        this.c.d(new bz());
                    }
                } else if (!ma0.m(ki3Var.additionalData)) {
                    this.c.d(new bi(ki3Var.additionalData));
                }
            } else if (z) {
                this.c.d(new mw1());
            }
            z3 = false;
        } else {
            this.c.d(new af3());
        }
        if (!z3 || ma0.m(ki3Var.additionalData)) {
            return;
        }
        ji3Var.message = ki3Var.additionalData;
    }

    @Override // defpackage.rx2
    public final ji3 b(Context context, p51 p51Var, boolean z, boolean z2) {
        ji3 ji3Var = new ji3();
        if (p51Var.getSystemNotifications() != null && p51Var.getSystemNotifications().length != 0) {
            if (!ma0.m(p51Var.getSession()) && this.b.s(p51Var.getSession(), p51Var.getTimestamp())) {
                ji3Var.sessionSaved = true;
                String session = p51Var.getSession();
                w8 w8Var = this.a;
                String str = wv2.e(context).mybookVersion;
                String str2 = wv2.e(context).mybookVersionName;
                StringBuilder sbA = p12.a("android-");
                sbA.append(wv2.e(context).appName);
                w8Var.k(str, str2, sbA.toString(), session);
                this.c.d(new fr3());
            }
            if (!ma0.m(p51Var.getWebsiteSession())) {
                this.b.x(p51Var.getWebsiteSession());
            }
            this.d = false;
            for (ki3 ki3Var : p51Var.getSystemNotifications()) {
                a(z, z2, ji3Var, ki3Var);
            }
            ji3Var.setPassword = this.d;
            ji3Var.oldPassword = this.e;
            ji3Var.phoneNeeded = false;
            ji3Var.showDialog = this.f;
            ji3Var.subscriptionInfo = this.g;
        }
        return ji3Var;
    }
}
