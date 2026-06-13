package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: classes2.dex */
class no extends go<Z2> {
    public no(oo ooVar, Z2 z2) {
        super(z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.metrica.impl.ob.go
    public boolean a(go<Z2> goVar) {
        String str = ((Z2) this.a).a;
        if (str == null ? goVar.a.a != null : !str.equals(goVar.a.a)) {
            return false;
        }
        String str2 = ((Z2) this.a).b;
        return str2 != null ? str2.equals(goVar.a.b) : goVar.a.b == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        String str = ((Z2) this.a).a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = ((Z2) this.a).b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
