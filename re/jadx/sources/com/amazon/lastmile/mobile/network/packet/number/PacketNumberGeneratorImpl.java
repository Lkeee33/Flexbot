package com.amazon.lastmile.mobile.network.packet.number;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;

/* JADX INFO: compiled from: PacketNumberGeneratorImpl.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u00060\tj\u0002`\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/lastmile/mobile/network/packet/number/PacketNumberGeneratorImpl;", "Lcom/amazon/lastmile/mobile/network/packet/number/PacketNumberGenerator;", "<init>", "()V", "initialPacketNumber", "Lkotlinx/atomicfu/AtomicInt;", "handshakePacketNumber", "applicationPacketNumber", "next", "", "Lcom/amazon/lastmile/mobile/network/wire/core/PacketNumber;", "packetNumberSpace", "Lcom/amazon/lastmile/mobile/network/packet/number/PacketNumberSpace;", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PacketNumberGeneratorImpl implements PacketNumberGenerator {
    private final AtomicInt initialPacketNumber = AtomicFU.atomic(0);
    private final AtomicInt handshakePacketNumber = AtomicFU.atomic(0);
    private final AtomicInt applicationPacketNumber = AtomicFU.atomic(0);

    /* JADX INFO: compiled from: PacketNumberGeneratorImpl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PacketNumberSpace.values().length];
            try {
                iArr[PacketNumberSpace.INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PacketNumberSpace.HANDSHAKE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PacketNumberSpace.APPLICATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.amazon.lastmile.mobile.network.packet.number.PacketNumberGenerator
    public int next(PacketNumberSpace packetNumberSpace) {
        Intrinsics.checkNotNullParameter(packetNumberSpace, "packetNumberSpace");
        int i2 = WhenMappings.$EnumSwitchMapping$0[packetNumberSpace.ordinal()];
        if (i2 == 1) {
            return this.initialPacketNumber.incrementAndGet();
        }
        if (i2 == 2) {
            return this.handshakePacketNumber.incrementAndGet();
        }
        if (i2 == 3) {
            return this.applicationPacketNumber.incrementAndGet();
        }
        throw new NoWhenBranchMatchedException();
    }
}
