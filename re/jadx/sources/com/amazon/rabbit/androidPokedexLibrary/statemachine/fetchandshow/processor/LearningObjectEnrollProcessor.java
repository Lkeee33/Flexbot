package com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.processor;

import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: compiled from: LearningObjectEnrollProcessor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \t2\u00020\u0001:\u0001\tB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\n\n\u0002\b\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/processor/LearningObjectEnrollProcessor;", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/processor/LearningObjectDetailProcessor;", "<init>", "()V", "requestTopic", "", "getRequestTopic", "()Ljava/lang/String;", "requestTopic$1", "Companion", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LearningObjectEnrollProcessor extends LearningObjectDetailProcessor {
    public static final String requestTopic = "RabbitLearningPortal.ALMContentEnrollmentRequested";

    /* JADX INFO: renamed from: requestTopic$1, reason: from kotlin metadata */
    private final String requestTopic = requestTopic;

    @Inject
    public LearningObjectEnrollProcessor() {
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.processor.LearningObjectDetailProcessor, com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.processor.FetchAndShowProcessor
    public String getRequestTopic() {
        return this.requestTopic;
    }
}
