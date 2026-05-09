package DBMS;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class DBApp 
{
    static int dataPageSize = 2;

    public static void createTable(String tableName, String[] columnsNames) 
    {
        Table t = new Table(tableName, columnsNames);
        FileManager.storeTable(tableName, t);
    }

    public static void insert(String tableName, String[] record) 
    {
        long startTime = System.currentTimeMillis();
        Table t = FileManager.loadTable(tableName);
        if (t == null) return;

        int currentPageIndex = t.getPageCount() - 1;
        Page p;

        if (currentPageIndex < 0) 
        {
            p = new Page();
            currentPageIndex = 0;
            t.setPageCount(1);
        } 
        else 
        {
            p = FileManager.loadTablePage(tableName, currentPageIndex);
            if (p.isFull()) 
            {
                p = new Page();
                currentPageIndex++;
                t.setPageCount(t.getPageCount() + 1);
            }
        }

        p.addRecord(record);
        t.incrementRecordsCount();
        
        FileManager.storeTablePage(tableName, currentPageIndex, p);
        
        long timeTaken = System.currentTimeMillis() - startTime;
        t.addTrace("Inserted: " + Arrays.toString(record) + ", at page number:" + currentPageIndex + ", execution time (mil):" + timeTaken);
        FileManager.storeTable(tableName, t);
    }

    public static ArrayList<String[]> select(String tableName) 
    {
        long startTime = System.currentTimeMillis();
        Table t = FileManager.loadTable(tableName);
        ArrayList<String[]> result = new ArrayList<>();
        
        if (t == null) return result;

        for (int i = 0; i < t.getPageCount(); i++) 
        {
            Page p = FileManager.loadTablePage(tableName, i);
            result.addAll(p.getRecords());
        }

        long timeTaken = System.currentTimeMillis() - startTime;
        t.addTrace("Select all pages:" + t.getPageCount() + ", records:" + t.getRecordsCount() + ", execution time (mil):" + timeTaken);
        FileManager.storeTable(tableName, t);
        
        return result;
    }

    public static ArrayList<String[]> select(String tableName, int pageNumber, int recordNumber) 
    {
        long startTime = System.currentTimeMillis();
        Table t = FileManager.loadTable(tableName);
        ArrayList<String[]> result = new ArrayList<>();
        
        if (t == null) return result;

        Page p = FileManager.loadTablePage(tableName, pageNumber);
        if (p != null && recordNumber < p.getRecords().size()) 
        {
            result.add(p.getRecords().get(recordNumber));
        }

        long timeTaken = System.currentTimeMillis() - startTime;
        t.addTrace("Select pointer page:" + pageNumber + ", record:" + recordNumber + ", execution time (mil):" + timeTaken);
        FileManager.storeTable(tableName, t);
        
        return result;
    }

    public static ArrayList<String[]> select(String tableName, String[] cols, String[] vals) 
    {
        long startTime = System.currentTimeMillis();
        Table t = FileManager.loadTable(tableName);
        ArrayList<String[]> result = new ArrayList<>();
        
        if (t == null) return result;

        String[] tableCols = t.getColumnsNames();
        int[] targetIndices = new int[cols.length];
        
        for (int i = 0; i < cols.length; i++) 
        {
            for (int j = 0; j < tableCols.length; j++) 
            {
                if (cols[i].equals(tableCols[j])) 
                {
                    targetIndices[i] = j;
                    break;
                }
            }
        }

        int[] pageFrequency = new int[t.getPageCount()];

        for (int i = 0; i < t.getPageCount(); i++) 
        {
            Page p = FileManager.loadTablePage(tableName, i);
            ArrayList<String[]> records = p.getRecords();
            
            for (String[] record : records) 
            {
                boolean match = true;
                for (int c = 0; c < targetIndices.length; c++) 
                {
                    if (!record[targetIndices[c]].equals(vals[c])) 
                    {
                        match = false;
                        break;
                    }
                }
                if (match) 
                {
                    result.add(record);
                    pageFrequency[i]++;
                }
            }
        }

        ArrayList<String> pagesCounts = new ArrayList<>();
        for (int i = 0; i < pageFrequency.length; i++) 
        {
            if (pageFrequency[i] != 0) 
            {
                pagesCounts.add("[" + i + ", " + pageFrequency[i] + "]");
            }
        }

        long timeTaken = System.currentTimeMillis() - startTime;
        t.addTrace("Select condition: " + Arrays.toString(cols) + "->" + Arrays.toString(vals) + ", Records per page: " + pagesCounts.toString() + ", records:" + result.size() + ", execution time (mil):" + timeTaken);
        FileManager.storeTable(tableName, t);
        
        return result;
    }

    public static void createBitMapIndex(String tableName, String colName) 
    {

    }

    public static String getValueBits(String tableName, String colName, String value) 
    {

        return "";
    }

    public static ArrayList<String[]> selectIndex(String tableName, String[] cols, String[] vals) 
    {

        return new ArrayList<String[]>();
    }

    public static ArrayList<String[]> validateRecords(String tableName) 
    {

        return new ArrayList<String[]>();
    }

    public static void recoverRecords(String tableName, ArrayList<String[]> missing) 
    {

    }

    public static String getFullTrace(String tableName) 
    {
        Table t = FileManager.loadTable(tableName);
        if (t != null) return t.getFullTrace();
        return "";
    }

    public static String getLastTrace(String tableName) 
    {
        Table t = FileManager.loadTable(tableName);
        if (t != null) return t.getLastTrace();
        return "";
    }

    public static void main(String[] args) throws IOException 
    {
        String[] cols = {"id","name","major","semester","gpa"};
        createTable("student", cols);
        String[] r1 = {"1", "stud1", "CS", "5", "0.9"};
        insert("student", r1);

        String[] r2 = {"2", "stud2", "BI", "7", "1.2"};
        insert("student", r2);

        String[] r3 = {"3", "stud3", "CS", "2", "2.4"};
        insert("student", r3);

        String[] r4 = {"4", "stud4", "DMET", "9", "1.2"};
        insert("student", r4);

        String[] r5 = {"5", "stud5", "BI", "4", "3.5"};
        insert("student", r5);


        System.out.println("Output of selecting the whole table content:");
        ArrayList<String[]> result1 = select("student");
        for (String[] array : result1) {
            for (String str : array) {
                System.out.print(str + " ");
            }
        System.out.println();
        }

        System.out.println("--------------------------------");
        System.out.println("Output of selecting the output by position:");
        ArrayList<String[]> result2 = select("student", 1, 1);
        for (String[] array : result2) {
            for (String str : array) {
                System.out.print(str + " ");
            }
        System.out.println();
        }

        System.out.println("--------------------------------");
        System.out.println("Output of selecting the output by column condition:");
        ArrayList<String[]> result3 = select("student", new String[]{"gpa"}, new
        String[]{"1.2"});
        for (String[] array : result3) {
            for (String str : array) {
                System.out.print(str + " ");
            }
        System.out.println();
        }

        System.out.println("--------------------------------");
        System.out.println("Full Trace of the table:");
        System.out.println(getFullTrace("student"));
        System.out.println("--------------------------------");
        System.out.println("Last Trace of the table:");
        System.out.println(getLastTrace("student"));
        System.out.println("--------------------------------");
        System.out.println("The trace of the Tables Folder:");
        System.out.println(FileManager.trace());
        FileManager.reset();
        System.out.println("--------------------------------");
        System.out.println("The trace of the Tables Folder after resetting:");
        System.out.println(FileManager.trace());
    }
}