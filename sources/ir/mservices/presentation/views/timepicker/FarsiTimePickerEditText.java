package ir.mservices.presentation.views.timepicker;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.appcompat.widget.AppCompatEditText;
import defpackage.kb;
import defpackage.zs2;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class FarsiTimePickerEditText extends AppCompatEditText {
    public boolean a;
    public b b;

    public interface a {
        boolean a(int i);
    }

    public static final class b implements TextWatcher {
        public final /* synthetic */ zs2<String> b;
        public final /* synthetic */ a c;

        public b(zs2<String> zs2Var, a aVar) {
            this.b = zs2Var;
            this.c = aVar;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
        @Override // android.text.TextWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onTextChanged(java.lang.CharSequence r3, int r4, int r5, int r6) {
            /*
                r2 = this;
                ir.mservices.presentation.views.timepicker.FarsiTimePickerEditText r4 = ir.mservices.presentation.views.timepicker.FarsiTimePickerEditText.this
                android.text.Editable r4 = r4.getText()
                r5 = 1
                r6 = 0
                if (r4 == 0) goto L1e
                ir.mservices.presentation.views.timepicker.FarsiTimePickerEditText r0 = ir.mservices.presentation.views.timepicker.FarsiTimePickerEditText.this
                int r1 = r4.length()
                if (r1 <= 0) goto L14
                r1 = 1
                goto L15
            L14:
                r1 = 0
            L15:
                if (r1 == 0) goto L1e
                int r4 = r4.length()
                r0.setSelection(r4)
            L1e:
                ir.mservices.presentation.views.timepicker.FarsiTimePickerEditText r4 = ir.mservices.presentation.views.timepicker.FarsiTimePickerEditText.this
                boolean r0 = r4.a
                if (r0 == 0) goto L27
                r4.a = r6
                return
            L27:
                r4.a = r5
                zs2<java.lang.String> r4 = r2.b
                if (r3 == 0) goto L39
                int r0 = r3.length()
                if (r0 <= 0) goto L35
                r0 = 1
                goto L36
            L35:
                r0 = 0
            L36:
                if (r0 != r5) goto L39
                goto L3a
            L39:
                r5 = 0
            L3a:
                if (r5 == 0) goto L65
                java.lang.String r3 = r3.toString()
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                ir.mservices.presentation.views.timepicker.FarsiTimePickerEditText$a r5 = r2.c
                java.lang.String r6 = "input"
                defpackage.kb.e(r3, r6)
                int r6 = r3.intValue()
                boolean r5 = r5.a(r6)
                if (r5 == 0) goto L5e
                int r3 = r3.intValue()
                java.lang.String r3 = defpackage.zp3.d(r3)
                goto L69
            L5e:
                zs2<java.lang.String> r3 = r2.b
                T r3 = r3.a
                java.lang.String r3 = (java.lang.String) r3
                goto L69
            L65:
                java.lang.String r3 = defpackage.zp3.d(r6)
            L69:
                r4.a = r3
                ir.mservices.presentation.views.timepicker.FarsiTimePickerEditText r3 = ir.mservices.presentation.views.timepicker.FarsiTimePickerEditText.this
                zs2<java.lang.String> r4 = r2.b
                T r4 = r4.a
                java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                r3.setText(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ir.mservices.presentation.views.timepicker.FarsiTimePickerEditText.b.onTextChanged(java.lang.CharSequence, int, int, int):void");
        }
    }

    public FarsiTimePickerEditText(Context context, AttributeSet attributeSet) {
        kb.f(context, "context");
        kb.f(attributeSet, "attrs");
        new LinkedHashMap();
        super(context, attributeSet);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
    public final void a(a aVar) {
        zs2 zs2Var = new zs2();
        zs2Var.a = String.valueOf(getText());
        b bVar = new b(zs2Var, aVar);
        this.b = bVar;
        addTextChangedListener(bVar);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (editorInfo != null) {
            editorInfo.imeOptions = 268435456;
        }
        return super.onCreateInputConnection(editorInfo);
    }

    public FarsiTimePickerEditText(Context context, AttributeSet attributeSet, int i) {
        kb.f(context, "context");
        kb.f(attributeSet, "attrs");
        new LinkedHashMap();
        super(context, attributeSet, i);
    }
}
