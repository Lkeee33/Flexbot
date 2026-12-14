package aws.sdk.kotlin.services.comprehend.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EntityTypesListItem.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class EntityTypesListItem {
    public static final Companion Companion = new Companion(0);
    public final String type;

    /* JADX INFO: compiled from: EntityTypesListItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityTypesListItem$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String type;
    }

    /* JADX INFO: compiled from: EntityTypesListItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityTypesListItem$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public EntityTypesListItem(Builder builder) {
        String str = builder.type;
        if (str == null) {
            throw new IllegalArgumentException("A non-null value must be provided for type");
        }
        this.type = str;
    }

    public static EntityTypesListItem copy$default(EntityTypesListItem x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.EntityTypesListItem$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(EntityTypesListItem.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.type = x2.type;
        block.invoke(builder);
        return new EntityTypesListItem(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && EntityTypesListItem.class == obj.getClass() && Intrinsics.areEqual(this.type, ((EntityTypesListItem) obj).type);
    }

    public final int hashCode() {
        return this.type.hashCode();
    }

    public final String toString() {
        return SVGParser$$ExternalSyntheticOutline0.m(new StringBuilder("type="), this.type, new StringBuilder("EntityTypesListItem("), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
