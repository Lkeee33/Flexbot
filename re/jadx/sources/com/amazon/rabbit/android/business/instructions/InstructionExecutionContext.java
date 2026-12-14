package com.amazon.rabbit.android.business.instructions;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.data.instructions.GenericAsset;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.instruction.client.kotlin.Instruction;
import com.amazon.rabbit.instruction.client.kotlin.TypeSpecificEventData;
import kotlin.Metadata;

/* JADX INFO: compiled from: InstructionExecutionContext.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0002\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u0003H&¢\u0006\u0002\u0010\u0004J(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\bH&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/instructions/InstructionExecutionContext;", "", "getInput", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/Object;", "updateStatus", "", "status", "Lcom/amazon/rabbit/instruction/client/kotlin/Instruction$Status;", "additionalData", "Lcom/amazon/rabbit/instruction/client/kotlin/TypeSpecificEventData;", "genericAsset", "Lcom/amazon/rabbit/android/data/instructions/GenericAsset;", "recordMetric", "rabbitMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "getInstructionId", "", "getInstructionStatus", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InstructionExecutionContext {

    /* JADX INFO: compiled from: InstructionExecutionContext.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void updateStatus$default(InstructionExecutionContext instructionExecutionContext, Instruction.Status status, TypeSpecificEventData typeSpecificEventData, GenericAsset genericAsset, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateStatus");
        }
        if ((i2 & 2) != 0) {
            typeSpecificEventData = null;
        }
        if ((i2 & 4) != 0) {
            genericAsset = null;
        }
        instructionExecutionContext.updateStatus(status, typeSpecificEventData, genericAsset);
    }

    <T> T getInput() throws InstructionNotSupportedException;

    String getInstructionId();

    Instruction.Status getInstructionStatus();

    void recordMetric(RabbitMetric rabbitMetric);

    void updateStatus(Instruction.Status status, TypeSpecificEventData additionalData, GenericAsset genericAsset);
}
