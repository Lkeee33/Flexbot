package com.amazon.rabbit.delivery;

import com.amazon.coral.annotation.customtrait.Trait;
import com.amazon.coral.annotation.customtrait.TraitProperty;
import com.amazon.coral.model.AbstractTraits;
import com.amazon.coral.model.Model;
import com.amazon.coral.model.ReferenceModel;
import com.amazon.coral.model.StringModel;
import com.amazon.coral.model.Traits;
import com.amazon.coral.model.ValidTrait;

/* JADX INFO: loaded from: classes26.dex */
@Trait(name = "defaultvalue", targets = {ReferenceModel.class, StringModel.class})
public class DefaultValueTrait extends AbstractTraits {
    public static final String DEFAULT = "default";
    private final String defaultValue;

    @ValidTrait(requires = {"default"})
    public DefaultValueTrait(Class<? extends Traits> cls, Model.Id id, String str, String str2, @TraitProperty(name = "default") String str3) {
        super(cls, id, str, str2);
        this.defaultValue = str3;
    }

    @TraitProperty(name = "default")
    public String getDefaultValue() {
        return this.defaultValue;
    }
}
