package defpackage;

import ir.mservices.mybook.dialogfragments.recommendationfeedback.RecommendationFeedbackBottomSheetViewModel;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class js2 extends nm {
    public final /* synthetic */ RecommendationFeedbackBottomSheetViewModel e0;

    public js2(AudioPlayerActivity audioPlayerActivity, RecommendationFeedbackBottomSheetViewModel recommendationFeedbackBottomSheetViewModel) {
        this.e0 = recommendationFeedbackBottomSheetViewModel;
        new LinkedHashMap();
        super(audioPlayerActivity);
    }

    @Override // defpackage.nm
    public final void A() {
        this.e0.b().f();
    }

    @Override // defpackage.nm
    public final void B() {
        this.e0.b().i();
    }
}
