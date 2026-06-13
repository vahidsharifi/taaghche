package defpackage;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import androidx.core.content.ContextCompat;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class ok1 extends fp1 implements y31<Integer, jq3> {
    public final /* synthetic */ nk1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok1(nk1 nk1Var) {
        super(1);
        this.a = nk1Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(Integer num) {
        int iIntValue = num.intValue();
        String string = this.a.getString(R.string.invite_count);
        kb.e(string, "getString(R.string.invite_count)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
        kb.e(str, "format(format, *args)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tf3.b(str));
        nk1 nk1Var = this.a;
        int i = nk1.J;
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(nk1Var.h, R.color.green)), 0, String.valueOf(iIntValue).length(), 18);
        TextView textView = this.a.U2().txtTotalCount;
        textView.setSpannableStringBuilder(spannableStringBuilder);
        textView.setTextColor(qk3.b().Q1(this.a.h));
        return jq3.a;
    }
}
