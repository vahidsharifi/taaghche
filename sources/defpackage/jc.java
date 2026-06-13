package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class jc {
    private final String key;
    private final String value;

    public jc(String str, String str2) {
        kb.f(str, "key");
        kb.f(str2, "value");
        this.key = str;
        this.value = str2;
    }

    public static /* synthetic */ jc copy$default(jc jcVar, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = jcVar.key;
        }
        if ((i & 2) != 0) {
            str2 = jcVar.value;
        }
        return jcVar.copy(str, str2);
    }

    public final String component1() {
        return this.key;
    }

    public final String component2() {
        return this.value;
    }

    public final jc copy(String str, String str2) {
        kb.f(str, "key");
        kb.f(str2, "value");
        return new jc(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jc)) {
            return false;
        }
        jc jcVar = (jc) obj;
        return kb.a(this.key, jcVar.key) && kb.a(this.value, jcVar.value);
    }

    public final String getKey() {
        return this.key;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode() + (this.key.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sbA = p12.a("AppMessages(key=");
        sbA.append(this.key);
        sbA.append(", value=");
        return b7.a(sbA, this.value, ')');
    }
}
