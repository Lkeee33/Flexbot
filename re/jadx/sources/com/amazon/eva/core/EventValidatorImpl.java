package com.amazon.eva.core;

import com.amazon.eva.core.interfaces.ConfigurationProvider;
import com.amazon.eva.core.interfaces.EVAEvent;
import com.amazon.eva.core.internal.interfaces.EventValidator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventValidatorImpl.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/eva/core/EventValidatorImpl;", "Lcom/amazon/eva/core/internal/interfaces/EventValidator;", "configurationProvider", "Lcom/amazon/eva/core/interfaces/ConfigurationProvider;", "<init>", "(Lcom/amazon/eva/core/interfaces/ConfigurationProvider;)V", "shouldProcess", "", "event", "Lcom/amazon/eva/core/interfaces/EVAEvent;", "eva-core-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EventValidatorImpl implements EventValidator {
    private final ConfigurationProvider configurationProvider;

    public EventValidatorImpl(ConfigurationProvider configurationProvider) {
        Intrinsics.checkNotNullParameter(configurationProvider, "configurationProvider");
        this.configurationProvider = configurationProvider;
    }

    @Override // com.amazon.eva.core.internal.interfaces.EventValidator
    public boolean shouldProcess(EVAEvent<?> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return true;
    }
}
