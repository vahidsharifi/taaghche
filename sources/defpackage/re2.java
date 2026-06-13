package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.AlignmentSpan;
import defpackage.fr0;
import ir.taaghche.native_libs.epub_engine.Epub;
import java.util.Comparator;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class re2 {
    public static Pattern g = Pattern.compile("([^\\p{L}]*)[\\p{Latin}](.*)((?!\\p{N})(\\p{Arabic}))(.*)");
    public static Pattern h = Pattern.compile("([^\\p{L}]*)[\\p{Arabic}](.*)((?!\\p{N})(\\p{Latin}))(.*)");
    public static Pattern i = Pattern.compile("([^\\p{L}]*)");
    public ea0 a;
    public ib3 b;
    public d91 c;
    public c91 d;
    public dm e;
    public Epub f;

    public class a implements AlignmentSpan {
        public final /* synthetic */ Layout.Alignment a;

        public a(Layout.Alignment alignment) {
            this.a = alignment;
        }

        @Override // android.text.style.AlignmentSpan
        public final Layout.Alignment getAlignment() {
            return this.a;
        }
    }

    public class b implements Comparator<fr0.a> {
        @Override // java.util.Comparator
        public final int compare(fr0.a aVar, fr0.a aVar2) {
            fr0.a aVar3 = aVar;
            fr0.a aVar4 = aVar2;
            int i = aVar3.b;
            int i2 = aVar4.b;
            return i == i2 ? (int) (aVar3.c - aVar4.c) : i - i2;
        }
    }

    public re2(Epub epub, TextPaint textPaint, ea0 ea0Var) {
        this.f = epub;
        this.a = ea0Var;
        this.b = new ib3(epub);
        this.c = new d91(epub);
        this.d = new c91(ea0Var);
        dm dmVar = new dm(this.c, textPaint, ea0Var);
        this.e = dmVar;
        dmVar.c = this.d;
    }

    public final void a(SpannableStringBuilder spannableStringBuilder, Layout.Alignment alignment) {
        spannableStringBuilder.setSpan(new a(alignment), 0, spannableStringBuilder.length(), 33);
    }

    public final yd2 b(cm cmVar, int i2) {
        yd2 yd2Var = new yd2(cmVar.b.e, cmVar.a, i2);
        CharSequence charSequenceSubSequence = cmVar.d.subSequence(cmVar.c.getLineStart(cmVar.c.getLineForOffset(i2)), cmVar.c.getLineEnd(Math.min((r6 + 2) - 1, r2.getLineCount() - 1)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceSubSequence);
        if (this.a.b) {
            if (g.matcher(charSequenceSubSequence.toString()).matches()) {
                spannableStringBuilder.insert(0, "\u202b");
                c(spannableStringBuilder);
            } else if (i.matcher(charSequenceSubSequence.toString()).matches()) {
                c(spannableStringBuilder);
            }
        } else if (h.matcher(charSequenceSubSequence.toString()).matches()) {
            spannableStringBuilder.insert(0, "\u202a");
            c(spannableStringBuilder);
        } else if (i.matcher(charSequenceSubSequence.toString()).matches()) {
            c(spannableStringBuilder);
        }
        yd2Var.a = spannableStringBuilder;
        return yd2Var;
    }

    public final void c(SpannableStringBuilder spannableStringBuilder) {
        AlignmentSpan[] alignmentSpanArr = (AlignmentSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), AlignmentSpan.class);
        if (alignmentSpanArr.length <= 0 || alignmentSpanArr[0].getAlignment() != Layout.Alignment.ALIGN_CENTER) {
            for (AlignmentSpan alignmentSpan : alignmentSpanArr) {
                spannableStringBuilder.removeSpan(alignmentSpan);
            }
            if (alignmentSpanArr.length <= 0) {
                a(spannableStringBuilder, Layout.Alignment.ALIGN_OPPOSITE);
                return;
            }
            Layout.Alignment alignment = alignmentSpanArr[0].getAlignment();
            if (alignment == Layout.Alignment.ALIGN_NORMAL) {
                a(spannableStringBuilder, Layout.Alignment.ALIGN_OPPOSITE);
            } else if (alignment == Layout.Alignment.ALIGN_OPPOSITE) {
                a(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL);
            }
        }
    }
}
