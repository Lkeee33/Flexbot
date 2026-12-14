package com.amazon.rabbit.delivery;

import com.amazon.coral.annotation.customtrait.Trait;
import com.amazon.coral.model.AbstractTraits;
import com.amazon.coral.model.Model;
import com.amazon.coral.model.OperationModel;
import com.amazon.coral.model.ServiceModel;
import com.amazon.coral.model.StructureModel;
import com.amazon.coral.model.Traits;
import com.amazon.coral.model.ValidTrait;

/* JADX INFO: loaded from: classes26.dex */
@Trait(name = "generate", targets = {ServiceModel.class, OperationModel.class, StructureModel.class})
public class GenerationTrait extends AbstractTraits {
    @ValidTrait(requires = {})
    public GenerationTrait(Class<? extends Traits> cls, Model.Id id, String str, String str2) {
        super(cls, id, str, str2);
    }
}
