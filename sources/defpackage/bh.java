package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bh extends fg2 {
    public final long a;
    public final mo3 b;
    public final vt0 c;

    public bh(long j, mo3 mo3Var, vt0 vt0Var) {
        this.a = j;
        if (mo3Var == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.b = mo3Var;
        if (vt0Var == null) {
            throw new NullPointerException("Null event");
        }
        this.c = vt0Var;
    }

    @Override // defpackage.fg2
    public final vt0 a() {
        return this.c;
    }

    @Override // defpackage.fg2
    public final long b() {
        return this.a;
    }

    @Override // defpackage.fg2
    public final mo3 c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fg2)) {
            return false;
        }
        fg2 fg2Var = (fg2) obj;
        return this.a == fg2Var.b() && this.b.equals(fg2Var.c()) && this.c.equals(fg2Var.a());
    }

    public final int hashCode() {
        long j = this.a;
        return this.c.hashCode() ^ ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("PersistedEvent{id=");
        sbA.append(this.a);
        sbA.append(", transportContext=");
        sbA.append(this.b);
        sbA.append(", event=");
        sbA.append(this.c);
        sbA.append("}");
        return sbA.toString();
    }
}
