package defpackage;

import ir.taaghche.player.service.AudioPlayerService;

/* JADX INFO: loaded from: classes3.dex */
public final class fi2 extends sj2 {
    public final a b;

    public static abstract class a {

        /* JADX INFO: renamed from: fi2$a$a, reason: collision with other inner class name */
        public static final class C0134a extends a {
            public final int a;

            public C0134a(int i) {
                this.a = i;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0134a) && this.a == ((C0134a) obj).a;
            }

            public final int hashCode() {
                return this.a;
            }

            public final String toString() {
                return ui1.a(p12.a("ConnectionError(errorCode="), this.a, ')');
            }
        }

        public static final class b extends a {
            public final int a;

            public b(int i) {
                this.a = i;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && this.a == ((b) obj).a;
            }

            public final int hashCode() {
                return this.a;
            }

            public final String toString() {
                return ui1.a(p12.a("InternalError(errorCode="), this.a, ')');
            }
        }

        public static final class c extends a {
            public static final c a = new c();
        }

        public static final class d extends a {
            public static final d a = new d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi2(AudioPlayerService audioPlayerService, a aVar) {
        super(audioPlayerService);
        kb.f(audioPlayerService, "audioPlayer");
        this.b = aVar;
    }

    @Override // defpackage.sj2
    public final void a() {
    }

    @Override // defpackage.sj2
    public final void c() {
    }

    @Override // defpackage.sj2
    public final void e() {
        f();
    }

    @Override // defpackage.sj2
    public final void h(long j) {
    }

    @Override // defpackage.sj2
    public final void l() {
    }

    @Override // defpackage.sj2
    public final void m() {
    }

    @Override // defpackage.sj2
    public final boolean n() {
        return false;
    }

    @Override // defpackage.sj2
    public final void p() {
        q();
    }

    public final String toString() {
        return fi2.class.getSimpleName();
    }
}
