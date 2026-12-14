package com.citibox.common.domain;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'CBX10' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: DeviceModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u001f\b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/citibox/common/domain/DeviceModel;", "", "vendorId", "", "productId", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;)V", "getProductId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getVendorId", "CBX10", "LOCK1", "CBX39Lite", "IOBX10", "UNKNOWN", "Companion", "kotlin-common-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeviceModel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DeviceModel[] $VALUES;
    public static final DeviceModel CBX10;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final DeviceModel LOCK1;
    private final Integer productId;
    private final Integer vendorId;
    public static final DeviceModel CBX39Lite = new DeviceModel("CBX39Lite", 2, 1155, 22336);
    public static final DeviceModel IOBX10 = new DeviceModel("IOBX10", 3, 1027, 24577);
    public static final DeviceModel UNKNOWN = new DeviceModel("UNKNOWN", 4, null, null, 3, null);

    /* JADX INFO: compiled from: DeviceModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/citibox/common/domain/DeviceModel$Companion;", "", "()V", "fromValue", "Lcom/citibox/common/domain/DeviceModel;", "string", "", "kotlin-common-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DeviceModel fromValue(String string) {
            DeviceModel next;
            Intrinsics.checkNotNullParameter(string, "string");
            Iterator<DeviceModel> it = DeviceModel.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m(string, Locale.ROOT, "toUpperCase(...)", next.name()));
            DeviceModel deviceModel = next;
            return deviceModel == null ? DeviceModel.UNKNOWN : deviceModel;
        }
    }

    private static final /* synthetic */ DeviceModel[] $values() {
        return new DeviceModel[]{CBX10, LOCK1, CBX39Lite, IOBX10, UNKNOWN};
    }

    static {
        Integer num = null;
        CBX10 = new DeviceModel("CBX10", 0, null, num, 3, null);
        LOCK1 = new DeviceModel("LOCK1", 1, num, null, 3, null);
        DeviceModel[] deviceModelArr$values = $values();
        $VALUES = deviceModelArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(deviceModelArr$values);
        INSTANCE = new Companion(null);
    }

    private DeviceModel(String str, int i2, Integer num, Integer num2) {
        super(str, i2);
        this.vendorId = num;
        this.productId = num2;
    }

    public /* synthetic */ DeviceModel(String str, int i2, Integer num, Integer num2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, (i3 & 1) != 0 ? null : num, (i3 & 2) != 0 ? null : num2);
    }

    public static EnumEntries<DeviceModel> getEntries() {
        return $ENTRIES;
    }

    public static DeviceModel valueOf(String str) {
        return (DeviceModel) Enum.valueOf(DeviceModel.class, str);
    }

    public static DeviceModel[] values() {
        return (DeviceModel[]) $VALUES.clone();
    }

    public final Integer getProductId() {
        return this.productId;
    }

    public final Integer getVendorId() {
        return this.vendorId;
    }
}
