package com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.processor;

import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.androidPokedexLibrary.exception.MissingRequiredPropertyException;
import com.amazon.rabbit.androidPokedexLibrary.metric.LearningPortalMetricsService;
import com.amazon.rabbit.androidPokedexLibrary.model.alm.LearningObjectDetailResponse;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.LearningPortalSession;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.ContentContract;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.FetchAndShowContract;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.LearningObjectUpdateListener;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.learningObjectDetailDisplay.LearningObjectDetailContract;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.learningObjectDetailDisplay.LearningObjectDetailDisplayBuilder;
import com.amazon.rabbit.brics.ViewRouter;
import com.amazon.rabbit.platform.messagebus.MessageBusQueueService;
import com.amazon.rabbit.platform.tasks.TaskListener;
import com.amazonaws.services.cloudwatch.model.MissingRequiredParameterException;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningObjectDetailProcessor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 &2\u00020\u0001:\u0001&B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J0\u0010\u0018\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u0016\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\n\n\u0002\b\u000b\u001a\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u00020\bX\u0096D¢\u0006\n\n\u0002\b\u000e\u001a\u0004\b\r\u0010\nR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0006R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/processor/LearningObjectDetailProcessor;", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/processor/FetchAndShowProcessor;", "<init>", "()V", "learningObjectDetailDisplayBuilder", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningObjectDetailDisplay/LearningObjectDetailDisplayBuilder;", "(Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningObjectDetailDisplay/LearningObjectDetailDisplayBuilder;)V", "requestTopic", "", "getRequestTopic", "()Ljava/lang/String;", "requestTopic$1", "receiveTopic", "getReceiveTopic", "receiveTopic$1", "getLearningObjectDetailDisplayBuilder", "()Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningObjectDetailDisplay/LearningObjectDetailDisplayBuilder;", "setLearningObjectDetailDisplayBuilder", "metricsService", "Lcom/amazon/rabbit/androidPokedexLibrary/metric/LearningPortalMetricsService;", "getMetricsService", "()Lcom/amazon/rabbit/androidPokedexLibrary/metric/LearningPortalMetricsService;", "setMetricsService", "(Lcom/amazon/rabbit/androidPokedexLibrary/metric/LearningPortalMetricsService;)V", "createViewRouter", "Lcom/amazon/rabbit/brics/ViewRouter;", "contract", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/FetchAndShowContract;", "contentContract", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/ContentContract;", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "learningObjectUpdateListener", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/LearningObjectUpdateListener;", "extractContentContract", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningObjectDetailDisplay/LearningObjectDetailContract;", "content", "Lcom/google/gson/JsonElement;", "Companion", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class LearningObjectDetailProcessor implements FetchAndShowProcessor {
    public static final String receiveTopic = "RabbitLearningPortal.LearningObjectDetailResponse";
    public static final String requestTopic = "RabbitLearningPortal.LearningObjectDetailRequested";

    @Inject
    public LearningObjectDetailDisplayBuilder learningObjectDetailDisplayBuilder;

    @Inject
    public LearningPortalMetricsService metricsService;

    /* JADX INFO: renamed from: receiveTopic$1, reason: from kotlin metadata */
    private final String receiveTopic;

    /* JADX INFO: renamed from: requestTopic$1, reason: from kotlin metadata */
    private final String requestTopic;

    public LearningObjectDetailProcessor() {
        this.requestTopic = requestTopic;
        this.receiveTopic = receiveTopic;
        DaggerAndroid.inject(this);
    }

    public LearningObjectDetailProcessor(LearningObjectDetailDisplayBuilder learningObjectDetailDisplayBuilder) {
        Intrinsics.checkNotNullParameter(learningObjectDetailDisplayBuilder, "learningObjectDetailDisplayBuilder");
        this.requestTopic = requestTopic;
        this.receiveTopic = receiveTopic;
        setLearningObjectDetailDisplayBuilder(learningObjectDetailDisplayBuilder);
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.processor.FetchAndShowProcessor
    public ViewRouter<?, ?> createViewRouter(FetchAndShowContract contract, ContentContract contentContract, TaskListener taskListener, LearningObjectUpdateListener learningObjectUpdateListener) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(contentContract, "contentContract");
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        Intrinsics.checkNotNullParameter(learningObjectUpdateListener, "learningObjectUpdateListener");
        return getLearningObjectDetailDisplayBuilder().build(taskListener, learningObjectUpdateListener, (LearningObjectDetailContract) contentContract);
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.processor.FetchAndShowProcessor
    public LearningObjectDetailContract extractContentContract(JsonElement content, FetchAndShowContract contract) throws MissingRequiredPropertyException {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(contract, "contract");
        String categoryName = contract.getRequestInfo().getCategoryName();
        LearningObjectDetailResponse learningObjectDetailResponse = (LearningObjectDetailResponse) new Gson().fromJson(content, LearningObjectDetailResponse.class);
        if (learningObjectDetailResponse == null) {
            throw new MissingRequiredParameterException("LearningObjectDetailResponse message content is missing.");
        }
        String driverType = learningObjectDetailResponse.getDriverType();
        if (driverType == null) {
            throw new IllegalStateException("driverType is missing from detail message content.");
        }
        String locale = learningObjectDetailResponse.getLocale();
        if (locale == null) {
            throw new IllegalStateException("locale is missing from detail message content.");
        }
        String countryCode = learningObjectDetailResponse.getCountryCode();
        if (countryCode == null) {
            throw new IllegalStateException("countryCode is missing from detail message content.");
        }
        LearningObjectDetailContract learningObjectDetailContract = new LearningObjectDetailContract(new LearningPortalSession(locale, driverType, countryCode, contract.getBaseInfo().getWeblabs()), learningObjectDetailResponse.getLearningObjectDetail(), categoryName);
        learningObjectDetailContract.validate();
        return learningObjectDetailContract;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.processor.FetchAndShowProcessor
    public /* bridge */ Object fetchLearningObject(MessageBusQueueService messageBusQueueService, FetchAndShowContract fetchAndShowContract, Continuation<? super JsonElement> continuation) {
        return super.fetchLearningObject(messageBusQueueService, fetchAndShowContract, continuation);
    }

    public final LearningObjectDetailDisplayBuilder getLearningObjectDetailDisplayBuilder() {
        LearningObjectDetailDisplayBuilder learningObjectDetailDisplayBuilder = this.learningObjectDetailDisplayBuilder;
        if (learningObjectDetailDisplayBuilder != null) {
            return learningObjectDetailDisplayBuilder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("learningObjectDetailDisplayBuilder");
        return null;
    }

    public final LearningPortalMetricsService getMetricsService() {
        LearningPortalMetricsService learningPortalMetricsService = this.metricsService;
        if (learningPortalMetricsService != null) {
            return learningPortalMetricsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("metricsService");
        return null;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.processor.FetchAndShowProcessor
    public String getReceiveTopic() {
        return this.receiveTopic;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.processor.FetchAndShowProcessor
    public String getRequestTopic() {
        return this.requestTopic;
    }

    public final void setLearningObjectDetailDisplayBuilder(LearningObjectDetailDisplayBuilder learningObjectDetailDisplayBuilder) {
        Intrinsics.checkNotNullParameter(learningObjectDetailDisplayBuilder, "<set-?>");
        this.learningObjectDetailDisplayBuilder = learningObjectDetailDisplayBuilder;
    }

    public final void setMetricsService(LearningPortalMetricsService learningPortalMetricsService) {
        Intrinsics.checkNotNullParameter(learningPortalMetricsService, "<set-?>");
        this.metricsService = learningPortalMetricsService;
    }
}
