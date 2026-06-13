package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class en1 implements ip3 {
    public final o80 a;

    public en1(o80 o80Var) {
        this.a = o80Var;
    }

    public final hp3<?> a(o80 o80Var, y71 y71Var, rp3<?> rp3Var, dn1 dn1Var) {
        hp3<?> wo3Var;
        Object objE = o80Var.a(new rp3(dn1Var.value())).e();
        if (objE instanceof hp3) {
            wo3Var = (hp3) objE;
        } else if (objE instanceof ip3) {
            wo3Var = ((ip3) objE).b(y71Var, rp3Var);
        } else {
            boolean z = objE instanceof nn1;
            if (!z && !(objE instanceof gn1)) {
                StringBuilder sbA = p12.a("Invalid attempt to bind an instance of ");
                sbA.append(objE.getClass().getName());
                sbA.append(" as a @JsonAdapter for ");
                sbA.append(rp3Var.toString());
                sbA.append(". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
                throw new IllegalArgumentException(sbA.toString());
            }
            wo3Var = new wo3<>(z ? (nn1) objE : null, objE instanceof gn1 ? (gn1) objE : null, y71Var, rp3Var, null);
        }
        return (wo3Var == null || !dn1Var.nullSafe()) ? wo3Var : new gp3(wo3Var);
    }

    @Override // defpackage.ip3
    public final <T> hp3<T> b(y71 y71Var, rp3<T> rp3Var) {
        dn1 dn1Var = (dn1) rp3Var.a.getAnnotation(dn1.class);
        if (dn1Var == null) {
            return null;
        }
        return (hp3<T>) a(this.a, y71Var, rp3Var, dn1Var);
    }
}
