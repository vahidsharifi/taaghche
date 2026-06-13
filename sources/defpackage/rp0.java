package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class rp0 extends TextView {
    public CharSequence a;
    public CharSequence b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public static final class a<T extends Comparable<? super T>> {
        public final T a;
        public final T b;

        public a(T t, T t2) {
            this.a = t;
            this.b = t2;
            if (t.compareTo(t2) > 0) {
                throw new IllegalArgumentException("lower must be less than or equal to upper");
            }
        }
    }

    public rp0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t81.c);
        this.c = typedArrayObtainStyledAttributes.getInt(0, 0);
        CharSequence text = typedArrayObtainStyledAttributes.getText(1);
        this.a = text;
        if (text == null) {
            this.a = "...";
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.ArrayList] */
    public final void a(Layout layout) {
        ?? arrayList;
        int length;
        CharSequence charSequence = this.b;
        CharSequence charSequenceSubSequence = charSequence.subSequence(charSequence.length() - this.c, charSequence.length());
        int width = (layout.getWidth() - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int lineCount = 0;
        while (true) {
            if (lineCount >= layout.getLineCount()) {
                lineCount = layout.getLineCount();
                break;
            } else if (measuredHeight < layout.getLineBottom(lineCount)) {
                break;
            } else {
                lineCount++;
            }
        }
        int iMax = Math.max(1, lineCount) - 1;
        int lineWidth = (int) layout.getLineWidth(iMax);
        int lineEnd = layout.getLineEnd(iMax);
        int desiredWidth = ((int) (Layout.getDesiredWidth(charSequenceSubSequence, getPaint()) + Layout.getDesiredWidth(this.a, getPaint()))) + 1;
        this.f = false;
        int i = lineWidth + desiredWidth;
        if (i > width) {
            int i2 = i - width;
            CharSequence charSequenceSubSequence2 = charSequence.subSequence(0, lineEnd);
            if (TextUtils.isEmpty(charSequenceSubSequence2)) {
                length = 0;
            } else {
                SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(charSequenceSubSequence2);
                CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannableStringBuilderValueOf.getSpans(0, spannableStringBuilderValueOf.length(), CharacterStyle.class);
                if (characterStyleArr == null || characterStyleArr.length == 0) {
                    arrayList = Collections.EMPTY_LIST;
                } else {
                    arrayList = new ArrayList();
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        arrayList.add(new a(Integer.valueOf(spannableStringBuilderValueOf.getSpanStart(characterStyle)), Integer.valueOf(spannableStringBuilderValueOf.getSpanEnd(characterStyle))));
                    }
                }
                String string = charSequenceSubSequence2.toString();
                charSequenceSubSequence2.length();
                int iCodePointCount = string.codePointCount(0, charSequenceSubSequence2.length());
                int desiredWidth2 = 0;
                while (iCodePointCount > 0 && i2 > desiredWidth2) {
                    iCodePointCount--;
                    int iOffsetByCodePoints = string.offsetByCodePoints(0, iCodePointCount);
                    if (arrayList == 0 || arrayList.isEmpty()) {
                        aVar = null;
                    } else {
                        for (a aVar : arrayList) {
                            Integer numValueOf = Integer.valueOf(iOffsetByCodePoints);
                            if ((numValueOf.compareTo(aVar.a) >= 0) && (numValueOf.compareTo(aVar.b) < 0)) {
                                break;
                            }
                        }
                        aVar = null;
                    }
                    if (aVar != null) {
                        iOffsetByCodePoints = ((Integer) aVar.a).intValue();
                        iCodePointCount = string.codePointCount(0, iOffsetByCodePoints);
                    }
                    desiredWidth2 = (int) Layout.getDesiredWidth(charSequenceSubSequence2.subSequence(iOffsetByCodePoints, charSequenceSubSequence2.length()), getPaint());
                }
                length = charSequenceSubSequence2.length() - string.offsetByCodePoints(0, iCodePointCount);
            }
            setText(charSequence.subSequence(0, lineEnd - length));
            append(this.a);
            append(charSequenceSubSequence);
        } else {
            setText(charSequence.subSequence(0, lineEnd));
            append(this.a);
            append(charSequenceSubSequence);
        }
        this.f = true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        setText(this.b);
        super.onMeasure(i, i2);
        try {
            boolean z = true;
            this.e = View.MeasureSpec.getMode(i) == 1073741824;
            Layout layout = getLayout();
            if (layout != null) {
                int lineCount = layout.getLineCount();
                int i3 = this.d;
                if (!(lineCount > i3 && i3 > 0)) {
                    if (layout.getHeight() <= (getMeasuredHeight() - getPaddingBottom()) - getPaddingTop()) {
                        z = false;
                    }
                    if (!z) {
                        return;
                    }
                }
                a(layout);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (this.d != i) {
            super.setMaxLines(i);
            this.d = i;
        }
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (this.f) {
            this.b = charSequence;
        }
        super.setText(charSequence, bufferType);
        if (this.e) {
            requestLayout();
        }
    }
}
