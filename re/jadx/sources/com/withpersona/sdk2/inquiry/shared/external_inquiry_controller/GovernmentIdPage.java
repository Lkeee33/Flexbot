package com.withpersona.sdk2.inquiry.shared.external_inquiry_controller;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: InquiryPage.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface GovernmentIdPage {

    /* JADX INFO: compiled from: InquiryPage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/GovernmentIdPage$AutoClassificationFailure;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/GovernmentIdPage;", "<init>", "()V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AutoClassificationFailure implements GovernmentIdPage {
        public static final AutoClassificationFailure INSTANCE = new AutoClassificationFailure();

        private AutoClassificationFailure() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AutoClassificationFailure);
        }

        public final int hashCode() {
            return -1856828727;
        }

        public final String toString() {
            return "AutoClassificationFailure";
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/GovernmentIdPage$AutoClassificationSelect;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/GovernmentIdPage;", "<init>", "()V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AutoClassificationSelect implements GovernmentIdPage {
        public static final AutoClassificationSelect INSTANCE = new AutoClassificationSelect();

        private AutoClassificationSelect() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AutoClassificationSelect);
        }

        public final int hashCode() {
            return 454604765;
        }

        public final String toString() {
            return "AutoClassificationSelect";
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    public static final class Check implements GovernmentIdPage {
        public final int pageIndex;

        public Check(int i2) {
            this.pageIndex = i2;
        }

        public static Check copy$default(Check check, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = check.pageIndex;
            }
            check.getClass();
            return new Check(i2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Check) && this.pageIndex == ((Check) obj).pageIndex;
        }

        public final int hashCode() {
            return Integer.hashCode(this.pageIndex);
        }

        public final String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.pageIndex, "Check(pageIndex=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    public static final class CheckUpload implements GovernmentIdPage {
        public final int pageIndex;

        public CheckUpload(int i2) {
            this.pageIndex = i2;
        }

        public static CheckUpload copy$default(CheckUpload checkUpload, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = checkUpload.pageIndex;
            }
            checkUpload.getClass();
            return new CheckUpload(i2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof CheckUpload) && this.pageIndex == ((CheckUpload) obj).pageIndex;
        }

        public final int hashCode() {
            return Integer.hashCode(this.pageIndex);
        }

        public final String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.pageIndex, "CheckUpload(pageIndex=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/GovernmentIdPage$Pending;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/GovernmentIdPage;", "<init>", "()V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Pending implements GovernmentIdPage {
        public static final Pending INSTANCE = new Pending();

        private Pending() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Pending);
        }

        public final int hashCode() {
            return 35282187;
        }

        public final String toString() {
            return "Pending";
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    public static final class Prompt implements GovernmentIdPage {
        public final int pageIndex;

        public Prompt(int i2) {
            this.pageIndex = i2;
        }

        public static Prompt copy$default(Prompt prompt, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = prompt.pageIndex;
            }
            prompt.getClass();
            return new Prompt(i2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Prompt) && this.pageIndex == ((Prompt) obj).pageIndex;
        }

        public final int hashCode() {
            return Integer.hashCode(this.pageIndex);
        }

        public final String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.pageIndex, "Prompt(pageIndex=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/GovernmentIdPage$Restart;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/GovernmentIdPage;", "<init>", "()V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Restart implements GovernmentIdPage {
        public static final Restart INSTANCE = new Restart();

        private Restart() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Restart);
        }

        public final int hashCode() {
            return 1815376259;
        }

        public final String toString() {
            return "Restart";
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/GovernmentIdPage$Select;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/GovernmentIdPage;", "<init>", "()V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Select implements GovernmentIdPage {
        public static final Select INSTANCE = new Select();

        private Select() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Select);
        }

        public final int hashCode() {
            return 364061448;
        }

        public final String toString() {
            return "Select";
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    public static final class TakePhoto implements GovernmentIdPage {
        public final int pageIndex;

        public TakePhoto(int i2) {
            this.pageIndex = i2;
        }

        public static TakePhoto copy$default(TakePhoto takePhoto, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = takePhoto.pageIndex;
            }
            takePhoto.getClass();
            return new TakePhoto(i2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TakePhoto) && this.pageIndex == ((TakePhoto) obj).pageIndex;
        }

        public final int hashCode() {
            return Integer.hashCode(this.pageIndex);
        }

        public final String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.pageIndex, "TakePhoto(pageIndex=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }
}
