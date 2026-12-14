package com.amazon.rabbit.avd.presentation.scanid;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.scanner.id.IdScanResultType;
import com.amazon.rabbit.avd.business.models.ScannableDocument;
import com.scandit.datacapture.core.logger.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanIdInteractor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent;", "", "<init>", "()V", "Setup", "ChangeScanOverlay", "ScanCompleted", "OnError", "ManualEntryClicked", "SetIdle", "NavigateToNextScreenAfterScan", "ViewCreated", "ViewResumed", "ViewPaused", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$ChangeScanOverlay;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$ManualEntryClicked;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$NavigateToNextScreenAfterScan;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$OnError;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$ScanCompleted;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$SetIdle;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$Setup;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$ViewCreated;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$ViewPaused;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$ViewResumed;", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanIdEvent {

    /* JADX INFO: compiled from: ScanIdInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$ChangeScanOverlay;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent;", "document", "Lcom/amazon/rabbit/avd/business/models/ScannableDocument;", "hasScanFailed", "", "<init>", "(Lcom/amazon/rabbit/avd/business/models/ScannableDocument;Z)V", "getDocument", "()Lcom/amazon/rabbit/avd/business/models/ScannableDocument;", "getHasScanFailed", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ChangeScanOverlay extends ScanIdEvent {
        private final ScannableDocument document;
        private final boolean hasScanFailed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChangeScanOverlay(ScannableDocument document, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(document, "document");
            this.document = document;
            this.hasScanFailed = z2;
        }

        public static /* synthetic */ ChangeScanOverlay copy$default(ChangeScanOverlay changeScanOverlay, ScannableDocument scannableDocument, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scannableDocument = changeScanOverlay.document;
            }
            if ((i2 & 2) != 0) {
                z2 = changeScanOverlay.hasScanFailed;
            }
            return changeScanOverlay.copy(scannableDocument, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScannableDocument getDocument() {
            return this.document;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getHasScanFailed() {
            return this.hasScanFailed;
        }

        public final ChangeScanOverlay copy(ScannableDocument document, boolean hasScanFailed) {
            Intrinsics.checkNotNullParameter(document, "document");
            return new ChangeScanOverlay(document, hasScanFailed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChangeScanOverlay)) {
                return false;
            }
            ChangeScanOverlay changeScanOverlay = (ChangeScanOverlay) other;
            return Intrinsics.areEqual(this.document, changeScanOverlay.document) && this.hasScanFailed == changeScanOverlay.hasScanFailed;
        }

        public final ScannableDocument getDocument() {
            return this.document;
        }

        public final boolean getHasScanFailed() {
            return this.hasScanFailed;
        }

        public int hashCode() {
            return Boolean.hashCode(this.hasScanFailed) + (this.document.hashCode() * 31);
        }

        public String toString() {
            return "ChangeScanOverlay(document=" + this.document + ", hasScanFailed=" + this.hasScanFailed + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ScanIdInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$ManualEntryClicked;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent;", "<init>", "()V", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ManualEntryClicked extends ScanIdEvent {
        public static final ManualEntryClicked INSTANCE = new ManualEntryClicked();

        private ManualEntryClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanIdInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$NavigateToNextScreenAfterScan;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent;", "<init>", "()V", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NavigateToNextScreenAfterScan extends ScanIdEvent {
        public static final NavigateToNextScreenAfterScan INSTANCE = new NavigateToNextScreenAfterScan();

        private NavigateToNextScreenAfterScan() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanIdInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$OnError;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent;", "crashEvent", "Lcom/scandit/datacapture/core/logger/Event;", "<init>", "(Lcom/scandit/datacapture/core/logger/Event;)V", "getCrashEvent", "()Lcom/scandit/datacapture/core/logger/Event;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnError extends ScanIdEvent {
        private final Event crashEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnError(Event crashEvent) {
            super(null);
            Intrinsics.checkNotNullParameter(crashEvent, "crashEvent");
            this.crashEvent = crashEvent;
        }

        public static /* synthetic */ OnError copy$default(OnError onError, Event event, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                event = onError.crashEvent;
            }
            return onError.copy(event);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Event getCrashEvent() {
            return this.crashEvent;
        }

        public final OnError copy(Event crashEvent) {
            Intrinsics.checkNotNullParameter(crashEvent, "crashEvent");
            return new OnError(crashEvent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnError) && Intrinsics.areEqual(this.crashEvent, ((OnError) other).crashEvent);
        }

        public final Event getCrashEvent() {
            return this.crashEvent;
        }

        public int hashCode() {
            return this.crashEvent.hashCode();
        }

        public String toString() {
            return "OnError(crashEvent=" + this.crashEvent + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ScanIdInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$ScanCompleted;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent;", "result", "Lcom/amazon/rabbit/android/scanner/id/IdScanResultType;", "<init>", "(Lcom/amazon/rabbit/android/scanner/id/IdScanResultType;)V", "getResult", "()Lcom/amazon/rabbit/android/scanner/id/IdScanResultType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ScanCompleted extends ScanIdEvent {
        private final IdScanResultType result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScanCompleted(IdScanResultType result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ ScanCompleted copy$default(ScanCompleted scanCompleted, IdScanResultType idScanResultType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                idScanResultType = scanCompleted.result;
            }
            return scanCompleted.copy(idScanResultType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final IdScanResultType getResult() {
            return this.result;
        }

        public final ScanCompleted copy(IdScanResultType result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new ScanCompleted(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScanCompleted) && Intrinsics.areEqual(this.result, ((ScanCompleted) other).result);
        }

        public final IdScanResultType getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "ScanCompleted(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ScanIdInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$SetIdle;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent;", "<init>", "()V", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SetIdle extends ScanIdEvent {
        public static final SetIdle INSTANCE = new SetIdle();

        private SetIdle() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanIdInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$Setup;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent;", "<init>", "()V", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Setup extends ScanIdEvent {
        public static final Setup INSTANCE = new Setup();

        private Setup() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanIdInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$ViewCreated;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent;", "<init>", "()V", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ViewCreated extends ScanIdEvent {
        public static final ViewCreated INSTANCE = new ViewCreated();

        private ViewCreated() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanIdInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$ViewPaused;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent;", "<init>", "()V", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ViewPaused extends ScanIdEvent {
        public static final ViewPaused INSTANCE = new ViewPaused();

        private ViewPaused() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanIdInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent$ViewResumed;", "Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdEvent;", "<init>", "()V", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ViewResumed extends ScanIdEvent {
        public static final ViewResumed INSTANCE = new ViewResumed();

        private ViewResumed() {
            super(null);
        }
    }

    private ScanIdEvent() {
    }

    public /* synthetic */ ScanIdEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
