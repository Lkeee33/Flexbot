package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amplifyframework.core.model.ModelIdentifier;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt$$ExternalSyntheticOutline1;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class FastJsonResponse {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
    @VisibleForTesting
    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final zaj CREATOR = new zaj();
        public final int zaa;
        public final boolean zab;
        public final int zac;
        public final boolean zad;

        @NonNull
        public final String zae;
        public final int zaf;

        @Nullable
        public final Class zag;

        @Nullable
        public final String zah;
        public final int zai;
        public zan zaj;

        @Nullable
        public final FieldConverter zak;

        public Field(int i2, int i3, boolean z2, int i4, boolean z3, String str, int i5, @Nullable String str2, @Nullable zaa zaaVar) {
            this.zai = i2;
            this.zaa = i3;
            this.zab = z2;
            this.zac = i4;
            this.zad = z3;
            this.zae = str;
            this.zaf = i5;
            if (str2 == null) {
                this.zag = null;
                this.zah = null;
            } else {
                this.zag = SafeParcelResponse.class;
                this.zah = str2;
            }
            if (zaaVar == null) {
                this.zak = null;
                return;
            }
            StringToIntConverter stringToIntConverter = zaaVar.zab;
            if (stringToIntConverter == null) {
                throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
            }
            this.zak = stringToIntConverter;
        }

        public Field(int i2, boolean z2, int i3, boolean z3, @NonNull String str, int i4, @Nullable Class cls, @Nullable FieldConverter fieldConverter) {
            this.zai = 1;
            this.zaa = i2;
            this.zab = z2;
            this.zac = i3;
            this.zad = z3;
            this.zae = str;
            this.zaf = i4;
            this.zag = cls;
            if (cls == null) {
                this.zah = null;
            } else {
                this.zah = cls.getCanonicalName();
            }
            this.zak = fieldConverter;
        }

        @NonNull
        @VisibleForTesting
        public static Field<byte[], byte[]> forBase64(@NonNull String str, int i2) {
            return new Field<>(8, false, 8, false, str, i2, null, null);
        }

        @NonNull
        public static Field<Boolean, Boolean> forBoolean(@NonNull String str, int i2) {
            return new Field<>(6, false, 6, false, str, i2, null, null);
        }

        @NonNull
        public static <T extends FastJsonResponse> Field<T, T> forConcreteType(@NonNull String str, int i2, @NonNull Class<T> cls) {
            return new Field<>(11, false, 11, false, str, i2, cls, null);
        }

        @NonNull
        public static <T extends FastJsonResponse> Field<ArrayList<T>, ArrayList<T>> forConcreteTypeArray(@NonNull String str, int i2, @NonNull Class<T> cls) {
            return new Field<>(11, true, 11, true, str, i2, cls, null);
        }

        @NonNull
        public static Field<Double, Double> forDouble(@NonNull String str, int i2) {
            return new Field<>(4, false, 4, false, str, i2, null, null);
        }

        @NonNull
        public static Field<Float, Float> forFloat(@NonNull String str, int i2) {
            return new Field<>(3, false, 3, false, str, i2, null, null);
        }

        @NonNull
        @VisibleForTesting
        public static Field<Integer, Integer> forInteger(@NonNull String str, int i2) {
            return new Field<>(0, false, 0, false, str, i2, null, null);
        }

        @NonNull
        public static Field<Long, Long> forLong(@NonNull String str, int i2) {
            return new Field<>(2, false, 2, false, str, i2, null, null);
        }

        @NonNull
        public static Field<String, String> forString(@NonNull String str, int i2) {
            return new Field<>(7, false, 7, false, str, i2, null, null);
        }

        @NonNull
        public static Field<HashMap<String, String>, HashMap<String, String>> forStringMap(@NonNull String str, int i2) {
            return new Field<>(10, false, 10, false, str, i2, null, null);
        }

        @NonNull
        public static Field<ArrayList<String>, ArrayList<String>> forStrings(@NonNull String str, int i2) {
            return new Field<>(7, true, 7, true, str, i2, null, null);
        }

        @NonNull
        public static Field withConverter(@NonNull String str, int i2, @NonNull FieldConverter<?, ?> fieldConverter, boolean z2) {
            fieldConverter.getClass();
            return new Field(7, z2, 0, false, str, i2, null, fieldConverter);
        }

        @NonNull
        public final String toString() {
            Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
            stringHelper.add(Integer.valueOf(this.zai), "versionCode");
            stringHelper.add(Integer.valueOf(this.zaa), "typeIn");
            stringHelper.add(Boolean.valueOf(this.zab), "typeInArray");
            stringHelper.add(Integer.valueOf(this.zac), "typeOut");
            stringHelper.add(Boolean.valueOf(this.zad), "typeOutArray");
            stringHelper.add(this.zae, "outputFieldName");
            stringHelper.add(Integer.valueOf(this.zaf), "safeParcelFieldId");
            String str = this.zah;
            if (str == null) {
                str = null;
            }
            stringHelper.add(str, "concreteTypeName");
            Class cls = this.zag;
            if (cls != null) {
                stringHelper.add(cls.getCanonicalName(), "concreteType.class");
            }
            FieldConverter fieldConverter = this.zak;
            if (fieldConverter != null) {
                stringHelper.add(fieldConverter.getClass().getCanonicalName(), "converterName");
            }
            return stringHelper.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i2) {
            int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
            SafeParcelWriter.writeInt(parcel, 1, this.zai);
            SafeParcelWriter.writeInt(parcel, 2, this.zaa);
            SafeParcelWriter.writeBoolean(parcel, 3, this.zab);
            SafeParcelWriter.writeInt(parcel, 4, this.zac);
            SafeParcelWriter.writeBoolean(parcel, 5, this.zad);
            SafeParcelWriter.writeString(parcel, 6, this.zae, false);
            SafeParcelWriter.writeInt(parcel, 7, this.zaf);
            String str = this.zah;
            if (str == null) {
                str = null;
            }
            SafeParcelWriter.writeString(parcel, 8, str, false);
            FieldConverter fieldConverter = this.zak;
            SafeParcelWriter.writeParcelable(parcel, 9, fieldConverter != null ? zaa.zaa(fieldConverter) : null, i2, false);
            SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
    public interface FieldConverter<I, O> {
    }

    @NonNull
    public static final Object zaD(@NonNull Field field, @Nullable Object obj) {
        if (field.zak != null) {
            FieldConverter fieldConverter = field.zak;
            Preconditions.checkNotNull(fieldConverter);
            StringToIntConverter stringToIntConverter = (StringToIntConverter) fieldConverter;
            stringToIntConverter.getClass();
            obj = (String) stringToIntConverter.zac.get(((Integer) obj).intValue());
            if (obj == null && stringToIntConverter.zab.containsKey("gms_unknown")) {
                return "gms_unknown";
            }
        }
        return obj;
    }

    private static final void zaF(StringBuilder sb, Field field, Object obj) {
        int i2 = field.zaa;
        if (i2 == 11) {
            Class cls = field.zag;
            Preconditions.checkNotNull(cls);
            sb.append(((FastJsonResponse) cls.cast(obj)).toString());
        } else {
            if (i2 != 7) {
                sb.append(obj);
                return;
            }
            sb.append(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
            sb.append(JsonUtils.escapeString((String) obj));
            sb.append(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
        }
    }

    private static final void zaG(String str) {
        if (Log.isLoggable("FastJsonResponse", 6)) {
            Log.e("FastJsonResponse", "Output field (" + str + ") has a null value, but expected a primitive");
        }
    }

    @NonNull
    public abstract Map<String, Field<?, ?>> getFieldMappings();

    @Nullable
    public final Object getFieldValue(@NonNull Field field) {
        String str = field.zae;
        if (field.zag == null) {
            return getValueObject();
        }
        Preconditions.checkState(getValueObject() == null, "Concrete field shouldn't be value object: %s", str);
        try {
            return getClass().getMethod("get" + Character.toUpperCase(str.charAt(0)) + str.substring(1), null).invoke(this, null);
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    @Nullable
    public abstract Object getValueObject();

    public final boolean isFieldSet(@NonNull Field field) {
        if (field.zac != 11) {
            return isPrimitiveFieldSet();
        }
        if (field.zad) {
            throw new UnsupportedOperationException("Concrete type arrays not supported");
        }
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    public abstract boolean isPrimitiveFieldSet();

    @NonNull
    public String toString() {
        Map<String, Field<?, ?>> fieldMappings = getFieldMappings();
        StringBuilder sb = new StringBuilder(100);
        for (String str : fieldMappings.keySet()) {
            Field<?, ?> field = fieldMappings.get(str);
            if (isFieldSet(field)) {
                Object objZaD = zaD(field, getFieldValue(field));
                if (sb.length() == 0) {
                    sb.append(VectorFormat.DEFAULT_PREFIX);
                } else {
                    sb.append(",");
                }
                StringsKt__StringsKt$$ExternalSyntheticOutline1.m(sb, ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR, str, "\":");
                if (objZaD != null) {
                    switch (field.zac) {
                        case 8:
                            sb.append(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
                            sb.append(Base64Utils.encode((byte[]) objZaD));
                            sb.append(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
                            break;
                        case 9:
                            sb.append(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
                            sb.append(Base64Utils.encodeUrlSafe((byte[]) objZaD));
                            sb.append(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
                            break;
                        case 10:
                            MapUtils.writeStringMapToJson(sb, (HashMap) objZaD);
                            break;
                        default:
                            if (field.zab) {
                                ArrayList arrayList = (ArrayList) objZaD;
                                sb.append("[");
                                int size = arrayList.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    if (i2 > 0) {
                                        sb.append(",");
                                    }
                                    Object obj = arrayList.get(i2);
                                    if (obj != null) {
                                        zaF(sb, field, obj);
                                    }
                                }
                                sb.append("]");
                            } else {
                                zaF(sb, field, objZaD);
                            }
                            break;
                    }
                } else {
                    sb.append("null");
                }
            }
        }
        if (sb.length() > 0) {
            sb.append(VectorFormat.DEFAULT_SUFFIX);
        } else {
            sb.append("{}");
        }
        return sb.toString();
    }
}
