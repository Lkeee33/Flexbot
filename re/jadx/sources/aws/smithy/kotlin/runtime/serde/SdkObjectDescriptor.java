package aws.smithy.kotlin.runtime.serde;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SdkObjectDescriptor.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class SdkObjectDescriptor extends SdkFieldDescriptor {
    public static final Companion Companion = new Companion(0);
    public final ArrayList fields;

    /* JADX INFO: compiled from: SdkObjectDescriptor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/serde/SdkObjectDescriptor$Builder;", "", "<init>", "()V", "serde"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public final ArrayList fields = new ArrayList();
        public final LinkedHashSet traits = new LinkedHashSet();

        public final void field(SdkFieldDescriptor field) {
            Intrinsics.checkNotNullParameter(field, "field");
            ArrayList arrayList = this.fields;
            field.index = arrayList.size();
            arrayList.add(field);
        }

        public final void trait(FieldTrait trait) {
            Intrinsics.checkNotNullParameter(trait, "trait");
            this.traits.add(trait);
        }
    }

    /* JADX INFO: compiled from: SdkObjectDescriptor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/serde/SdkObjectDescriptor$Companion;", "", "<init>", "()V", "serde"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public SdkObjectDescriptor(Builder builder) {
        super(SerialKind.Struct.INSTANCE, builder.traits);
        this.fields = builder.fields;
    }
}
