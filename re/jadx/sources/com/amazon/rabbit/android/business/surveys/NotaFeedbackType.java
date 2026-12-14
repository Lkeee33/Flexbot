package com.amazon.rabbit.android.business.surveys;

import androidx.annotation.StringRes;
import com.amazon.rabbit.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: NotaFeedbackType.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B#\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/business/surveys/NotaFeedbackType;", "", "feedbackCategory", "", "metricsWorkflowType", "questionStringRes", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V", "getFeedbackCategory", "()Ljava/lang/String;", "getMetricsWorkflowType", "getQuestionStringRes", "()I", "NOTA_FEEDBACK", "MAPS_NOTA_FEEDBACK", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum NotaFeedbackType {
    NOTA_FEEDBACK("NOTA feedback", "NOTA_FEEDBACK", R.string.survey_feedback_in_app_feedback_question),
    MAPS_NOTA_FEEDBACK("Maps NOTA feedback", "MAPS_NOTA_FEEDBACK", R.string.survey_feedback_in_app_feedback_maps_question);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String feedbackCategory;
    private final String metricsWorkflowType;
    private final int questionStringRes;

    NotaFeedbackType(@StringRes String str, String str2, int i2) {
        this.feedbackCategory = str;
        this.metricsWorkflowType = str2;
        this.questionStringRes = i2;
    }

    public static EnumEntries<NotaFeedbackType> getEntries() {
        return $ENTRIES;
    }

    public final String getFeedbackCategory() {
        return this.feedbackCategory;
    }

    public final String getMetricsWorkflowType() {
        return this.metricsWorkflowType;
    }

    public final int getQuestionStringRes() {
        return this.questionStringRes;
    }
}
