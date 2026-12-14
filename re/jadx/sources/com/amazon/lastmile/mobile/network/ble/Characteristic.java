package com.amazon.lastmile.mobile.network.ble;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.lastmile.mobile.utils.BitField;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.avd.business.keystore.PublicKeyStore;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Service.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0007R\u0016\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/Characteristic;", "", "uuid", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "getUuid", "()Ljava/util/UUID;", "Properties", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Characteristic {

    /* JADX INFO: compiled from: Service.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087@\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0013"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/Characteristic$Properties;", "Lcom/amazon/lastmile/mobile/utils/BitField;", "value", "", "constructor-impl", "(I)I", "getValue", "()I", "of", "of-Cw6t8uo", "(II)I", "equals", "", "other", "", "hashCode", "toString", "", "Companion", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @JvmInline
    public static final class Properties implements BitField<Properties> {
        private final int value;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final int Broadcast = m13499constructorimpl(1);
        private static final int Read = m13499constructorimpl(2);
        private static final int WriteWithoutResponse = m13499constructorimpl(4);
        private static final int Write = m13499constructorimpl(8);
        private static final int Notify = m13499constructorimpl(16);
        private static final int Indicate = m13499constructorimpl(32);
        private static final int SignedWrite = m13499constructorimpl(64);
        private static final int ExtendedProperties = m13499constructorimpl(128);

        /* JADX INFO: compiled from: Service.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0013\u0010\u0015\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/amazon/lastmile/mobile/network/ble/Characteristic$Properties$Companion;", "", "<init>", "()V", "Broadcast", "Lcom/amazon/lastmile/mobile/network/ble/Characteristic$Properties;", "getBroadcast-b2yvpBs", "()I", "I", PublicKeyStore.READ_OPERATION, "getRead-b2yvpBs", "WriteWithoutResponse", "getWriteWithoutResponse-b2yvpBs", PublicKeyStore.WRITE_OPERATION, "getWrite-b2yvpBs", "Notify", "getNotify-b2yvpBs", "Indicate", "getIndicate-b2yvpBs", "SignedWrite", "getSignedWrite-b2yvpBs", "ExtendedProperties", "getExtendedProperties-b2yvpBs", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: getBroadcast-b2yvpBs, reason: not valid java name */
            public final int m13512getBroadcastb2yvpBs() {
                return Properties.Broadcast;
            }

            /* JADX INFO: renamed from: getExtendedProperties-b2yvpBs, reason: not valid java name */
            public final int m13513getExtendedPropertiesb2yvpBs() {
                return Properties.ExtendedProperties;
            }

            /* JADX INFO: renamed from: getIndicate-b2yvpBs, reason: not valid java name */
            public final int m13514getIndicateb2yvpBs() {
                return Properties.Indicate;
            }

            /* JADX INFO: renamed from: getNotify-b2yvpBs, reason: not valid java name */
            public final int m13515getNotifyb2yvpBs() {
                return Properties.Notify;
            }

            /* JADX INFO: renamed from: getRead-b2yvpBs, reason: not valid java name */
            public final int m13516getReadb2yvpBs() {
                return Properties.Read;
            }

            /* JADX INFO: renamed from: getSignedWrite-b2yvpBs, reason: not valid java name */
            public final int m13517getSignedWriteb2yvpBs() {
                return Properties.SignedWrite;
            }

            /* JADX INFO: renamed from: getWrite-b2yvpBs, reason: not valid java name */
            public final int m13518getWriteb2yvpBs() {
                return Properties.Write;
            }

            /* JADX INFO: renamed from: getWriteWithoutResponse-b2yvpBs, reason: not valid java name */
            public final int m13519getWriteWithoutResponseb2yvpBs() {
                return Properties.WriteWithoutResponse;
            }
        }

        private /* synthetic */ Properties(int i2) {
            this.value = i2;
        }

        /* JADX INFO: renamed from: and-wkx-d_Q, reason: not valid java name */
        public static int m13497andwkxd_Q(int i2, int i3) {
            return ((Properties) m13498boximpl(i2).and(m13498boximpl(i3))).m13511unboximpl();
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Properties m13498boximpl(int i2) {
            return new Properties(i2);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m13499constructorimpl(int i2) {
            return i2;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m13500equalsimpl(int i2, Object obj) {
            return (obj instanceof Properties) && i2 == ((Properties) obj).m13511unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m13501equalsimpl0(int i2, int i3) {
            return i2 == i3;
        }

        /* JADX INFO: renamed from: has-pCMRg6I, reason: not valid java name */
        public static boolean m13502haspCMRg6I(int i2, int i3) {
            return m13498boximpl(i2).has(m13498boximpl(i3));
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m13503hashCodeimpl(int i2) {
            return Integer.hashCode(i2);
        }

        /* JADX INFO: renamed from: of-Cw6t8uo, reason: not valid java name */
        public static int m13504ofCw6t8uo(int i2, int i3) {
            return m13499constructorimpl(i3);
        }

        /* JADX INFO: renamed from: or-wkx-d_Q, reason: not valid java name */
        public static int m13505orwkxd_Q(int i2, int i3) {
            return ((Properties) m13498boximpl(i2).or(m13498boximpl(i3))).m13511unboximpl();
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m13506toStringimpl(int i2) {
            return Transition$$ExternalSyntheticLambda2.m(i2, "Properties(value=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // com.amazon.lastmile.mobile.utils.BitField
        public /* bridge */ /* synthetic */ BitField and(BitField bitField) {
            return m13498boximpl(m13507andwkxd_Q(((Properties) bitField).m13511unboximpl()));
        }

        /* JADX INFO: renamed from: and-wkx-d_Q, reason: not valid java name */
        public /* bridge */ int m13507andwkxd_Q(int i2) {
            return ((Properties) super.and(m13498boximpl(i2))).m13511unboximpl();
        }

        public boolean equals(Object other) {
            return m13500equalsimpl(this.value, other);
        }

        @Override // com.amazon.lastmile.mobile.utils.BitField
        public int getValue() {
            return this.value;
        }

        @Override // com.amazon.lastmile.mobile.utils.BitField
        public /* bridge */ /* synthetic */ boolean has(BitField bitField) {
            return m13508haspCMRg6I(((Properties) bitField).m13511unboximpl());
        }

        /* JADX INFO: renamed from: has-pCMRg6I, reason: not valid java name */
        public /* bridge */ boolean m13508haspCMRg6I(int i2) {
            return super.has(m13498boximpl(i2));
        }

        public int hashCode() {
            return m13503hashCodeimpl(this.value);
        }

        @Override // com.amazon.lastmile.mobile.utils.BitField
        public /* bridge */ /* synthetic */ BitField of(int i2) {
            return m13498boximpl(m13509ofCw6t8uo(i2));
        }

        /* JADX INFO: renamed from: of-Cw6t8uo, reason: not valid java name */
        public int m13509ofCw6t8uo(int i2) {
            return m13504ofCw6t8uo(this.value, i2);
        }

        @Override // com.amazon.lastmile.mobile.utils.BitField
        public /* bridge */ /* synthetic */ BitField or(BitField bitField) {
            return m13498boximpl(m13510orwkxd_Q(((Properties) bitField).m13511unboximpl()));
        }

        /* JADX INFO: renamed from: or-wkx-d_Q, reason: not valid java name */
        public /* bridge */ int m13510orwkxd_Q(int i2) {
            return ((Properties) super.or(m13498boximpl(i2))).m13511unboximpl();
        }

        public String toString() {
            return m13506toStringimpl(this.value);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m13511unboximpl() {
            return this.value;
        }
    }

    UUID getUuid();
}
