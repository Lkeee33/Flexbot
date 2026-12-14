package com.amazon.rabbit.delivery;

import com.amazon.coral.annotation.customtrait.Trait;
import com.amazon.coral.model.AbstractTraits;
import com.amazon.coral.model.Model;
import com.amazon.coral.model.ReferenceModel;
import com.amazon.coral.model.Traits;
import com.amazon.coral.model.ValidTrait;

/* JADX INFO: loaded from: classes26.dex */
@Trait(name = "foreignkey", targets = {ReferenceModel.class})
public class DbForeignKeyTrait extends AbstractTraits {
    @ValidTrait(requires = {})
    public DbForeignKeyTrait(Class<? extends Traits> cls, Model.Id id, String str, String str2) {
        super(cls, id, str, str2);
    }
}
