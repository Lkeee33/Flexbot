package com.citibox.devices.domain.exceptions;

import a.Q$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.citibox.devices.domain.mappers.Domain2DomainMappersKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MalformedFrameException.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/citibox/devices/domain/exceptions/MalformedFrameException;", "", TypedValues.AttributesType.S_FRAME, "", "reason", "", "([BLjava/lang/String;)V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MalformedFrameException extends Throwable {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MalformedFrameException(byte[] frame, String reason) {
        super(Q$$ExternalSyntheticOutline0.m("Malformed frame: '", Domain2DomainMappersKt.toHex(frame), "' with reason: '", reason, "'"));
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(reason, "reason");
    }
}
