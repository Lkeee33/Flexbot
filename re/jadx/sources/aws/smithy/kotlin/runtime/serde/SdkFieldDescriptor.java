package aws.smithy.kotlin.runtime.serde;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SdkFieldDescriptor.kt */
/* JADX INFO: loaded from: classes22.dex */
public class SdkFieldDescriptor {
    public static final Companion Companion = new Companion(0);
    public int index;
    public final SerialKind kind;
    public final Set<FieldTrait> traits;

    /* JADX INFO: compiled from: SdkFieldDescriptor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/serde/SdkFieldDescriptor$Companion;", "", "<init>", "()V", "serde"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public /* synthetic */ SdkFieldDescriptor(SerialKind serialKind) {
        this(serialKind, SetsKt__SetsKt.emptySet(), 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SdkFieldDescriptor(SerialKind kind, Set<? extends FieldTrait> traits) {
        this(kind, traits, 0);
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(traits, "traits");
    }

    public SdkFieldDescriptor(SerialKind kind, Set traits, int i2) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(traits, "traits");
        this.kind = kind;
        this.index = 0;
        this.traits = traits;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SdkFieldDescriptor(SerialKind kind, FieldTrait... trait) {
        this(kind, ArraysKt___ArraysKt.toSet(trait), 0);
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(trait, "trait");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SdkFieldDescriptor.");
        sb.append(this.kind);
        sb.append("(traits=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', CollectionsKt___CollectionsKt.joinToString$default(this.traits, ",", null, null, 0, null, null, 62, null), sb);
    }
}
