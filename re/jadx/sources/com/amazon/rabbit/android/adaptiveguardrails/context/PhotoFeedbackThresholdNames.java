package com.amazon.rabbit.android.adaptiveguardrails.context;

import kotlin.Metadata;

/* JADX INFO: compiled from: PhotoFeedbackThresholdNames.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/context/PhotoFeedbackThresholdNames;", "", "<init>", "()V", "HUMAN_IN_PHOTO_HARDBLOCK", "", "HUMAN_IN_PHOTO_SOFTBLOCK", "FACE_HARDBLOCK", "FACE_SOFTBLOCK", "IN_CUSTOMER_HAND_HARDBLOCK", "IN_CUSTOMER_HAND_SOFTBLOCK", "TOO_DARK", "TOO_BLURRY", "TOTE", "TOO_CLOSE", "IN_VEHICLE", "IN_MAILBOX", "MAILROOM", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoFeedbackThresholdNames {
    public static final String FACE_HARDBLOCK = "faceHardblock";
    public static final String FACE_SOFTBLOCK = "faceSoftblock";
    public static final String HUMAN_IN_PHOTO_HARDBLOCK = "humanInPhotoHardblock";
    public static final String HUMAN_IN_PHOTO_SOFTBLOCK = "humanInPhotoSoftblock";
    public static final PhotoFeedbackThresholdNames INSTANCE = new PhotoFeedbackThresholdNames();
    public static final String IN_CUSTOMER_HAND_HARDBLOCK = "inCustomerHandHardblock";
    public static final String IN_CUSTOMER_HAND_SOFTBLOCK = "inCustomerHandSoftblock";
    public static final String IN_MAILBOX = "inMailbox";
    public static final String IN_VEHICLE = "inVehicle";
    public static final String MAILROOM = "mailroomDetected";
    public static final String TOO_BLURRY = "tooBlurry";
    public static final String TOO_CLOSE = "tooClose";
    public static final String TOO_DARK = "tooDark";
    public static final String TOTE = "tote";

    private PhotoFeedbackThresholdNames() {
    }
}
