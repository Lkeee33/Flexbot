package com.google.i18n.phonenumbers;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes15.dex */
public class Phonemetadata$PhoneNumberDesc implements Externalizable {
    private static final long serialVersionUID = 1;
    public boolean hasExampleNumber;
    public boolean hasNationalNumberPattern;
    public String nationalNumberPattern_ = "";
    public final ArrayList possibleLength_ = new ArrayList();
    public final ArrayList possibleLengthLocalOnly_ = new ArrayList();
    public String exampleNumber_ = "";

    public static final class Builder extends Phonemetadata$PhoneNumberDesc {
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        if (objectInput.readBoolean()) {
            String utf = objectInput.readUTF();
            this.hasNationalNumberPattern = true;
            this.nationalNumberPattern_ = utf;
        }
        int i2 = objectInput.readInt();
        for (int i3 = 0; i3 < i2; i3++) {
            this.possibleLength_.add(Integer.valueOf(objectInput.readInt()));
        }
        int i4 = objectInput.readInt();
        for (int i5 = 0; i5 < i4; i5++) {
            this.possibleLengthLocalOnly_.add(Integer.valueOf(objectInput.readInt()));
        }
        if (objectInput.readBoolean()) {
            String utf2 = objectInput.readUTF();
            this.hasExampleNumber = true;
            this.exampleNumber_ = utf2;
        }
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeBoolean(this.hasNationalNumberPattern);
        if (this.hasNationalNumberPattern) {
            objectOutput.writeUTF(this.nationalNumberPattern_);
        }
        ArrayList arrayList = this.possibleLength_;
        int size = arrayList.size();
        objectOutput.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            objectOutput.writeInt(((Integer) arrayList.get(i2)).intValue());
        }
        ArrayList arrayList2 = this.possibleLengthLocalOnly_;
        int size2 = arrayList2.size();
        objectOutput.writeInt(size2);
        for (int i3 = 0; i3 < size2; i3++) {
            objectOutput.writeInt(((Integer) arrayList2.get(i3)).intValue());
        }
        objectOutput.writeBoolean(this.hasExampleNumber);
        if (this.hasExampleNumber) {
            objectOutput.writeUTF(this.exampleNumber_);
        }
    }
}
