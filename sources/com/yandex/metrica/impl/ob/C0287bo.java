package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0287bo extends go<Yj> {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bo$a */
    public static class a implements ho<Yj> {
        @Override // com.yandex.metrica.impl.ob.ho
        public go a(Yj yj) {
            return new C0287bo(yj);
        }
    }

    public C0287bo(Yj yj) {
        super(yj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.metrica.impl.ob.go
    public boolean a(go<Yj> goVar) {
        Yj yj = goVar.a;
        T t = this.a;
        if (t == yj) {
            return true;
        }
        if (((Yj) t).c() != yj.c()) {
            return false;
        }
        if (((Yj) this.a).k() == null ? yj.k() != null : !((Yj) this.a).k().equals(yj.k())) {
            return false;
        }
        if (((Yj) this.a).l() == null ? yj.l() != null : !((Yj) this.a).l().equals(yj.l())) {
            return false;
        }
        if (((Yj) this.a).e() == null ? yj.e() != null : !((Yj) this.a).e().equals(yj.e())) {
            return false;
        }
        if (((Yj) this.a).b() == null ? yj.b() != null : !((Yj) this.a).b().equals(yj.b())) {
            return false;
        }
        if (((Yj) this.a).m() == null ? yj.m() == null : ((Yj) this.a).m().equals(yj.m())) {
            return ((Yj) this.a).o() != null ? ((Yj) this.a).o().equals(yj.o()) : yj.o() == null;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        return ((((Yj) this.a).c() + ((((((((((((Yj) this.a).k() != null ? ((Yj) this.a).k().hashCode() : 0) * 31) + (((Yj) this.a).l() != null ? ((Yj) this.a).l().hashCode() : 0)) * 31) + (((Yj) this.a).e() != null ? ((Yj) this.a).e().hashCode() : 0)) * 31) + (((Yj) this.a).b() != null ? ((Yj) this.a).b().hashCode() : 0)) * 31) + (((Yj) this.a).m() != null ? ((Yj) this.a).m().hashCode() : 0)) * 31)) * 31) + (((Yj) this.a).o() != null ? ((Yj) this.a).o().hashCode() : 0);
    }
}
