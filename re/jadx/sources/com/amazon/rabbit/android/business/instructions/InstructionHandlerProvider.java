package com.amazon.rabbit.android.business.instructions;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.instruction.client.kotlin.Instruction;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: InstructionHandlerProvider.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\b\b\u0000\u0010\u0004*\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00040\bH&J/\u0010\u0002\u001a\u0004\u0018\u0001H\u0004\"\b\b\u0000\u0010\u0004*\u00020\u00012\u0006\u0010\t\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00040\bH&¢\u0006\u0002\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/instructions/InstructionHandlerProvider;", "", "find", "", ExifInterface.GPS_DIRECTION_TRUE, "instructions", "Lcom/amazon/rabbit/instruction/client/kotlin/Instruction;", "classType", "Ljava/lang/Class;", "instruction", "handlerType", "(Lcom/amazon/rabbit/instruction/client/kotlin/Instruction;Ljava/lang/Class;)Ljava/lang/Object;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InstructionHandlerProvider {
    <T> T find(Instruction instruction, Class<T> handlerType);

    <T> List<T> find(List<Instruction> instructions, Class<T> classType);
}
