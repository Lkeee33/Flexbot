package com.amazon.accesspointdxcore.interfaces.odin.listeners;

import com.amazon.accesspointdxcore.model.odin.failureReasons.OpenSlotFailureReason;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public interface OpenSlotListener extends OdinListener {
    void onFailure(OpenSlotFailureReason openSlotFailureReason);

    void onSlotStatusChanged(Boolean bool, Boolean bool2);

    default void onSlotStatusChanged(Boolean bool, Boolean bool2, List<String> list) {
        onSlotStatusChanged(bool, bool2);
    }
}
