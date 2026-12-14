package com.nimbusds.jwt;

import com.amazon.rabbit.android.presentation.core.BaseAuthenticatedWebViewFragment;
import com.nimbusds.jose.util.JSONArrayUtils;
import com.nimbusds.jose.util.JSONObjectUtils;
import com.nimbusds.jwt.util.DateUtils;
import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes17.dex */
public final class JWTClaimsSet implements Serializable {
    private static final Set<String> REGISTERED_CLAIM_NAMES;
    private static final long serialVersionUID = 1;
    public final LinkedHashMap claims;

    public static class Builder {
        public final LinkedHashMap claims = new LinkedHashMap();
    }

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("iss");
        hashSet.add(BaseAuthenticatedWebViewFragment.SUB);
        hashSet.add("aud");
        hashSet.add("exp");
        hashSet.add("nbf");
        hashSet.add("iat");
        hashSet.add("jti");
        REGISTERED_CLAIM_NAMES = Collections.unmodifiableSet(hashSet);
    }

    public JWTClaimsSet(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.claims = linkedHashMap;
        linkedHashMap.putAll(map);
    }

    public static Set<String> getRegisteredNames() {
        return REGISTERED_CLAIM_NAMES;
    }

    private static boolean isWrapper(Class<?> cls) {
        return cls == Integer.class || cls == Double.class || cls == Float.class || cls == Long.class || cls == Short.class || cls == Byte.class || cls == Character.class || cls == Boolean.class;
    }

    public static JWTClaimsSet parse(String str) throws ParseException {
        return parse(JSONObjectUtils.parse(str));
    }

    public static JWTClaimsSet parse(Map<String, Object> map) throws ParseException {
        Builder builder = new Builder();
        Iterator<String> it = map.keySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            LinkedHashMap linkedHashMap = builder.claims;
            if (!zHasNext) {
                return new JWTClaimsSet(linkedHashMap);
            }
            String next = it.next();
            next.getClass();
            switch (next) {
                case "aud":
                    Object obj = map.get("aud");
                    if (!(obj instanceof String)) {
                        if (obj instanceof List) {
                            linkedHashMap.put("aud", JSONObjectUtils.getStringList(map, "aud"));
                        } else {
                            if (obj != null) {
                                throw new ParseException("Illegal aud claim", 0);
                            }
                            linkedHashMap.put("aud", null);
                        }
                        break;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(JSONObjectUtils.getString(map, "aud"));
                        linkedHashMap.put("aud", arrayList);
                        break;
                    }
                    break;
                case "exp":
                    linkedHashMap.put("exp", JSONObjectUtils.getEpochSecondAsDate(map, "exp"));
                    break;
                case "iat":
                    linkedHashMap.put("iat", JSONObjectUtils.getEpochSecondAsDate(map, "iat"));
                    break;
                case "iss":
                    linkedHashMap.put("iss", JSONObjectUtils.getString(map, "iss"));
                    break;
                case "jti":
                    linkedHashMap.put("jti", JSONObjectUtils.getString(map, "jti"));
                    break;
                case "nbf":
                    linkedHashMap.put("nbf", JSONObjectUtils.getEpochSecondAsDate(map, "nbf"));
                    break;
                case "sub":
                    Object obj2 = map.get(BaseAuthenticatedWebViewFragment.SUB);
                    if (!(obj2 instanceof String)) {
                        if (obj2 instanceof Number) {
                            linkedHashMap.put(BaseAuthenticatedWebViewFragment.SUB, String.valueOf(obj2));
                        } else {
                            if (obj2 != null) {
                                throw new ParseException("Illegal sub claim", 0);
                            }
                            linkedHashMap.put(BaseAuthenticatedWebViewFragment.SUB, null);
                        }
                        break;
                    } else {
                        linkedHashMap.put(BaseAuthenticatedWebViewFragment.SUB, JSONObjectUtils.getString(map, BaseAuthenticatedWebViewFragment.SUB));
                        break;
                    }
                    break;
                default:
                    linkedHashMap.put(next, map.get(next));
                    break;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JWTClaimsSet) {
            return Objects.equals(this.claims, ((JWTClaimsSet) obj).claims);
        }
        return false;
    }

    public final List getStringListClaim() throws ParseException {
        List list;
        String[] strArr;
        LinkedHashMap linkedHashMap = this.claims;
        if (linkedHashMap.get("aud") == null) {
            list = null;
        } else {
            try {
                list = (List) linkedHashMap.get("aud");
            } catch (ClassCastException unused) {
                throw new ParseException("The aud claim is not a list / JSON array", 0);
            }
        }
        if (list == null) {
            strArr = null;
        } else {
            int size = list.size();
            strArr = new String[size];
            for (int i2 = 0; i2 < size; i2++) {
                try {
                    strArr[i2] = (String) list.get(i2);
                } catch (ClassCastException unused2) {
                    throw new ParseException("The aud claim is not a list / JSON array of strings", 0);
                }
            }
        }
        if (strArr == null) {
            return null;
        }
        return Collections.unmodifiableList(Arrays.asList(strArr));
    }

    public final int hashCode() {
        return Objects.hash(this.claims);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        List stringListClaim;
        Map<String, Object> mapNewJSONObject = JSONObjectUtils.newJSONObject();
        LinkedHashMap linkedHashMap = this.claims;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (entry.getValue() instanceof Date) {
                mapNewJSONObject.put(entry.getKey(), Long.valueOf(DateUtils.toSecondsSinceEpoch((Date) entry.getValue())));
            } else if ("aud".equals(entry.getKey())) {
                Object obj = linkedHashMap.get("aud");
                if (obj instanceof String) {
                    stringListClaim = Collections.singletonList((String) obj);
                } else {
                    try {
                        stringListClaim = getStringListClaim();
                        if (stringListClaim == null) {
                            stringListClaim = Collections.EMPTY_LIST;
                        }
                    } catch (ParseException unused) {
                        stringListClaim = Collections.EMPTY_LIST;
                    }
                }
                if (stringListClaim != null && !stringListClaim.isEmpty()) {
                    if (stringListClaim.size() == 1) {
                        mapNewJSONObject.put("aud", stringListClaim.get(0));
                    } else {
                        List<Object> listNewJSONArray = JSONArrayUtils.newJSONArray();
                        listNewJSONArray.addAll(stringListClaim);
                        mapNewJSONObject.put("aud", listNewJSONArray);
                    }
                }
            } else if (entry.getValue() != null) {
                mapNewJSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        return JSONObjectUtils.toJSONString(mapNewJSONObject);
    }
}
