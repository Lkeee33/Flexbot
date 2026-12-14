package com.amazon.rabbit.metrics;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.guidance.GuidanceActions;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.imageutils.JfifUtil;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: BlockExtensionEvent.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 )2\u00020\u0001:\f)*+,-./01234Bu\b\u0004\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b%\u0010#R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0096\u0004¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'\u0082\u0001\u000756789:;¨\u0006<"}, d2 = {"Lcom/amazon/rabbit/metrics/BlockExtensionEvent;", "", "sessionId", "", "errorType", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent$ErrorType;", "methodType", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent$MethodType;", "pageLoaded", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent$PageName;", "uiElement", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent$UiElement;", "retryCount", "", "timeRemaining", "", "comparisonTime", "success", "", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/metrics/BlockExtensionEvent$ErrorType;Lcom/amazon/rabbit/metrics/BlockExtensionEvent$MethodType;Lcom/amazon/rabbit/metrics/BlockExtensionEvent$PageName;Lcom/amazon/rabbit/metrics/BlockExtensionEvent$UiElement;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V", "getSessionId", "()Ljava/lang/String;", "getErrorType", "()Lcom/amazon/rabbit/metrics/BlockExtensionEvent$ErrorType;", "getMethodType", "()Lcom/amazon/rabbit/metrics/BlockExtensionEvent$MethodType;", "getPageLoaded", "()Lcom/amazon/rabbit/metrics/BlockExtensionEvent$PageName;", "getUiElement", "()Lcom/amazon/rabbit/metrics/BlockExtensionEvent$UiElement;", "getRetryCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTimeRemaining", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getComparisonTime", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "Companion", "ErrorType", "MethodType", "PageName", "UiElement", "Started", GuidanceActions.COMPLETED, "StateMachineStarted", "ReplacementOfferReceived", "ExpiryTimeChecked", "TappedElement", "SessionReplaced", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent$Completed;", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent$ExpiryTimeChecked;", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent$ReplacementOfferReceived;", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent$SessionReplaced;", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent$Started;", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent$StateMachineStarted;", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent$TappedElement;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BlockExtensionEvent {
    public static final int $stable = 0;
    public static final String WORKFLOW_TYPE = "BLOCK_EXTENSION";
    private final Long comparisonTime;
    private final ErrorType errorType;
    private final MethodType methodType;
    private final PageName pageLoaded;
    private final Integer retryCount;
    private final String sessionId;
    private final Boolean success;
    private final Long timeRemaining;
    private final UiElement uiElement;

    /* JADX INFO: compiled from: BlockExtensionEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/metrics/BlockExtensionEvent$Completed;", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent;", "sessionId", "", "<init>", "(Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Completed extends BlockExtensionEvent {
        public static final int $stable = 0;
        private final String sessionId;

        public Completed(String str) {
            super(str, null, null, null, null, null, null, null, null, 510, null);
            this.sessionId = str;
        }

        public static /* synthetic */ Completed copy$default(Completed completed, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = completed.sessionId;
            }
            return completed.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        public final Completed copy(String sessionId) {
            return new Completed(sessionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Completed) && Intrinsics.areEqual(this.sessionId, ((Completed) other).sessionId);
        }

        @Override // com.amazon.rabbit.metrics.BlockExtensionEvent
        public String getSessionId() {
            return this.sessionId;
        }

        public int hashCode() {
            String str = this.sessionId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Completed(sessionId=", this.sessionId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: BlockExtensionEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/metrics/BlockExtensionEvent$ErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "EMPTY_MESSAGE", "SERIALIZATION", "INVALID_JSON", "EXCEEDED_RETRIES", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ErrorType {
        EMPTY_MESSAGE,
        SERIALIZATION,
        INVALID_JSON,
        EXCEEDED_RETRIES;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ErrorType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: BlockExtensionEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/metrics/BlockExtensionEvent$ExpiryTimeChecked;", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent;", "timeRemaining", "", "comparisonTime", "<init>", "(JJ)V", "getTimeRemaining", "()Ljava/lang/Long;", "getComparisonTime", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ExpiryTimeChecked extends BlockExtensionEvent {
        public static final int $stable = 0;
        private final long comparisonTime;
        private final long timeRemaining;

        public ExpiryTimeChecked(long j2, long j3) {
            super(null, null, MethodType.COMPARE_OFFER_EXPIRY, null, null, null, Long.valueOf(j2), Long.valueOf(j3), null, 315, null);
            this.timeRemaining = j2;
            this.comparisonTime = j3;
        }

        public static /* synthetic */ ExpiryTimeChecked copy$default(ExpiryTimeChecked expiryTimeChecked, long j2, long j3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = expiryTimeChecked.timeRemaining;
            }
            if ((i2 & 2) != 0) {
                j3 = expiryTimeChecked.comparisonTime;
            }
            return expiryTimeChecked.copy(j2, j3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getTimeRemaining() {
            return this.timeRemaining;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getComparisonTime() {
            return this.comparisonTime;
        }

        public final ExpiryTimeChecked copy(long timeRemaining, long comparisonTime) {
            return new ExpiryTimeChecked(timeRemaining, comparisonTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpiryTimeChecked)) {
                return false;
            }
            ExpiryTimeChecked expiryTimeChecked = (ExpiryTimeChecked) other;
            return this.timeRemaining == expiryTimeChecked.timeRemaining && this.comparisonTime == expiryTimeChecked.comparisonTime;
        }

        @Override // com.amazon.rabbit.metrics.BlockExtensionEvent
        public Long getComparisonTime() {
            return Long.valueOf(this.comparisonTime);
        }

        @Override // com.amazon.rabbit.metrics.BlockExtensionEvent
        public Long getTimeRemaining() {
            return Long.valueOf(this.timeRemaining);
        }

        public int hashCode() {
            return Long.hashCode(this.comparisonTime) + (Long.hashCode(this.timeRemaining) * 31);
        }

        public String toString() {
            return PendingValue$$ExternalSyntheticOutline0.m(this.comparisonTime, CrashDetailKeys.CLOSED_PARENTHESIS, CCMParameters$$ExternalSyntheticOutline0.m(this.timeRemaining, "ExpiryTimeChecked(timeRemaining=", ", comparisonTime="));
        }
    }

    /* JADX INFO: compiled from: BlockExtensionEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/metrics/BlockExtensionEvent$MethodType;", "", "<init>", "(Ljava/lang/String;I)V", "START_STATE_MACHINE", "RECEIVED_REPLACEMENT_OFFER", "COMPARE_OFFER_EXPIRY", "EXTENSION_OFFER_MODAL", "REFRESH_SESSION", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum MethodType {
        START_STATE_MACHINE,
        RECEIVED_REPLACEMENT_OFFER,
        COMPARE_OFFER_EXPIRY,
        EXTENSION_OFFER_MODAL,
        REFRESH_SESSION;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MethodType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: BlockExtensionEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/metrics/BlockExtensionEvent$PageName;", "", "<init>", "(Ljava/lang/String;I)V", "EXTENSION_OFFER_MODAL", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum PageName {
        EXTENSION_OFFER_MODAL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<PageName> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: BlockExtensionEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/metrics/BlockExtensionEvent$ReplacementOfferReceived;", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent;", "errorType", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent$ErrorType;", "<init>", "(Lcom/amazon/rabbit/metrics/BlockExtensionEvent$ErrorType;)V", "getErrorType", "()Lcom/amazon/rabbit/metrics/BlockExtensionEvent$ErrorType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReplacementOfferReceived extends BlockExtensionEvent {
        public static final int $stable = 0;
        private final ErrorType errorType;

        public ReplacementOfferReceived(ErrorType errorType) {
            super(null, errorType, MethodType.RECEIVED_REPLACEMENT_OFFER, null, null, null, null, null, Boolean.valueOf(errorType == null), 249, null);
            this.errorType = errorType;
        }

        public static /* synthetic */ ReplacementOfferReceived copy$default(ReplacementOfferReceived replacementOfferReceived, ErrorType errorType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                errorType = replacementOfferReceived.errorType;
            }
            return replacementOfferReceived.copy(errorType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ErrorType getErrorType() {
            return this.errorType;
        }

        public final ReplacementOfferReceived copy(ErrorType errorType) {
            return new ReplacementOfferReceived(errorType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReplacementOfferReceived) && this.errorType == ((ReplacementOfferReceived) other).errorType;
        }

        @Override // com.amazon.rabbit.metrics.BlockExtensionEvent
        public ErrorType getErrorType() {
            return this.errorType;
        }

        public int hashCode() {
            ErrorType errorType = this.errorType;
            if (errorType == null) {
                return 0;
            }
            return errorType.hashCode();
        }

        public String toString() {
            return "ReplacementOfferReceived(errorType=" + this.errorType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BlockExtensionEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/metrics/BlockExtensionEvent$SessionReplaced;", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent;", "errorType", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent$ErrorType;", "retryCount", "", "<init>", "(Lcom/amazon/rabbit/metrics/BlockExtensionEvent$ErrorType;Ljava/lang/Integer;)V", "getErrorType", "()Lcom/amazon/rabbit/metrics/BlockExtensionEvent$ErrorType;", "getRetryCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Lcom/amazon/rabbit/metrics/BlockExtensionEvent$ErrorType;Ljava/lang/Integer;)Lcom/amazon/rabbit/metrics/BlockExtensionEvent$SessionReplaced;", "equals", "", "other", "", "hashCode", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SessionReplaced extends BlockExtensionEvent {
        public static final int $stable = 0;
        private final ErrorType errorType;
        private final Integer retryCount;

        public SessionReplaced(ErrorType errorType, Integer num) {
            super(null, errorType, MethodType.REFRESH_SESSION, null, null, num, null, null, Boolean.valueOf(errorType == null), JfifUtil.MARKER_EOI, null);
            this.errorType = errorType;
            this.retryCount = num;
        }

        public static /* synthetic */ SessionReplaced copy$default(SessionReplaced sessionReplaced, ErrorType errorType, Integer num, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                errorType = sessionReplaced.errorType;
            }
            if ((i2 & 2) != 0) {
                num = sessionReplaced.retryCount;
            }
            return sessionReplaced.copy(errorType, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ErrorType getErrorType() {
            return this.errorType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getRetryCount() {
            return this.retryCount;
        }

        public final SessionReplaced copy(ErrorType errorType, Integer retryCount) {
            return new SessionReplaced(errorType, retryCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionReplaced)) {
                return false;
            }
            SessionReplaced sessionReplaced = (SessionReplaced) other;
            return this.errorType == sessionReplaced.errorType && Intrinsics.areEqual(this.retryCount, sessionReplaced.retryCount);
        }

        @Override // com.amazon.rabbit.metrics.BlockExtensionEvent
        public ErrorType getErrorType() {
            return this.errorType;
        }

        @Override // com.amazon.rabbit.metrics.BlockExtensionEvent
        public Integer getRetryCount() {
            return this.retryCount;
        }

        public int hashCode() {
            ErrorType errorType = this.errorType;
            int iHashCode = (errorType == null ? 0 : errorType.hashCode()) * 31;
            Integer num = this.retryCount;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "SessionReplaced(errorType=" + this.errorType + ", retryCount=" + this.retryCount + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BlockExtensionEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/metrics/BlockExtensionEvent$Started;", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent;", "sessionId", "", "<init>", "(Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Started extends BlockExtensionEvent {
        public static final int $stable = 0;
        private final String sessionId;

        public Started(String str) {
            super(str, null, null, null, null, null, null, null, null, 510, null);
            this.sessionId = str;
        }

        public static /* synthetic */ Started copy$default(Started started, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = started.sessionId;
            }
            return started.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        public final Started copy(String sessionId) {
            return new Started(sessionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Started) && Intrinsics.areEqual(this.sessionId, ((Started) other).sessionId);
        }

        @Override // com.amazon.rabbit.metrics.BlockExtensionEvent
        public String getSessionId() {
            return this.sessionId;
        }

        public int hashCode() {
            String str = this.sessionId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Started(sessionId=", this.sessionId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: BlockExtensionEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/metrics/BlockExtensionEvent$StateMachineStarted;", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent;", "sessionId", "", "<init>", "(Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StateMachineStarted extends BlockExtensionEvent {
        public static final int $stable = 0;
        private final String sessionId;

        public StateMachineStarted(String str) {
            super(str, null, MethodType.START_STATE_MACHINE, null, null, null, null, null, null, 506, null);
            this.sessionId = str;
        }

        public static /* synthetic */ StateMachineStarted copy$default(StateMachineStarted stateMachineStarted, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stateMachineStarted.sessionId;
            }
            return stateMachineStarted.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        public final StateMachineStarted copy(String sessionId) {
            return new StateMachineStarted(sessionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StateMachineStarted) && Intrinsics.areEqual(this.sessionId, ((StateMachineStarted) other).sessionId);
        }

        @Override // com.amazon.rabbit.metrics.BlockExtensionEvent
        public String getSessionId() {
            return this.sessionId;
        }

        public int hashCode() {
            String str = this.sessionId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("StateMachineStarted(sessionId=", this.sessionId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: BlockExtensionEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/metrics/BlockExtensionEvent$TappedElement;", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent;", "uiElement", "Lcom/amazon/rabbit/metrics/BlockExtensionEvent$UiElement;", "<init>", "(Lcom/amazon/rabbit/metrics/BlockExtensionEvent$UiElement;)V", "getUiElement", "()Lcom/amazon/rabbit/metrics/BlockExtensionEvent$UiElement;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TappedElement extends BlockExtensionEvent {
        public static final int $stable = 0;
        private final UiElement uiElement;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TappedElement(UiElement uiElement) {
            super(null, null, MethodType.EXTENSION_OFFER_MODAL, PageName.EXTENSION_OFFER_MODAL, uiElement, null, null, null, null, 483, null);
            Intrinsics.checkNotNullParameter(uiElement, "uiElement");
            this.uiElement = uiElement;
        }

        public static /* synthetic */ TappedElement copy$default(TappedElement tappedElement, UiElement uiElement, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                uiElement = tappedElement.uiElement;
            }
            return tappedElement.copy(uiElement);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UiElement getUiElement() {
            return this.uiElement;
        }

        public final TappedElement copy(UiElement uiElement) {
            Intrinsics.checkNotNullParameter(uiElement, "uiElement");
            return new TappedElement(uiElement);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TappedElement) && this.uiElement == ((TappedElement) other).uiElement;
        }

        @Override // com.amazon.rabbit.metrics.BlockExtensionEvent
        public UiElement getUiElement() {
            return this.uiElement;
        }

        public int hashCode() {
            return this.uiElement.hashCode();
        }

        public String toString() {
            return "TappedElement(uiElement=" + this.uiElement + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BlockExtensionEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/metrics/BlockExtensionEvent$UiElement;", "", "<init>", "(Ljava/lang/String;I)V", "VIEW_OFFER", "REJECT_OFFER", "OFFER_TIMED_OUT", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum UiElement {
        VIEW_OFFER,
        REJECT_OFFER,
        OFFER_TIMED_OUT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<UiElement> getEntries() {
            return $ENTRIES;
        }
    }

    private BlockExtensionEvent(String str, ErrorType errorType, MethodType methodType, PageName pageName, UiElement uiElement, Integer num, Long l2, Long l3, Boolean bool) {
        this.sessionId = str;
        this.errorType = errorType;
        this.methodType = methodType;
        this.pageLoaded = pageName;
        this.uiElement = uiElement;
        this.retryCount = num;
        this.timeRemaining = l2;
        this.comparisonTime = l3;
        this.success = bool;
    }

    public /* synthetic */ BlockExtensionEvent(String str, ErrorType errorType, MethodType methodType, PageName pageName, UiElement uiElement, Integer num, Long l2, Long l3, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : errorType, (i2 & 4) != 0 ? null : methodType, (i2 & 8) != 0 ? null : pageName, (i2 & 16) != 0 ? null : uiElement, (i2 & 32) != 0 ? null : num, (i2 & 64) != 0 ? null : l2, (i2 & 128) != 0 ? null : l3, (i2 & 256) != 0 ? null : bool, null);
    }

    public /* synthetic */ BlockExtensionEvent(String str, ErrorType errorType, MethodType methodType, PageName pageName, UiElement uiElement, Integer num, Long l2, Long l3, Boolean bool, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, errorType, methodType, pageName, uiElement, num, l2, l3, bool);
    }

    public Long getComparisonTime() {
        return this.comparisonTime;
    }

    public ErrorType getErrorType() {
        return this.errorType;
    }

    public MethodType getMethodType() {
        return this.methodType;
    }

    public PageName getPageLoaded() {
        return this.pageLoaded;
    }

    public Integer getRetryCount() {
        return this.retryCount;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public Boolean getSuccess() {
        return this.success;
    }

    public Long getTimeRemaining() {
        return this.timeRemaining;
    }

    public UiElement getUiElement() {
        return this.uiElement;
    }
}
