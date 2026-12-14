package com.amazon.rabbit.delivery;

import com.amazon.coral.annotation.customtrait.Trait;
import com.amazon.coral.annotation.customtrait.TraitProperty;
import com.amazon.coral.model.AbstractTraits;
import com.amazon.coral.model.Model;
import com.amazon.coral.model.StructureModel;
import com.amazon.coral.model.Traits;
import com.amazon.coral.model.ValidTrait;
import com.amazon.coral.model.ValidTraitOr;

/* JADX INFO: loaded from: classes26.dex */
@Trait(name = "dbmapping", targets = {StructureModel.class})
public class DbMappingTrait extends AbstractTraits {
    private static final String GENERATE_PRIMARY_KEY = "generateprimarykey";
    private static final String TABLE_NAME = "tablename";
    private final boolean generatePrimaryKey;
    private final String tableName;

    @ValidTraitOr({@ValidTrait(requires = {TABLE_NAME}), @ValidTrait(requires = {TABLE_NAME, GENERATE_PRIMARY_KEY})})
    public DbMappingTrait(Class<? extends Traits> cls, Model.Id id, String str, String str2, @TraitProperty(name = TABLE_NAME) String str3, @TraitProperty(name = GENERATE_PRIMARY_KEY) boolean z2) {
        super(cls, id, str, str2);
        this.tableName = str3;
        this.generatePrimaryKey = z2;
    }

    @TraitProperty(name = GENERATE_PRIMARY_KEY)
    public boolean getGeneratePrimaryKey() {
        return this.generatePrimaryKey;
    }

    @TraitProperty(name = TABLE_NAME)
    public String getTableName() {
        return this.tableName;
    }
}
