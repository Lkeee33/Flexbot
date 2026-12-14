package com.amazon.rabbit.android.presentation.delivery;

import android.content.Context;
import android.content.Intent;
import com.amazon.rabbit.android.data.ptrs.model.TRInstruction;
import com.amazon.rabbit.android.data.stops.model.Stop;
import kotlin.Metadata;

/* JADX INFO: compiled from: InstructionHandler.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/delivery/InstructionHandler;", "", "getIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "isApplicable", "", "instruction", "Lcom/amazon/rabbit/android/data/ptrs/model/TRInstruction;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InstructionHandler {
    Intent getIntent(Context context, Stop stop);

    boolean isApplicable(TRInstruction instruction, Stop stop);
}
