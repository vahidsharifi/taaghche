package defpackage;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class c42 {

    public static final class a {
        public final String a;
        public final b b;
        public b c;

        /* JADX INFO: renamed from: c42$a$a, reason: collision with other inner class name */
        public static final class C0055a extends b {
        }

        public static class b {
            public String a;
            public Object b;
            public b c;
        }

        public a(String str) {
            b bVar = new b();
            this.b = bVar;
            this.c = bVar;
            this.a = str;
        }

        @CanIgnoreReturnValue
        public final a a(String str, int i) {
            String strValueOf = String.valueOf(i);
            C0055a c0055a = new C0055a();
            this.c.c = c0055a;
            this.c = c0055a;
            c0055a.b = strValueOf;
            c0055a.a = str;
            return this;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.a);
            sb.append('{');
            b bVar = this.b.c;
            String str = "";
            while (bVar != null) {
                Object obj = bVar.b;
                boolean z = bVar instanceof C0055a;
                sb.append(str);
                String str2 = bVar.a;
                if (str2 != null) {
                    sb.append(str2);
                    sb.append('=');
                }
                if (obj == null || !obj.getClass().isArray()) {
                    sb.append(obj);
                } else {
                    String strDeepToString = Arrays.deepToString(new Object[]{obj});
                    sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                }
                bVar = bVar.c;
                str = ", ";
            }
            sb.append('}');
            return sb.toString();
        }
    }

    public static <T> T a(T t, T t2) {
        if (t != null) {
            return t;
        }
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException("Both parameters are null");
    }
}
