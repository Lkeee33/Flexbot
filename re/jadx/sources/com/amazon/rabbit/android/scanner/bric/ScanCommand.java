package com.amazon.rabbit.android.scanner.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.widgets.homescreen.navigation.Workflow;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/scanner/bric/ScanCommand;", "", "<init>", "()V", "ProvideFeedback", "ClearFeedback", "Lcom/amazon/rabbit/android/scanner/bric/ScanCommand$ClearFeedback;", "Lcom/amazon/rabbit/android/scanner/bric/ScanCommand$ProvideFeedback;", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanCommand {

    /* JADX INFO: compiled from: ScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/scanner/bric/ScanCommand$ClearFeedback;", "Lcom/amazon/rabbit/android/scanner/bric/ScanCommand;", "<init>", "()V", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ClearFeedback extends ScanCommand {
        public static final ClearFeedback INSTANCE = new ClearFeedback();

        private ClearFeedback() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/scanner/bric/ScanCommand$ProvideFeedback;", "Lcom/amazon/rabbit/android/scanner/bric/ScanCommand;", Workflow.FEEDBACK, "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "pauseScanner", "", "<init>", "(Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;Z)V", "getFeedback", "()Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "getPauseScanner", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ProvideFeedback extends ScanCommand {
        private final ScanFeedback feedback;
        private final boolean pauseScanner;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProvideFeedback(ScanFeedback feedback, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(feedback, "feedback");
            this.feedback = feedback;
            this.pauseScanner = z2;
        }

        public static /* synthetic */ ProvideFeedback copy$default(ProvideFeedback provideFeedback, ScanFeedback scanFeedback, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanFeedback = provideFeedback.feedback;
            }
            if ((i2 & 2) != 0) {
                z2 = provideFeedback.pauseScanner;
            }
            return provideFeedback.copy(scanFeedback, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanFeedback getFeedback() {
            return this.feedback;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getPauseScanner() {
            return this.pauseScanner;
        }

        public final ProvideFeedback copy(ScanFeedback feedback, boolean pauseScanner) {
            Intrinsics.checkNotNullParameter(feedback, "feedback");
            return new ProvideFeedback(feedback, pauseScanner);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProvideFeedback)) {
                return false;
            }
            ProvideFeedback provideFeedback = (ProvideFeedback) other;
            return Intrinsics.areEqual(this.feedback, provideFeedback.feedback) && this.pauseScanner == provideFeedback.pauseScanner;
        }

        public final ScanFeedback getFeedback() {
            return this.feedback;
        }

        public final boolean getPauseScanner() {
            return this.pauseScanner;
        }

        public int hashCode() {
            return Boolean.hashCode(this.pauseScanner) + (this.feedback.hashCode() * 31);
        }

        public String toString() {
            return "ProvideFeedback(feedback=" + this.feedback + ", pauseScanner=" + this.pauseScanner + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ScanCommand() {
    }

    public /* synthetic */ ScanCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
