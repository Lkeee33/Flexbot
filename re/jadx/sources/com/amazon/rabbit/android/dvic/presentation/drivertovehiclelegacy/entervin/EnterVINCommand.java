package com.amazon.rabbit.android.dvic.presentation.drivertovehiclelegacy.entervin;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterVINInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/entervin/EnterVINCommand;", "", "<init>", "()V", "ProcessInput", "DispatchInputVIN", "CancelEnter", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/entervin/EnterVINCommand$CancelEnter;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/entervin/EnterVINCommand$DispatchInputVIN;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/entervin/EnterVINCommand$ProcessInput;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EnterVINCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: EnterVINInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/entervin/EnterVINCommand$CancelEnter;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/entervin/EnterVINCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CancelEnter extends EnterVINCommand {
        public static final int $stable = 0;
        public static final CancelEnter INSTANCE = new CancelEnter();

        private CancelEnter() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: EnterVINInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/entervin/EnterVINCommand$DispatchInputVIN;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/entervin/EnterVINCommand;", "inputVIN", "", "<init>", "(Ljava/lang/String;)V", "getInputVIN", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DispatchInputVIN extends EnterVINCommand {
        public static final int $stable = 0;
        private final String inputVIN;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DispatchInputVIN(String inputVIN) {
            super(null);
            Intrinsics.checkNotNullParameter(inputVIN, "inputVIN");
            this.inputVIN = inputVIN;
        }

        public static /* synthetic */ DispatchInputVIN copy$default(DispatchInputVIN dispatchInputVIN, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = dispatchInputVIN.inputVIN;
            }
            return dispatchInputVIN.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInputVIN() {
            return this.inputVIN;
        }

        public final DispatchInputVIN copy(String inputVIN) {
            Intrinsics.checkNotNullParameter(inputVIN, "inputVIN");
            return new DispatchInputVIN(inputVIN);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DispatchInputVIN) && Intrinsics.areEqual(this.inputVIN, ((DispatchInputVIN) other).inputVIN);
        }

        public final String getInputVIN() {
            return this.inputVIN;
        }

        public int hashCode() {
            return this.inputVIN.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("DispatchInputVIN(inputVIN=", this.inputVIN, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: EnterVINInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/entervin/EnterVINCommand$ProcessInput;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/entervin/EnterVINCommand;", "inputText", "", "<init>", "(Ljava/lang/String;)V", "getInputText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ProcessInput extends EnterVINCommand {
        public static final int $stable = 0;
        private final String inputText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProcessInput(String inputText) {
            super(null);
            Intrinsics.checkNotNullParameter(inputText, "inputText");
            this.inputText = inputText;
        }

        public static /* synthetic */ ProcessInput copy$default(ProcessInput processInput, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = processInput.inputText;
            }
            return processInput.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInputText() {
            return this.inputText;
        }

        public final ProcessInput copy(String inputText) {
            Intrinsics.checkNotNullParameter(inputText, "inputText");
            return new ProcessInput(inputText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProcessInput) && Intrinsics.areEqual(this.inputText, ((ProcessInput) other).inputText);
        }

        public final String getInputText() {
            return this.inputText;
        }

        public int hashCode() {
            return this.inputText.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ProcessInput(inputText=", this.inputText, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private EnterVINCommand() {
    }

    public /* synthetic */ EnterVINCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
