package defpackage;

import defpackage.ei3;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pr3 implements ei3.a {
    public final /* synthetic */ int a = 0;
    public final int b;
    public final Object c;
    public final Object d;

    public pr3(qr3 qr3Var, mo3 mo3Var, int i) {
        this.c = qr3Var;
        this.d = mo3Var;
        this.b = i;
    }

    public static pr3 a(String str) throws ProtocolException {
        String strSubstring;
        sl2 sl2Var = sl2.HTTP_1_0;
        int i = 9;
        if (str.startsWith("HTTP/1.")) {
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException(th3.a("Unexpected status line: ", str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException(th3.a("Unexpected status line: ", str));
                }
                sl2Var = sl2.HTTP_1_1;
            }
        } else {
            if (!str.startsWith("ICY ")) {
                throw new ProtocolException(th3.a("Unexpected status line: ", str));
            }
            i = 4;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException(th3.a("Unexpected status line: ", str));
        }
        try {
            int i3 = Integer.parseInt(str.substring(i, i2));
            if (str.length() <= i2) {
                strSubstring = "";
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException(th3.a("Unexpected status line: ", str));
                }
                strSubstring = str.substring(i + 4);
            }
            return new pr3(sl2Var, i3, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException(th3.a("Unexpected status line: ", str));
        }
    }

    @Override // ei3.a
    public final Object execute() {
        qr3 qr3Var = (qr3) this.c;
        qr3Var.d.a((mo3) this.d, this.b + 1);
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                sb.append(((sl2) this.c) == sl2.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
                sb.append(' ');
                sb.append(this.b);
                if (((String) this.d) != null) {
                    sb.append(' ');
                    sb.append((String) this.d);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public pr3(sl2 sl2Var, int i, String str) {
        this.c = sl2Var;
        this.b = i;
        this.d = str;
    }
}
