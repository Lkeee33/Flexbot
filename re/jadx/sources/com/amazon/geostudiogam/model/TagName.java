package com.amazon.geostudiogam.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TagName.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00102\u00020\u0001:\t\b\t\n\u000b\f\r\u000e\u000f\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\b\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/amazon/geostudiogam/model/TagName;", "", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "Deliverable", "LeasingOffice", "LoadingDock", "Locker1P", "Locker3P", "Mailroom", "Reception", "SdkUnknown", "Companion", "Lcom/amazon/geostudiogam/model/TagName$Deliverable;", "Lcom/amazon/geostudiogam/model/TagName$LeasingOffice;", "Lcom/amazon/geostudiogam/model/TagName$LoadingDock;", "Lcom/amazon/geostudiogam/model/TagName$Locker1P;", "Lcom/amazon/geostudiogam/model/TagName$Locker3P;", "Lcom/amazon/geostudiogam/model/TagName$Mailroom;", "Lcom/amazon/geostudiogam/model/TagName$Reception;", "Lcom/amazon/geostudiogam/model/TagName$SdkUnknown;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TagName {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<TagName> values = CollectionsKt__CollectionsKt.listOf((Object[]) new TagName[]{Deliverable.INSTANCE, LeasingOffice.INSTANCE, LoadingDock.INSTANCE, Locker1P.INSTANCE, Locker3P.INSTANCE, Mailroom.INSTANCE, Reception.INSTANCE});

    /* JADX INFO: compiled from: TagName.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tR\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/geostudiogam/model/TagName$Companion;", "", "<init>", "()V", "fromValue", "Lcom/amazon/geostudiogam/model/TagName;", "value", "", "values", "", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final TagName fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -802476369:
                    if (value.equals("RECEPTION")) {
                        return Reception.INSTANCE;
                    }
                    break;
                case -536725642:
                    if (value.equals("LOADING_DOCK")) {
                        return LoadingDock.INSTANCE;
                    }
                    break;
                case 773243666:
                    if (value.equals("MAILROOM")) {
                        return Mailroom.INSTANCE;
                    }
                    break;
                case 1204426719:
                    if (value.equals("DELIVERABLE")) {
                        return Deliverable.INSTANCE;
                    }
                    break;
                case 1658995588:
                    if (value.equals("LEASING_OFFICE")) {
                        return LeasingOffice.INSTANCE;
                    }
                    break;
                case 1862126790:
                    if (value.equals("LOCKER_1P")) {
                        return Locker1P.INSTANCE;
                    }
                    break;
                case 1862126852:
                    if (value.equals("LOCKER_3P")) {
                        return Locker3P.INSTANCE;
                    }
                    break;
            }
            return new SdkUnknown(value);
        }

        public final List<TagName> values() {
            return TagName.values;
        }
    }

    /* JADX INFO: compiled from: TagName.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/TagName$Deliverable;", "Lcom/amazon/geostudiogam/model/TagName;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Deliverable extends TagName {
        public static final Deliverable INSTANCE = new Deliverable();
        private static final String value = "DELIVERABLE";

        private Deliverable() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.TagName
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Deliverable";
        }
    }

    /* JADX INFO: compiled from: TagName.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/TagName$LeasingOffice;", "Lcom/amazon/geostudiogam/model/TagName;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LeasingOffice extends TagName {
        public static final LeasingOffice INSTANCE = new LeasingOffice();
        private static final String value = "LEASING_OFFICE";

        private LeasingOffice() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.TagName
        public String getValue() {
            return value;
        }

        public String toString() {
            return "LeasingOffice";
        }
    }

    /* JADX INFO: compiled from: TagName.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/TagName$LoadingDock;", "Lcom/amazon/geostudiogam/model/TagName;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LoadingDock extends TagName {
        public static final LoadingDock INSTANCE = new LoadingDock();
        private static final String value = "LOADING_DOCK";

        private LoadingDock() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.TagName
        public String getValue() {
            return value;
        }

        public String toString() {
            return "LoadingDock";
        }
    }

    /* JADX INFO: compiled from: TagName.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/TagName$Locker1P;", "Lcom/amazon/geostudiogam/model/TagName;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Locker1P extends TagName {
        public static final Locker1P INSTANCE = new Locker1P();
        private static final String value = "LOCKER_1P";

        private Locker1P() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.TagName
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Locker1P";
        }
    }

    /* JADX INFO: compiled from: TagName.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/TagName$Locker3P;", "Lcom/amazon/geostudiogam/model/TagName;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Locker3P extends TagName {
        public static final Locker3P INSTANCE = new Locker3P();
        private static final String value = "LOCKER_3P";

        private Locker3P() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.TagName
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Locker3P";
        }
    }

    /* JADX INFO: compiled from: TagName.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/TagName$Mailroom;", "Lcom/amazon/geostudiogam/model/TagName;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Mailroom extends TagName {
        public static final Mailroom INSTANCE = new Mailroom();
        private static final String value = "MAILROOM";

        private Mailroom() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.TagName
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Mailroom";
        }
    }

    /* JADX INFO: compiled from: TagName.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/geostudiogam/model/TagName$Reception;", "Lcom/amazon/geostudiogam/model/TagName;", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "toString", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Reception extends TagName {
        public static final Reception INSTANCE = new Reception();
        private static final String value = "RECEPTION";

        private Reception() {
            super(null);
        }

        @Override // com.amazon.geostudiogam.model.TagName
        public String getValue() {
            return value;
        }

        public String toString() {
            return "Reception";
        }
    }

    /* JADX INFO: compiled from: TagName.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/geostudiogam/model/TagName$SdkUnknown;", "Lcom/amazon/geostudiogam/model/TagName;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "component1", "copy", "equals", "", "other", "", "hashCode", "", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SdkUnknown extends TagName {
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SdkUnknown(String value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static /* synthetic */ SdkUnknown copy$default(SdkUnknown sdkUnknown, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = sdkUnknown.value;
            }
            return sdkUnknown.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final SdkUnknown copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new SdkUnknown(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SdkUnknown) && Intrinsics.areEqual(this.value, ((SdkUnknown) other).value);
        }

        @Override // com.amazon.geostudiogam.model.TagName
        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SdkUnknown(", getValue(), CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private TagName() {
    }

    public /* synthetic */ TagName(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getValue();
}
