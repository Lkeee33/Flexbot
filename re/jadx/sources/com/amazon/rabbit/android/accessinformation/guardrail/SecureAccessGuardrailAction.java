package com.amazon.rabbit.android.accessinformation.guardrail;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.accessinformation.api.guardrail.GuardrailAccessInformation;
import com.amazon.rabbit.android.accessinformation.api.guardrail.modal.data.AccessGuardrailRDSModalType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureAccessGuardrailInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/guardrail/SecureAccessGuardrailAction;", "", "ShowGuardrail", "ProceedToNextStep", "Lcom/amazon/rabbit/android/accessinformation/guardrail/SecureAccessGuardrailAction$ProceedToNextStep;", "Lcom/amazon/rabbit/android/accessinformation/guardrail/SecureAccessGuardrailAction$ShowGuardrail;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SecureAccessGuardrailAction {

    /* JADX INFO: compiled from: SecureAccessGuardrailInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/guardrail/SecureAccessGuardrailAction$ProceedToNextStep;", "Lcom/amazon/rabbit/android/accessinformation/guardrail/SecureAccessGuardrailAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ProceedToNextStep implements SecureAccessGuardrailAction {
        public static final int $stable = 0;
        public static final ProceedToNextStep INSTANCE = new ProceedToNextStep();

        private ProceedToNextStep() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ProceedToNextStep);
        }

        public int hashCode() {
            return -1285529159;
        }

        public String toString() {
            return "ProceedToNextStep";
        }
    }

    /* JADX INFO: compiled from: SecureAccessGuardrailInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/guardrail/SecureAccessGuardrailAction$ShowGuardrail;", "Lcom/amazon/rabbit/android/accessinformation/guardrail/SecureAccessGuardrailAction;", "guardrailAccessInformation", "Lcom/amazon/rabbit/android/accessinformation/api/guardrail/GuardrailAccessInformation;", "modalType", "Lcom/amazon/rabbit/android/accessinformation/api/guardrail/modal/data/AccessGuardrailRDSModalType;", "<init>", "(Lcom/amazon/rabbit/android/accessinformation/api/guardrail/GuardrailAccessInformation;Lcom/amazon/rabbit/android/accessinformation/api/guardrail/modal/data/AccessGuardrailRDSModalType;)V", "getGuardrailAccessInformation", "()Lcom/amazon/rabbit/android/accessinformation/api/guardrail/GuardrailAccessInformation;", "getModalType", "()Lcom/amazon/rabbit/android/accessinformation/api/guardrail/modal/data/AccessGuardrailRDSModalType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowGuardrail implements SecureAccessGuardrailAction {
        public static final int $stable = 8;
        private final GuardrailAccessInformation guardrailAccessInformation;
        private final AccessGuardrailRDSModalType modalType;

        public ShowGuardrail(GuardrailAccessInformation guardrailAccessInformation, AccessGuardrailRDSModalType modalType) {
            Intrinsics.checkNotNullParameter(guardrailAccessInformation, "guardrailAccessInformation");
            Intrinsics.checkNotNullParameter(modalType, "modalType");
            this.guardrailAccessInformation = guardrailAccessInformation;
            this.modalType = modalType;
        }

        public static /* synthetic */ ShowGuardrail copy$default(ShowGuardrail showGuardrail, GuardrailAccessInformation guardrailAccessInformation, AccessGuardrailRDSModalType accessGuardrailRDSModalType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                guardrailAccessInformation = showGuardrail.guardrailAccessInformation;
            }
            if ((i2 & 2) != 0) {
                accessGuardrailRDSModalType = showGuardrail.modalType;
            }
            return showGuardrail.copy(guardrailAccessInformation, accessGuardrailRDSModalType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GuardrailAccessInformation getGuardrailAccessInformation() {
            return this.guardrailAccessInformation;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AccessGuardrailRDSModalType getModalType() {
            return this.modalType;
        }

        public final ShowGuardrail copy(GuardrailAccessInformation guardrailAccessInformation, AccessGuardrailRDSModalType modalType) {
            Intrinsics.checkNotNullParameter(guardrailAccessInformation, "guardrailAccessInformation");
            Intrinsics.checkNotNullParameter(modalType, "modalType");
            return new ShowGuardrail(guardrailAccessInformation, modalType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowGuardrail)) {
                return false;
            }
            ShowGuardrail showGuardrail = (ShowGuardrail) other;
            return Intrinsics.areEqual(this.guardrailAccessInformation, showGuardrail.guardrailAccessInformation) && this.modalType == showGuardrail.modalType;
        }

        public final GuardrailAccessInformation getGuardrailAccessInformation() {
            return this.guardrailAccessInformation;
        }

        public final AccessGuardrailRDSModalType getModalType() {
            return this.modalType;
        }

        public int hashCode() {
            return this.modalType.hashCode() + (this.guardrailAccessInformation.hashCode() * 31);
        }

        public String toString() {
            return "ShowGuardrail(guardrailAccessInformation=" + this.guardrailAccessInformation + ", modalType=" + this.modalType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }
}
