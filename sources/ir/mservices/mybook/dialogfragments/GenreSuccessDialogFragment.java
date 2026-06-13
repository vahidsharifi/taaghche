package ir.mservices.mybook.dialogfragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.mb1;
import defpackage.qk3;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public class GenreSuccessDialogFragment extends mb1 {

    @Optional
    @InjectView(R.id.btnSelectGenre)
    public ButtonWithLoading btnSelectGenre;

    @Optional
    @InjectView(R.id.extensionLayout)
    public LinearLayout extensionLayout;
    public String f;
    public a g;

    @Optional
    @InjectView(R.id.txtGenreMessage)
    public TextView txtGenreMessage;

    public interface a {
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f = arguments.getString("BUNDLE_MESSAGE");
        }
        setStyle(0, R.style.LoginBottomSheetStyle);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.item_bottomsheet_genre_dialog, viewGroup, false);
        setCancelable(false);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        ButterKnife.inject(this, viewInflate);
        this.btnSelectGenre.b(true);
        this.btnSelectGenre.setOnClickListener(new ir.mservices.mybook.dialogfragments.a(this));
        this.txtGenreMessage.setText(this.f);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.txtGenreMessage.setTextColor(qk3.b().S(getActivity()));
        this.extensionLayout.setBackground(qk3.b().J(getActivity()));
    }
}
