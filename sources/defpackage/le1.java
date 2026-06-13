package defpackage;

import java.io.BufferedReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class le1 {
    public BufferedReader a;
    public transient int c;
    public transient boolean h;
    public transient gj3 i;
    public boolean m;
    public String n;
    public je1 o;
    public e40 p;
    public f40 q;
    public d40 r;
    public char[] b = new char[1024];
    public transient int d = -1;
    public transient int e = 1;
    public transient int f = 1;
    public transient StringBuffer g = new StringBuffer(512);
    public transient List<jk> j = new ArrayList();
    public transient Set<String> k = new HashSet();
    public boolean l = true;

    public le1(je1 je1Var, Reader reader, d40 d40Var) {
        this.a = new BufferedReader(reader);
        this.o = je1Var;
        this.p = je1Var.a;
        this.q = je1Var.b;
        this.r = d40Var;
    }

    public final boolean a() {
        if (this.g.length() <= 0) {
            return false;
        }
        this.p.getClass();
        b(new t90(this.g.toString()));
        StringBuffer stringBuffer = this.g;
        stringBuffer.delete(0, stringBuffer.length());
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<jk>] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List, java.util.List<jk>] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(jk jkVar) {
        jkVar.getClass();
        this.j.add(jkVar);
        je1 je1Var = this.o;
        ?? r0 = this.j;
        je1Var.l(r0, r0.listIterator(r0.size() - 1), this.r);
    }

    public final String c() {
        boolean z;
        s();
        if (k('<') || k('>') || t("/>")) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        boolean z2 = false;
        if (k('\'')) {
            r();
            g(1);
            z = false;
            z2 = true;
        } else if (k('\"')) {
            r();
            g(1);
            z = true;
        } else {
            z = false;
        }
        e40 e40Var = this.p;
        boolean z3 = e40Var.e;
        e40Var.getClass();
        while (!j() && ((z2 && !k('\'') && !k('>') && !k('<') && (z3 || !o())) || ((z && !k('\"') && !k('>') && !k('<') && (z3 || !o())) || (!z2 && !z && !o() && !k('>') && !k('<'))))) {
            stringBuffer.append(this.b[this.c]);
            r();
            g(1);
        }
        if (k('\'') && z2) {
            r();
            g(1);
        } else if (k('\"') && z) {
            r();
            g(1);
        }
        this.p.getClass();
        return stringBuffer.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b2, code lost:
    
        r10.a.reset();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            Method dump skipped, instruction units count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le1.d():void");
    }

    public final void e() {
        g(4);
        while (!j() && !t("-->")) {
            r();
            g(1);
        }
        if (t("-->")) {
            g(3);
        }
        if (this.g.length() > 0) {
            this.p.getClass();
            String str = this.p.k;
            String strReplaceAll = this.g.toString().replaceAll("--", str + str);
            if (strReplaceAll.length() > 0 && strReplaceAll.charAt(0) == '-') {
                StringBuilder sbA = p12.a(str);
                sbA.append(strReplaceAll.substring(1));
                strReplaceAll = sbA.toString();
            }
            int length = strReplaceAll.length();
            if (length > 0) {
                int i = length - 1;
                if (strReplaceAll.charAt(i) == '-') {
                    strReplaceAll = strReplaceAll.substring(0, i) + str;
                }
            }
            b(new t50(strReplaceAll));
            StringBuffer stringBuffer = this.g;
            stringBuffer.delete(0, stringBuffer.length());
        }
    }

    public final boolean f() {
        while (!j()) {
            r();
            boolean z = true;
            g(1);
            if (t("/*<![CDATA[*/") || t("<![CDATA[") || t("//<![CDATA[")) {
                break;
            }
            if (!t("</") && !t("<!") && !t("<?") && (!t("<") || !m(this.c + 1))) {
                z = false;
            }
            if (z) {
                break;
            }
        }
        return a();
    }

    public final void g(int i) {
        this.c += i;
        p(i - 1);
        if (this.c < 0) {
            this.c = 0;
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    public final String h(boolean z) {
        int i;
        char c;
        this.l = true;
        char[] cArr = this.b;
        int i2 = this.c;
        if (!(cArr[i2] == '<' ? false : n(i2))) {
            this.l = false;
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        while (!j()) {
            if (!z || !n(this.c)) {
                if (!z) {
                    int i3 = this.c;
                    if (!(n(i3) && !(((i = this.d) >= 0 && i3 >= i) || (c = this.b[i3]) == '>' || c == '/' || c == ' ' || c == '<' || Character.isSpaceChar(c)))) {
                        break;
                    }
                } else {
                    break;
                }
            }
            r();
            stringBuffer.append(this.b[this.c]);
            g(1);
        }
        if (stringBuffer.length() == 0) {
            return null;
        }
        String string = stringBuffer.toString();
        int iIndexOf = string.indexOf(58);
        if (iIndexOf >= 0) {
            String strSubstring = string.substring(0, iIndexOf);
            string = string.substring(iIndexOf + 1);
            int iIndexOf2 = string.indexOf(58);
            if (iIndexOf2 >= 0) {
                string = string.substring(0, iIndexOf2);
            }
            if (this.p.h) {
                string = ze.d(strSubstring, ":", string);
                if (!"xmlns".equalsIgnoreCase(strSubstring)) {
                    this.k.add(strSubstring.toLowerCase());
                }
            }
        }
        return string;
    }

    public final void i() {
        while (!j()) {
            g(1);
            if (this.b[this.c] == '\n') {
                this.e++;
                this.f = 1;
            } else {
                this.f++;
            }
            if (k('<')) {
                return;
            }
        }
    }

    public final boolean j() {
        int i = this.d;
        return i >= 0 && this.c >= i;
    }

    public final boolean k(char c) {
        return l(this.c, c);
    }

    public final boolean l(int i, char c) {
        int i2 = this.d;
        return (i2 < 0 || i < i2) && Character.toLowerCase(c) == Character.toLowerCase(this.b[i]);
    }

    public final boolean m(int i) {
        int i2 = this.d;
        if (i2 < 0 || i < i2) {
            return Character.isUnicodeIdentifierStart(this.b[i]);
        }
        return false;
    }

    public final boolean n(int i) {
        int i2 = this.d;
        if (i2 >= 0 && i >= i2) {
            return false;
        }
        char c = this.b[i];
        return (Character.isWhitespace(c) || c == 0 || c == 65533 || c == '\"' || c == "'".charAt(0) || c == '>' || c == '/' || c == '=' || Character.isISOControl(c) || !Character.isDefined(c)) ? false : true;
    }

    public final boolean o() {
        int i = this.c;
        int i2 = this.d;
        if (i2 < 0 || i < i2) {
            return Character.isWhitespace(this.b[i]);
        }
        return false;
    }

    public final void p(int i) {
        if (this.d != -1) {
            return;
        }
        int i2 = this.c;
        if (i + i2 < 1024) {
            return;
        }
        int i3 = 1024 - i2;
        char[] cArr = this.b;
        int i4 = 0;
        System.arraycopy(cArr, i2, cArr, 0, i3);
        this.c = 0;
        int i5 = 1024 - i3;
        int i6 = i3;
        int i7 = 0;
        do {
            int i8 = this.a.read(this.b, i6, i5);
            if (i8 >= 0) {
                i7 += i8;
                i6 += i8;
                i5 -= i8;
            }
            if (i8 < 0) {
                break;
            }
        } while (i5 > 0);
        if (i5 > 0) {
            this.d = i7 + i3;
        }
        while (true) {
            int i9 = this.d;
            if (i9 < 0) {
                i9 = 1024;
            }
            if (i4 >= i9) {
                return;
            }
            char[] cArr2 = this.b;
            char c = cArr2[i4];
            if (c >= 1 && c <= ' ' && c != '\n' && c != '\r') {
                cArr2[i4] = ' ';
            }
            if (c == 0) {
                cArr2[i4] = 65533;
            }
            i4++;
        }
    }

    public final void q(char c) {
        if (c == '\n') {
            this.e++;
            this.f = 1;
        } else {
            this.f++;
        }
        this.g.append(c);
    }

    public final void r() {
        if (j()) {
            return;
        }
        q(this.b[this.c]);
    }

    public final void s() {
        while (!j() && o()) {
            r();
            g(1);
        }
    }

    public final boolean t(String str) {
        int length = str.length();
        p(length);
        int i = this.d;
        if (i >= 0 && this.c + length > i) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (Character.toLowerCase(str.charAt(i2)) != Character.toLowerCase(this.b[this.c + i2])) {
                return false;
            }
        }
        return true;
    }

    public final void u() {
        while (!j() && this.l && !k('>') && !t("/>") && !Thread.currentThread().isInterrupted()) {
            s();
            String strH = h(true);
            if (this.l) {
                s();
                String strC = "true";
                if (k('=')) {
                    r();
                    g(1);
                    strC = c();
                } else if ("empty".equals(this.p.f)) {
                    strC = "";
                } else if (!"true".equals(this.p.f)) {
                    strC = strH;
                }
                if (this.l) {
                    this.i.b(strH, strC);
                }
            } else {
                if (!k('<') && !k('>') && !t("/>")) {
                    r();
                    g(1);
                }
                if (!k('<')) {
                    this.l = true;
                }
            }
        }
    }

    public final void v() {
        p(2);
        int i = this.c;
        for (int i2 = 2; !j() && i2 > 0; i2--) {
            q(this.b[i]);
            i++;
        }
        g(2);
        this.f += 2;
        if (j()) {
            return;
        }
        String strH = h(false);
        f40 f40Var = this.q;
        if (f40Var != null) {
            if ((strH != null && f40Var.a.containsKey(strH.toLowerCase())) && this.q.a(strH) != null) {
                strH = null;
            }
        }
        if (strH != null) {
            zi3 zi3VarH = this.o.h(strH, this.r);
            if (zi3VarH == null) {
                this.p.getClass();
                this.p.getClass();
            }
            if (zi3VarH != null && zi3VarH.n) {
                this.p.getClass();
                this.p.getClass();
            }
        }
        this.i = new qq0(strH);
        if (!this.l) {
            a();
            return;
        }
        s();
        u();
        if (strH != null) {
            b(this.i);
        }
        if (k('>')) {
            g(1);
        }
        List<String> list = this.p.b;
        if ((list == null || strH == null) ? false : list.contains(strH.toLowerCase())) {
            this.m = false;
            this.n = strH;
        }
        if (strH != null && strH.equalsIgnoreCase("html")) {
            s();
        }
        this.i = null;
    }
}
