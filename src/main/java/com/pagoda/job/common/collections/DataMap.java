package com.pagoda.job.common.collections;

import org.apache.commons.collections4.map.ListOrderedMap;

import jakarta.servlet.http.HttpServletRequest;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Enumeration;
import java.util.Map;

public class DataMap extends ListOrderedMap<String, Object> {
    private static final long serialVersionUID = 6903206150499112061L;

    private boolean underScoreToCamelCase;

    public DataMap() {
        this(true);
    }

    public DataMap(boolean underScoreToCamelCase) {
        this.underScoreToCamelCase = true;
        this.underScoreToCamelCase = underScoreToCamelCase;
    }

    public DataMap(HttpServletRequest request) {
        this(request, true);
    }

    public DataMap(HttpServletRequest request, boolean underScoreToCamelCase) {
        this.underScoreToCamelCase = true;
        this.underScoreToCamelCase = underScoreToCamelCase;
        Enumeration<?> enumeration = request.getParameterNames();

        while(enumeration.hasMoreElements()) {
            String key = (String)enumeration.nextElement();
            String[] values = request.getParameterValues(key);
            if (values != null) {
                if (values.length > 1) {
                    this.put((String)key, values);
                } else {
                    this.put((String)key, values[0]);
                }
            }
        }

    }

    public Object put(String key, Object value) {
        String camelCaseKey = "";
        if (this.underScoreToCamelCase) {
            boolean isFirst = true;
            String[] tokens = key.split("_");
            StringBuilder camelBuilder = new StringBuilder();
            String[] var11 = tokens;
            int var10 = tokens.length;

            for(int var9 = 0; var9 < var10; ++var9) {
                String token = var11[var9];
                if (token.equals(token.toUpperCase())) {
                    token = token.toLowerCase();
                }

                if (isFirst) {
                    camelBuilder.append(Character.toLowerCase(token.charAt(0)));
                    isFirst = false;
                } else {
                    camelBuilder.append(Character.toUpperCase(token.charAt(0)));
                }

                camelBuilder.append(token.substring(1));
            }

            camelCaseKey = camelBuilder.toString();
        } else {
            camelCaseKey = key;
        }

        return super.put(camelCaseKey, value);
    }

    public Object getObject(Object key) {
        return this.get(key);
    }

    public String getString(Object key) {
        Object value = super.get(key);
        return value != null ? super.get(key).toString() : null;
    }

    public Boolean getBoolean(Object key) {
        // nullpointer 발생가능성 개선필요
        Object value = super.get(key);
        if (value != null) {
            if (value instanceof Boolean) {
                return (Boolean)value;
            }

            if (value instanceof String) {
                //return new Boolean((String)value);
                return Boolean.valueOf((String)value);
            }

            if (value instanceof Number) {
                Number num = (Number)value;
                if (num.intValue() != 0) {
                    return Boolean.TRUE;
                }

                return Boolean.FALSE;
            }
        }

        return null;
    }

    public Number getNumber(Object key) {
        Object value = super.get(key);
        if (value != null) {
            if (value instanceof Number) {
                return (Number)value;
            }

            if (value instanceof String) {
                try {
                    String text = (String)value;
                    return NumberFormat.getInstance().parse(text);
                } catch (ParseException var4) {
                    var4.printStackTrace();
                }
            }
        }

        return null;
    }

    public Byte getByte(Object key) {
        Number value = this.getNumber(key);
        if (value == null) {
            return null;
        } else {
            //return value instanceof Byte ? (Byte)value : new Byte(value.byteValue());
            return value instanceof Byte ? (Byte)value : Byte.valueOf(value.byteValue());
        }
    }

    public Short getShort(Object key) {
        Number value = this.getNumber(key);
        if (value == null) {
            return null;
        } else {
            //return value instanceof Short ? (Short)value : new Short(value.shortValue());
            return value instanceof Short ? (Short)value : Short.valueOf(value.shortValue());
        }
    }

    public Integer getInteger(Object key) {
        Number value = this.getNumber(key);
        if (value == null) {
            return null;
        } else {
            //return value instanceof Integer ? (Integer)value : new Integer(value.intValue());
            return value instanceof Integer ? (Integer)value : Integer.valueOf(value.intValue());
        }
    }

    public Long getLong(Object key) {
        Number value = this.getNumber(key);
        if (value == null) {
            return null;
        } else {
            //return value instanceof Long ? (Long)value : new Long(value.longValue());
            return value instanceof Long ? (Long)value : Long.valueOf(value.longValue());
        }
    }

    public Float getFloat(Object key) {
        Number value = this.getNumber(key);
        if (value == null) {
            return null;
        } else {
            //return value instanceof Float ? (Float)value : new Float(value.floatValue());
            return value instanceof Float ? (Float)value : Float.valueOf(value.floatValue());
        }
    }

