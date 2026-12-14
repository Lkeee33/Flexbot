package com.amplifyframework.predictions.aws.adapter;

import com.amplifyframework.predictions.models.EntityType;
import com.eze.api.EzeAPIConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EntityTypeAdapter.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/amplifyframework/predictions/aws/adapter/EntityTypeAdapter;", "", "<init>", "()V", "fromComprehend", "Lcom/amplifyframework/predictions/models/EntityType;", EzeAPIConstants.KEY_SUBVENTION_ENTITY, "", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EntityTypeAdapter {
    public static final EntityTypeAdapter INSTANCE = new EntityTypeAdapter();

    private EntityTypeAdapter() {
    }

    @JvmStatic
    public static final EntityType fromComprehend(String entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        aws.sdk.kotlin.services.comprehend.model.EntityType.INSTANCE.getClass();
        aws.sdk.kotlin.services.comprehend.model.EntityType entityTypeFromValue = aws.sdk.kotlin.services.comprehend.model.EntityType.Companion.fromValue(entity);
        if (Intrinsics.areEqual(entityTypeFromValue, aws.sdk.kotlin.services.comprehend.model.EntityType.Person.INSTANCE)) {
            return EntityType.PERSON;
        }
        if (Intrinsics.areEqual(entityTypeFromValue, aws.sdk.kotlin.services.comprehend.model.EntityType.Location.INSTANCE)) {
            return EntityType.LOCATION;
        }
        if (Intrinsics.areEqual(entityTypeFromValue, aws.sdk.kotlin.services.comprehend.model.EntityType.Organization.INSTANCE)) {
            return EntityType.ORGANIZATION;
        }
        if (Intrinsics.areEqual(entityTypeFromValue, aws.sdk.kotlin.services.comprehend.model.EntityType.CommercialItem.INSTANCE)) {
            return EntityType.COMMERCIAL_ITEM;
        }
        if (Intrinsics.areEqual(entityTypeFromValue, aws.sdk.kotlin.services.comprehend.model.EntityType.Event.INSTANCE)) {
            return EntityType.EVENT;
        }
        if (Intrinsics.areEqual(entityTypeFromValue, aws.sdk.kotlin.services.comprehend.model.EntityType.Date.INSTANCE)) {
            return EntityType.DATE;
        }
        if (Intrinsics.areEqual(entityTypeFromValue, aws.sdk.kotlin.services.comprehend.model.EntityType.Quantity.INSTANCE)) {
            return EntityType.QUANTITY;
        }
        if (Intrinsics.areEqual(entityTypeFromValue, aws.sdk.kotlin.services.comprehend.model.EntityType.Title.INSTANCE)) {
            return EntityType.TITLE;
        }
        return Intrinsics.areEqual(entityTypeFromValue, aws.sdk.kotlin.services.comprehend.model.EntityType.Other.INSTANCE) ? EntityType.UNKNOWN : EntityType.UNKNOWN;
    }
}
