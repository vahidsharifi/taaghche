package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import ir.mservices.presentation.databinding.NoConnectionLayoutBinding;
import ir.mservices.presentation.views.ButtonWithLoading;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class m92 extends View {
    public NoConnectionLayoutBinding a;
    public FragmentActivity b;
    public a c;

    public interface a {
        void y();
    }

    public m92(Context context) {
        kb.f(context, "context");
        new LinkedHashMap();
        super(context);
        this.b = (FragmentActivity) context;
        NoConnectionLayoutBinding noConnectionLayoutBindingInflate = NoConnectionLayoutBinding.inflate(LayoutInflater.from(context));
        kb.e(noConnectionLayoutBindingInflate, "inflate(LayoutInflater.from(context))");
        this.a = noConnectionLayoutBindingInflate;
        final ButtonWithLoading buttonWithLoading = noConnectionLayoutBindingInflate.retry;
        buttonWithLoading.setOnClickListener(new View.OnClickListener() { // from class: l92
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ButtonWithLoading buttonWithLoading2 = buttonWithLoading;
                m92 m92Var = this;
                kb.f(buttonWithLoading2, "$this_with");
                kb.f(m92Var, "this$0");
                buttonWithLoading2.c();
                if (m92Var.c != null) {
                    m92Var.getListener().y();
                }
            }
        });
    }

    public final a getListener() {
        a aVar = this.c;
        if (aVar != null) {
            return aVar;
        }
        kb.m(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        throw null;
    }

    public final View getRoot() {
        NoConnectionLayoutBinding noConnectionLayoutBinding = this.a;
        if (noConnectionLayoutBinding == null) {
            kb.m("binding");
            throw null;
        }
        ConstraintLayout constraintLayout = noConnectionLayoutBinding.roots;
        kb.e(constraintLayout, "binding.roots");
        return constraintLayout;
    }

    public final void setListener(a aVar) {
        kb.f(aVar, "<set-?>");
        this.c = aVar;
    }

    public final void setOnRetryClickedListener(a aVar) {
        kb.f(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        setListener(aVar);
    }
}
