package DBMS;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;

public class Table implements Serializable 
{
    private static final long serialVersionUID = 1L;
    private String name;
    private String[] columnsNames;
    private int pageCount;
    private int recordsCount;
    private ArrayList<String> traceHistory;
    private ArrayList<String> indexedColumns;

    public Table(String name, String[] columnsNames) 
    {
        this.name = name;
        this.columnsNames = columnsNames;
        this.pageCount = 0;
        this.recordsCount = 0;
        this.traceHistory = new ArrayList<>();
        this.indexedColumns = new ArrayList<>();
        this.traceHistory.add("Table created name: " + name + ", columnsNames: " + Arrays.toString(columnsNames));
    }

    public String getName() { return name; }
    public String[] getColumnsNames() { return columnsNames; }
    public int getPageCount() { return pageCount; }
    public void setPageCount(int pageCount) { this.pageCount = pageCount; }
    public int getRecordsCount() { return recordsCount; }
    public void incrementRecordsCount() { this.recordsCount++; }
    public void addTrace(String trace) { this.traceHistory.add(trace); }

    public ArrayList<String> getIndexedColumns() {
        return indexedColumns;
    }

    public void addIndexedColumn(String colName) {
        if (!indexedColumns.contains(colName)) {
            indexedColumns.add(colName);
        }
    }

    public String getLastTrace() 
    {
        if (traceHistory.isEmpty()) return "";
        return traceHistory.get(traceHistory.size() - 1);
    }

    public String getFullTrace() 
    {
        return getFullTrace(true);
    }

    public String getFullTrace(boolean includeIndexedColumns) 
    {
        StringBuilder sb = new StringBuilder();
        for (String trace : traceHistory) {
            sb.append(trace).append("\n");
        }
        sb.append("Pages Count: ").append(pageCount)
          .append(", Records Count: ").append(recordsCount);
        if (includeIndexedColumns) {
            sb.append(", Indexed Columns: ").append(indexedColumns.toString());
        }
        return sb.toString();
    }
}
