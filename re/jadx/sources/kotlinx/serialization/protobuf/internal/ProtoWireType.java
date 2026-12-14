package kotlinx.serialization.protobuf.internal;

import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Helpers.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0012"}, d2 = {"Lkotlinx/serialization/protobuf/internal/ProtoWireType;", "", "typeId", "", "<init>", "(Ljava/lang/String;II)V", "getTypeId", "()I", "INVALID", "VARINT", "i64", "SIZE_DELIMITED", "i32", "wireIntWithTag", "tag", "toString", "", "Companion", "kotlinx-serialization-protobuf"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ProtoWireType {
    INVALID(-1),
    VARINT(0),
    i64(1),
    SIZE_DELIMITED(2),
    i32(5);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final ProtoWireType[] entryArray;
    private final int typeId;

    /* JADX INFO: compiled from: Helpers.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlinx/serialization/protobuf/internal/ProtoWireType$Companion;", "", "<init>", "()V", "", "Lkotlinx/serialization/protobuf/internal/ProtoWireType;", "entryArray", "[Lkotlinx/serialization/protobuf/internal/ProtoWireType;", "kotlinx-serialization-protobuf"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    static {
        ProtoWireType next;
        int i2 = 0;
        INSTANCE = new Companion(i2);
        ProtoWireType[] protoWireTypeArr = new ProtoWireType[8];
        while (i2 < 8) {
            Iterator<ProtoWireType> it = getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (next.typeId != i2);
            ProtoWireType protoWireType = next;
            if (protoWireType == null) {
                protoWireType = INVALID;
            }
            protoWireTypeArr[i2] = protoWireType;
            i2++;
        }
        entryArray = protoWireTypeArr;
    }

    ProtoWireType(int i2) {
        this.typeId = i2;
    }

    public static EnumEntries<ProtoWireType> getEntries() {
        return $ENTRIES;
    }

    public final int getTypeId() {
        return this.typeId;
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(name());
        sb.append('(');
        return SieveCache$$ExternalSyntheticOutline0.m(sb, this.typeId, ')');
    }

    public final int wireIntWithTag(int tag) {
        return this.typeId | (tag << 3);
    }
}
