package defpackage;

import com.auth0.android.jwt.DecodeException;
import defpackage.ot1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Date;
import java.util.HashMap;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class om1 implements gn1<pm1> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.ArrayList, java.util.List<hn1>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.ArrayList, java.util.List<hn1>] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList, java.util.List<hn1>] */
    @Override // defpackage.gn1
    public final Object a(hn1 hn1Var) {
        if ((hn1Var instanceof in1) || !(hn1Var instanceof jn1)) {
            throw new DecodeException("The token's payload had an invalid JSON format.");
        }
        jn1 jn1VarB = hn1Var.b();
        c(jn1VarB, "iss");
        c(jn1VarB, "sub");
        b(jn1VarB, "exp");
        b(jn1VarB, "nbf");
        b(jn1VarB, "iat");
        c(jn1VarB, "jti");
        ?? EmptyList = Collections.emptyList();
        if (jn1VarB.l("aud")) {
            hn1 hn1VarK = jn1VarB.k("aud");
            hn1VarK.getClass();
            if (hn1VarK instanceof fn1) {
                fn1 fn1VarA = hn1VarK.a();
                EmptyList = new ArrayList(fn1VarA.a.size());
                for (int i = 0; i < fn1VarA.a.size(); i++) {
                    EmptyList.add(((hn1) fn1VarA.a.get(i)).e());
                }
            } else {
                EmptyList = Collections.singletonList(hn1VarK.e());
            }
        }
        HashMap map = new HashMap();
        ot1 ot1Var = ot1.this;
        ot1.e eVar = ot1Var.e.d;
        int i2 = ot1Var.d;
        while (true) {
            ot1.e eVar2 = ot1Var.e;
            if (!(eVar != eVar2)) {
                return new pm1(EmptyList, map);
            }
            if (eVar == eVar2) {
                throw new NoSuchElementException();
            }
            if (ot1Var.d != i2) {
                throw new ConcurrentModificationException();
            }
            ot1.e eVar3 = eVar.d;
            map.put(eVar.f, new a40((hn1) eVar.g));
            eVar = eVar3;
        }
    }

    public final Date b(jn1 jn1Var, String str) {
        if (jn1Var.l(str)) {
            return new Date(jn1Var.k(str).d() * 1000);
        }
        return null;
    }

    public final String c(jn1 jn1Var, String str) {
        if (jn1Var.l(str)) {
            return jn1Var.k(str).e();
        }
        return null;
    }
}
