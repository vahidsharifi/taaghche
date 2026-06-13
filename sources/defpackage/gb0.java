package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class gb0 {

    public static class a implements e {
        public final b a;
        public final b b;
        public final b c;

        public a(b bVar, b bVar2, b bVar3) {
            this.a = bVar;
            this.b = bVar2;
            this.c = bVar3;
        }

        @Override // gb0.e
        public final b a() {
            return this.a;
        }

        @Override // gb0.e
        public final b b() {
            return this.b;
        }

        @Override // gb0.e
        public final b c() {
            return this.c;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            b bVar = this.a;
            b bVar2 = aVar.a;
            if (bVar == bVar2 || (bVar != null && bVar.equals(bVar2))) {
                b bVar3 = this.b;
                b bVar4 = aVar.b;
                if (bVar3 == bVar4 || (bVar3 != null && bVar3.equals(bVar4))) {
                    b bVar5 = this.c;
                    b bVar6 = aVar.c;
                    if (bVar5 == bVar6 || (bVar5 != null && bVar5.equals(bVar6))) {
                        return true;
                    }
                }
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.a, this.b, this.c});
        }

        public final String toString() {
            return String.format("%,d files, %,d directories, %,d bytes", Long.valueOf(this.c.get()), Long.valueOf(this.b.get()), Long.valueOf(this.a.get()));
        }
    }

    public interface b {
        void a();

        void add(long j);

        long get();
    }

    public static class c implements b {
        public long a;

        @Override // gb0.b
        public final void a() {
            this.a++;
        }

        @Override // gb0.b
        public final void add(long j) {
            this.a += j;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.a == ((b) obj).get();
        }

        @Override // gb0.b
        public final long get() {
            return this.a;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
        }

        public final String toString() {
            return Long.toString(this.a);
        }
    }

    public static class d extends a {
        public d() {
            super(gb0.a(), gb0.a(), gb0.a());
        }
    }

    public interface e {
        b a();

        b b();

        b c();
    }

    public static b a() {
        return new c();
    }
}
