package com.amazon.rabbit.android.business.ironhidehelpers.multidarepository.controllers;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: HdsConstants.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/business/ironhidehelpers/multidarepository/controllers/HdsMessageTopic;", "", "<init>", "()V", "GetProviderDetailsDocumentRequestTopicV1", "", "GetProviderDetailsDocumentResponseTopicV1", "PairWithHelperRequestTopicV1", "PairWithHelperResponseTopicV1", "ROBOT_DELIVERY_OPERATION_REQUEST_TOPIC", "ROBOT_MISSION_STATE_UPDATES_TOPIC", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HdsMessageTopic {
    public static final int $stable = 0;
    public static final String GetProviderDetailsDocumentRequestTopicV1 = "HelperDomainService.GetProviderDetailsDocument.Request.FromRabbit.v1";
    public static final String GetProviderDetailsDocumentResponseTopicV1 = "HelperDomainService.GetProviderDetailsDocument.Response.ToRabbit.v1";
    public static final HdsMessageTopic INSTANCE = new HdsMessageTopic();
    public static final String PairWithHelperRequestTopicV1 = "HelperDomainService.PairWithHelper.Request.FromRabbit.v1";
    public static final String PairWithHelperResponseTopicV1 = "HelperDomainService.PairWithHelper.Response.ToRabbit.v1";
    public static final String ROBOT_DELIVERY_OPERATION_REQUEST_TOPIC = "HelperDomainService.RobotDeliveryOperation.Request.FromRabbit";
    public static final String ROBOT_MISSION_STATE_UPDATES_TOPIC = "HelperDomainService.RobotMissionStateUpdates.ToRabbit";

    private HdsMessageTopic() {
    }
}
