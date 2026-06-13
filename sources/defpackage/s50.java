package defpackage;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import defpackage.qa0;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class s50 implements qa0, Serializable {
    public final qa0 a;
    public final qa0.a b;

    public static final class a implements Serializable {
        public final qa0[] a;

        public a(qa0[] qa0VarArr) {
            this.a = qa0VarArr;
        }

        private final Object readResolve() {
            qa0[] qa0VarArr = this.a;
            qa0 qa0VarPlus = yp0.a;
            for (qa0 qa0Var : qa0VarArr) {
                qa0VarPlus = qa0VarPlus.plus(qa0Var);
            }
            return qa0VarPlus;
        }
    }

    public static final class b extends fp1 implements m41<String, qa0.a, String> {
        public static final b a = new b();

        public b() {
            super(2);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final String mo4invoke(String str, qa0.a aVar) {
            String str2 = str;
            qa0.a aVar2 = aVar;
            kb.f(str2, "acc");
            kb.f(aVar2, "element");
            if (str2.length() == 0) {
                return aVar2.toString();
            }
            return str2 + ", " + aVar2;
        }
    }

    public static final class c extends fp1 implements m41<jq3, qa0.a, jq3> {
        public final /* synthetic */ qa0[] a;
        public final /* synthetic */ ys2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(qa0[] qa0VarArr, ys2 ys2Var) {
            super(2);
            this.a = qa0VarArr;
            this.b = ys2Var;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final jq3 mo4invoke(jq3 jq3Var, qa0.a aVar) {
            qa0.a aVar2 = aVar;
            kb.f(jq3Var, "<anonymous parameter 0>");
            kb.f(aVar2, "element");
            qa0[] qa0VarArr = this.a;
            ys2 ys2Var = this.b;
            int i = ys2Var.a;
            ys2Var.a = i + 1;
            qa0VarArr[i] = aVar2;
            return jq3.a;
        }
    }

    public s50(qa0 qa0Var, qa0.a aVar) {
        kb.f(qa0Var, TtmlNode.LEFT);
        kb.f(aVar, "element");
        this.a = qa0Var;
        this.b = aVar;
    }

    private final Object writeReplace() {
        int iB = b();
        qa0[] qa0VarArr = new qa0[iB];
        ys2 ys2Var = new ys2();
        fold(jq3.a, new c(qa0VarArr, ys2Var));
        if (ys2Var.a == iB) {
            return new a(qa0VarArr);
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final int b() {
        int i = 2;
        s50 s50Var = this;
        while (true) {
            qa0 qa0Var = s50Var.a;
            s50Var = qa0Var instanceof s50 ? (s50) qa0Var : null;
            if (s50Var == null) {
                return i;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        boolean zA;
        if (this != obj) {
            if (!(obj instanceof s50)) {
                return false;
            }
            s50 s50Var = (s50) obj;
            if (s50Var.b() != b()) {
                return false;
            }
            s50Var.getClass();
            s50 s50Var2 = this;
            while (true) {
                qa0.a aVar = s50Var2.b;
                if (!kb.a(s50Var.get(aVar.getKey()), aVar)) {
                    zA = false;
                    break;
                }
                qa0 qa0Var = s50Var2.a;
                if (!(qa0Var instanceof s50)) {
                    kb.d(qa0Var, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                    qa0.a aVar2 = (qa0.a) qa0Var;
                    zA = kb.a(s50Var.get(aVar2.getKey()), aVar2);
                    break;
                }
                s50Var2 = (s50) qa0Var;
            }
            if (!zA) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.qa0
    public final <R> R fold(R r, m41<? super R, ? super qa0.a, ? extends R> m41Var) {
        kb.f(m41Var, "operation");
        return m41Var.mo4invoke((Object) this.a.fold(r, m41Var), this.b);
    }

    @Override // defpackage.qa0
    public final <E extends qa0.a> E get(qa0.b<E> bVar) {
        kb.f(bVar, "key");
        s50 s50Var = this;
        while (true) {
            E e = (E) s50Var.b.get(bVar);
            if (e != null) {
                return e;
            }
            qa0 qa0Var = s50Var.a;
            if (!(qa0Var instanceof s50)) {
                return (E) qa0Var.get(bVar);
            }
            s50Var = (s50) qa0Var;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override // defpackage.qa0
    public final qa0 minusKey(qa0.b<?> bVar) {
        kb.f(bVar, "key");
        if (this.b.get(bVar) != null) {
            return this.a;
        }
        qa0 qa0VarMinusKey = this.a.minusKey(bVar);
        return qa0VarMinusKey == this.a ? this : qa0VarMinusKey == yp0.a ? this.b : new s50(qa0VarMinusKey, this.b);
    }

    @Override // defpackage.qa0
    public final qa0 plus(qa0 qa0Var) {
        kb.f(qa0Var, "context");
        return qa0Var == yp0.a ? this : (qa0) qa0Var.fold(this, ra0.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        return b7.a(sb, (String) fold("", b.a), ']');
    }
}
