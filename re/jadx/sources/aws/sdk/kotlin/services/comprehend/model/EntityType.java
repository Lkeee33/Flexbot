package aws.sdk.kotlin.services.comprehend.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import com.amazon.coral.profiler.ProfilerCategory;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EntityType.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u000b\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityType;", "", "<init>", "()V", "Companion", "CommercialItem", "Date", "Event", "Location", "Organization", ProfilerCategory.OTHER, "Person", "Quantity", "Title", "SdkUnknown", "Laws/sdk/kotlin/services/comprehend/model/EntityType$CommercialItem;", "Laws/sdk/kotlin/services/comprehend/model/EntityType$Date;", "Laws/sdk/kotlin/services/comprehend/model/EntityType$Event;", "Laws/sdk/kotlin/services/comprehend/model/EntityType$Location;", "Laws/sdk/kotlin/services/comprehend/model/EntityType$Organization;", "Laws/sdk/kotlin/services/comprehend/model/EntityType$Other;", "Laws/sdk/kotlin/services/comprehend/model/EntityType$Person;", "Laws/sdk/kotlin/services/comprehend/model/EntityType$Quantity;", "Laws/sdk/kotlin/services/comprehend/model/EntityType$SdkUnknown;", "Laws/sdk/kotlin/services/comprehend/model/EntityType$Title;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class EntityType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<EntityType> values = CollectionsKt__CollectionsKt.listOf((Object[]) new EntityType[]{CommercialItem.INSTANCE, Date.INSTANCE, Event.INSTANCE, Location.INSTANCE, Organization.INSTANCE, Other.INSTANCE, Person.INSTANCE, Quantity.INSTANCE, Title.INSTANCE});

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityType$CommercialItem;", "Laws/sdk/kotlin/services/comprehend/model/EntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CommercialItem extends EntityType {
        public static final CommercialItem INSTANCE = new CommercialItem();
        private static final String value = "COMMERCIAL_ITEM";

        private CommercialItem() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.EntityType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "CommercialItem";
        }
    }

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityType$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/comprehend/model/EntityType;", "values", "Ljava/util/List;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static EntityType fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -1938387115:
                    if (value.equals("PERSON")) {
                        return Person.INSTANCE;
                    }
                    break;
                case -1611296843:
                    if (value.equals(LocationCadenceConstants.STREAM_LOCATION)) {
                        return Location.INSTANCE;
                    }
                    break;
                case -798763725:
                    if (value.equals("ORGANIZATION")) {
                        return Organization.INSTANCE;
                    }
                    break;
                case -502377333:
                    if (value.equals("QUANTITY")) {
                        return Quantity.INSTANCE;
                    }
                    break;
                case 2090926:
                    if (value.equals("DATE")) {
                        return Date.INSTANCE;
                    }
                    break;
                case 66353786:
                    if (value.equals("EVENT")) {
                        return Event.INSTANCE;
                    }
                    break;
                case 75532016:
                    if (value.equals("OTHER")) {
                        return Other.INSTANCE;
                    }
                    break;
                case 79833656:
                    if (value.equals("TITLE")) {
                        return Title.INSTANCE;
                    }
                    break;
                case 159482600:
                    if (value.equals("COMMERCIAL_ITEM")) {
                        return CommercialItem.INSTANCE;
                    }
                    break;
            }
            return new SdkUnknown(value);
        }
    }

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityType$Date;", "Laws/sdk/kotlin/services/comprehend/model/EntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Date extends EntityType {
        public static final Date INSTANCE = new Date();
        private static final String value = "DATE";

        private Date() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.EntityType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Date";
        }
    }

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityType$Event;", "Laws/sdk/kotlin/services/comprehend/model/EntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Event extends EntityType {
        public static final Event INSTANCE = new Event();
        private static final String value = "EVENT";

        private Event() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.EntityType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Event";
        }
    }

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityType$Location;", "Laws/sdk/kotlin/services/comprehend/model/EntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Location extends EntityType {
        public static final Location INSTANCE = new Location();
        private static final String value = LocationCadenceConstants.STREAM_LOCATION;

        private Location() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.EntityType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Location";
        }
    }

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityType$Organization;", "Laws/sdk/kotlin/services/comprehend/model/EntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Organization extends EntityType {
        public static final Organization INSTANCE = new Organization();
        private static final String value = "ORGANIZATION";

        private Organization() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.EntityType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Organization";
        }
    }

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityType$Other;", "Laws/sdk/kotlin/services/comprehend/model/EntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Other extends EntityType {
        public static final Other INSTANCE = new Other();
        private static final String value = "OTHER";

        private Other() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.EntityType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return ProfilerCategory.OTHER;
        }
    }

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityType$Person;", "Laws/sdk/kotlin/services/comprehend/model/EntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Person extends EntityType {
        public static final Person INSTANCE = new Person();
        private static final String value = "PERSON";

        private Person() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.EntityType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Person";
        }
    }

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityType$Quantity;", "Laws/sdk/kotlin/services/comprehend/model/EntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Quantity extends EntityType {
        public static final Quantity INSTANCE = new Quantity();
        private static final String value = "QUANTITY";

        private Quantity() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.EntityType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Quantity";
        }
    }

    /* JADX INFO: compiled from: EntityType.kt */
    public static final class SdkUnknown extends EntityType {
        public final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SdkUnknown(String value) {
            super(0);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static SdkUnknown copy$default(SdkUnknown sdkUnknown, String value, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                value = sdkUnknown.value;
            }
            sdkUnknown.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            return new SdkUnknown(value);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SdkUnknown) && Intrinsics.areEqual(this.value, ((SdkUnknown) obj).value);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.EntityType
        public final String getValue() {
            return this.value;
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        public final String toString() {
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.value, new StringBuilder("SdkUnknown("));
        }
    }

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityType$Title;", "Laws/sdk/kotlin/services/comprehend/model/EntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Title extends EntityType {
        public static final Title INSTANCE = new Title();
        private static final String value = "TITLE";

        private Title() {
            super(0);
        }

        @Override // aws.sdk.kotlin.services.comprehend.model.EntityType
        public final String getValue() {
            return value;
        }

        public final String toString() {
            return "Title";
        }
    }

    private EntityType() {
    }

    public /* synthetic */ EntityType(int i2) {
        this();
    }

    public abstract String getValue();
}
