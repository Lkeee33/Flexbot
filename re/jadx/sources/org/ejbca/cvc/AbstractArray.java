package org.ejbca.cvc;

import java.util.ArrayList;
import org.ejbca.cvc.exception.ConstructionException;

/* JADX INFO: loaded from: classes21.dex */
public abstract class AbstractArray extends AbstractSequence {
    private static final long serialVersionUID = 1;
    public final CVCTagEnum allowedField;
    public final ArrayList subfields;

    public AbstractArray(CVCTagEnum cVCTagEnum) {
        super(cVCTagEnum);
        this.subfields = new ArrayList();
        this.allowedField = CVCTagEnum.DISCRETIONARY_DATA_TEMPLATE;
    }

    @Override // org.ejbca.cvc.AbstractSequence
    public final void addSubfield(CVCObject cVCObject) throws ConstructionException {
        if (cVCObject != null) {
            CVCTagEnum cVCTagEnum = cVCObject.tag;
            if (this.allowedField == cVCTagEnum) {
                cVCObject.parent = this;
                this.subfields.add(cVCObject);
            } else {
                throw new ConstructionException("Field " + cVCTagEnum + " not allowed in " + getClass().getName());
            }
        }
    }

    @Override // org.ejbca.cvc.AbstractSequence
    public final CVCTagEnum[] getAllowedFields() {
        return new CVCTagEnum[]{CVCTagEnum.DISCRETIONARY_DATA_TEMPLATE};
    }

    @Override // org.ejbca.cvc.AbstractSequence
    public final ArrayList getOrderedSubfields() {
        return new ArrayList(this.subfields);
    }
}
