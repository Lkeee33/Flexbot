package com.amazon.rabbit.android.business.instructions;

import android.app.Activity;
import com.amazon.rabbit.instruction.client.kotlin.Instruction;
import kotlin.Metadata;

/* JADX INFO: compiled from: InstructionExecutionHandler.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/instructions/InstructionExecutionHandler;", "", "execute", "", "instruction", "Lcom/amazon/rabbit/instruction/client/kotlin/Instruction;", "activity", "Landroid/app/Activity;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InstructionExecutionHandler {
    void execute(Instruction instruction, Activity activity) throws InstructionNotSupportedException;
}
