package com.amazon.geo.routingv2.elcamino;

import com.amazon.geo.client.navigation.Treatment;
import com.amazon.geo.mapsv2.texmex.treatments.TreatmentExtensionsKt;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.constants.TenantSpecificationWidgetConstants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TreatmentImpl.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J$\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\tj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\fH\u0016J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/amazon/geo/routingv2/elcamino/TreatmentImpl;", "Lcom/amazon/geo/client/navigation/Treatment;", TenantSpecificationWidgetConstants.ADDITIONAL_LOOKUP_KEY_TREATMENT, "Lcom/amazon/texmexconfig/models/Treatment;", "<init>", "(Lcom/amazon/texmexconfig/models/Treatment;)V", "name", "", "variables", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getValueAsBool", "", "key", "defaultValue", "getValueAsInt", "", "getValueAsLong", "", "getValueAsFloat", "", "getValueAsDouble", "", "getValueAsString", "Companion", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TreatmentImpl extends Treatment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final com.amazon.texmexconfig.models.Treatment treatment;

    /* JADX INFO: compiled from: TreatmentImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/geo/routingv2/elcamino/TreatmentImpl$Companion;", "", "<init>", "()V", "makeControlTreatment", "Lcom/amazon/geo/routingv2/elcamino/TreatmentImpl;", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TreatmentImpl makeControlTreatment() {
            com.amazon.texmexconfig.models.Treatment treatment = new com.amazon.texmexconfig.models.Treatment();
            treatment.setName("");
            treatment.setVariables(new HashMap());
            return new TreatmentImpl(treatment);
        }
    }

    public TreatmentImpl(com.amazon.texmexconfig.models.Treatment treatment) {
        Intrinsics.checkNotNullParameter(treatment, "treatment");
        this.treatment = treatment;
    }

    @Override // com.amazon.geo.client.navigation.Treatment
    public boolean getValueAsBool(String key, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return TreatmentExtensionsKt.getValueAsBoolean(this.treatment, key, defaultValue);
    }

    @Override // com.amazon.geo.client.navigation.Treatment
    public double getValueAsDouble(String key, double defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return TreatmentExtensionsKt.getValueAsDouble(this.treatment, key, defaultValue);
    }

    @Override // com.amazon.geo.client.navigation.Treatment
    public float getValueAsFloat(String key, float defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return TreatmentExtensionsKt.getValueAsFloat(this.treatment, key, defaultValue);
    }

    @Override // com.amazon.geo.client.navigation.Treatment
    public int getValueAsInt(String key, int defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return TreatmentExtensionsKt.getValueAsInt(this.treatment, key, defaultValue);
    }

    @Override // com.amazon.geo.client.navigation.Treatment
    public long getValueAsLong(String key, long defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return TreatmentExtensionsKt.getValueAsLong(this.treatment, key, defaultValue);
    }

    @Override // com.amazon.geo.client.navigation.Treatment
    public String getValueAsString(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return TreatmentExtensionsKt.getValueAsString(this.treatment, key, defaultValue);
    }

    @Override // com.amazon.geo.client.navigation.Treatment
    public String name() {
        String name = this.treatment.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.amazon.geo.client.navigation.Treatment
    public HashMap<String, String> variables() {
        Map<String, String> variables = this.treatment.getVariables();
        Intrinsics.checkNotNull(variables, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
        return (HashMap) variables;
    }
}
