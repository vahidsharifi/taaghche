package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.ItemInvitationBookOffBinding;
import ir.mservices.mybook.databinding.ItemInvitationGenericsBinding;
import ir.mservices.mybook.databinding.ItemInvitationIsUsedBinding;
import ir.mservices.mybook.databinding.ItemInvitationRooyeshBinding;
import ir.mservices.mybook.databinding.ItemInvitationSubscriptionBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class ek1 extends yj<jl1> {
    public final fk1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek1(DiffUtil.ItemCallback<jl1> itemCallback, fk1 fk1Var) {
        super(itemCallback);
        kb.f(itemCallback, "diffCallback");
        kb.f(fk1Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.a = fk1Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        jl1 item = getItem(i);
        if (item == null) {
            return -1;
        }
        if (item.isUsed() || item.getExpirationStatus() == 2) {
            return 0;
        }
        return item.getType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        kb.f(viewHolder, "holder");
        jl1 item = getItem(i);
        if (item != null) {
            if (viewHolder instanceof sl1) {
                sl1 sl1Var = (sl1) viewHolder;
                kb.f(this.a, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                ItemInvitationIsUsedBinding itemInvitationIsUsedBinding = sl1Var.a;
                itemInvitationIsUsedBinding.setVariable(10, item);
                if (item.isUsed()) {
                    itemInvitationIsUsedBinding.txtUsed.setText(itemInvitationIsUsedBinding.getRoot().getContext().getString(R.string.isUsedPrize));
                } else {
                    itemInvitationIsUsedBinding.txtUsed.setText(itemInvitationIsUsedBinding.getRoot().getContext().getString(R.string.isExpiredPrize));
                }
                itemInvitationIsUsedBinding.txtUsed.setTextColor(sl1Var.b.S(itemInvitationIsUsedBinding.getRoot().getContext()));
                if (itemInvitationIsUsedBinding.hasPendingBindings()) {
                    itemInvitationIsUsedBinding.executePendingBindings();
                    return;
                }
                return;
            }
            int i2 = 1;
            if (viewHolder instanceof hh3) {
                hh3 hh3Var = (hh3) viewHolder;
                fk1 fk1Var = this.a;
                kb.f(fk1Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                ItemInvitationSubscriptionBinding itemInvitationSubscriptionBinding = hh3Var.a;
                itemInvitationSubscriptionBinding.setVariable(10, item);
                itemInvitationSubscriptionBinding.txtActivationTitle.setOnClickListener(new w51(fk1Var, item, 5));
                mc mcVarB = qk3.b();
                ItemInvitationSubscriptionBinding itemInvitationSubscriptionBinding2 = hh3Var.a;
                int expirationStatus = item.getExpirationStatus();
                if (expirationStatus == 0) {
                    itemInvitationSubscriptionBinding2.carbonLayout.setStrokeWidth(0.0f);
                    itemInvitationSubscriptionBinding2.carbonLayout.setStroke(0);
                    itemInvitationSubscriptionBinding2.txtExpirationDate.setTextColor(mcVarB.S(itemInvitationSubscriptionBinding2.getRoot().getContext()));
                } else if (expirationStatus == 1) {
                    itemInvitationSubscriptionBinding2.carbonLayout.setStrokeWidth(qk2.c(1.0f, itemInvitationSubscriptionBinding2.getRoot().getContext()));
                    itemInvitationSubscriptionBinding2.carbonLayout.setStroke(mcVarB.K1(itemInvitationSubscriptionBinding2.getRoot().getContext()));
                    itemInvitationSubscriptionBinding2.txtExpirationDate.setTextColor(mcVarB.a1(itemInvitationSubscriptionBinding2.getRoot().getContext()));
                }
                if (itemInvitationSubscriptionBinding.hasPendingBindings()) {
                    itemInvitationSubscriptionBinding.executePendingBindings();
                    return;
                }
                return;
            }
            if (viewHolder instanceof gp) {
                gp gpVar = (gp) viewHolder;
                fk1 fk1Var2 = this.a;
                kb.f(fk1Var2, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                ItemInvitationBookOffBinding itemInvitationBookOffBinding = gpVar.a;
                itemInvitationBookOffBinding.setVariable(10, item);
                itemInvitationBookOffBinding.txtCopyCode.setOnClickListener(new t31(fk1Var2, item, i2));
                mc mcVarB2 = qk3.b();
                ItemInvitationBookOffBinding itemInvitationBookOffBinding2 = gpVar.a;
                int expirationStatus2 = item.getExpirationStatus();
                if (expirationStatus2 == 0) {
                    itemInvitationBookOffBinding2.carbonLayout.setStrokeWidth(0.0f);
                    itemInvitationBookOffBinding2.carbonLayout.setStroke(0);
                    itemInvitationBookOffBinding2.txtExpirationDate.setTextColor(mcVarB2.S(itemInvitationBookOffBinding2.getRoot().getContext()));
                } else if (expirationStatus2 == 1) {
                    itemInvitationBookOffBinding2.carbonLayout.setStrokeWidth(qk2.c(1.0f, itemInvitationBookOffBinding2.getRoot().getContext()));
                    itemInvitationBookOffBinding2.carbonLayout.setStroke(mcVarB2.K1(itemInvitationBookOffBinding2.getRoot().getContext()));
                    itemInvitationBookOffBinding2.txtExpirationDate.setTextColor(mcVarB2.a1(itemInvitationBookOffBinding2.getRoot().getContext()));
                }
                if (itemInvitationBookOffBinding.hasPendingBindings()) {
                    itemInvitationBookOffBinding.executePendingBindings();
                    return;
                }
                return;
            }
            if (viewHolder instanceof fz2) {
                kb.f(this.a, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                ItemInvitationRooyeshBinding itemInvitationRooyeshBinding = ((fz2) viewHolder).a;
                itemInvitationRooyeshBinding.setVariable(10, item);
                itemInvitationRooyeshBinding.getRoot().getContext();
                itemInvitationRooyeshBinding.txtPrizeValue.setText(tf3.b(item.getPoints() + " +"));
                if (itemInvitationRooyeshBinding.hasPendingBindings()) {
                    itemInvitationRooyeshBinding.executePendingBindings();
                    return;
                }
                return;
            }
            if (viewHolder instanceof o51) {
                o51 o51Var = (o51) viewHolder;
                fk1 fk1Var3 = this.a;
                kb.f(fk1Var3, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                ItemInvitationGenericsBinding itemInvitationGenericsBinding = o51Var.a;
                itemInvitationGenericsBinding.setVariable(10, item);
                Context context = itemInvitationGenericsBinding.getRoot().getContext();
                Drawable drawable = ContextCompat.getDrawable(context, R.drawable.ic_arrow_left_green);
                if (drawable != null) {
                    Drawable drawableWrap = DrawableCompat.wrap(drawable);
                    kb.e(drawableWrap, "wrap(unWrappedDrawable)");
                    DrawableCompat.setTint(drawableWrap, o51Var.b.a1(itemInvitationGenericsBinding.getRoot().getContext()));
                    SpannableString spannableStringL = qk2.l(context, itemInvitationGenericsBinding.getRoot().getContext().getString(R.string.isGenericPrize), drawableWrap);
                    spannableStringL.setSpan(new ForegroundColorSpan(o51Var.b.a1(itemInvitationGenericsBinding.getRoot().getContext())), 0, spannableStringL.length() - 1, 17);
                    itemInvitationGenericsBinding.txtUpdateApp.setText(spannableStringL);
                }
                itemInvitationGenericsBinding.carbonLayout.setStrokeWidth(qk2.c(1.0f, itemInvitationGenericsBinding.getRoot().getContext()));
                itemInvitationGenericsBinding.carbonLayout.setStroke(o51Var.b.K1(itemInvitationGenericsBinding.getRoot().getContext()));
                itemInvitationGenericsBinding.txtUpdateApp.setOnClickListener(new tq1(fk1Var3, 4));
                if (itemInvitationGenericsBinding.hasPendingBindings()) {
                    itemInvitationGenericsBinding.executePendingBindings();
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        kb.f(viewGroup, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 0) {
            ItemInvitationIsUsedBinding itemInvitationIsUsedBindingInflate = ItemInvitationIsUsedBinding.inflate(layoutInflaterFrom, viewGroup, false);
            kb.e(itemInvitationIsUsedBindingInflate, "inflate(inflater, parent, false)");
            return new sl1(itemInvitationIsUsedBindingInflate);
        }
        if (i == 1) {
            ItemInvitationSubscriptionBinding itemInvitationSubscriptionBindingInflate = ItemInvitationSubscriptionBinding.inflate(layoutInflaterFrom, viewGroup, false);
            kb.e(itemInvitationSubscriptionBindingInflate, "inflate(inflater, parent, false)");
            return new hh3(itemInvitationSubscriptionBindingInflate);
        }
        if (i == 2) {
            ItemInvitationBookOffBinding itemInvitationBookOffBindingInflate = ItemInvitationBookOffBinding.inflate(layoutInflaterFrom, viewGroup, false);
            kb.e(itemInvitationBookOffBindingInflate, "inflate(inflater, parent, false)");
            return new gp(itemInvitationBookOffBindingInflate);
        }
        if (i != 3) {
            ItemInvitationGenericsBinding itemInvitationGenericsBindingInflate = ItemInvitationGenericsBinding.inflate(layoutInflaterFrom, viewGroup, false);
            kb.e(itemInvitationGenericsBindingInflate, "inflate(inflater, parent, false)");
            return new o51(itemInvitationGenericsBindingInflate);
        }
        ItemInvitationRooyeshBinding itemInvitationRooyeshBindingInflate = ItemInvitationRooyeshBinding.inflate(layoutInflaterFrom, viewGroup, false);
        kb.e(itemInvitationRooyeshBindingInflate, "inflate(inflater, parent, false)");
        return new fz2(itemInvitationRooyeshBindingInflate);
    }
}
