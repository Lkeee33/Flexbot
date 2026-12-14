package com.amazon.rabbit.android.motivation.data.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: TransporterMotivationConstants.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/motivation/data/model/TransporterMotivationConstants;", "", "<init>", "()V", "SHOULD_CONTINUE_ON_DUTY_WORKFLOW", "", "RECOMPUTE_TOPIC_ID", "DEFAULT_RECOMPUTE_THRESHOLD", "", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TransporterMotivationConstants {
    public static final double DEFAULT_RECOMPUTE_THRESHOLD = 6.0d;
    public static final TransporterMotivationConstants INSTANCE = new TransporterMotivationConstants();
    public static final String RECOMPUTE_TOPIC_ID = "RecomputeMotivationalContentTopic-FromRabbit";
    public static final String SHOULD_CONTINUE_ON_DUTY_WORKFLOW = "continueOnDutyWorkflow";

    private TransporterMotivationConstants() {
    }
}
