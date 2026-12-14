package com.amazon.coral.annotation.converters;

import com.amazon.coral.Strings;
import com.amazon.coral.annotation.WrapperType;
import com.amazon.coral.annotation.customtrait.IValueConverter;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.lang.reflect.Method;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes23.dex */
public class WrapperTypeFieldConverter implements IValueConverter<Object, String> {
    @Override // com.amazon.coral.annotation.customtrait.IValueConverter
    public String convert(Object obj) {
        Class<?> cls = obj.getClass();
        try {
            Method method = cls.getMethod("isInputWrapped", null);
            Method method2 = cls.getMethod("isOutputWrapped", null);
            boolean zBooleanValue = ((Boolean) method.invoke(obj, null)).booleanValue();
            boolean zBooleanValue2 = ((Boolean) method2.invoke(obj, null)).booleanValue();
            ArrayList arrayList = new ArrayList();
            if (zBooleanValue) {
                arrayList.add(WrapperType.class.getName() + InstructionFileId.DOT + WrapperType.INPUT.name());
            }
            if (zBooleanValue2) {
                arrayList.add(WrapperType.class.getName() + InstructionFileId.DOT + WrapperType.OUTPUT.name());
            }
            if (arrayList.isEmpty()) {
                arrayList.add(WrapperType.class.getName() + InstructionFileId.DOT + WrapperType.INPUT.name());
                arrayList.add(WrapperType.class.getName() + InstructionFileId.DOT + WrapperType.OUTPUT.name());
            }
            return VectorFormat.DEFAULT_PREFIX + Strings.join(",", arrayList) + VectorFormat.DEFAULT_SUFFIX;
        } catch (NoSuchMethodException e2) {
            throw new IllegalArgumentException("source must be a WrapperTraits", e2);
        } catch (Exception e3) {
            throw new RuntimeException("could not read properties off the trait", e3);
        }
    }
}
