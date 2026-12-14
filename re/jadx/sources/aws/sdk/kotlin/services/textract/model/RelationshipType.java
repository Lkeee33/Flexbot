package aws.sdk.kotlin.services.textract.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoServiceConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RelationshipType.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u000b\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Laws/sdk/kotlin/services/textract/model/RelationshipType;", "", "<init>", "()V", "Companion", "Answer", "Child", "ComplexFeatures", "MergedCell", "Table", "TableFooter", "TableTitle", "Title", "Value", "SdkUnknown", "Laws/sdk/kotlin/services/textract/model/RelationshipType$Answer;", "Laws/sdk/kotlin/services/textract/model/RelationshipType$Child;", "Laws/sdk/kotlin/services/textract/model/RelationshipType$ComplexFeatures;", "Laws/sdk/kotlin/services/textract/model/RelationshipType$MergedCell;", "Laws/sdk/kotlin/services/textract/model/RelationshipType$SdkUnknown;", "Laws/sdk/kotlin/services/textract/model/RelationshipType$Table;", "Laws/sdk/kotlin/services/textract/model/RelationshipType$TableFooter;", "Laws/sdk/kotlin/services/textract/model/RelationshipType$TableTitle;", "Laws/sdk/kotlin/services/textract/model/RelationshipType$Title;", "Laws/sdk/kotlin/services/textract/model/RelationshipType$Value;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class RelationshipType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<RelationshipType> values = CollectionsKt__CollectionsKt.listOf((Object[]) new RelationshipType[]{Answer.INSTANCE, Child.INSTANCE, ComplexFeatures.INSTANCE, MergedCell.INSTANCE, Table.INSTANCE, TableFooter.INSTANCE, TableTitle.INSTANCE, Title.INSTANCE, Value.INSTANCE});

    /* JADX INFO: compiled from: RelationshipType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/RelationshipType$Answer;", "Laws/sdk/kotlin/services/textract/model/RelationshipType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Answer extends RelationshipType {
        public static final Answer INSTANCE = new Answer();
        private static final String value = CognitoServiceConstants.CHLG_RESP_ANSWER;

        private Answer() {
            super(0);
        }

        public final String toString() {
            return "Answer";
        }
    }

    /* JADX INFO: compiled from: RelationshipType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/RelationshipType$Child;", "Laws/sdk/kotlin/services/textract/model/RelationshipType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Child extends RelationshipType {
        public static final Child INSTANCE = new Child();
        private static final String value = "CHILD";

        private Child() {
            super(0);
        }

        public final String toString() {
            return "Child";
        }
    }

    /* JADX INFO: compiled from: RelationshipType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/textract/model/RelationshipType$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/textract/model/RelationshipType;", "values", "Ljava/util/List;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: RelationshipType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/RelationshipType$ComplexFeatures;", "Laws/sdk/kotlin/services/textract/model/RelationshipType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ComplexFeatures extends RelationshipType {
        public static final ComplexFeatures INSTANCE = new ComplexFeatures();
        private static final String value = "COMPLEX_FEATURES";

        private ComplexFeatures() {
            super(0);
        }

        public final String toString() {
            return "ComplexFeatures";
        }
    }

    /* JADX INFO: compiled from: RelationshipType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/RelationshipType$MergedCell;", "Laws/sdk/kotlin/services/textract/model/RelationshipType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MergedCell extends RelationshipType {
        public static final MergedCell INSTANCE = new MergedCell();
        private static final String value = "MERGED_CELL";

        private MergedCell() {
            super(0);
        }

        public final String toString() {
            return "MergedCell";
        }
    }

    /* JADX INFO: compiled from: RelationshipType.kt */
    public static final class SdkUnknown extends RelationshipType {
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

    /* JADX INFO: compiled from: RelationshipType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/RelationshipType$Table;", "Laws/sdk/kotlin/services/textract/model/RelationshipType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Table extends RelationshipType {
        public static final Table INSTANCE = new Table();
        private static final String value = "TABLE";

        private Table() {
            super(0);
        }

        public final String toString() {
            return "Table";
        }
    }

    /* JADX INFO: compiled from: RelationshipType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/RelationshipType$TableFooter;", "Laws/sdk/kotlin/services/textract/model/RelationshipType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TableFooter extends RelationshipType {
        public static final TableFooter INSTANCE = new TableFooter();
        private static final String value = "TABLE_FOOTER";

        private TableFooter() {
            super(0);
        }

        public final String toString() {
            return "TableFooter";
        }
    }

    /* JADX INFO: compiled from: RelationshipType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/RelationshipType$TableTitle;", "Laws/sdk/kotlin/services/textract/model/RelationshipType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TableTitle extends RelationshipType {
        public static final TableTitle INSTANCE = new TableTitle();
        private static final String value = "TABLE_TITLE";

        private TableTitle() {
            super(0);
        }

        public final String toString() {
            return "TableTitle";
        }
    }

    /* JADX INFO: compiled from: RelationshipType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/RelationshipType$Title;", "Laws/sdk/kotlin/services/textract/model/RelationshipType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Title extends RelationshipType {
        public static final Title INSTANCE = new Title();
        private static final String value = "TITLE";

        private Title() {
            super(0);
        }

        public final String toString() {
            return "Title";
        }
    }

    /* JADX INFO: compiled from: RelationshipType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/RelationshipType$Value;", "Laws/sdk/kotlin/services/textract/model/RelationshipType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Value extends RelationshipType {
        public static final Value INSTANCE = new Value();
        private static final String value = "VALUE";

        private Value() {
            super(0);
        }

        public final String toString() {
            return "Value";
        }
    }

    private RelationshipType() {
    }

    public /* synthetic */ RelationshipType(int i2) {
        this();
    }
}
