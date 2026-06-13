package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class fm0 extends dj {
    public String b;
    public String c;
    public String d;
    public String e;
    public Integer f = null;

    public fm0(String str, String str2, String str3, String str4) {
        this.b = str;
        this.c = str2 != null ? str2.toUpperCase() : str2;
        this.d = b(str3);
        this.e = b(str4);
        c();
    }

    public final String b(String str) {
        return str != null ? str.replace('>', ' ').replace('<', ' ').replace('&', ' ').replace('\'', ' ').replace('\"', ' ') : str;
    }

    public final void c() {
        if (!"public".equalsIgnoreCase(this.c) && !"system".equalsIgnoreCase(this.c) && "html".equalsIgnoreCase(this.b) && this.c == null) {
            this.f = 60;
        }
        if ("public".equalsIgnoreCase(this.c)) {
            if ("-//W3C//DTD HTML 4.0//EN".equals(this.d)) {
                this.f = 10;
                if (!"http://www.w3.org/TR/REC-html40/strict.dtd".equals(this.e)) {
                    "".equals(this.e);
                }
            }
            if ("-//W3C//DTD HTML 4.01//EN".equals(this.d)) {
                this.f = 21;
                if (!"http://www.w3.org/TR/html4/strict.dtd".equals(this.e)) {
                    "".equals(this.e);
                }
            }
            if ("-//W3C//DTD HTML 4.01 Transitional//EN".equals(this.d)) {
                this.f = 22;
                "http://www.w3.org/TR/html4/loose.dtd".equals(this.e);
            }
            if ("-//W3C//DTD HTML 4.01 Frameset//EN".equals(this.d)) {
                this.f = 23;
                "http://www.w3.org/TR/html4/frameset.dtd".equals(this.e);
            }
            if ("-//W3C//DTD XHTML 1.0 Strict//EN".equals(this.d)) {
                this.f = 31;
                "http://www.w3.org/TR/xhtml1/DTD/xhtml1-strict.dtd".equals(this.e);
            }
            if ("-//W3C//DTD XHTML 1.0 Transitional//EN".equals(this.d)) {
                this.f = 32;
                "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd".equals(this.e);
            }
            if ("-//W3C//DTD XHTML 1.0 Frameset//EN".equals(this.d)) {
                this.f = 33;
                "http://www.w3.org/TR/xhtml1/DTD/xhtml1-frameset.dtd".equals(this.e);
            }
            if ("-//W3C//DTD XHTML 1.1//EN".equals(this.d)) {
                this.f = 40;
                "http://www.w3.org/TR/xhtml11/DTD/xhtml11.dtd".equals(this.e);
            }
            if ("-//W3C//DTD XHTML Basic 1.1//EN".equals(this.d)) {
                this.f = 41;
                "http://www.w3.org/TR/xhtml11/DTD/xhtml-basic11.dtd".equals(this.e);
            }
        }
        if ("system".equalsIgnoreCase(this.c) && "about:legacy-compat".equals(this.d)) {
            this.f = 61;
        }
        if (this.f == null) {
            this.f = 0;
        }
    }

    public final String toString() {
        String string;
        if (this.f.intValue() == 0 && this.b == null) {
            return "<!DOCTYPE>";
        }
        if (this.f.intValue() != 0) {
            string = this.f.intValue() >= 30 ? "<!DOCTYPE html" : "<!DOCTYPE HTML";
        } else {
            StringBuilder sbA = p12.a("<!DOCTYPE ");
            sbA.append(this.b);
            string = sbA.toString();
        }
        if (this.c != null) {
            StringBuilder sbE = v1.e(string, " ");
            sbE.append(this.c);
            sbE.append(" \"");
            string = h0.a(sbE, this.d, "\"");
            if (!"".equals(this.e)) {
                string = h0.a(v1.e(string, " \""), this.e, "\"");
            }
        }
        return th3.a(string, ">");
    }

    public fm0(String str, String str2, String str3, String str4, String str5) {
        this.b = str;
        this.c = str2 != null ? str2.toUpperCase() : str2;
        this.d = b(str3);
        this.e = b(str5);
        c();
    }
}
