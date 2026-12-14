package com.withpersona.sdk2.inquiry.shared.external_inquiry_controller;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.core.content.LocusIdCompat$$ExternalSyntheticOutline0;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InquiryPage.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/InquiryPage;", "", "<init>", "()V", "Ui", "CreateReusablePersona", "VerifyReusablePersona", "ScanNfc", "Document", "Selfie", "GovernmentId", "Integration", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/InquiryPage$CreateReusablePersona;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/InquiryPage$Document;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/InquiryPage$GovernmentId;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/InquiryPage$Integration;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/InquiryPage$ScanNfc;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/InquiryPage$Selfie;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/InquiryPage$Ui;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/InquiryPage$VerifyReusablePersona;", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class InquiryPage {

    /* JADX INFO: compiled from: InquiryPage.kt */
    public static final class CreateReusablePersona extends InquiryPage {
        public final String stepName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreateReusablePersona(String stepName) {
            super(0);
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            this.stepName = stepName;
        }

        public static CreateReusablePersona copy$default(CreateReusablePersona createReusablePersona, String stepName, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stepName = createReusablePersona.stepName;
            }
            createReusablePersona.getClass();
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            return new CreateReusablePersona(stepName);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof CreateReusablePersona) && Intrinsics.areEqual(this.stepName, ((CreateReusablePersona) obj).stepName);
        }

        @Override // com.withpersona.sdk2.inquiry.shared.external_inquiry_controller.InquiryPage
        public final String getStepName() {
            return this.stepName;
        }

        public final int hashCode() {
            return this.stepName.hashCode();
        }

        @Override // com.withpersona.sdk2.inquiry.shared.external_inquiry_controller.InquiryPage
        public final String toString() {
            return "/inquiry/verify-with-persona/passkey-registration";
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    public static final class Document extends InquiryPage {
        public final String stepName;
        public final DocumentPage subPage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Document(String stepName, DocumentPage subPage) {
            super(0);
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            Intrinsics.checkNotNullParameter(subPage, "subPage");
            this.stepName = stepName;
            this.subPage = subPage;
        }

        public static Document copy$default(Document document, String stepName, DocumentPage subPage, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stepName = document.stepName;
            }
            if ((i2 & 2) != 0) {
                subPage = document.subPage;
            }
            document.getClass();
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            Intrinsics.checkNotNullParameter(subPage, "subPage");
            return new Document(stepName, subPage);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Document)) {
                return false;
            }
            Document document = (Document) obj;
            return Intrinsics.areEqual(this.stepName, document.stepName) && Intrinsics.areEqual(this.subPage, document.subPage);
        }

        @Override // com.withpersona.sdk2.inquiry.shared.external_inquiry_controller.InquiryPage
        public final String getStepName() {
            return this.stepName;
        }

        public final int hashCode() {
            return this.subPage.hashCode() + (this.stepName.hashCode() * 31);
        }

        @Override // com.withpersona.sdk2.inquiry.shared.external_inquiry_controller.InquiryPage
        public final String toString() {
            String str;
            DocumentPage.Pending pending = DocumentPage.Pending.INSTANCE;
            DocumentPage documentPage = this.subPage;
            if (Intrinsics.areEqual(documentPage, pending)) {
                str = "pending";
            } else if (Intrinsics.areEqual(documentPage, DocumentPage.Prompt.INSTANCE)) {
                str = "prompt";
            } else if (Intrinsics.areEqual(documentPage, DocumentPage.Review.INSTANCE)) {
                str = "review";
            } else {
                if (!Intrinsics.areEqual(documentPage, DocumentPage.TakePhoto.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "capture";
            }
            return "/inquiry/documents/".concat(str);
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    public static final class GovernmentId extends InquiryPage {
        public final String stepName;
        public final GovernmentIdPage subPage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GovernmentId(String stepName, GovernmentIdPage subPage) {
            super(0);
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            Intrinsics.checkNotNullParameter(subPage, "subPage");
            this.stepName = stepName;
            this.subPage = subPage;
        }

        public static GovernmentId copy$default(GovernmentId governmentId, String stepName, GovernmentIdPage subPage, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stepName = governmentId.stepName;
            }
            if ((i2 & 2) != 0) {
                subPage = governmentId.subPage;
            }
            governmentId.getClass();
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            Intrinsics.checkNotNullParameter(subPage, "subPage");
            return new GovernmentId(stepName, subPage);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GovernmentId)) {
                return false;
            }
            GovernmentId governmentId = (GovernmentId) obj;
            return Intrinsics.areEqual(this.stepName, governmentId.stepName) && Intrinsics.areEqual(this.subPage, governmentId.subPage);
        }

        @Override // com.withpersona.sdk2.inquiry.shared.external_inquiry_controller.InquiryPage
        public final String getStepName() {
            return this.stepName;
        }

        public final int hashCode() {
            return this.subPage.hashCode() + (this.stepName.hashCode() * 31);
        }

        @Override // com.withpersona.sdk2.inquiry.shared.external_inquiry_controller.InquiryPage
        public final String toString() {
            String strM;
            GovernmentIdPage.AutoClassificationFailure autoClassificationFailure = GovernmentIdPage.AutoClassificationFailure.INSTANCE;
            GovernmentIdPage governmentIdPage = this.subPage;
            if (Intrinsics.areEqual(governmentIdPage, autoClassificationFailure)) {
                strM = "autoclassification-failure";
            } else if (Intrinsics.areEqual(governmentIdPage, GovernmentIdPage.AutoClassificationSelect.INSTANCE)) {
                strM = "autoclassification-select";
            } else if (Intrinsics.areEqual(governmentIdPage, GovernmentIdPage.Select.INSTANCE)) {
                strM = "select";
            } else if (Intrinsics.areEqual(governmentIdPage, GovernmentIdPage.Pending.INSTANCE)) {
                strM = "pending";
            } else if (governmentIdPage instanceof GovernmentIdPage.Check) {
                strM = LocusIdCompat$$ExternalSyntheticOutline0.m(((GovernmentIdPage.Check) governmentIdPage).pageIndex, "/check");
            } else if (governmentIdPage instanceof GovernmentIdPage.CheckUpload) {
                strM = LocusIdCompat$$ExternalSyntheticOutline0.m(((GovernmentIdPage.CheckUpload) governmentIdPage).pageIndex, "/check-upload");
            } else if (governmentIdPage instanceof GovernmentIdPage.Prompt) {
                strM = LocusIdCompat$$ExternalSyntheticOutline0.m(((GovernmentIdPage.Prompt) governmentIdPage).pageIndex, "/prompt");
            } else if (governmentIdPage instanceof GovernmentIdPage.TakePhoto) {
                strM = LocusIdCompat$$ExternalSyntheticOutline0.m(((GovernmentIdPage.TakePhoto) governmentIdPage).pageIndex, "/capture");
            } else {
                if (!Intrinsics.areEqual(governmentIdPage, GovernmentIdPage.Restart.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                strM = "restart";
            }
            return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("/inquiry/government-id/", strM);
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    public static final class Integration extends InquiryPage {
        public final String stepName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Integration(String stepName) {
            super(0);
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            this.stepName = stepName;
        }

        public static Integration copy$default(Integration integration, String stepName, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stepName = integration.stepName;
            }
            integration.getClass();
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            return new Integration(stepName);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Integration) && Intrinsics.areEqual(this.stepName, ((Integration) obj).stepName);
        }

        @Override // com.withpersona.sdk2.inquiry.shared.external_inquiry_controller.InquiryPage
        public final String getStepName() {
            return this.stepName;
        }

        public final int hashCode() {
            return this.stepName.hashCode();
        }

        @Override // com.withpersona.sdk2.inquiry.shared.external_inquiry_controller.InquiryPage
        public final String toString() {
            return "/inquiry/integration";
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    public static final class ScanNfc extends InquiryPage {
        public final String stepName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScanNfc(String stepName) {
            super(0);
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            this.stepName = stepName;
        }

        public static ScanNfc copy$default(ScanNfc scanNfc, String stepName, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stepName = scanNfc.stepName;
            }
            scanNfc.getClass();
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            return new ScanNfc(stepName);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ScanNfc) && Intrinsics.areEqual(this.stepName, ((ScanNfc) obj).stepName);
        }

        @Override // com.withpersona.sdk2.inquiry.shared.external_inquiry_controller.InquiryPage
        public final String getStepName() {
            return this.stepName;
        }

        public final int hashCode() {
            return this.stepName.hashCode();
        }

        @Override // com.withpersona.sdk2.inquiry.shared.external_inquiry_controller.InquiryPage
        public final String toString() {
            return "/inquiry/scan-nfc";
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    public static final class Selfie extends InquiryPage {
        public final String stepName;
        public final SelfiePage subPage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Selfie(String stepName, SelfiePage subPage) {
            super(0);
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            Intrinsics.checkNotNullParameter(subPage, "subPage");
            this.stepName = stepName;
            this.subPage = subPage;
        }

        public static Selfie copy$default(Selfie selfie, String stepName, SelfiePage subPage, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stepName = selfie.stepName;
            }
            if ((i2 & 2) != 0) {
                subPage = selfie.subPage;
            }
            selfie.getClass();
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            Intrinsics.checkNotNullParameter(subPage, "subPage");
            return new Selfie(stepName, subPage);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Selfie)) {
                return false;
            }
            Selfie selfie = (Selfie) obj;
            return Intrinsics.areEqual(this.stepName, selfie.stepName) && Intrinsics.areEqual(this.subPage, selfie.subPage);
        }

        @Override // com.withpersona.sdk2.inquiry.shared.external_inquiry_controller.InquiryPage
        public final String getStepName() {
            return this.stepName;
        }

        public final int hashCode() {
            return this.subPage.hashCode() + (this.stepName.hashCode() * 31);
        }

        @Override // com.withpersona.sdk2.inquiry.shared.external_inquiry_controller.InquiryPage
        public final String toString() {
            String strM;
            SelfiePage.FinalizeVideo finalizeVideo = SelfiePage.FinalizeVideo.INSTANCE;
            SelfiePage selfiePage = this.subPage;
            if (Intrinsics.areEqual(selfiePage, finalizeVideo)) {
                strM = "finalize-video";
            } else if (Intrinsics.areEqual(selfiePage, SelfiePage.Pending.INSTANCE)) {
                strM = "pending";
            } else if (Intrinsics.areEqual(selfiePage, SelfiePage.Prompt.INSTANCE)) {
                strM = "prompt";
            } else if (selfiePage instanceof SelfiePage.LeadInAnimation) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(((SelfiePage.LeadInAnimation) selfiePage).pose, "/capture-lead-in-animation");
            } else if (selfiePage instanceof SelfiePage.TakePhoto) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(((SelfiePage.TakePhoto) selfiePage).pose, "/capture");
            } else {
                if (!Intrinsics.areEqual(selfiePage, SelfiePage.CheckUpload.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                strM = "check";
            }
            return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("/inquiry/selfie/", strM);
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    public static final class Ui extends InquiryPage {
        public final String stepName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ui(String stepName) {
            super(0);
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            this.stepName = stepName;
        }

        public static Ui copy$default(Ui ui, String stepName, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stepName = ui.stepName;
            }
            ui.getClass();
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            return new Ui(stepName);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Ui) && Intrinsics.areEqual(this.stepName, ((Ui) obj).stepName);
        }

        @Override // com.withpersona.sdk2.inquiry.shared.external_inquiry_controller.InquiryPage
        public final String getStepName() {
            return this.stepName;
        }

        public final int hashCode() {
            return this.stepName.hashCode();
        }

        @Override // com.withpersona.sdk2.inquiry.shared.external_inquiry_controller.InquiryPage
        public final String toString() {
            return "/inquiry/ui";
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    public static final class VerifyReusablePersona extends InquiryPage {
        public final String stepName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VerifyReusablePersona(String stepName) {
            super(0);
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            this.stepName = stepName;
        }

        public static VerifyReusablePersona copy$default(VerifyReusablePersona verifyReusablePersona, String stepName, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stepName = verifyReusablePersona.stepName;
            }
            verifyReusablePersona.getClass();
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            return new VerifyReusablePersona(stepName);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof VerifyReusablePersona) && Intrinsics.areEqual(this.stepName, ((VerifyReusablePersona) obj).stepName);
        }

        @Override // com.withpersona.sdk2.inquiry.shared.external_inquiry_controller.InquiryPage
        public final String getStepName() {
            return this.stepName;
        }

        public final int hashCode() {
            return this.stepName.hashCode();
        }

        @Override // com.withpersona.sdk2.inquiry.shared.external_inquiry_controller.InquiryPage
        public final String toString() {
            return "/inquiry/verify-with-persona/passkey-authentication";
        }
    }

    private InquiryPage() {
    }

    public /* synthetic */ InquiryPage(int i2) {
        this();
    }

    public abstract String getStepName();

    public String toString() {
        return "/inquiry";
    }
}
