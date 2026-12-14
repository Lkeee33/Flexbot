package com.amazon.rabbit.delivery;

import com.amazon.coral.annotation.customtrait.Trait;
import com.amazon.coral.annotation.customtrait.TraitProperty;
import com.amazon.coral.model.AbstractTraits;
import com.amazon.coral.model.Model;
import com.amazon.coral.model.Traits;
import com.amazon.coral.model.ValidTrait;

/* JADX INFO: loaded from: classes26.dex */
@Trait(name = "substitutemodel", targets = {Model.class})
public class SubstituteModelTrait extends AbstractTraits {
    public static final String SUBSTITUTE_MODEL = "model";
    private final String substituteModel;

    @ValidTrait(requires = {"model"})
    public SubstituteModelTrait(Class<? extends Traits> cls, Model.Id id, String str, String str2, @TraitProperty(name = "model") String str3) {
        super(cls, id, str, str2);
        this.substituteModel = str3;
    }

    @TraitProperty(name = "model")
    public String getSubstituteModel() {
        return this.substituteModel;
    }
}
