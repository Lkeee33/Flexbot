package aws.sdk.kotlin.services.rekognition.model;

import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import aws.sdk.kotlin.services.comprehend.model.BoundingBox$$ExternalSyntheticOutline0;
import aws.sdk.kotlin.services.comprehend.model.DocumentReaderConfig$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Label.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Label {
    public static final Companion Companion = new Companion(0);
    public final ArrayList aliases;
    public final ArrayList categories;
    public final Float confidence;
    public final ArrayList instances;
    public final String name;
    public final ArrayList parents;

    /* JADX INFO: compiled from: Label.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Label$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ArrayList aliases;
        public ArrayList categories;
        public Float confidence;
        public ArrayList instances;
        public String name;
        public ArrayList parents;
    }

    /* JADX INFO: compiled from: Label.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Label$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Label(Builder builder) {
        this.aliases = builder.aliases;
        this.categories = builder.categories;
        this.confidence = builder.confidence;
        this.instances = builder.instances;
        this.name = builder.name;
        this.parents = builder.parents;
    }

    public static Label copy$default(Label x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.Label$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Label.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.aliases = x2.aliases;
        builder.categories = x2.categories;
        builder.confidence = x2.confidence;
        builder.instances = x2.instances;
        builder.name = x2.name;
        builder.parents = x2.parents;
        block.invoke(builder);
        return new Label(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj != null && Label.class == obj.getClass()) {
                Label label = (Label) obj;
                Float f2 = label.confidence;
                if (Intrinsics.areEqual(this.aliases, label.aliases) && Intrinsics.areEqual(this.categories, label.categories)) {
                    Float f3 = this.confidence;
                    if (f3 != null) {
                        zEquals = f3.equals(f2);
                    } else {
                        zEquals = f2 == null;
                    }
                    if (zEquals && Intrinsics.areEqual(this.instances, label.instances) && Intrinsics.areEqual(this.name, label.name) && Intrinsics.areEqual(this.parents, label.parents)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ArrayList arrayList = this.aliases;
        int iHashCode = (arrayList != null ? arrayList.hashCode() : 0) * 31;
        ArrayList arrayList2 = this.categories;
        int iHashCode2 = (iHashCode + (arrayList2 != null ? arrayList2.hashCode() : 0)) * 31;
        Float f2 = this.confidence;
        int iHashCode3 = (iHashCode2 + (f2 != null ? f2.hashCode() : 0)) * 31;
        ArrayList arrayList3 = this.instances;
        int iHashCode4 = (iHashCode3 + (arrayList3 != null ? arrayList3.hashCode() : 0)) * 31;
        String str = this.name;
        int iHashCode5 = (iHashCode4 + (str != null ? str.hashCode() : 0)) * 31;
        ArrayList arrayList4 = this.parents;
        return iHashCode5 + (arrayList4 != null ? arrayList4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Label(");
        return DocumentReaderConfig$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(ProduceFrameSignal$$ExternalSyntheticOutline0.m(BoundingBox$$ExternalSyntheticOutline0.m(ProduceFrameSignal$$ExternalSyntheticOutline0.m(ProduceFrameSignal$$ExternalSyntheticOutline0.m(new StringBuilder("aliases="), this.aliases, AbstractJsonLexerKt.COMMA, sb, "categories="), this.categories, AbstractJsonLexerKt.COMMA, sb, "confidence="), this.confidence, AbstractJsonLexerKt.COMMA, sb, "instances="), this.instances, AbstractJsonLexerKt.COMMA, sb, "name="), this.name, AbstractJsonLexerKt.COMMA, sb, "parents="), this.parents, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
