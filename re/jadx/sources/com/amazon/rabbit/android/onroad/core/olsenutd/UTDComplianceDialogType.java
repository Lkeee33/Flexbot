package com.amazon.rabbit.android.onroad.core.olsenutd;

import a.F$$ExternalSyntheticOutline0;
import androidx.annotation.StringRes;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.R;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UTDComplianceDialogType.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0003\u0014\u0015\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u0010H\u0002j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/olsenutd/UTDComplianceDialogType;", "", "<init>", "(Ljava/lang/String;I)V", "PROACTIVE_NO_RESPONSE", "PROACTIVE_NO_RESPONSE_OTP", "PROACTIVE_NO_RESPONSE_AVD", "PROACTIVE_CUSTOMER_AVAILABLE", "PROACTIVE_CUSTOMER_AVAILABLE_OTP", "PROACTIVE_CUSTOMER_AVAILABLE_AVD", "LOCKED_CHAT", "REACTIVE_WAITING", "REACTIVE_WAITING_OTP", "REACTIVE_WAITING_AVD", "REACTIVE_COMPLIANCE_LOGGED", "toContent", "Lcom/amazon/rabbit/android/onroad/core/olsenutd/UTDComplianceDialogType$Content;", "proactiveNoResponseContent", "proactiveCustomerAvailableContent", "reactiveWaitingContent", "CtaType", "CtaAction", "Content", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum UTDComplianceDialogType {
    PROACTIVE_NO_RESPONSE,
    PROACTIVE_NO_RESPONSE_OTP,
    PROACTIVE_NO_RESPONSE_AVD,
    PROACTIVE_CUSTOMER_AVAILABLE,
    PROACTIVE_CUSTOMER_AVAILABLE_OTP,
    PROACTIVE_CUSTOMER_AVAILABLE_AVD,
    LOCKED_CHAT,
    REACTIVE_WAITING,
    REACTIVE_WAITING_OTP,
    REACTIVE_WAITING_AVD,
    REACTIVE_COMPLIANCE_LOGGED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: UTDComplianceDialogType.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/olsenutd/UTDComplianceDialogType$Content;", "", "title", "", ExtendedNewsfeedRow.BODY, "primaryCta", "Lcom/amazon/rabbit/android/onroad/core/olsenutd/UTDComplianceDialogType$CtaAction;", "secondaryCta", "<init>", "(IILcom/amazon/rabbit/android/onroad/core/olsenutd/UTDComplianceDialogType$CtaAction;Lcom/amazon/rabbit/android/onroad/core/olsenutd/UTDComplianceDialogType$CtaAction;)V", "getTitle", "()I", "getBody", "getPrimaryCta", "()Lcom/amazon/rabbit/android/onroad/core/olsenutd/UTDComplianceDialogType$CtaAction;", "getSecondaryCta", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Content {
        private final int body;
        private final CtaAction primaryCta;
        private final CtaAction secondaryCta;
        private final int title;

        public Content(@StringRes int i2, @StringRes int i3, CtaAction primaryCta, CtaAction secondaryCta) {
            Intrinsics.checkNotNullParameter(primaryCta, "primaryCta");
            Intrinsics.checkNotNullParameter(secondaryCta, "secondaryCta");
            this.title = i2;
            this.body = i3;
            this.primaryCta = primaryCta;
            this.secondaryCta = secondaryCta;
        }

        public static /* synthetic */ Content copy$default(Content content, int i2, int i3, CtaAction ctaAction, CtaAction ctaAction2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = content.title;
            }
            if ((i4 & 2) != 0) {
                i3 = content.body;
            }
            if ((i4 & 4) != 0) {
                ctaAction = content.primaryCta;
            }
            if ((i4 & 8) != 0) {
                ctaAction2 = content.secondaryCta;
            }
            return content.copy(i2, i3, ctaAction, ctaAction2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final CtaAction getPrimaryCta() {
            return this.primaryCta;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final CtaAction getSecondaryCta() {
            return this.secondaryCta;
        }

        public final Content copy(@StringRes int title, @StringRes int body, CtaAction primaryCta, CtaAction secondaryCta) {
            Intrinsics.checkNotNullParameter(primaryCta, "primaryCta");
            Intrinsics.checkNotNullParameter(secondaryCta, "secondaryCta");
            return new Content(title, body, primaryCta, secondaryCta);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return this.title == content.title && this.body == content.body && Intrinsics.areEqual(this.primaryCta, content.primaryCta) && Intrinsics.areEqual(this.secondaryCta, content.secondaryCta);
        }

        public final int getBody() {
            return this.body;
        }

        public final CtaAction getPrimaryCta() {
            return this.primaryCta;
        }

        public final CtaAction getSecondaryCta() {
            return this.secondaryCta;
        }

        public final int getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.secondaryCta.hashCode() + ((this.primaryCta.hashCode() + F$$ExternalSyntheticOutline0.m(this.body, Integer.hashCode(this.title) * 31, 31)) * 31);
        }

        public String toString() {
            int i2 = this.title;
            int i3 = this.body;
            CtaAction ctaAction = this.primaryCta;
            CtaAction ctaAction2 = this.secondaryCta;
            StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("Content(title=", i2, ", body=", i3, ", primaryCta=");
            sbM.append(ctaAction);
            sbM.append(", secondaryCta=");
            sbM.append(ctaAction2);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: UTDComplianceDialogType.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/olsenutd/UTDComplianceDialogType$CtaAction;", "", "label", "", "action", "Lcom/amazon/rabbit/android/onroad/core/olsenutd/UTDComplianceDialogType$CtaType;", "<init>", "(ILcom/amazon/rabbit/android/onroad/core/olsenutd/UTDComplianceDialogType$CtaType;)V", "getLabel", "()I", "getAction", "()Lcom/amazon/rabbit/android/onroad/core/olsenutd/UTDComplianceDialogType$CtaType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CtaAction {
        private final CtaType action;
        private final int label;

        public CtaAction(@StringRes int i2, CtaType action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.label = i2;
            this.action = action;
        }

        public static /* synthetic */ CtaAction copy$default(CtaAction ctaAction, int i2, CtaType ctaType, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = ctaAction.label;
            }
            if ((i3 & 2) != 0) {
                ctaType = ctaAction.action;
            }
            return ctaAction.copy(i2, ctaType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CtaType getAction() {
            return this.action;
        }

        public final CtaAction copy(@StringRes int label, CtaType action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new CtaAction(label, action);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CtaAction)) {
                return false;
            }
            CtaAction ctaAction = (CtaAction) other;
            return this.label == ctaAction.label && this.action == ctaAction.action;
        }

        public final CtaType getAction() {
            return this.action;
        }

        public final int getLabel() {
            return this.label;
        }

        public int hashCode() {
            return this.action.hashCode() + (Integer.hashCode(this.label) * 31);
        }

        public String toString() {
            return "CtaAction(label=" + this.label + ", action=" + this.action + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: UTDComplianceDialogType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/olsenutd/UTDComplianceDialogType$CtaType;", "", "<init>", "(Ljava/lang/String;I)V", "DISMISS", "CALL_CUSTOMER", "TEXT_CUSTOMER", "VIEW_MESSAGE", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum CtaType {
        DISMISS,
        CALL_CUSTOMER,
        TEXT_CUSTOMER,
        VIEW_MESSAGE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<CtaType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: UTDComplianceDialogType.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UTDComplianceDialogType.values().length];
            try {
                iArr[UTDComplianceDialogType.PROACTIVE_NO_RESPONSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UTDComplianceDialogType.PROACTIVE_NO_RESPONSE_OTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UTDComplianceDialogType.PROACTIVE_NO_RESPONSE_AVD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UTDComplianceDialogType.PROACTIVE_CUSTOMER_AVAILABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[UTDComplianceDialogType.PROACTIVE_CUSTOMER_AVAILABLE_OTP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[UTDComplianceDialogType.PROACTIVE_CUSTOMER_AVAILABLE_AVD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[UTDComplianceDialogType.LOCKED_CHAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[UTDComplianceDialogType.REACTIVE_WAITING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[UTDComplianceDialogType.REACTIVE_WAITING_OTP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[UTDComplianceDialogType.REACTIVE_WAITING_AVD.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[UTDComplianceDialogType.REACTIVE_COMPLIANCE_LOGGED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<UTDComplianceDialogType> getEntries() {
        return $ENTRIES;
    }

    private final Content proactiveCustomerAvailableContent() {
        int i2;
        int i3 = R.string.utd_compliance_proactive_customer_available_title;
        int i4 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i4 != 5) {
            i2 = i4 != 6 ? R.string.utd_compliance_proactive_customer_available_body : R.string.utd_compliance_proactive_customer_available_avd_body;
        } else {
            i2 = R.string.utd_compliance_proactive_customer_available_otp_body;
        }
        return new Content(i3, i2, new CtaAction(R.string.utd_compliance_call_customer, CtaType.CALL_CUSTOMER), new CtaAction(R.string.utd_compliance_text_customer, CtaType.TEXT_CUSTOMER));
    }

    private final Content proactiveNoResponseContent() {
        int i2;
        int i3 = R.string.utd_compliance_proactive_no_response_title;
        int i4 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i4 != 2) {
            i2 = i4 != 3 ? R.string.utd_compliance_proactive_no_response_body : R.string.utd_compliance_proactive_no_response_avd_body;
        } else {
            i2 = R.string.utd_compliance_proactive_no_response_otp_body;
        }
        return new Content(i3, i2, new CtaAction(R.string.utd_compliance_ok, CtaType.DISMISS), new CtaAction(R.string.utd_compliance_view_message, CtaType.VIEW_MESSAGE));
    }

    private final Content reactiveWaitingContent() {
        int i2;
        int i3 = R.string.utd_compliance_reactive_waiting_title;
        int i4 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i4 != 9) {
            i2 = i4 != 10 ? R.string.utd_compliance_reactive_waiting_body : R.string.utd_compliance_reactive_waiting_avd_body;
        } else {
            i2 = R.string.utd_compliance_reactive_waiting_otp_body;
        }
        return new Content(i3, i2, new CtaAction(R.string.utd_compliance_view_message, CtaType.VIEW_MESSAGE), new CtaAction(R.string.utd_compliance_call_customer, CtaType.CALL_CUSTOMER));
    }

    public final Content toContent() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 2:
            case 3:
                return proactiveNoResponseContent();
            case 4:
            case 5:
            case 6:
                return proactiveCustomerAvailableContent();
            case 7:
                return new Content(R.string.utd_compliance_locked_chat_title, R.string.utd_compliance_locked_chat_body, new CtaAction(R.string.utd_compliance_view_message, CtaType.VIEW_MESSAGE), new CtaAction(R.string.utd_compliance_call_customer, CtaType.CALL_CUSTOMER));
            case 8:
            case 9:
            case 10:
                return reactiveWaitingContent();
            case 11:
                return new Content(R.string.utd_compliance_reactive_logged_title, R.string.utd_compliance_reactive_logged_body, new CtaAction(R.string.utd_compliance_ok, CtaType.DISMISS), new CtaAction(R.string.utd_compliance_view_message, CtaType.VIEW_MESSAGE));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
