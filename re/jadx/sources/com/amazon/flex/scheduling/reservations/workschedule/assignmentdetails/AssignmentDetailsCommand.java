package com.amazon.flex.scheduling.reservations.workschedule.assignmentdetails;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsCommand;", "", "<init>", "()V", "ForfeitAction", "GetSessionAttributes", "LaunchSubstitute", "LaunchFAQ", "LaunchFAQInBrowser", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsCommand$ForfeitAction;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsCommand$GetSessionAttributes;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsCommand$LaunchFAQ;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsCommand$LaunchFAQInBrowser;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsCommand$LaunchSubstitute;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AssignmentDetailsCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsCommand$ForfeitAction;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsCommand;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ForfeitAction extends AssignmentDetailsCommand {
        public static final int $stable = 0;
        public static final ForfeitAction INSTANCE = new ForfeitAction();

        private ForfeitAction() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsCommand$GetSessionAttributes;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsCommand;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GetSessionAttributes extends AssignmentDetailsCommand {
        public static final int $stable = 0;
        public static final GetSessionAttributes INSTANCE = new GetSessionAttributes();

        private GetSessionAttributes() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsCommand$LaunchFAQ;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsCommand;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchFAQ extends AssignmentDetailsCommand {
        public static final int $stable = 0;
        public static final LaunchFAQ INSTANCE = new LaunchFAQ();

        private LaunchFAQ() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsCommand$LaunchFAQInBrowser;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsCommand;", Constants.URL_ENCODING, "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LaunchFAQInBrowser extends AssignmentDetailsCommand {
        public static final int $stable = 0;
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LaunchFAQInBrowser(String url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public static /* synthetic */ LaunchFAQInBrowser copy$default(LaunchFAQInBrowser launchFAQInBrowser, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = launchFAQInBrowser.url;
            }
            return launchFAQInBrowser.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final LaunchFAQInBrowser copy(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new LaunchFAQInBrowser(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LaunchFAQInBrowser) && Intrinsics.areEqual(this.url, ((LaunchFAQInBrowser) other).url);
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("LaunchFAQInBrowser(url=", this.url, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: AssignmentDetailsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsCommand$LaunchSubstitute;", "Lcom/amazon/flex/scheduling/reservations/workschedule/assignmentdetails/AssignmentDetailsCommand;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchSubstitute extends AssignmentDetailsCommand {
        public static final int $stable = 0;
        public static final LaunchSubstitute INSTANCE = new LaunchSubstitute();

        private LaunchSubstitute() {
            super(null);
        }
    }

    private AssignmentDetailsCommand() {
    }

    public /* synthetic */ AssignmentDetailsCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
