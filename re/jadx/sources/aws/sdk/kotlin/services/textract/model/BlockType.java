package aws.sdk.kotlin.services.textract.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlockType.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u001a\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0019\u001e\u001f !\"#$%&'()*+,-./0123456¨\u00067"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType;", "", "<init>", "()V", "Companion", "Cell", "KeyValueSet", "LayoutFigure", "LayoutFooter", "LayoutHeader", "LayoutKeyValue", "LayoutList", "LayoutPageNumber", "LayoutSectionHeader", "LayoutTable", "LayoutText", "LayoutTitle", "Line", "MergedCell", "Page", "Query", "QueryResult", "SelectionElement", "Signature", "Table", "TableFooter", "TableTitle", "Title", "Word", "SdkUnknown", "Laws/sdk/kotlin/services/textract/model/BlockType$Cell;", "Laws/sdk/kotlin/services/textract/model/BlockType$KeyValueSet;", "Laws/sdk/kotlin/services/textract/model/BlockType$LayoutFigure;", "Laws/sdk/kotlin/services/textract/model/BlockType$LayoutFooter;", "Laws/sdk/kotlin/services/textract/model/BlockType$LayoutHeader;", "Laws/sdk/kotlin/services/textract/model/BlockType$LayoutKeyValue;", "Laws/sdk/kotlin/services/textract/model/BlockType$LayoutList;", "Laws/sdk/kotlin/services/textract/model/BlockType$LayoutPageNumber;", "Laws/sdk/kotlin/services/textract/model/BlockType$LayoutSectionHeader;", "Laws/sdk/kotlin/services/textract/model/BlockType$LayoutTable;", "Laws/sdk/kotlin/services/textract/model/BlockType$LayoutText;", "Laws/sdk/kotlin/services/textract/model/BlockType$LayoutTitle;", "Laws/sdk/kotlin/services/textract/model/BlockType$Line;", "Laws/sdk/kotlin/services/textract/model/BlockType$MergedCell;", "Laws/sdk/kotlin/services/textract/model/BlockType$Page;", "Laws/sdk/kotlin/services/textract/model/BlockType$Query;", "Laws/sdk/kotlin/services/textract/model/BlockType$QueryResult;", "Laws/sdk/kotlin/services/textract/model/BlockType$SdkUnknown;", "Laws/sdk/kotlin/services/textract/model/BlockType$SelectionElement;", "Laws/sdk/kotlin/services/textract/model/BlockType$Signature;", "Laws/sdk/kotlin/services/textract/model/BlockType$Table;", "Laws/sdk/kotlin/services/textract/model/BlockType$TableFooter;", "Laws/sdk/kotlin/services/textract/model/BlockType$TableTitle;", "Laws/sdk/kotlin/services/textract/model/BlockType$Title;", "Laws/sdk/kotlin/services/textract/model/BlockType$Word;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BlockType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<BlockType> values = CollectionsKt__CollectionsKt.listOf((Object[]) new BlockType[]{Cell.INSTANCE, KeyValueSet.INSTANCE, LayoutFigure.INSTANCE, LayoutFooter.INSTANCE, LayoutHeader.INSTANCE, LayoutKeyValue.INSTANCE, LayoutList.INSTANCE, LayoutPageNumber.INSTANCE, LayoutSectionHeader.INSTANCE, LayoutTable.INSTANCE, LayoutText.INSTANCE, LayoutTitle.INSTANCE, Line.INSTANCE, MergedCell.INSTANCE, Page.INSTANCE, Query.INSTANCE, QueryResult.INSTANCE, SelectionElement.INSTANCE, Signature.INSTANCE, Table.INSTANCE, TableFooter.INSTANCE, TableTitle.INSTANCE, Title.INSTANCE, Word.INSTANCE});

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$Cell;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Cell extends BlockType {
        public static final Cell INSTANCE = new Cell();
        private static final String value = "CELL";

        private Cell() {
            super(0);
        }

        public final String toString() {
            return "Cell";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/textract/model/BlockType;", "values", "Ljava/util/List;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$KeyValueSet;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class KeyValueSet extends BlockType {
        public static final KeyValueSet INSTANCE = new KeyValueSet();
        private static final String value = "KEY_VALUE_SET";

        private KeyValueSet() {
            super(0);
        }

        public final String toString() {
            return "KeyValueSet";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$LayoutFigure;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LayoutFigure extends BlockType {
        public static final LayoutFigure INSTANCE = new LayoutFigure();
        private static final String value = "LAYOUT_FIGURE";

        private LayoutFigure() {
            super(0);
        }

        public final String toString() {
            return "LayoutFigure";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$LayoutFooter;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LayoutFooter extends BlockType {
        public static final LayoutFooter INSTANCE = new LayoutFooter();
        private static final String value = "LAYOUT_FOOTER";

        private LayoutFooter() {
            super(0);
        }

        public final String toString() {
            return "LayoutFooter";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$LayoutHeader;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LayoutHeader extends BlockType {
        public static final LayoutHeader INSTANCE = new LayoutHeader();
        private static final String value = "LAYOUT_HEADER";

        private LayoutHeader() {
            super(0);
        }

        public final String toString() {
            return "LayoutHeader";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$LayoutKeyValue;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LayoutKeyValue extends BlockType {
        public static final LayoutKeyValue INSTANCE = new LayoutKeyValue();
        private static final String value = "LAYOUT_KEY_VALUE";

        private LayoutKeyValue() {
            super(0);
        }

        public final String toString() {
            return "LayoutKeyValue";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$LayoutList;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LayoutList extends BlockType {
        public static final LayoutList INSTANCE = new LayoutList();
        private static final String value = "LAYOUT_LIST";

        private LayoutList() {
            super(0);
        }

        public final String toString() {
            return "LayoutList";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$LayoutPageNumber;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LayoutPageNumber extends BlockType {
        public static final LayoutPageNumber INSTANCE = new LayoutPageNumber();
        private static final String value = "LAYOUT_PAGE_NUMBER";

        private LayoutPageNumber() {
            super(0);
        }

        public final String toString() {
            return "LayoutPageNumber";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$LayoutSectionHeader;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LayoutSectionHeader extends BlockType {
        public static final LayoutSectionHeader INSTANCE = new LayoutSectionHeader();
        private static final String value = "LAYOUT_SECTION_HEADER";

        private LayoutSectionHeader() {
            super(0);
        }

        public final String toString() {
            return "LayoutSectionHeader";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$LayoutTable;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LayoutTable extends BlockType {
        public static final LayoutTable INSTANCE = new LayoutTable();
        private static final String value = "LAYOUT_TABLE";

        private LayoutTable() {
            super(0);
        }

        public final String toString() {
            return "LayoutTable";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$LayoutText;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LayoutText extends BlockType {
        public static final LayoutText INSTANCE = new LayoutText();
        private static final String value = "LAYOUT_TEXT";

        private LayoutText() {
            super(0);
        }

        public final String toString() {
            return "LayoutText";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$LayoutTitle;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LayoutTitle extends BlockType {
        public static final LayoutTitle INSTANCE = new LayoutTitle();
        private static final String value = "LAYOUT_TITLE";

        private LayoutTitle() {
            super(0);
        }

        public final String toString() {
            return "LayoutTitle";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$Line;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Line extends BlockType {
        public static final Line INSTANCE = new Line();
        private static final String value = "LINE";

        private Line() {
            super(0);
        }

        public final String toString() {
            return "Line";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$MergedCell;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MergedCell extends BlockType {
        public static final MergedCell INSTANCE = new MergedCell();
        private static final String value = "MERGED_CELL";

        private MergedCell() {
            super(0);
        }

        public final String toString() {
            return "MergedCell";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$Page;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Page extends BlockType {
        public static final Page INSTANCE = new Page();
        private static final String value = "PAGE";

        private Page() {
            super(0);
        }

        public final String toString() {
            return "Page";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$Query;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Query extends BlockType {
        public static final Query INSTANCE = new Query();
        private static final String value = "QUERY";

        private Query() {
            super(0);
        }

        public final String toString() {
            return "Query";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$QueryResult;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class QueryResult extends BlockType {
        public static final QueryResult INSTANCE = new QueryResult();
        private static final String value = "QUERY_RESULT";

        private QueryResult() {
            super(0);
        }

        public final String toString() {
            return "QueryResult";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    public static final class SdkUnknown extends BlockType {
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

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$SelectionElement;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SelectionElement extends BlockType {
        public static final SelectionElement INSTANCE = new SelectionElement();
        private static final String value = "SELECTION_ELEMENT";

        private SelectionElement() {
            super(0);
        }

        public final String toString() {
            return "SelectionElement";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$Signature;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Signature extends BlockType {
        public static final Signature INSTANCE = new Signature();
        private static final String value = "SIGNATURE";

        private Signature() {
            super(0);
        }

        public final String toString() {
            return "Signature";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$Table;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Table extends BlockType {
        public static final Table INSTANCE = new Table();
        private static final String value = "TABLE";

        private Table() {
            super(0);
        }

        public final String toString() {
            return "Table";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$TableFooter;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TableFooter extends BlockType {
        public static final TableFooter INSTANCE = new TableFooter();
        private static final String value = "TABLE_FOOTER";

        private TableFooter() {
            super(0);
        }

        public final String toString() {
            return "TableFooter";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$TableTitle;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TableTitle extends BlockType {
        public static final TableTitle INSTANCE = new TableTitle();
        private static final String value = "TABLE_TITLE";

        private TableTitle() {
            super(0);
        }

        public final String toString() {
            return "TableTitle";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$Title;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Title extends BlockType {
        public static final Title INSTANCE = new Title();
        private static final String value = "TITLE";

        private Title() {
            super(0);
        }

        public final String toString() {
            return "Title";
        }
    }

    /* JADX INFO: compiled from: BlockType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/textract/model/BlockType$Word;", "Laws/sdk/kotlin/services/textract/model/BlockType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Word extends BlockType {
        public static final Word INSTANCE = new Word();
        private static final String value = "WORD";

        private Word() {
            super(0);
        }

        public final String toString() {
            return "Word";
        }
    }

    private BlockType() {
    }

    public /* synthetic */ BlockType(int i2) {
        this();
    }
}
