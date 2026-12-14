package com.amazon.eva.core.interfaces.utils;

import kotlin.Metadata;

/* JADX INFO: compiled from: NotificationValidation.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/eva/core/interfaces/utils/NotificationValidation;", "", "<init>", "()V", "validateTimestamps", "", "start", "", "end", "count", "", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NotificationValidation {
    public static final NotificationValidation INSTANCE = new NotificationValidation();

    private NotificationValidation() {
    }

    public final void validateTimestamps(long start, long end, int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("Signal count must be positive");
        }
        if (end <= start) {
            throw new IllegalArgumentException("End timestamp must be after start timestamp");
        }
        if (start <= 0) {
            throw new IllegalArgumentException("Start timestamp must be positive");
        }
    }
}
