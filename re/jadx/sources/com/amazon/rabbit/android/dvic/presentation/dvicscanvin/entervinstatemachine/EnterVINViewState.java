package com.amazon.rabbit.android.dvic.presentation.dvicscanvin.entervinstatemachine;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterVINStateMachineInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINViewState;", "", "inputVINFormat", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINViewState$InputVINFormat;", "networkConnectionError", "", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINViewState$InputVINFormat;Z)V", "getInputVINFormat", "()Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINViewState$InputVINFormat;", "getNetworkConnectionError", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "InputVINFormat", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EnterVINViewState {
    public static final int $stable = 0;
    private final InputVINFormat inputVINFormat;
    private final boolean networkConnectionError;

    /* JADX INFO: compiled from: EnterVINStateMachineInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/entervinstatemachine/EnterVINViewState$InputVINFormat;", "", "<init>", "(Ljava/lang/String;I)V", "VALID", "LENGTH_NOT_MATCH", "INVALID_CHARACTER", "RESET", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum InputVINFormat {
        VALID,
        LENGTH_NOT_MATCH,
        INVALID_CHARACTER,
        RESET;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<InputVINFormat> getEntries() {
            return $ENTRIES;
        }
    }

    public EnterVINViewState(InputVINFormat inputVINFormat, boolean z2) {
        Intrinsics.checkNotNullParameter(inputVINFormat, "inputVINFormat");
        this.inputVINFormat = inputVINFormat;
        this.networkConnectionError = z2;
    }

    public /* synthetic */ EnterVINViewState(InputVINFormat inputVINFormat, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(inputVINFormat, (i2 & 2) != 0 ? false : z2);
    }

    public static /* synthetic */ EnterVINViewState copy$default(EnterVINViewState enterVINViewState, InputVINFormat inputVINFormat, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            inputVINFormat = enterVINViewState.inputVINFormat;
        }
        if ((i2 & 2) != 0) {
            z2 = enterVINViewState.networkConnectionError;
        }
        return enterVINViewState.copy(inputVINFormat, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InputVINFormat getInputVINFormat() {
        return this.inputVINFormat;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getNetworkConnectionError() {
        return this.networkConnectionError;
    }

    public final EnterVINViewState copy(InputVINFormat inputVINFormat, boolean networkConnectionError) {
        Intrinsics.checkNotNullParameter(inputVINFormat, "inputVINFormat");
        return new EnterVINViewState(inputVINFormat, networkConnectionError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnterVINViewState)) {
            return false;
        }
        EnterVINViewState enterVINViewState = (EnterVINViewState) other;
        return this.inputVINFormat == enterVINViewState.inputVINFormat && this.networkConnectionError == enterVINViewState.networkConnectionError;
    }

    public final InputVINFormat getInputVINFormat() {
        return this.inputVINFormat;
    }

    public final boolean getNetworkConnectionError() {
        return this.networkConnectionError;
    }

    public int hashCode() {
        return Boolean.hashCode(this.networkConnectionError) + (this.inputVINFormat.hashCode() * 31);
    }

    public String toString() {
        return "EnterVINViewState(inputVINFormat=" + this.inputVINFormat + ", networkConnectionError=" + this.networkConnectionError + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
