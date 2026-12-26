package com.oplus.util;

public class OplusTypeCastingHelper {

    public OplusTypeCastingHelper() {}

    public static <T> T typeCasting(Class<T> clazz, Object obj) {
        if (clazz != null && clazz.isInstance(obj)) {
            return clazz.cast(obj);
        }
        if (clazz == android.content.res.OplusBaseConfiguration.class) {
            return clazz.cast(new android.content.res.OplusBaseConfiguration());
        }
        return null;
    }
}
