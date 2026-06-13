package carbon.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.TextView;
import androidx.annotation.NonNull;
import carbon.widget.AutoCompleteEditText;
import defpackage.eg;
import defpackage.i6;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AutoCompleteEditText extends EditText {
    public c A0;
    public String B0;
    public eg C0;
    public a D0;
    public List<b> E0;
    public boolean y0;
    public int z0;

    @SuppressLint({"ParcelCreator"})
    public static class HintSpan extends ForegroundColorSpan {
        public HintSpan(int i) {
            super(i);
        }
    }

    public interface a<Type> {
        String[] a(int i);

        Type getItem(int i);

        int getItemCount();
    }

    public static class b implements Comparable<b>, Serializable {
        public int a;
        public Spannable b;
        public Object c;

        public b(int i, Spannable spannable, Object obj) {
            this.a = i;
            this.b = spannable;
            this.c = obj;
        }

        @Override // java.lang.Comparable
        public final int compareTo(@NonNull b bVar) {
            b bVar2 = bVar;
            int i = this.a;
            int i2 = bVar2.a;
            return i != i2 ? i - i2 : (i != 1 || this.b.length() == bVar2.b.length()) ? this.b.toString().compareTo(bVar2.b.toString()) : this.b.length() - bVar2.b.length();
        }

        public final boolean equals(Object obj) {
            return this.b.equals(((b) obj).b);
        }
    }

    public interface c {
    }

    public static class d {
        public String a;
        public String b;

        public final int a() {
            return this.b.length() + this.a.length();
        }

        public final String toString() {
            return this.a + this.b;
        }
    }

    public AutoCompleteEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.y0 = false;
        this.B0 = "";
        this.E0 = new ArrayList();
        eg egVar = new eg(this);
        this.C0 = egVar;
        addTextChangedListener(egVar);
        setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: dg
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                AutoCompleteEditText.q(this.a, i);
                return false;
            }
        });
    }

    private d getCurrentWord() {
        if (getSelectionStart() != getSelectionEnd()) {
            return null;
        }
        int selectionStart = getSelectionStart();
        Editable text = getText();
        d dVar = new d();
        int i = selectionStart - 1;
        while (i >= 0 && Character.isLetterOrDigit(text.charAt(i))) {
            i--;
        }
        dVar.a = text.subSequence(i + 1, selectionStart).toString();
        int i2 = selectionStart;
        while (i2 < length() && Character.isLetterOrDigit(text.charAt(i2))) {
            i2++;
        }
        HintSpan[] hintSpanArr = (HintSpan[]) text.getSpans(0, length(), HintSpan.class);
        if (hintSpanArr.length > 0) {
            selectionStart = text.getSpanStart(hintSpanArr[0]);
        }
        dVar.b = text.subSequence(selectionStart, i2).toString();
        if (dVar.a() != 0) {
            return dVar;
        }
        text.delete(getSelectionStart(), i2);
        return null;
    }

    public static /* synthetic */ void q(AutoCompleteEditText autoCompleteEditText, int i) {
        autoCompleteEditText.getClass();
        if (i == 6) {
            autoCompleteEditText.y0 = true;
            Editable text = autoCompleteEditText.getText();
            HintSpan[] hintSpanArr = (HintSpan[]) text.getSpans(0, autoCompleteEditText.length(), HintSpan.class);
            if (hintSpanArr.length > 1) {
                throw new IllegalStateException("more than one HintSpan");
            }
            int selectionStart = autoCompleteEditText.getSelectionStart();
            int length = hintSpanArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                HintSpan hintSpan = hintSpanArr[i2];
                if (selectionStart == text.getSpanStart(hintSpan)) {
                    text.removeSpan(hintSpan);
                    break;
                }
                i2++;
            }
            autoCompleteEditText.setSelection(selectionStart);
            super.setImeOptions(autoCompleteEditText.z0);
            autoCompleteEditText.y0 = false;
        }
    }

    public List<b> getFilteredItems() {
        return this.E0;
    }

    @Override // android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        if (this.y0) {
            return;
        }
        if (i == i2) {
            Editable text = getText();
            HintSpan[] hintSpanArr = (HintSpan[]) text.getSpans(0, length(), HintSpan.class);
            if (hintSpanArr.length > 1) {
                throw new IllegalStateException("more than one HintSpan");
            }
            this.y0 = true;
            if (hintSpanArr.length == 1) {
                HintSpan hintSpan = hintSpanArr[0];
                if (i >= text.getSpanStart(hintSpan) && i < text.getSpanEnd(hintSpan)) {
                    setSelection(text.getSpanStart(hintSpan));
                } else if (i == text.getSpanEnd(hintSpan)) {
                    text.removeSpan(hintSpan);
                    super.setImeOptions(this.z0);
                }
            }
        }
        r();
        this.y0 = false;
        super.onSelectionChanged(i, i2);
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.ArrayList, java.util.List<carbon.widget.AutoCompleteEditText$b>] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList, java.util.List<carbon.widget.AutoCompleteEditText$b>] */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.util.ArrayList, java.util.List<carbon.widget.AutoCompleteEditText$b>] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList, java.util.List<carbon.widget.AutoCompleteEditText$b>] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList, java.util.List<carbon.widget.AutoCompleteEditText$b>] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.ArrayList, java.util.List<carbon.widget.AutoCompleteEditText$b>] */
    public final void r() {
        if (this.D0 == null) {
            return;
        }
        Editable text = getText();
        if (this.y0) {
            return;
        }
        int i = 0;
        HintSpan[] hintSpanArr = (HintSpan[]) text.getSpans(0, length(), HintSpan.class);
        if (hintSpanArr.length > 1) {
            throw new IllegalStateException("more than one HintSpan");
        }
        int selectionStart = getSelectionStart();
        if (selectionStart != getSelectionEnd()) {
            return;
        }
        for (HintSpan hintSpan : hintSpanArr) {
            text.delete(text.getSpanStart(hintSpan), text.getSpanEnd(hintSpan));
        }
        d currentWord = getCurrentWord();
        if (currentWord == null || currentWord.a() == 0) {
            s(null);
            return;
        }
        this.y0 = true;
        this.E0.clear();
        if (currentWord.a() != 0) {
            String lowerCase = currentWord.a.toLowerCase();
            int i2 = 0;
            while (i2 < this.D0.getItemCount()) {
                String[] strArrA = this.D0.a(i2);
                int i3 = 0;
                while (true) {
                    if (i3 >= strArrA.length) {
                        break;
                    }
                    String str = strArrA[i3];
                    if (str.length() != currentWord.a()) {
                        String lowerCase2 = str.toLowerCase();
                        if (lowerCase2.indexOf(lowerCase) != 0 || currentWord.b.length() != 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(lowerCase2);
                            String lowerCase3 = currentWord.toString().toLowerCase();
                            int i4 = 0;
                            int i5 = 0;
                            while (i5 < lowerCase2.length() && i4 < lowerCase3.length()) {
                                if (lowerCase2.charAt(i5) == lowerCase3.charAt(i4)) {
                                    i4++;
                                } else {
                                    spannableStringBuilder.setSpan(new HintSpan(getCurrentHintTextColor()), i5, i5 + 1, 33);
                                }
                                i5++;
                            }
                            spannableStringBuilder.setSpan(new HintSpan(getCurrentHintTextColor()), i5, lowerCase2.length(), 33);
                            if (i4 != lowerCase3.length()) {
                                spannableStringBuilder = null;
                            }
                            if (spannableStringBuilder != null) {
                                this.E0.add(new b(1, spannableStringBuilder, this.D0.getItem(i2)));
                                break;
                            }
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(lowerCase2);
                            spannableStringBuilder2.setSpan(new HintSpan(getCurrentHintTextColor()), lowerCase.length(), lowerCase2.length(), 33);
                            this.E0.add(new b(i, spannableStringBuilder2, this.D0.getItem(i2)));
                            break;
                        }
                    }
                    i3++;
                    i = 0;
                }
                i2++;
                i = 0;
            }
            Collections.sort(this.E0);
        }
        s(this.E0);
        if (this.E0.size() != 0 && ((b) this.E0.get(0)).a == 0) {
            String strSubstring = ((b) this.E0.get(0)).b.toString().substring(currentWord.a.length());
            text.insert(selectionStart, strSubstring);
            HintSpan hintSpan2 = new HintSpan(getCurrentHintTextColor());
            setSelection(selectionStart);
            text.setSpan(hintSpan2, selectionStart, strSubstring.length() + selectionStart, 33);
            super.setImeOptions(6);
        }
        this.y0 = false;
    }

    public final void s(List<b> list) {
        c cVar = this.A0;
        if (cVar != null) {
            carbon.widget.a aVar = (carbon.widget.a) ((i6) cVar).a;
            if (list == null) {
                aVar.W.c(new ArrayList());
            } else {
                aVar.W.c(new ArrayList(list));
            }
        }
    }

    public void setDataProvider(a aVar) {
        this.D0 = aVar;
    }

    @Override // android.widget.TextView
    public void setImeOptions(int i) {
        super.setImeOptions(i);
        this.z0 = i;
    }

    public void setOnFilterListener(c cVar) {
        this.A0 = cVar;
    }

    @Override // carbon.widget.EditText, android.widget.EditText, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.B0 = getText().toString();
        super.setText(charSequence, bufferType);
    }

    public final void t(String str) {
        int selectionStart = getSelectionStart();
        if (selectionStart != getSelectionEnd()) {
            return;
        }
        Editable text = getText();
        if (((HintSpan[]) text.getSpans(0, length(), HintSpan.class)).length > 1) {
            throw new IllegalStateException("more than one HintSpan");
        }
        d currentWord = getCurrentWord();
        if (currentWord == null) {
            throw new IllegalStateException("no word to complete");
        }
        this.y0 = true;
        text.delete(selectionStart, currentWord.b.length() + selectionStart);
        text.delete(selectionStart - currentWord.a.length(), selectionStart);
        text.insert(selectionStart - currentWord.a.length(), str);
        setSelection(str.length() + (selectionStart - currentWord.a.length()));
        s(null);
        super.setImeOptions(this.z0);
        this.y0 = false;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        try {
            return super.getText();
        } catch (ClassCastException unused) {
            return new SpannableStringBuilder("");
        }
    }

    public AutoCompleteEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.y0 = false;
        this.B0 = "";
        this.E0 = new ArrayList();
        eg egVar = new eg(this);
        this.C0 = egVar;
        addTextChangedListener(egVar);
        setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: dg
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                AutoCompleteEditText.q(this.a, i2);
                return false;
            }
        });
    }
}
