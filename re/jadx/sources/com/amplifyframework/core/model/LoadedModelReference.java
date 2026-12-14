package com.amplifyframework.core.model;

import com.amplifyframework.core.model.Model;
import kotlin.Metadata;

/* JADX INFO: compiled from: ModelReference.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00018\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amplifyframework/core/model/LoadedModelReference;", "M", "Lcom/amplifyframework/core/model/Model;", "Lcom/amplifyframework/core/model/ModelReference;", "value", "getValue", "()Lcom/amplifyframework/core/model/Model;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LoadedModelReference<M extends Model> extends ModelReference<M> {
    M getValue();
}
