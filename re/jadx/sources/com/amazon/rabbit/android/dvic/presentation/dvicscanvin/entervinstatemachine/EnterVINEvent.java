package com.amazon.rabbit.android.dvic.presentation.dvicscanvin.entervinstatemachine;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterVINStateMachineInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINEvent;", "", "<init>", "()V", "TextEntered", "ValidVINEntered", "InvalidVINEntered", "BackPressed", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINEvent$BackPressed;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINEvent$InvalidVINEntered;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINEvent$TextEntered;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINEvent$ValidVINEntered;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EnterVINEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: EnterVINStateMachineInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINEvent$BackPressed;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BackPressed extends EnterVINEvent {
        public static final int $stable = 0;
        public static final BackPressed INSTANCE = new BackPressed();

        private BackPressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: EnterVINStateMachineInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINEvent$InvalidVINEntered;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINEvent;", "inputVIN", "", "inputVINFormat", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINViewState$InputVINFormat;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINViewState$InputVINFormat;)V", "getInputVIN", "()Ljava/lang/String;", "getInputVINFormat", "()Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINViewState$InputVINFormat;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InvalidVINEntered extends EnterVINEvent {
        public static final int $stable = 0;
        private final String inputVIN;
        private final EnterVINViewState.InputVINFormat inputVINFormat;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InvalidVINEntered(String inputVIN, EnterVINViewState.InputVINFormat inputVINFormat) {
            super(null);
            Intrinsics.checkNotNullParameter(inputVIN, "inputVIN");
            Intrinsics.checkNotNullParameter(inputVINFormat, "inputVINFormat");
            this.inputVIN = inputVIN;
            this.inputVINFormat = inputVINFormat;
        }

        public static /* synthetic */ InvalidVINEntered copy$default(InvalidVINEntered invalidVINEntered, String str, EnterVINViewState.InputVINFormat inputVINFormat, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = invalidVINEntered.inputVIN;
            }
            if ((i2 & 2) != 0) {
                inputVINFormat = invalidVINEntered.inputVINFormat;
            }
            return invalidVINEntered.copy(str, inputVINFormat);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInputVIN() {
            return this.inputVIN;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final EnterVINViewState.InputVINFormat getInputVINFormat() {
            return this.inputVINFormat;
        }

        public final InvalidVINEntered copy(String inputVIN, EnterVINViewState.InputVINFormat inputVINFormat) {
            Intrinsics.checkNotNullParameter(inputVIN, "inputVIN");
            Intrinsics.checkNotNullParameter(inputVINFormat, "inputVINFormat");
            return new InvalidVINEntered(inputVIN, inputVINFormat);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InvalidVINEntered)) {
                return false;
            }
            InvalidVINEntered invalidVINEntered = (InvalidVINEntered) other;
            return Intrinsics.areEqual(this.inputVIN, invalidVINEntered.inputVIN) && this.inputVINFormat == invalidVINEntered.inputVINFormat;
        }

        public final String getInputVIN() {
            return this.inputVIN;
        }

        public final EnterVINViewState.InputVINFormat getInputVINFormat() {
            return this.inputVINFormat;
        }

        public int hashCode() {
            return this.inputVINFormat.hashCode() + (this.inputVIN.hashCode() * 31);
        }

        public String toString() {
            return "InvalidVINEntered(inputVIN=" + this.inputVIN + ", inputVINFormat=" + this.inputVINFormat + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EnterVINStateMachineInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINEvent$TextEntered;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINEvent;", "inputText", "", "<init>", "(Ljava/lang/String;)V", "getInputText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TextEntered extends EnterVINEvent {
        public static final int $stable = 0;
        private final String inputText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TextEntered(String inputText) {
            super(null);
            Intrinsics.checkNotNullParameter(inputText, "inputText");
            this.inputText = inputText;
        }

        public static /* synthetic */ TextEntered copy$default(TextEntered textEntered, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = textEntered.inputText;
            }
            return textEntered.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInputText() {
            return this.inputText;
        }

        public final TextEntered copy(String inputText) {
            Intrinsics.checkNotNullParameter(inputText, "inputText");
            return new TextEntered(inputText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TextEntered) && Intrinsics.areEqual(this.inputText, ((TextEntered) other).inputText);
        }

        public final String getInputText() {
            return this.inputText;
        }

        public int hashCode() {
            return this.inputText.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("TextEntered(inputText=", this.inputText, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: EnterVINStateMachineInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINEvent$ValidVINEntered;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINEvent;", "inputVIN", "", "<init>", "(Ljava/lang/String;)V", "getInputVIN", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ValidVINEntered extends EnterVINEvent {
        public static final int $stable = 0;
        private final String inputVIN;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ValidVINEntered(String inputVIN) {
            super(null);
            Intrinsics.checkNotNullParameter(inputVIN, "inputVIN");
            this.inputVIN = inputVIN;
        }

        public static /* synthetic */ ValidVINEntered copy$default(ValidVINEntered validVINEntered, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = validVINEntered.inputVIN;
            }
            return validVINEntered.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInputVIN() {
            return this.inputVIN;
        }

        public final ValidVINEntered copy(String inputVIN) {
            Intrinsics.checkNotNullParameter(inputVIN, "inputVIN");
            return new ValidVINEntered(inputVIN);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ValidVINEntered) && Intrinsics.areEqual(this.inputVIN, ((ValidVINEntered) other).inputVIN);
        }

        public final String getInputVIN() {
            return this.inputVIN;
        }

        public int hashCode() {
            return this.inputVIN.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ValidVINEntered(inputVIN=", this.inputVIN, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private EnterVINEvent() {
    }

    public /* synthetic */ EnterVINEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
