package com.amazon.accesspointdxcore.modules.odin.recommender.slotfilters;

import com.amazon.accesspointdxcore.modules.odin.exceptions.InternalErrorException;
import com.amazon.accesspointdxcore.modules.odin.exceptions.InvalidStateException;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public interface SlotFilter {
    List<String> filterSlots(List<String> list, SlotFilterInput slotFilterInput) throws InternalErrorException, InvalidStateException;
}
