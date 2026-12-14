package com.amazon.rabbit.android.guidance.carousel.bric;

import com.amazon.rabbit.android.guidance.GuidanceActions;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewGuidanceCarouselInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselCommand;", "", "<init>", "()V", "Complete", GuidanceActions.DISMISSED, "HyperTextClicked", "Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselCommand$Complete;", "Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselCommand$Dismissed;", "Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselCommand$HyperTextClicked;", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ViewGuidanceCarouselCommand {

    /* JADX INFO: compiled from: ViewGuidanceCarouselInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselCommand$Complete;", "Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselCommand;", "viewGuidanceCarouselResult", "Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselResult;", "<init>", "(Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselResult;)V", "getViewGuidanceCarouselResult", "()Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends ViewGuidanceCarouselCommand {
        private final ViewGuidanceCarouselResult viewGuidanceCarouselResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(ViewGuidanceCarouselResult viewGuidanceCarouselResult) {
            super(null);
            Intrinsics.checkNotNullParameter(viewGuidanceCarouselResult, "viewGuidanceCarouselResult");
            this.viewGuidanceCarouselResult = viewGuidanceCarouselResult;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, ViewGuidanceCarouselResult viewGuidanceCarouselResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                viewGuidanceCarouselResult = complete.viewGuidanceCarouselResult;
            }
            return complete.copy(viewGuidanceCarouselResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ViewGuidanceCarouselResult getViewGuidanceCarouselResult() {
            return this.viewGuidanceCarouselResult;
        }

        public final Complete copy(ViewGuidanceCarouselResult viewGuidanceCarouselResult) {
            Intrinsics.checkNotNullParameter(viewGuidanceCarouselResult, "viewGuidanceCarouselResult");
            return new Complete(viewGuidanceCarouselResult);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.viewGuidanceCarouselResult, ((Complete) other).viewGuidanceCarouselResult);
        }

        public final ViewGuidanceCarouselResult getViewGuidanceCarouselResult() {
            return this.viewGuidanceCarouselResult;
        }

        public int hashCode() {
            return this.viewGuidanceCarouselResult.hashCode();
        }

        public String toString() {
            return "Complete(viewGuidanceCarouselResult=" + this.viewGuidanceCarouselResult + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ViewGuidanceCarouselInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselCommand$Dismissed;", "Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselCommand;", "viewGuidanceCarouselResult", "Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselResult;", "<init>", "(Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselResult;)V", "getViewGuidanceCarouselResult", "()Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Dismissed extends ViewGuidanceCarouselCommand {
        private final ViewGuidanceCarouselResult viewGuidanceCarouselResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Dismissed(ViewGuidanceCarouselResult viewGuidanceCarouselResult) {
            super(null);
            Intrinsics.checkNotNullParameter(viewGuidanceCarouselResult, "viewGuidanceCarouselResult");
            this.viewGuidanceCarouselResult = viewGuidanceCarouselResult;
        }

        public static /* synthetic */ Dismissed copy$default(Dismissed dismissed, ViewGuidanceCarouselResult viewGuidanceCarouselResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                viewGuidanceCarouselResult = dismissed.viewGuidanceCarouselResult;
            }
            return dismissed.copy(viewGuidanceCarouselResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ViewGuidanceCarouselResult getViewGuidanceCarouselResult() {
            return this.viewGuidanceCarouselResult;
        }

        public final Dismissed copy(ViewGuidanceCarouselResult viewGuidanceCarouselResult) {
            Intrinsics.checkNotNullParameter(viewGuidanceCarouselResult, "viewGuidanceCarouselResult");
            return new Dismissed(viewGuidanceCarouselResult);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Dismissed) && Intrinsics.areEqual(this.viewGuidanceCarouselResult, ((Dismissed) other).viewGuidanceCarouselResult);
        }

        public final ViewGuidanceCarouselResult getViewGuidanceCarouselResult() {
            return this.viewGuidanceCarouselResult;
        }

        public int hashCode() {
            return this.viewGuidanceCarouselResult.hashCode();
        }

        public String toString() {
            return "Dismissed(viewGuidanceCarouselResult=" + this.viewGuidanceCarouselResult + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ViewGuidanceCarouselInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselCommand$HyperTextClicked;", "Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselCommand;", "viewGuidanceCarouselResult", "Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselResult;", "<init>", "(Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselResult;)V", "getViewGuidanceCarouselResult", "()Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HyperTextClicked extends ViewGuidanceCarouselCommand {
        private final ViewGuidanceCarouselResult viewGuidanceCarouselResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HyperTextClicked(ViewGuidanceCarouselResult viewGuidanceCarouselResult) {
            super(null);
            Intrinsics.checkNotNullParameter(viewGuidanceCarouselResult, "viewGuidanceCarouselResult");
            this.viewGuidanceCarouselResult = viewGuidanceCarouselResult;
        }

        public static /* synthetic */ HyperTextClicked copy$default(HyperTextClicked hyperTextClicked, ViewGuidanceCarouselResult viewGuidanceCarouselResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                viewGuidanceCarouselResult = hyperTextClicked.viewGuidanceCarouselResult;
            }
            return hyperTextClicked.copy(viewGuidanceCarouselResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ViewGuidanceCarouselResult getViewGuidanceCarouselResult() {
            return this.viewGuidanceCarouselResult;
        }

        public final HyperTextClicked copy(ViewGuidanceCarouselResult viewGuidanceCarouselResult) {
            Intrinsics.checkNotNullParameter(viewGuidanceCarouselResult, "viewGuidanceCarouselResult");
            return new HyperTextClicked(viewGuidanceCarouselResult);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HyperTextClicked) && Intrinsics.areEqual(this.viewGuidanceCarouselResult, ((HyperTextClicked) other).viewGuidanceCarouselResult);
        }

        public final ViewGuidanceCarouselResult getViewGuidanceCarouselResult() {
            return this.viewGuidanceCarouselResult;
        }

        public int hashCode() {
            return this.viewGuidanceCarouselResult.hashCode();
        }

        public String toString() {
            return "HyperTextClicked(viewGuidanceCarouselResult=" + this.viewGuidanceCarouselResult + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ViewGuidanceCarouselCommand() {
    }

    public /* synthetic */ ViewGuidanceCarouselCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
