package defpackage;

import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.AlignmentSpan;
import ir.taaghche.native_libs.epub_engine.Epub;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class ae2 {
    public static Pattern g = Pattern.compile("([^\\p{L}]*)[\\p{Latin}](.*)((?!\\p{N})(\\p{Arabic}))(.*)");
    public static Pattern h = Pattern.compile("([^\\p{L}]*)[\\p{Arabic}](.*)((?!\\p{N})(\\p{Latin}))(.*)");
    public static Pattern i = Pattern.compile("([^\\p{L}]*)");
    public dm a;
    public TextPaint b;
    public ea0 c;
    public ib3 d;
    public d91 e;
    public da f;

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

    public ae2(Epub epub, TextPaint textPaint, ea0 ea0Var) {
        this.b = textPaint;
        this.c = ea0Var;
        ib3 ib3Var = new ib3(epub);
        this.d = ib3Var;
        this.e = new d91(epub);
        this.f = new da();
        this.a = new dm(ib3Var, textPaint, ea0Var);
    }

    public final void a(SpannableStringBuilder spannableStringBuilder, Layout.Alignment alignment) {
        spannableStringBuilder.setSpan(new a(alignment), 0, spannableStringBuilder.length(), 33);
    }

    public final yd2 b(ak2 ak2Var) {
        return c(ak2Var, this.a.c(ak2Var.a, ak2Var.b), false);
    }

    public final yd2 c(ak2 ak2Var, cm cmVar, boolean z) {
        int length;
        boolean z2;
        boolean z3;
        int length2;
        int i2;
        ak2 ak2Var2 = ak2Var;
        cm cmVarE = cmVar;
        int i3 = 0;
        if (!z && ak2Var2.c >= cmVarE.d.length() && !this.a.g(cmVarE)) {
            if (this.a.h(cmVarE)) {
                dm dmVar = this.a;
                int i4 = ak2Var2.a + 1;
                qi qiVar = dmVar.a;
                String strD = dmVar.d(i4);
                cmVarE = dmVar.a(qiVar.f(strD, i4, ((Epub) qiVar.b).d(strD).a()));
                ak2Var2 = new ak2(ak2Var2.a + 1, cmVarE.a, 0);
            } else {
                cm cmVarE2 = this.a.e(cmVarE);
                cmVarE = cmVarE2;
                ak2Var2 = new ak2(cmVarE2.b.e, cmVarE2.a, 0);
            }
        }
        if (cmVarE.a()) {
            ak2Var2.c = 0;
        }
        yd2 yd2Var = new yd2(ak2Var2.a);
        StaticLayout staticLayout = cmVarE.c;
        int lineForOffset = staticLayout.getLineForOffset(ak2Var2.c);
        int lineTop = staticLayout.getLineTop(lineForOffset);
        int lineStart = staticLayout.getLineStart(lineForOffset);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i5 = this.c.s;
        int i6 = lineStart;
        boolean z4 = false;
        int i7 = 0;
        boolean z5 = false;
        while (true) {
            StaticLayout staticLayout2 = cmVarE.c;
            int height = staticLayout2.getHeight();
            if (cmVarE.a()) {
                height = staticLayout2.getLineBottom(i3);
            }
            if (z4 && Build.VERSION.SDK_INT >= 21) {
                i7 += this.c.e;
            }
            int i8 = height - lineTop;
            int i9 = i5 - i7;
            if (i8 > i9) {
                if (!cmVarE.a()) {
                    int i10 = lineTop + i9 + this.c.e;
                    if (i10 > height && Build.VERSION.SDK_INT >= 21) {
                        i10 = height - 1;
                    }
                    int lineForVertical = staticLayout2.getLineForVertical(i10) - 1;
                    if (i10 >= staticLayout2.getHeight()) {
                        lineForVertical++;
                    }
                    length = lineForVertical < 0 ? 0 : staticLayout2.getLineEnd(lineForVertical);
                } else if (i8 - (this.c.e / 2) > i9) {
                    i8 = i9;
                    length = 0;
                } else {
                    length = cmVarE.d.length();
                }
                i8 = i9;
            } else {
                length = cmVarE.d.length();
            }
            if (i6 != length) {
                if (z5) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                CharSequence charSequenceD = d(cmVarE, i6, length);
                length2 = (charSequenceD.length() - (length - i6)) + i2;
                spannableStringBuilder.append(charSequenceD);
                z2 = true;
                z3 = !cmVarE.a();
            } else {
                z2 = true;
                z3 = false;
                length2 = 0;
            }
            boolean zA = cmVarE.a() ^ z2;
            i7 += i8;
            yd2Var.e.add(cmVarE);
            yd2Var.f.add(Integer.valueOf(length2));
            cmVarE = this.a.e(cmVarE);
            if (i7 >= i5 || cmVarE == null) {
                break;
            }
            z4 = z3;
            z5 = zA;
            i3 = 0;
            lineTop = 0;
            i6 = 0;
        }
        if (yd2Var.b() == 1 && length == 0) {
            if (yd2Var.f().a()) {
                length = yd2Var.f().d.length();
                spannableStringBuilder.append((CharSequence) yd2Var.f().d);
            } else {
                length = yd2Var.f().c.getLineEnd(0);
                spannableStringBuilder.append(yd2Var.f().d.subSequence(0, length));
            }
        }
        yd2Var.a = spannableStringBuilder;
        ak2 ak2Var3 = yd2Var.b;
        ak2Var3.b = ak2Var2.b;
        ak2Var3.c = lineStart;
        yd2Var.c.b = yd2Var.c().a;
        yd2Var.c.c = length;
        yd2Var.d = i7;
        return yd2Var;
    }

    public final CharSequence d(cm cmVar, int i2, int i3) {
        CharSequence charSequenceSubSequence = cmVar.d.subSequence(i2, i3);
        if (cmVar.a()) {
            return charSequenceSubSequence;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceSubSequence);
        if (this.c.b) {
            if (g.matcher(charSequenceSubSequence.toString()).matches()) {
                spannableStringBuilder.insert(0, "\u202b");
                h(spannableStringBuilder);
            } else if (i.matcher(charSequenceSubSequence.toString()).matches()) {
                h(spannableStringBuilder);
            }
        } else if (h.matcher(charSequenceSubSequence.toString()).matches()) {
            spannableStringBuilder.insert(0, "\u202a");
            h(spannableStringBuilder);
        } else if (i.matcher(charSequenceSubSequence.toString()).matches()) {
            h(spannableStringBuilder);
        }
        return spannableStringBuilder;
    }

    public final boolean e(yd2 yd2Var) {
        return yd2Var.c.c == yd2Var.c().d.length() && this.a.h(yd2Var.c());
    }

    public final boolean f(yd2 yd2Var) {
        if (!e(yd2Var)) {
            return true;
        }
        if (yd2Var.b() == 1 && yd2Var.a(0).a()) {
            return false;
        }
        if (yd2Var.b() <= 2 || !yd2Var.c().a()) {
            return (yd2Var.b() == 2 && yd2Var.c().a() && yd2Var.b.c < yd2Var.f().d.length()) || yd2Var.d > this.c.s / 2;
        }
        return true;
    }

    public final boolean g(yd2 yd2Var) {
        return yd2Var.b.c == 0 && this.a.i(yd2Var.f());
    }

    public final void h(SpannableStringBuilder spannableStringBuilder) {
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
