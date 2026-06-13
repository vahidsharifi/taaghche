package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemProfileTransactionBinding implements ViewBinding {

    @NonNull
    public final Barrier barrier;

    @NonNull
    public final ConstraintLayout constraintLayout;

    @NonNull
    public final MaterialButton mbPurchaseTitle;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvBuy;

    @NonNull
    public final TextView tvDate;

    @NonNull
    public final TextView tvDateTitle;

    @NonNull
    public final TextView tvOffPercent;

    @NonNull
    public final TextView tvOffPercentTitle;

    @NonNull
    public final TextView tvPaymentMethod;

    @NonNull
    public final TextView tvPaymentMethodTitle;

    @NonNull
    public final TextView tvPaymentStatus;

    @NonNull
    public final TextView tvPaymentStatusTitle;

    @NonNull
    public final TextView tvPrice;

    @NonNull
    public final TextView tvPriceTitle;

    @NonNull
    public final TextView tvPurchaseType;

    @NonNull
    public final TextView tvRefNumber;

    @NonNull
    public final TextView tvRefNumberTitle;

    @NonNull
    public final View view1;

    @NonNull
    public final View view2;

    @NonNull
    public final View view3;

    @NonNull
    public final View view4;

    @NonNull
    public final View view5;

    @NonNull
    public final View view6;

    private ItemProfileTransactionBinding(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull ConstraintLayout constraintLayout2, @NonNull MaterialButton materialButton, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull TextView textView12, @NonNull TextView textView13, @NonNull TextView textView14, @NonNull View view, @NonNull View view2, @NonNull View view3, @NonNull View view4, @NonNull View view5, @NonNull View view6) {
        this.rootView = constraintLayout;
        this.barrier = barrier;
        this.constraintLayout = constraintLayout2;
        this.mbPurchaseTitle = materialButton;
        this.tvBuy = textView;
        this.tvDate = textView2;
        this.tvDateTitle = textView3;
        this.tvOffPercent = textView4;
        this.tvOffPercentTitle = textView5;
        this.tvPaymentMethod = textView6;
        this.tvPaymentMethodTitle = textView7;
        this.tvPaymentStatus = textView8;
        this.tvPaymentStatusTitle = textView9;
        this.tvPrice = textView10;
        this.tvPriceTitle = textView11;
        this.tvPurchaseType = textView12;
        this.tvRefNumber = textView13;
        this.tvRefNumberTitle = textView14;
        this.view1 = view;
        this.view2 = view2;
        this.view3 = view3;
        this.view4 = view4;
        this.view5 = view5;
        this.view6 = view6;
    }

    @NonNull
    public static ItemProfileTransactionBinding bind(@NonNull View view) {
        int i = R.id.barrier;
        Barrier barrier = (Barrier) ViewBindings.findChildViewById(view, R.id.barrier);
        if (barrier != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.mb_purchase_title;
            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view, R.id.mb_purchase_title);
            if (materialButton != null) {
                i = R.id.tv_buy;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.tv_buy);
                if (textView != null) {
                    i = R.id.tv_date;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.tv_date);
                    if (textView2 != null) {
                        i = R.id.tv_date_title;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.tv_date_title);
                        if (textView3 != null) {
                            i = R.id.tv_offPercent;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R.id.tv_offPercent);
                            if (textView4 != null) {
                                i = R.id.tv_offPercent_title;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R.id.tv_offPercent_title);
                                if (textView5 != null) {
                                    i = R.id.tv_payment_method;
                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R.id.tv_payment_method);
                                    if (textView6 != null) {
                                        i = R.id.tv_payment_method_title;
                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, R.id.tv_payment_method_title);
                                        if (textView7 != null) {
                                            i = R.id.tv_payment_status;
                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(view, R.id.tv_payment_status);
                                            if (textView8 != null) {
                                                i = R.id.tv_payment_status_title;
                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(view, R.id.tv_payment_status_title);
                                                if (textView9 != null) {
                                                    i = R.id.tv_price;
                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(view, R.id.tv_price);
                                                    if (textView10 != null) {
                                                        i = R.id.tv_price_title;
                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(view, R.id.tv_price_title);
                                                        if (textView11 != null) {
                                                            i = R.id.tv_purchase_type;
                                                            TextView textView12 = (TextView) ViewBindings.findChildViewById(view, R.id.tv_purchase_type);
                                                            if (textView12 != null) {
                                                                i = R.id.tv_refNumber;
                                                                TextView textView13 = (TextView) ViewBindings.findChildViewById(view, R.id.tv_refNumber);
                                                                if (textView13 != null) {
                                                                    i = R.id.tv_refNumber_title;
                                                                    TextView textView14 = (TextView) ViewBindings.findChildViewById(view, R.id.tv_refNumber_title);
                                                                    if (textView14 != null) {
                                                                        i = R.id.view1;
                                                                        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.view1);
                                                                        if (viewFindChildViewById != null) {
                                                                            i = R.id.view2;
                                                                            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.view2);
                                                                            if (viewFindChildViewById2 != null) {
                                                                                i = R.id.view3;
                                                                                View viewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.view3);
                                                                                if (viewFindChildViewById3 != null) {
                                                                                    i = R.id.view4;
                                                                                    View viewFindChildViewById4 = ViewBindings.findChildViewById(view, R.id.view4);
                                                                                    if (viewFindChildViewById4 != null) {
                                                                                        i = R.id.view5;
                                                                                        View viewFindChildViewById5 = ViewBindings.findChildViewById(view, R.id.view5);
                                                                                        if (viewFindChildViewById5 != null) {
                                                                                            i = R.id.view6;
                                                                                            View viewFindChildViewById6 = ViewBindings.findChildViewById(view, R.id.view6);
                                                                                            if (viewFindChildViewById6 != null) {
                                                                                                return new ItemProfileTransactionBinding(constraintLayout, barrier, constraintLayout, materialButton, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4, viewFindChildViewById5, viewFindChildViewById6);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemProfileTransactionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemProfileTransactionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_profile_transaction, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
