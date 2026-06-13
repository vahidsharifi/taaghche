package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class iy3 {
    public static final Pattern c = Pattern.compile("P(\\d+)(\\S+)");
    public final int a;

    @NonNull
    public final int b;

    public iy3(int i, @NonNull int i2) {
        this.a = i;
        this.b = i2;
    }

    @Nullable
    public static iy3 a(@NonNull String str) {
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        int i = 1;
        String strGroup = matcher.group(1);
        String strGroup2 = matcher.group(2);
        if (strGroup == null || strGroup2 == null) {
            return null;
        }
        try {
            int i2 = Integer.parseInt(strGroup);
            char cCharAt = strGroup2.charAt(0);
            if (cCharAt == 'D') {
                i = 2;
            } else if (cCharAt == 'M') {
                i = 4;
            } else if (cCharAt == 'W') {
                i = 3;
            } else if (cCharAt == 'Y') {
                i = 5;
            }
            return new iy3(i2, i);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || iy3.class != obj.getClass()) {
            return false;
        }
        iy3 iy3Var = (iy3) obj;
        return this.a == iy3Var.a && this.b == iy3Var.b;
    }

    public final int hashCode() {
        return t6.b(this.b) + ((this.a + 0) * 31);
    }

    @NonNull
    public final String toString() {
        StringBuilder sbA = p12.a("Period{number=");
        sbA.append(this.a);
        sbA.append("timeUnit=");
        sbA.append(jt0.d(this.b));
        sbA.append("}");
        return sbA.toString();
    }
}
