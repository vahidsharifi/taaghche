package ir.taaghche.features.search.pdf;

import android.app.Dialog;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import defpackage.fg;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public class SearchAutoComplete extends fg {
    public ImageView a;
    public Dialog b;

    public SearchAutoComplete(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyPreIme(i, keyEvent);
        }
        ImageView imageView = this.a;
        if (imageView != null) {
            imageView.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.transparent));
        }
        Dialog dialog = this.b;
        if (dialog == null) {
            return true;
        }
        dialog.dismiss();
        return true;
    }

    public void setBackground(ImageView imageView) {
        this.a = imageView;
    }

    public void setDialog(Dialog dialog) {
        this.b = dialog;
    }

    public SearchAutoComplete(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
