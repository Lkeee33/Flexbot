package com.amazon.lastmile.incidentreport.models;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidResourceIdentifier.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/lastmile/incidentreport/models/AndroidResourceIdentifier;", "Lcom/amazon/lastmile/incidentreport/models/ResourceIdentifier;", "id", "", "<init>", "(I)V", "getId", "()Ljava/lang/Integer;", "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AndroidResourceIdentifier extends ResourceIdentifier {
    public static final int $stable = 0;
    private final int id;

    public AndroidResourceIdentifier(int i2) {
        this.id = i2;
    }

    @Override // com.amazon.lastmile.incidentreport.models.ResourceIdentifier
    public Integer getId() {
        return Integer.valueOf(this.id);
    }
}
