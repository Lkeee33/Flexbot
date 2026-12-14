package com.amazon.rabbit.chat.metrics;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbit.platform.properties.AppProperties;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatMetricsHelper.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 $2\u00020\u0001:\u0001$B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u001e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\rJ\u000e\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u000fJ*\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000fJ\u0006\u0010!\u001a\u00020\tJ\u001a\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/chat/metrics/ChatMetricsHelper;", "", "eventClient", "Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "appProperties", "Lcom/amazon/rabbit/platform/properties/AppProperties;", "<init>", "(Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;Lcom/amazon/rabbit/platform/properties/AppProperties;)V", "recordPositiveFeedback", "", "recordNegativeFeedback", "recordFeedbackDetail", "isPositive", "", "question", "", "response", "recordMessageSent", "transporterId", "recordNeedMoreHelp", "accepted", "recordAgentResponseError", "failureReason", "recordDslpSessionIdReceived", "dslpSessionId", "sentimaxTopic", "sentimaxSessionId", "agentResponseLatencyMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "getAgentResponseLatencyMetric$RouteExplainability_Kotlin_release", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "setAgentResponseLatencyMetric$RouteExplainability_Kotlin_release", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;)V", "startAgentResponseLatencyTimer", "stopAgentResponseLatencyTimer", "isSuccess", "Companion", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ChatMetricsHelper {
    public static final String CHAT_MESSAGE_FEEDBACK = "flex_ai_support_chat_message_feedback";
    public static final String DEBUG_FEEDBACK_DETAIL = "flex_ai_support_chat_feedback_detail";
    public static final String DSLP_SESSION_ID_RECEIVED = "dslp_session_id_received";
    public static final String INPUT_TYPE_TEXT = "text";
    public static final String NEED_MORE_HELP = "flex_ai_support_chat_need_more_help";
    public static final String NEED_MORE_HELP_ACCEPTED = "need_more_help_accepted";
    public static final String NEED_MORE_HELP_DECLINED = "need_more_help_declined";
    public static final String NEGATIVE_FEEDBACK = "negative_feedback";
    public static final String POSITIVE_FEEDBACK = "positive_feedback";
    public static final String SENTIMAX_CHAT = "sentimax_chat";
    private RabbitMetric agentResponseLatencyMetric;
    private final AppProperties appProperties;
    private final IRabbitEventClient eventClient;

    @Inject
    public ChatMetricsHelper(IRabbitEventClient eventClient, AppProperties appProperties) {
        Intrinsics.checkNotNullParameter(eventClient, "eventClient");
        Intrinsics.checkNotNullParameter(appProperties, "appProperties");
        this.eventClient = eventClient;
        this.appProperties = appProperties;
    }

    public static /* synthetic */ void stopAgentResponseLatencyTimer$default(ChatMetricsHelper chatMetricsHelper, boolean z2, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopAgentResponseLatencyTimer");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        chatMetricsHelper.stopAgentResponseLatencyTimer(z2, str);
    }

    /* JADX INFO: renamed from: getAgentResponseLatencyMetric$RouteExplainability_Kotlin_release, reason: from getter */
    public final RabbitMetric getAgentResponseLatencyMetric() {
        return this.agentResponseLatencyMetric;
    }

    public final void recordAgentResponseError(String failureReason) {
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        this.eventClient.record(new RabbitMetric(EventNames.APP_HAS_INVALID_DATA).addAttribute(EventAttributes.WORKFLOW_TYPE, SENTIMAX_CHAT).addAttribute(EventAttributes.FAILURE_REASON, failureReason).addFailureMetric());
    }

    public final void recordDslpSessionIdReceived(String dslpSessionId, String transporterId, String sentimaxTopic, String sentimaxSessionId) {
        Intrinsics.checkNotNullParameter(dslpSessionId, "dslpSessionId");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        this.eventClient.record(new RabbitMetric(EventNames.APP_PERFORMED_DATA_OPERATION).addAttribute(EventAttributes.WORKFLOW_TYPE, SENTIMAX_CHAT).addAttribute(EventAttributes.SESSION_ID, dslpSessionId).addAttribute(EventAttributes.TRANSPORTER_ID, transporterId).addAttribute(EventAttributes.TOPIC, sentimaxTopic).addAttribute(EventAttributes.DESCRIPTION, sentimaxSessionId).addAttribute(EventAttributes.SUBTYPE, DSLP_SESSION_ID_RECEIVED).addSuccessMetric());
    }

    public final void recordFeedbackDetail(boolean isPositive, String question, String response) {
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(response, "response");
        if (this.appProperties.isDebug()) {
            this.eventClient.record(new RabbitMetric(EventNames.USER_TAPPED_UI_ELEMENT).addAttribute(EventAttributes.WORKFLOW_TYPE, SENTIMAX_CHAT).addAttribute(EventAttributes.UI_ELEMENT, isPositive ? POSITIVE_FEEDBACK : NEGATIVE_FEEDBACK).addAttribute(EventAttributes.UI_FEATURE_TYPE, DEBUG_FEEDBACK_DETAIL).addAttribute(EventAttributes.TOPIC, question).addAttribute(EventAttributes.DESCRIPTION, response).addSuccessMetric());
        }
    }

    public final void recordMessageSent(String transporterId) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        this.eventClient.record(new RabbitMetric(EventNames.USER_COMPLETED_WORKFLOW).addAttribute(EventAttributes.WORKFLOW_TYPE, SENTIMAX_CHAT).addAttribute(EventAttributes.SUBTYPE, "text").addAttribute(EventAttributes.TRANSPORTER_ID, transporterId).addSuccessMetric());
    }

    public final void recordNeedMoreHelp(boolean accepted) {
        this.eventClient.record(new RabbitMetric(EventNames.USER_TAPPED_UI_ELEMENT).addAttribute(EventAttributes.WORKFLOW_TYPE, SENTIMAX_CHAT).addAttribute(EventAttributes.UI_ELEMENT, accepted ? NEED_MORE_HELP_ACCEPTED : NEED_MORE_HELP_DECLINED).addAttribute(EventAttributes.UI_FEATURE_TYPE, NEED_MORE_HELP).addSuccessMetric());
    }

    public final void recordNegativeFeedback() {
        this.eventClient.record(new RabbitMetric(EventNames.USER_TAPPED_UI_ELEMENT).addAttribute(EventAttributes.WORKFLOW_TYPE, SENTIMAX_CHAT).addAttribute(EventAttributes.UI_ELEMENT, NEGATIVE_FEEDBACK).addAttribute(EventAttributes.UI_FEATURE_TYPE, CHAT_MESSAGE_FEEDBACK).addSuccessMetric());
    }

    public final void recordPositiveFeedback() {
        this.eventClient.record(new RabbitMetric(EventNames.USER_TAPPED_UI_ELEMENT).addAttribute(EventAttributes.WORKFLOW_TYPE, SENTIMAX_CHAT).addAttribute(EventAttributes.UI_ELEMENT, POSITIVE_FEEDBACK).addAttribute(EventAttributes.UI_FEATURE_TYPE, CHAT_MESSAGE_FEEDBACK).addSuccessMetric());
    }

    public final void setAgentResponseLatencyMetric$RouteExplainability_Kotlin_release(RabbitMetric rabbitMetric) {
        this.agentResponseLatencyMetric = rabbitMetric;
    }

    public final void startAgentResponseLatencyTimer() {
        this.agentResponseLatencyMetric = new RabbitMetric(EventNames.APP_PERFORMED_DATA_OPERATION).addAttribute(EventAttributes.WORKFLOW_TYPE, SENTIMAX_CHAT).startTimer(EventMetrics.DURATION);
    }

    public final void stopAgentResponseLatencyTimer(boolean isSuccess, String failureReason) {
        RabbitMetric rabbitMetric = this.agentResponseLatencyMetric;
        if (rabbitMetric != null) {
            rabbitMetric.stopTimer(EventMetrics.DURATION);
            rabbitMetric.addSuccessMetric(isSuccess);
            rabbitMetric.addAttribute(EventAttributes.FAILURE_REASON, failureReason);
            this.eventClient.record(rabbitMetric);
        }
        this.agentResponseLatencyMetric = null;
    }
}
