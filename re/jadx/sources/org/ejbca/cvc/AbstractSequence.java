package org.ejbca.cvc;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.ejbca.cvc.exception.ConstructionException;

/* JADX INFO: loaded from: classes21.dex */
public abstract class AbstractSequence extends CVCObject {
    private static final long serialVersionUID = 1;
    public final List<CVCTagEnum> allowedFields;
    public final HashMap subfields;

    public AbstractSequence(CVCTagEnum cVCTagEnum) {
        super(cVCTagEnum);
        this.subfields = new HashMap();
        this.allowedFields = Arrays.asList(getAllowedFields());
    }

    public void addSubfield(CVCObject cVCObject) throws ConstructionException {
        if (cVCObject != null) {
            CVCTagEnum cVCTagEnum = cVCObject.tag;
            if (!this.allowedFields.contains(cVCTagEnum)) {
                throw new ConstructionException("Field " + cVCTagEnum + " not allowed in " + getClass().getName());
            }
            HashMap map = this.subfields;
            if (!map.containsKey(cVCTagEnum)) {
                cVCObject.parent = this;
                map.put(cVCTagEnum, cVCObject);
            } else {
                throw new ConstructionException("Field " + cVCTagEnum + " has already been added to " + getClass().getName());
            }
        }
    }

    @Override // org.ejbca.cvc.CVCObject
    public final int encode(DataOutputStream dataOutputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream);
        Iterator<CVCObject> it = getEncodableFields().iterator();
        int iEncode = 0;
        while (it.hasNext()) {
            iEncode += it.next().encode(dataOutputStream2);
        }
        dataOutputStream2.close();
        int value = this.tag.getValue();
        int size = dataOutputStream.size();
        dataOutputStream.write(CVCObject.toByteArray(Integer.valueOf(value)));
        dataOutputStream.write(CVCObject.encodeLength(iEncode));
        dataOutputStream.write(byteArrayOutputStream.toByteArray());
        return dataOutputStream.size() - size;
    }

    public abstract CVCTagEnum[] getAllowedFields();

    @Override // org.ejbca.cvc.CVCObject
    public final String getAsText(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(super.getAsText(str));
        for (CVCObject cVCObject : getOrderedSubfields()) {
            stringBuffer.append(CVCObject.NEWLINE);
            stringBuffer.append(cVCObject.getAsText(str + "   "));
        }
        return stringBuffer.toString();
    }

    public final byte[] getDEREncoded() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                encode(new DataOutputStream(byteArrayOutputStream2));
                byteArrayOutputStream2.close();
                return byteArrayOutputStream2.toByteArray();
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public List<CVCObject> getEncodableFields() {
        return getOrderedSubfields();
    }

    public final CVCObject getOptionalSubfield(CVCTagEnum cVCTagEnum) {
        return (CVCObject) this.subfields.get(cVCTagEnum);
    }

    public ArrayList getOrderedSubfields() {
        ArrayList arrayList = new ArrayList();
        Iterator<CVCTagEnum> it = this.allowedFields.iterator();
        while (it.hasNext()) {
            CVCObject cVCObject = (CVCObject) this.subfields.get(it.next());
            if (cVCObject != null) {
                arrayList.add(cVCObject);
            }
        }
        return arrayList;
    }

    public final CVCObject getSubfield(CVCTagEnum cVCTagEnum) throws NoSuchFieldException {
        CVCObject cVCObject = (CVCObject) this.subfields.get(cVCTagEnum);
        if (cVCObject != null) {
            return cVCObject;
        }
        throw new NoSuchFieldException("Could not find subfield " + cVCTagEnum);
    }
}
