package defpackage;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: loaded from: classes3.dex */
public final class c91 implements ae {
    public int a = 0;
    public e04 b = new e04();
    public f02 c = new f02();
    public SpannableStringBuilder d;
    public ea0 e;

    public c91(ea0 ea0Var) {
        this.e = ea0Var;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList, java.util.List<bj3>] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.ArrayList, java.util.List<bj3>] */
    @Override // defpackage.ae
    public final Spannable a(xd xdVar) {
        this.d = new SpannableStringBuilder("");
        this.b = new e04();
        this.c = new f02();
        boolean z = false;
        for (int i = 0; i < xdVar.d.size(); i++) {
            bj3 bj3VarG = xdVar.g(i);
            for (Map.Entry<String, String> entry : bj3VarG.d.entrySet()) {
                if (entry.getKey().startsWith("+")) {
                    if (entry.getKey().substring(1).equalsIgnoreCase("highlight")) {
                        z = this.d.length() == this.a;
                    }
                    ((List) this.b.a).add(new v31(entry.getKey().substring(1), entry.getValue().trim(), this.d.length()));
                } else if (entry.getKey().startsWith("-")) {
                    if (!entry.getKey().substring(1).equalsIgnoreCase("highlight")) {
                        this.c.a(entry.getKey().substring(1), entry.getValue().trim(), this.b.b(entry.getKey().substring(1), entry.getValue().trim()), bj3VarG.b() + this.d.length());
                    } else if (z) {
                        this.c.a("font-weight", TtmlNode.BOLD, this.b.b(entry.getKey().substring(1), entry.getValue().trim()), bj3VarG.b() + this.d.length());
                    }
                    this.b.c(entry.getKey().substring(1), entry.getValue().trim());
                }
            }
            if (bj3VarG.c()) {
                this.d.append((CharSequence) "\n");
            } else if (!bj3VarG.d() && bj3VarG.b != null) {
                if (i != xdVar.d.size() - 1 || xdVar.g(0).b == null || xdVar.g(0).b.length() <= 1) {
                    this.d.append((CharSequence) bj3VarG.b);
                } else {
                    this.d.append((CharSequence) bj3VarG.b.replaceAll("\\s+$", ""));
                }
            }
        }
        if (this.b.d() > 0) {
            while (this.b.d() > 0) {
                this.c.a(this.b.a().b, this.b.a().c, this.b.a().a, this.d.length());
                e04 e04Var = this.b;
                e04Var.c(e04Var.a().b, this.b.a().c);
            }
        }
        jg3 jg3Var = new jg3(this.e);
        qc2 qc2Var = new qc2(this.e);
        while (!((Stack) this.c.a).isEmpty()) {
            je3 je3Var = (je3) ((Stack) this.c.a).pop();
            if (je3Var.b()) {
                qc2Var.b(je3Var);
            } else {
                je3Var.a(jg3Var, this.d);
            }
        }
        qc2Var.a(this.d);
        this.d.setSpan(new be(xdVar.h(), xdVar.j()), 0, this.d.length(), 33);
        return this.d;
    }
}