    public Double getDouble(Object key) {
        Number value = this.getNumber(key);
        if (value == null) {
            return null;
        } else {
            //return value instanceof Double ? (Double)value : new Double(value.doubleValue());
            return value instanceof Double ? (Double)value : Double.valueOf(value.doubleValue());
        }
    }

    public Map<?, ?> getMap(Object key) {
        Object value = this.get(key);
        return value != null && value instanceof Map ? (Map)value : null;
    }

    public Object getObject(Object key, Object defaultValue) {
        Object value = this.get(key);
        return value != null ? value : defaultValue;
    }

    public String getString(Object key, String defaultValue) {
        String value = this.getString(key);
        if (value == null) {
            value = defaultValue;
        }

        return value;
    }

    public Boolean getBoolean(Object key, Boolean defaultValue) {
        Boolean value = this.getBoolean(key);
        if (value == null) {
            value = defaultValue;
        }

        return value;
    }

    public Number getNumber(Object key, Number defaultValue) {
        Number value = this.getNumber(key);
        if (value == null) {
            value = defaultValue;
        }

        return value;
    }

    public Byte getByte(Object key, Byte defaultValue) {
        Byte value = this.getByte(key);
        if (value == null) {
            value = defaultValue;
        }

        return value;
    }

    public Short getShort(Object key, Short defaultValue) {
        Short value = this.getShort(key);
        if (value == null) {
            value = defaultValue;
        }

        return value;
    }

    public Integer getInteger(Object key, Integer defaultValue) {
        Integer value = this.getInteger(key);
        if (value == null) {
            value = defaultValue;
        }

        return value;
    }

    public Long getLong(Object key, Long defaultValue) {
        Long value = this.getLong(key);
        if (value == null) {
            value = defaultValue;
        }

        return value;
    }

    public Float getFloat(Object key, Float defaultValue) {
        Float value = this.getFloat(key);
        if (value == null) {
            value = defaultValue;
        }

        return value;
    }

    public Double getDouble(Object key, Double defaultValue) {
        Double value = this.getDouble(key);
        if (value == null) {
            value = defaultValue;
        }

        return value;
    }

    public Map<?, ?> getMap(Object key, Map<?, ?> defaultValue) {
        Map<?, ?> value = this.getMap(key);
        if (value == null) {
            value = defaultValue;
        }

        return value;
    }

    public boolean getBooleanValue(Object key) {
        Boolean booleanObject = this.getBoolean(key);
        return booleanObject == null ? false : booleanObject;
    }

    public byte getByteValue(Object key) {
        Byte byteObject = this.getByte(key);
        return byteObject == null ? 0 : byteObject;
    }

    public short getShortValue(Object key) {
        Short shortObject = this.getShort(key);
        return shortObject == null ? 0 : shortObject;
    }

    public int getIntValue(Object key) {
        Integer integerObject = this.getInteger(key);
        return integerObject == null ? 0 : integerObject;
    }

    public long getLongValue(Object key) {
        Long longObject = this.getLong(key);
        return longObject == null ? 0L : longObject;
    }

    public float getFloatValue(Object key) {
        Float floatObject = this.getFloat(key);
        return floatObject == null ? 0.0F : floatObject;
    }

    public double getDoubleValue(Object key) {
        Double doubleObject = this.getDouble(key);
        return doubleObject == null ? 0.0 : doubleObject;
    }

    public boolean getBooleanValue(Object key, boolean defaultValue) {
        Boolean booleanObject = this.getBoolean(key);
        return booleanObject == null ? defaultValue : booleanObject;
    }

    public byte getByteValue(Object key, byte defaultValue) {
        Byte byteObject = this.getByte(key);
        return byteObject == null ? defaultValue : byteObject;
    }

    public short getShortValue(Object key, short defaultValue) {
        Short shortObject = this.getShort(key);
        return shortObject == null ? defaultValue : shortObject;
    }

    public int getIntValue(Object key, int defaultValue) {
        Integer integerObject = this.getInteger(key);
        return integerObject == null ? defaultValue : integerObject;
    }

    public long getLongValue(Object key, long defaultValue) {
        Long longObject = this.getLong(key);
        return longObject == null ? defaultValue : longObject;
    }

    public float getFloatValue(Object key, float defaultValue) {
        Float floatObject = this.getFloat(key);
        return floatObject == null ? defaultValue : floatObject;
    }

    public double getDoubleValue(Object key, double defaultValue) {
        Double doubleObject = this.getDouble(key);
        return doubleObject == null ? defaultValue : doubleObject;
    }

}
