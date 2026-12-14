package com.amazon.rabbit.delivery;

import com.amazon.coral.annotation.customtrait.Trait;
import com.amazon.coral.annotation.customtrait.TraitProperty;
import com.amazon.coral.model.AbstractTraits;
import com.amazon.coral.model.Model;
import com.amazon.coral.model.OperationModel;
import com.amazon.coral.model.Traits;
import com.amazon.coral.model.ValidTrait;

/* JADX INFO: loaded from: classes26.dex */
@Trait(name = "proxyhttp", targets = {OperationModel.class})
public class ProxyHttpTrait extends AbstractTraits {
    public static final String URI = "uri";
    private final String uri;

    @ValidTrait(requires = {"uri"})
    public ProxyHttpTrait(Class<? extends Traits> cls, Model.Id id, String str, String str2, @TraitProperty(name = "uri") String str3) {
        super(cls, id, str, str2);
        this.uri = str3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ProxyHttpTrait) && getUri().equals(((ProxyHttpTrait) obj).getUri())) {
            return super.equals(obj);
        }
        return false;
    }

    @TraitProperty(name = "uri")
    public String getUri() {
        return this.uri;
    }

    public int hashCode() {
        return this.uri.hashCode() + (super.hashCode() * 31);
    }
}
