package com.amazon.eva.core.internal.interfaces;

import com.amazon.eva.core.interfaces.EVAEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: EventValidator.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/eva/core/internal/interfaces/EventValidator;", "", "shouldProcess", "", "event", "Lcom/amazon/eva/core/interfaces/EVAEvent;", "eva-core-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EventValidator {
    boolean shouldProcess(EVAEvent<?> event);
}
