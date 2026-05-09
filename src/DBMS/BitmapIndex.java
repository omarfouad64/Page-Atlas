package DBMS;

import java.io.Serializable;
import java.util.HashMap;

public class BitmapIndex implements Serializable
{
    private static final long serialVersionUID = 1L;
    private String columnName;
    private HashMap<String, StringBuilder> bitMap;
    private int size;

    public BitmapIndex(String columnName) 
    {
        this.columnName = columnName;
        this.bitMap = new HashMap<>();
        this.size = 0;
    }

    public void appendValue(String val) 
    {
        // Append '1' for the matching value, '0' for all others
        for (String key : bitMap.keySet()) {
            if (key.equals(val)) {
                bitMap.get(key).append("1");
            } else {
                bitMap.get(key).append("0");
            }
        }
        
        // If the value is entirely new to the index, initialize it
        if (!bitMap.containsKey(val)) {
            StringBuilder sb = new StringBuilder();
            // Pad with 0s for all previous records
            for (int i = 0; i < size; i++) {
                sb.append("0");
            }
            sb.append("1");
            bitMap.put(val, sb);
        }
        size++;
    }

    public String getBits(String val) 
    {
        if (bitMap.containsKey(val)) {
            return bitMap.get(val).toString();
        }
        // If the value doesn't exist, return a sequence of 0s based on index size
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < size; i++) {
            sb.append("0");
        }
        return sb.toString();
    }
}
