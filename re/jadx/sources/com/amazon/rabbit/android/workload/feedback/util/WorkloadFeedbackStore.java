package com.amazon.rabbit.android.workload.feedback.util;

import a.L$$ExternalSyntheticOutline0;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda3;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: WorkloadFeedbackStore.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0012J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/workload/feedback/util/WorkloadFeedbackStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "containsSurveyId", "", "surveyId", "", "storeSurveyId", "", "storeLastSurveyTimestamp", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "getLastSurveyTimestamp", "fallback", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "Companion", "RabbitWorkloadFeedback-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkloadFeedbackStore implements RabbitPreferences {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String LAST_SURVEY_TIMESTAMP_KEY = "lastSurveyTimestamp";

    @Deprecated
    public static final String SURVEY_ID_KEY = "surveyTakenId";

    @Deprecated
    public static final String WORKLOAD_FEEDBACK_SHARED_PREFS = "com.amazon.rabbit.android.workloadfeedback";
    private final Context context;
    private final SharedPreferences sharedPreferences;

    /* JADX INFO: compiled from: WorkloadFeedbackStore.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/workload/feedback/util/WorkloadFeedbackStore$Companion;", "", "<init>", "()V", "WORKLOAD_FEEDBACK_SHARED_PREFS", "", "SURVEY_ID_KEY", "LAST_SURVEY_TIMESTAMP_KEY", "RabbitWorkloadFeedback-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Inject
    public WorkloadFeedbackStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences(WORKLOAD_FEEDBACK_SHARED_PREFS, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.sharedPreferences = sharedPreferences;
    }

    public static /* synthetic */ long getLastSurveyTimestamp$default(WorkloadFeedbackStore workloadFeedbackStore, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = 0;
        }
        return workloadFeedbackStore.getLastSurveyTimestamp(j2);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        RLog.i("WorkloadFeedbackStore", "Clearing WorkloadFeedbackStore preferences", (Throwable) null);
        DefaultGainProvider$$ExternalSyntheticLambda3.m(this.sharedPreferences);
    }

    public final boolean containsSurveyId(String surveyId) {
        Intrinsics.checkNotNullParameter(surveyId, "surveyId");
        return StringsKt__StringsJVMKt.equals$default(this.sharedPreferences.getString(SURVEY_ID_KEY, null), surveyId, false, 2, null);
    }

    public final long getLastSurveyTimestamp(long fallback) {
        long j2 = this.sharedPreferences.getLong(LAST_SURVEY_TIMESTAMP_KEY, fallback);
        RLog.i("WorkloadFeedbackStore", "Retrieved last survey timestamp " + j2, (Throwable) null);
        return j2;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.ON_DUTY_SESSION;
    }

    public final SharedPreferences getSharedPreferences() {
        return this.sharedPreferences;
    }

    public final void storeLastSurveyTimestamp(long timestamp) {
        RLog.i("WorkloadFeedbackStore", "Storing last survey timestamp " + timestamp, (Throwable) null);
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putLong(LAST_SURVEY_TIMESTAMP_KEY, timestamp);
        editorEdit.apply();
    }

    public final void storeSurveyId(String surveyId) {
        Intrinsics.checkNotNullParameter(surveyId, "surveyId");
        RLog.i("WorkloadFeedbackStore", L$$ExternalSyntheticOutline0.m("Storing surveyId ", surveyId, "; containsSurveyId() = ", containsSurveyId(surveyId)), (Throwable) null);
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putString(SURVEY_ID_KEY, surveyId);
        editorEdit.apply();
        RLog.i("WorkloadFeedbackStore", L$$ExternalSyntheticOutline0.m("Stored surveyId ", surveyId, "; containsSurveyId() = ", containsSurveyId(surveyId)), (Throwable) null);
    }
}
