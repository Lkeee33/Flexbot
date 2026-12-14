package aws.sdk.kotlin.services.textract.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EntityType.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u000b\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Laws/sdk/kotlin/services/textract/model/EntityType;", "", "<init>", "()V", "Companion", "ColumnHeader", "Key", "SemiStructuredTable", "StructuredTable", "TableFooter", "TableSectionTitle", "TableSummary", "TableTitle", "Value", "SdkUnknown", "Laws/sdk/kotlin/services/textract/model/EntityType$ColumnHeader;", "Laws/sdk/kotlin/services/textract/model/EntityType$Key;", "Laws/sdk/kotlin/services/textract/model/EntityType$SdkUnknown;", "Laws/sdk/kotlin/services/textract/model/EntityType$SemiStructuredTable;", "Laws/sdk/kotlin/services/textract/model/EntityType$StructuredTable;", "Laws/sdk/kotlin/services/textract/model/EntityType$TableFooter;", "Laws/sdk/kotlin/services/textract/model/EntityType$TableSectionTitle;", "Laws/sdk/kotlin/services/textract/model/EntityType$TableSummary;", "Laws/sdk/kotlin/services/textract/model/EntityType$TableTitle;", "Laws/sdk/kotlin/services/textract/model/EntityType$Value;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class EntityType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<EntityType> values = CollectionsKt__CollectionsKt.listOf((Object[]) new EntityType[]{ColumnHeader.INSTANCE, Key.INSTANCE, SemiStructuredTable.INSTANCE, StructuredTable.INSTANCE, TableFooter.INSTANCE, TableSectionTitle.INSTANCE, TableSummary.INSTANCE, TableTitle.INSTANCE, Value.INSTANCE});

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/EntityType$ColumnHeader;", "Laws/sdk/kotlin/services/textract/model/EntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ColumnHeader extends EntityType {
        public static final ColumnHeader INSTANCE = new ColumnHeader();
        private static final String value = "COLUMN_HEADER";

        private ColumnHeader() {
            super(0);
        }

        public final String toString() {
            return "ColumnHeader";
        }
    }

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/textract/model/EntityType$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/textract/model/EntityType;", "values", "Ljava/util/List;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/EntityType$Key;", "Laws/sdk/kotlin/services/textract/model/EntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Key extends EntityType {
        public static final Key INSTANCE = new Key();
        private static final String value = "KEY";

        private Key() {
            super(0);
        }

        public final String toString() {
            return "Key";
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

        public final int hashCode() {
            return this.value.hashCode();
        }

        public final String toString() {
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.value, new StringBuilder("SdkUnknown("));
        }
    }

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/EntityType$SemiStructuredTable;", "Laws/sdk/kotlin/services/textract/model/EntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SemiStructuredTable extends EntityType {
        public static final SemiStructuredTable INSTANCE = new SemiStructuredTable();
        private static final String value = "SEMI_STRUCTURED_TABLE";

        private SemiStructuredTable() {
            super(0);
        }

        public final String toString() {
            return "SemiStructuredTable";
        }
    }

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/EntityType$StructuredTable;", "Laws/sdk/kotlin/services/textract/model/EntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StructuredTable extends EntityType {
        public static final StructuredTable INSTANCE = new StructuredTable();
        private static final String value = "STRUCTURED_TABLE";

        private StructuredTable() {
            super(0);
        }

        public final String toString() {
            return "StructuredTable";
        }
    }

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/EntityType$TableFooter;", "Laws/sdk/kotlin/services/textract/model/EntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TableFooter extends EntityType {
        public static final TableFooter INSTANCE = new TableFooter();
        private static final String value = "TABLE_FOOTER";

        private TableFooter() {
            super(0);
        }

        public final String toString() {
            return "TableFooter";
        }
    }

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/EntityType$TableSectionTitle;", "Laws/sdk/kotlin/services/textract/model/EntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TableSectionTitle extends EntityType {
        public static final TableSectionTitle INSTANCE = new TableSectionTitle();
        private static final String value = "TABLE_SECTION_TITLE";

        private TableSectionTitle() {
            super(0);
        }

        public final String toString() {
            return "TableSectionTitle";
        }
    }

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/EntityType$TableSummary;", "Laws/sdk/kotlin/services/textract/model/EntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TableSummary extends EntityType {
        public static final TableSummary INSTANCE = new TableSummary();
        private static final String value = "TABLE_SUMMARY";

        private TableSummary() {
            super(0);
        }

        public final String toString() {
            return "TableSummary";
        }
    }

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/EntityType$TableTitle;", "Laws/sdk/kotlin/services/textract/model/EntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TableTitle extends EntityType {
        public static final TableTitle INSTANCE = new TableTitle();
        private static final String value = "TABLE_TITLE";

        private TableTitle() {
            super(0);
        }

        public final String toString() {
            return "TableTitle";
        }
    }

    /* JADX INFO: compiled from: EntityType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/EntityType$Value;", "Laws/sdk/kotlin/services/textract/model/EntityType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Value extends EntityType {
        public static final Value INSTANCE = new Value();
        private static final String value = "VALUE";

        private Value() {
            super(0);
        }

        public final String toString() {
            return "Value";
        }
    }

    private EntityType() {
    }

    public /* synthetic */ EntityType(int i2) {
        this();
    }
}
