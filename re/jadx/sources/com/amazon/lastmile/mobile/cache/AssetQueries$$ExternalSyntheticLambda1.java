package com.amazon.lastmile.mobile.cache;

import app.cash.sqldelight.db.SqlPreparedStatement;
import com.squareup.workflow1.StatefulWorkflow;
import com.withpersona.sdk2.inquiry.document.DocumentWorkflow;
import com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class AssetQueries$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ AssetQueries$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return AssetQueries.updateMetadata$lambda$0((String) this.f$0, (String) this.f$1, (SqlPreparedStatement) obj);
            default:
                return DocumentWorkflow.componentNamesToActions$lambda$50((DocumentWorkflow) this.f$0, (StatefulWorkflow.RenderContext) this.f$1, (UiComponent) obj);
        }
    }
}
