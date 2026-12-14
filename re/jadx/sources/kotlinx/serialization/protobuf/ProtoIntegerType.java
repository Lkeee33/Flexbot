package kotlinx.serialization.protobuf;

import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerContractKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ProtoTypes.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lkotlinx/serialization/protobuf/ProtoIntegerType;", "", "signature", "", "<init>", "(Ljava/lang/String;IJ)V", "getSignature$kotlinx_serialization_protobuf", "()J", TakePhotoTaskHandlerContractKt.DEFAULT, "SIGNED", "FIXED", "kotlinx-serialization-protobuf"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ProtoIntegerType {
    DEFAULT(0),
    SIGNED(8589934592L),
    FIXED(17179869184L);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final long signature;

    ProtoIntegerType(long j2) {
        this.signature = j2;
    }

    public static EnumEntries<ProtoIntegerType> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: getSignature$kotlinx_serialization_protobuf, reason: from getter */
    public final long getSignature() {
        return this.signature;
    }
}
