package aws.sdk.kotlin.services.comprehend.model;

import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: RelationshipsListItem.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class RelationshipsListItem {
    public static final Companion Companion = new Companion(0);
    public final ArrayList ids;
    public final RelationshipType type;

    /* JADX INFO: compiled from: RelationshipsListItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/RelationshipsListItem$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ArrayList ids;
        public RelationshipType type;
    }

    /* JADX INFO: compiled from: RelationshipsListItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/RelationshipsListItem$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public RelationshipsListItem(Builder builder) {
        this.ids = builder.ids;
        this.type = builder.type;
    }

    public static RelationshipsListItem copy$default(RelationshipsListItem x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.RelationshipsListItem$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(RelationshipsListItem.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.ids = x2.ids;
        builder.type = x2.type;
        block.invoke(builder);
        return new RelationshipsListItem(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RelationshipsListItem.class != obj.getClass()) {
            return false;
        }
        RelationshipsListItem relationshipsListItem = (RelationshipsListItem) obj;
        return Intrinsics.areEqual(this.ids, relationshipsListItem.ids) && Intrinsics.areEqual(this.type, relationshipsListItem.type);
    }

    public final int hashCode() {
        ArrayList arrayList = this.ids;
        int iHashCode = (arrayList != null ? arrayList.hashCode() : 0) * 31;
        RelationshipType relationshipType = this.type;
        return iHashCode + (relationshipType != null ? relationshipType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelationshipsListItem(");
        StringBuilder sbM = ProduceFrameSignal$$ExternalSyntheticOutline0.m(new StringBuilder("ids="), this.ids, AbstractJsonLexerKt.COMMA, sb, "type=");
        sbM.append(this.type);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
