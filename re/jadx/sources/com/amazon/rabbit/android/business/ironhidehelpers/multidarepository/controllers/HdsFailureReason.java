package com.amazon.rabbit.android.business.ironhidehelpers.multidarepository.controllers;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: HdsConstants.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/business/ironhidehelpers/multidarepository/controllers/HdsFailureReason;", "", "<init>", "()V", HdsFailureReason.DOCUMENT_HAS_NOT_CHANGED, "", "QUERY_TIMED_OUT", HdsFailureReason.NO_TSMS_SESSION_ID, HdsFailureReason.INVALID_DOCUMENT, "MESSAGE_BUS_NOT_CONNECT_EXCEPTION", HdsFailureReason.MESSAGE_BUS_TIMEOUT_EXCEPTION, HdsFailureReason.MESSAGE_BUS_MAX_RETRY_EXCEPTION, HdsFailureReason.STATE_MACHINE_CANCELLATION_EXCEPTION, HdsFailureReason.STATE_MACHINE_REDIRECT_EXCEPTION, HdsFailureReason.STATE_MACHINE_EXCEPTION, "JSON_PARSE_EXCEPTION", HdsFailureReason.NETWORK_EXCEPTION, "MESSAGE_BUS_NOT_READY", "MESSAGE_BUS_DEPENDENCY_EXCEPTION", "UNKNOWN", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HdsFailureReason {
    public static final int $stable = 0;
    public static final String DOCUMENT_HAS_NOT_CHANGED = "DOCUMENT_HAS_NOT_CHANGED";
    public static final HdsFailureReason INSTANCE = new HdsFailureReason();
    public static final String INVALID_DOCUMENT = "INVALID_DOCUMENT";
    public static final String JSON_PARSE_EXCEPTION = "JSON_PARSE_EXCEPTION";
    public static final String MESSAGE_BUS_DEPENDENCY_EXCEPTION = "MESSAGE_BUS_DEPENDENCY_EXCEPTION";
    public static final String MESSAGE_BUS_MAX_RETRY_EXCEPTION = "MESSAGE_BUS_MAX_RETRY_EXCEPTION";
    public static final String MESSAGE_BUS_NOT_CONNECT_EXCEPTION = "MESSAGE_BUS_NO_CONNECT_EXCEPTION";
    public static final String MESSAGE_BUS_NOT_READY = "MESSAGE_BUS_NOT_READY";
    public static final String MESSAGE_BUS_TIMEOUT_EXCEPTION = "MESSAGE_BUS_TIMEOUT_EXCEPTION";
    public static final String NETWORK_EXCEPTION = "NETWORK_EXCEPTION";
    public static final String NO_TSMS_SESSION_ID = "NO_TSMS_SESSION_ID";
    public static final String QUERY_TIMED_OUT = "QUERY_TIMED_OUT";
    public static final String STATE_MACHINE_CANCELLATION_EXCEPTION = "STATE_MACHINE_CANCELLATION_EXCEPTION";
    public static final String STATE_MACHINE_EXCEPTION = "STATE_MACHINE_EXCEPTION";
    public static final String STATE_MACHINE_REDIRECT_EXCEPTION = "STATE_MACHINE_REDIRECT_EXCEPTION";
    public static final String UNKNOWN = "UNKNOWN";

    private HdsFailureReason() {
    }
}
