package defpackage;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class uf3 {
    public StringBuilder b = new StringBuilder();
    public List<a> a = new ArrayList();

    public class a {
        public final String a;
        public final int b;
        public final int c;
        public final int d;
        public final boolean e;

        public a(String str, int i, int i2, int i3, boolean z) {
            this.a = str;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = z;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<uf3$a>] */
    public final uf3 a(String str, int i, int i2) {
        this.a.add(new a(str, this.b.length(), i, i2, true));
        this.b.append(str);
        return this;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<uf3$a>] */
    public final uf3 b(String str, int i, int i2) {
        this.a.add(new a(str, this.b.length(), i, i2, false));
        this.b.append(str);
        return this;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList, java.util.List<uf3$a>] */
    public final SpannableStringBuilder c() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.b.toString());
        for (a aVar : this.a) {
            aVar.getClass();
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(aVar.c);
            AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(aVar.d);
            int i = aVar.b;
            spannableStringBuilder.setSpan(foregroundColorSpan, i, aVar.a.length() + i, 17);
            int i2 = aVar.b;
            spannableStringBuilder.setSpan(absoluteSizeSpan, i2, aVar.a.length() + i2, 17);
            if (aVar.e) {
                StrikethroughSpan strikethroughSpan = new StrikethroughSpan();
                int i3 = aVar.b;
                spannableStringBuilder.setSpan(strikethroughSpan, i3, aVar.a.length() + i3, 17);
            }
        }
        return spannableStringBuilder;
    }

    public final String toString() {
        return this.b.toString();
    }
}
