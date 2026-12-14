package com.citibox.devices.domain.models;

import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OperationResponseDomainModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/citibox/devices/domain/models/OperationResponseDomainModel;", "", "()V", "Continue", "End", "FirmwareUpdated", "UpdateFirmware", "UpdatingFirmware", "Lcom/citibox/devices/domain/models/OperationResponseDomainModel$Continue;", "Lcom/citibox/devices/domain/models/OperationResponseDomainModel$End;", "Lcom/citibox/devices/domain/models/OperationResponseDomainModel$FirmwareUpdated;", "Lcom/citibox/devices/domain/models/OperationResponseDomainModel$UpdateFirmware;", "Lcom/citibox/devices/domain/models/OperationResponseDomainModel$UpdatingFirmware;", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class OperationResponseDomainModel {

    /* JADX INFO: compiled from: OperationResponseDomainModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/citibox/devices/domain/models/OperationResponseDomainModel$Continue;", "Lcom/citibox/devices/domain/models/OperationResponseDomainModel;", LocationCadenceMessageParser.KEY_COMMAND, "", "state", "Lcom/citibox/devices/domain/models/OperationState;", "([BLcom/citibox/devices/domain/models/OperationState;)V", "getCommand", "()[B", "getState", "()Lcom/citibox/devices/domain/models/OperationState;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Continue extends OperationResponseDomainModel {
        public final byte[] command;
        public final OperationState state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Continue(byte[] command, OperationState state) {
            super(null);
            Intrinsics.checkNotNullParameter(command, "command");
            Intrinsics.checkNotNullParameter(state, "state");
            this.command = command;
            this.state = state;
        }

        public static /* synthetic */ Continue copy$default(Continue r0, byte[] bArr, OperationState operationState, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bArr = r0.command;
            }
            if ((i2 & 2) != 0) {
                operationState = r0.state;
            }
            return r0.copy(bArr, operationState);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getCommand() {
            return this.command;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OperationState getState() {
            return this.state;
        }

        public final Continue copy(byte[] command, OperationState state) {
            Intrinsics.checkNotNullParameter(command, "command");
            Intrinsics.checkNotNullParameter(state, "state");
            return new Continue(command, state);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(Continue.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.citibox.devices.domain.models.OperationResponseDomainModel.Continue");
            Continue r5 = (Continue) other;
            return Arrays.equals(this.command, r5.command) && this.state == r5.state;
        }

        public final byte[] getCommand() {
            return this.command;
        }

        public final OperationState getState() {
            return this.state;
        }

        public int hashCode() {
            return Arrays.hashCode(this.command);
        }

        public String toString() {
            return "Continue(command=" + Arrays.toString(this.command) + ", state=" + this.state + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: OperationResponseDomainModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/citibox/devices/domain/models/OperationResponseDomainModel$End;", "Lcom/citibox/devices/domain/models/OperationResponseDomainModel;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class End extends OperationResponseDomainModel {
        public static final End INSTANCE = new End();

        private End() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof End);
        }

        public int hashCode() {
            return -1101960064;
        }

        public String toString() {
            return "End";
        }
    }

    /* JADX INFO: compiled from: OperationResponseDomainModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/citibox/devices/domain/models/OperationResponseDomainModel$FirmwareUpdated;", "Lcom/citibox/devices/domain/models/OperationResponseDomainModel;", "operationId", "", "(Ljava/lang/String;)V", "getOperationId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class FirmwareUpdated extends OperationResponseDomainModel {
        public final String operationId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FirmwareUpdated(String operationId) {
            super(null);
            Intrinsics.checkNotNullParameter(operationId, "operationId");
            this.operationId = operationId;
        }

        public static /* synthetic */ FirmwareUpdated copy$default(FirmwareUpdated firmwareUpdated, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = firmwareUpdated.operationId;
            }
            return firmwareUpdated.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOperationId() {
            return this.operationId;
        }

        public final FirmwareUpdated copy(String operationId) {
            Intrinsics.checkNotNullParameter(operationId, "operationId");
            return new FirmwareUpdated(operationId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FirmwareUpdated) && Intrinsics.areEqual(this.operationId, ((FirmwareUpdated) other).operationId);
        }

        public final String getOperationId() {
            return this.operationId;
        }

        public int hashCode() {
            return this.operationId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("FirmwareUpdated(operationId=", this.operationId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: OperationResponseDomainModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0005H\u0016J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/citibox/devices/domain/models/OperationResponseDomainModel$UpdateFirmware;", "Lcom/citibox/devices/domain/models/OperationResponseDomainModel;", "fileBytes", "", "total", "", "remaining", "([BII)V", "getFileBytes", "()[B", "getRemaining", "()I", "getTotal", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class UpdateFirmware extends OperationResponseDomainModel {
        public final byte[] fileBytes;
        public final int remaining;
        public final int total;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateFirmware(byte[] fileBytes, int i2, int i3) {
            super(null);
            Intrinsics.checkNotNullParameter(fileBytes, "fileBytes");
            this.fileBytes = fileBytes;
            this.total = i2;
            this.remaining = i3;
        }

        public static /* synthetic */ UpdateFirmware copy$default(UpdateFirmware updateFirmware, byte[] bArr, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                bArr = updateFirmware.fileBytes;
            }
            if ((i4 & 2) != 0) {
                i2 = updateFirmware.total;
            }
            if ((i4 & 4) != 0) {
                i3 = updateFirmware.remaining;
            }
            return updateFirmware.copy(bArr, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getFileBytes() {
            return this.fileBytes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTotal() {
            return this.total;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getRemaining() {
            return this.remaining;
        }

        public final UpdateFirmware copy(byte[] fileBytes, int total, int remaining) {
            Intrinsics.checkNotNullParameter(fileBytes, "fileBytes");
            return new UpdateFirmware(fileBytes, total, remaining);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(UpdateFirmware.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.citibox.devices.domain.models.OperationResponseDomainModel.UpdateFirmware");
            return Arrays.equals(this.fileBytes, ((UpdateFirmware) other).fileBytes);
        }

        public final byte[] getFileBytes() {
            return this.fileBytes;
        }

        public final int getRemaining() {
            return this.remaining;
        }

        public final int getTotal() {
            return this.total;
        }

        public int hashCode() {
            return Arrays.hashCode(this.fileBytes);
        }

        public String toString() {
            return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.remaining, AudioConfigUtil$$ExternalSyntheticOutline1.m(this.total, "UpdateFirmware(fileBytes=", Arrays.toString(this.fileBytes), ", total=", ", remaining="));
        }
    }

    /* JADX INFO: compiled from: OperationResponseDomainModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/citibox/devices/domain/models/OperationResponseDomainModel$UpdatingFirmware;", "Lcom/citibox/devices/domain/models/OperationResponseDomainModel;", "operationId", "", "(Ljava/lang/String;)V", "getOperationId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class UpdatingFirmware extends OperationResponseDomainModel {
        public final String operationId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdatingFirmware(String operationId) {
            super(null);
            Intrinsics.checkNotNullParameter(operationId, "operationId");
            this.operationId = operationId;
        }

        public static /* synthetic */ UpdatingFirmware copy$default(UpdatingFirmware updatingFirmware, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = updatingFirmware.operationId;
            }
            return updatingFirmware.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOperationId() {
            return this.operationId;
        }

        public final UpdatingFirmware copy(String operationId) {
            Intrinsics.checkNotNullParameter(operationId, "operationId");
            return new UpdatingFirmware(operationId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdatingFirmware) && Intrinsics.areEqual(this.operationId, ((UpdatingFirmware) other).operationId);
        }

        public final String getOperationId() {
            return this.operationId;
        }

        public int hashCode() {
            return this.operationId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("UpdatingFirmware(operationId=", this.operationId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private OperationResponseDomainModel() {
    }

    public /* synthetic */ OperationResponseDomainModel(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
