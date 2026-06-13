package ir.mservices.mybook.dialogfragments;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.OnClick;
import butterknife.Optional;
import defpackage.mc;
import defpackage.tf3;
import defpackage.vd1;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public class UserExtensionDialog extends vd1 {

    @Optional
    @InjectView(R.id.btnSubscriptionExtendedTitle)
    public ButtonWithLoading btnSubscriptionExtendedTitle;

    @Optional
    @InjectView(R.id.extensionLayout)
    public LinearLayout extensionLayout;
    public String i;
    public String j;
    public TextView k;
    public boolean l = false;

    @Optional
    @InjectView(R.id.txtSubscriptionMessage)
    public TextView txtSubscriptionMessage;

    @OnClick({R.id.btnSubscriptionExtendedTitle})
    public void onClick() {
    }

    @Override // com.google.android.material.bottomsheet.b, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    public final Dialog onCreateDialog(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.i = arguments.getString("BUNDLE_SUBSCRIPTION_MESSAGE");
            String string = arguments.getString("BUNDLE_SUBSCRIPTION_EXTENDED_TITLE");
            this.j = string;
            if (string == null) {
                this.l = true;
            }
        }
        return super.onCreateDialog(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
    }

    @Override // defpackage.r42
    public final View w2(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.item_bottomsheet_extension, viewGroup, false);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        ButterKnife.inject(this, viewInflate);
        this.btnSubscriptionExtendedTitle.b(true);
        this.txtSubscriptionMessage.setText(tf3.b(this.i));
        this.txtSubscriptionMessage.setTextColor(getActivity().getResources().getColor(R.color.text_secondary));
        if (this.l) {
            this.k.setText(getActivity().getString(R.string.details));
            this.k.setTextColor(getActivity().getResources().getColor(R.color.green));
            this.k.setTextSize(0, getActivity().getResources().getDimension(R.dimen.text_size_medium));
            this.btnSubscriptionExtendedTitle.setVisibility(8);
        } else {
            this.k.setText(getActivity().getString(R.string.renewal_membership));
            this.k.setTextColor(getActivity().getResources().getColor(R.color.green));
            this.k.setTextSize(0, getActivity().getResources().getDimension(R.dimen.text_size_medium));
            this.btnSubscriptionExtendedTitle.setText(tf3.b(this.j));
        }
        return viewInflate;
    }

    @Override // defpackage.r42
    public final View x2(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.item_profile_bottom_sheet_header, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(R.id.linearHeader);
        this.k = (TextView) viewInflate.findViewById(R.id.headerTitle);
        viewFindViewById.setVisibility(4);
        this.k.setVisibility(0);
        return viewInflate;
    }

    @Override // defpackage.r42
    public final void z2(mc mcVar) {
        this.k.setTextColor(mcVar.A0(getActivity()));
        this.txtSubscriptionMessage.setTextColor(mcVar.S(getActivity()));
    }
}
