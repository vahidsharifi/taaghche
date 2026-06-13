package defpackage;

import ir.mservices.mybook.dialogfragments.recommendationfeedback.RecommendationFeedbackBottomSheetViewModel;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class is2 extends te {
    public final /* synthetic */ RecommendationFeedbackBottomSheetViewModel p0;

    public is2(AudioPlayerActivity audioPlayerActivity, RecommendationFeedbackBottomSheetViewModel recommendationFeedbackBottomSheetViewModel) {
        this.p0 = recommendationFeedbackBottomSheetViewModel;
        new LinkedHashMap();
        super(audioPlayerActivity);
    }

    @Override // defpackage.te
    public final void H() {
        this.p0.a().l();
    }

    @Override // defpackage.te
    public final void I() {
        this.p0.a().q();
    }
}
