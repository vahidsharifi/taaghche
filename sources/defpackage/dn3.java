package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import androidx.paging.PagingDataAdapter;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.qn3;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.ItemProfileTransactionBinding;
import ir.mservices.presentation.TextView;
import java.text.SimpleDateFormat;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class dn3 extends PagingDataAdapter<cn3, qn3> {
    public final nn3 a;

    public static final class a extends DiffUtil.ItemCallback<cn3> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areContentsTheSame(cn3 cn3Var, cn3 cn3Var2) {
            cn3 cn3Var3 = cn3Var;
            cn3 cn3Var4 = cn3Var2;
            kb.f(cn3Var3, "oldItem");
            kb.f(cn3Var4, "newItem");
            return kb.a(cn3Var3, cn3Var4);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(cn3 cn3Var, cn3 cn3Var2) {
            cn3 cn3Var3 = cn3Var;
            cn3 cn3Var4 = cn3Var2;
            kb.f(cn3Var3, "oldItem");
            kb.f(cn3Var4, "newItem");
            return kb.a(cn3Var3.getId(), cn3Var4.getId());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dn3(nn3 nn3Var) {
        super(new a(), null, null, 6, null);
        kb.f(nn3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.a = nn3Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        String string;
        gm2 xb0Var;
        qn3 qn3Var = (qn3) viewHolder;
        kb.f(qn3Var, "holder");
        cn3 item = getItem(i);
        if (item != null) {
            mc mcVarB = qk3.b();
            kb.e(mcVarB, "getCurrentTheme()");
            ItemProfileTransactionBinding itemProfileTransactionBinding = qn3Var.a;
            itemProfileTransactionBinding.tvDate.setTextColor(mcVarB.Q1(qn3Var.c));
            itemProfileTransactionBinding.mbPurchaseTitle.setTextColor(mcVarB.Q1(qn3Var.c));
            itemProfileTransactionBinding.tvPurchaseType.setTextColor(mcVarB.Q1(qn3Var.c));
            itemProfileTransactionBinding.tvPaymentMethod.setTextColor(mcVarB.Q1(qn3Var.c));
            itemProfileTransactionBinding.tvPrice.setTextColor(mcVarB.Q1(qn3Var.c));
            itemProfileTransactionBinding.tvBuy.setTextColor(mcVarB.S(qn3Var.c));
            itemProfileTransactionBinding.tvDateTitle.setTextColor(mcVarB.S(qn3Var.c));
            itemProfileTransactionBinding.tvRefNumberTitle.setTextColor(mcVarB.S(qn3Var.c));
            itemProfileTransactionBinding.tvRefNumber.setTextColor(mcVarB.Q1(qn3Var.c));
            itemProfileTransactionBinding.tvPaymentMethodTitle.setTextColor(mcVarB.S(qn3Var.c));
            itemProfileTransactionBinding.tvOffPercent.setTextColor(mcVarB.Q1(qn3Var.c));
            itemProfileTransactionBinding.tvOffPercentTitle.setTextColor(mcVarB.S(qn3Var.c));
            itemProfileTransactionBinding.tvPriceTitle.setTextColor(mcVarB.S(qn3Var.c));
            itemProfileTransactionBinding.tvPaymentStatus.setTextColor(mcVarB.Q1(qn3Var.c));
            itemProfileTransactionBinding.tvPaymentStatusTitle.setTextColor(mcVarB.S(qn3Var.c));
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(ContextCompat.getColor(qn3Var.c, mcVarB.s()));
            kb.e(colorStateListValueOf, "valueOf(color)");
            TextViewCompat.setCompoundDrawableTintList(itemProfileTransactionBinding.tvPurchaseType, colorStateListValueOf);
            itemProfileTransactionBinding.tvPurchaseType.setBackground(mcVarB.U(qn3Var.c));
            itemProfileTransactionBinding.tvPaymentStatus.setBackground(mcVarB.U(qn3Var.c));
            ItemProfileTransactionBinding itemProfileTransactionBinding2 = qn3Var.a;
            TextView textView = itemProfileTransactionBinding2.tvDate;
            String date = item.getDate();
            int i2 = 1;
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
                String string2 = DateFormat.format("yyyy/MM/dd", date != null ? simpleDateFormat.parse(date) : null).toString();
                List listI = eg3.I(DateFormat.format("dd-M-yyyy HH:mm:ss", simpleDateFormat.parse(date)).toString(), new String[]{" "});
                Object obj = 1 <= fm1.j(listI) ? listI.get(1) : null;
                str = tf3.b((String) obj) + " - " + tf3.b(new au(string2).c());
            } catch (Exception unused) {
                str = "Error";
            }
            textView.setText(str);
            itemProfileTransactionBinding2.tvPaymentMethod.setText(item.getPaymentMethod());
            itemProfileTransactionBinding2.tvPrice.setText(qn3Var.c.getString(R.string.payment_price, tf3.a((int) item.getPrice())));
            TextView textView2 = itemProfileTransactionBinding2.tvOffPercent;
            Integer offPercent = item.getOffPercent();
            String str2 = "-";
            if (offPercent != null && offPercent.intValue() == 0) {
                string = "-";
            } else {
                StringBuilder sb = new StringBuilder();
                Integer offPercent2 = item.getOffPercent();
                sb.append(tf3.a(offPercent2 != null ? offPercent2.intValue() : 0));
                sb.append('%');
                string = sb.toString();
            }
            textView2.setText(string);
            TextView textView3 = itemProfileTransactionBinding2.tvRefNumber;
            String refNumber = item.getRefNumber();
            if (refNumber != null) {
                if (!(refNumber.length() == 0)) {
                    str2 = refNumber;
                }
            } else {
                str2 = null;
            }
            textView3.setText(str2);
            Context context = qn3Var.c;
            kb.f(context, "context");
            Integer type = item.getType();
            if (type == null || type.intValue() != 0) {
                xb0Var = (type != null && type.intValue() == 1) ? new xb0(itemProfileTransactionBinding2, context) : new zg3(itemProfileTransactionBinding2, context);
            } else if (item.getGiftToken() != null) {
                xb0Var = new q61(itemProfileTransactionBinding2, context);
            } else {
                en3 transactionBook = item.getTransactionBook();
                xb0Var = kb.a(transactionBook != null ? transactionBook.getType() : null, "Text") ? new yj3(itemProfileTransactionBinding2, context) : new he(itemProfileTransactionBinding2, context);
            }
            xb0Var.c(item.getTitle());
            xb0Var.f();
            xb0Var.b();
            xb0Var.d();
            xb0Var.a();
            xb0Var.e();
            Integer status = item.getStatus();
            if (status != null && status.intValue() == 1) {
                TextView textView4 = itemProfileTransactionBinding2.tvPaymentStatus;
                kb.e(textView4, "binding.tvPaymentStatus");
                String string3 = qn3Var.c.getString(R.string.waiting);
                kb.e(string3, "context.getString(R.string.waiting)");
                qn3Var.a(textView4, R.drawable.ic_failure, string3);
            } else if (status != null && status.intValue() == 2) {
                TextView textView5 = itemProfileTransactionBinding2.tvPaymentStatus;
                kb.e(textView5, "binding.tvPaymentStatus");
                String string4 = qn3Var.c.getString(R.string.transaction_success);
                kb.e(string4, "context.getString(R.string.transaction_success)");
                qn3Var.a(textView5, R.drawable.ic_success, string4);
            } else {
                TextView textView6 = itemProfileTransactionBinding2.tvPaymentStatus;
                kb.e(textView6, "binding.tvPaymentStatus");
                String string5 = qn3Var.c.getString(R.string.canceled);
                kb.e(string5, "context.getString(R.string.canceled)");
                qn3Var.a(textView6, R.drawable.ic_failure, string5);
            }
            itemProfileTransactionBinding2.mbPurchaseTitle.setOnClickListener(new lo0(item, qn3Var, i2));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        kb.f(viewGroup, "parent");
        qn3.a aVar = qn3.d;
        nn3 nn3Var = this.a;
        Context context = viewGroup.getContext();
        kb.e(context, "parent.context");
        kb.f(nn3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        ItemProfileTransactionBinding itemProfileTransactionBindingInflate = ItemProfileTransactionBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        kb.e(itemProfileTransactionBindingInflate, "inflate(inflater, parent, false)");
        return new qn3(itemProfileTransactionBindingInflate, nn3Var, context);
    }
}
