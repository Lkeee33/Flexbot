package com.amplifyframework.core.model;

import com.amplifyframework.annotations.InternalAmplifyApi;
import com.amplifyframework.core.model.Model;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ModelReference.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0014\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H'\u0082\u0001\u0002\u0007\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amplifyframework/core/model/ModelReference;", "M", "Lcom/amplifyframework/core/model/Model;", "", "getIdentifier", "", "", "Lcom/amplifyframework/core/model/LazyModelReference;", "Lcom/amplifyframework/core/model/LoadedModelReference;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ModelReference<M extends Model> {
    @InternalAmplifyApi
    Map<String, Object> getIdentifier();
}
