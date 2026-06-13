package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c00 implements kk2<Character> {

    public static abstract class a extends c00 {
        @Override // defpackage.kk2
        @Deprecated
        public final boolean apply(Character ch) {
            return b(ch.charValue());
        }
    }

    public static final class b extends a {
        public final char a;

        public b(char c) {
            this.a = c;
        }

        @Override // defpackage.c00
        public final boolean b(char c) {
            return c == this.a;
        }

        public final String toString() {
            char c = this.a;
            char[] cArr = {'\\', 'u', 0, 0, 0, 0};
            for (int i = 0; i < 4; i++) {
                cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
                c = (char) (c >> 4);
            }
            String strCopyValueOf = String.copyValueOf(cArr);
            return wc0.d(ze.b(strCopyValueOf, 18), "CharMatcher.is('", strCopyValueOf, "')");
        }
    }

    public static abstract class c extends a {
        public final String a = "CharMatcher.none()";

        public final String toString() {
            return this.a;
        }
    }

    public static final class d extends c {
        public static final d b = new d();

        @Override // defpackage.c00
        public final int a(CharSequence charSequence, int i) {
            fp0.k(i, charSequence.length());
            return -1;
        }

        @Override // defpackage.c00
        public final boolean b(char c) {
            return false;
        }
    }

    public int a(CharSequence charSequence, int i) {
        int length = charSequence.length();
        fp0.k(i, length);
        while (i < length) {
            if (b(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public abstract boolean b(char c2);
}
