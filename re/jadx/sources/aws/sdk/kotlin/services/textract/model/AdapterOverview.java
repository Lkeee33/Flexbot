package aws.sdk.kotlin.services.textract.model;

import androidx.core.content.LocusIdCompat$$ExternalSyntheticOutline0;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import aws.sdk.kotlin.services.comprehend.model.DocumentReaderConfig$$ExternalSyntheticOutline0;
import aws.smithy.kotlin.runtime.time.Instant;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: AdapterOverview.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AdapterOverview {
    public static final Companion Companion = new Companion(0);
    public final String adapterId;
    public final String adapterName;
    public final Instant creationTime;
    public final ArrayList featureTypes;

    /* JADX INFO: compiled from: AdapterOverview.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/textract/model/AdapterOverview$Builder;", "", "<init>", "()V", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String adapterId;
        public String adapterName;
        public Instant creationTime;
        public ArrayList featureTypes;
    }

    /* JADX INFO: compiled from: AdapterOverview.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/textract/model/AdapterOverview$Companion;", "", "<init>", "()V", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public AdapterOverview(Builder builder) {
        this.adapterId = builder.adapterId;
        this.adapterName = builder.adapterName;
        this.creationTime = builder.creationTime;
        this.featureTypes = builder.featureTypes;
    }

    public static AdapterOverview copy$default(AdapterOverview x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.textract.model.AdapterOverview$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(AdapterOverview.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.adapterId = x2.adapterId;
        builder.adapterName = x2.adapterName;
        builder.creationTime = x2.creationTime;
        builder.featureTypes = x2.featureTypes;
        block.invoke(builder);
        return new AdapterOverview(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AdapterOverview.class != obj.getClass()) {
            return false;
        }
        AdapterOverview adapterOverview = (AdapterOverview) obj;
        return Intrinsics.areEqual(this.adapterId, adapterOverview.adapterId) && Intrinsics.areEqual(this.adapterName, adapterOverview.adapterName) && Intrinsics.areEqual(this.creationTime, adapterOverview.creationTime) && Intrinsics.areEqual(this.featureTypes, adapterOverview.featureTypes);
    }

    public final int hashCode() {
        String str = this.adapterId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.adapterName;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Instant instant = this.creationTime;
        int iHashCode3 = (iHashCode2 + (instant != null ? instant.value.hashCode() : 0)) * 31;
        ArrayList arrayList = this.featureTypes;
        return iHashCode3 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdapterOverview(");
        return DocumentReaderConfig$$ExternalSyntheticOutline0.m(LocusIdCompat$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("adapterId="), this.adapterId, AbstractJsonLexerKt.COMMA, sb, "adapterName="), this.adapterName, AbstractJsonLexerKt.COMMA, sb, "creationTime="), this.creationTime, AbstractJsonLexerKt.COMMA, sb, "featureTypes="), this.featureTypes, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
