German University in Cairo


Faculty of Media Engineering and Technology
Spring 2026
Dr. Mohamed Karam CSEN604 - Data


Bases II


# Project MS1 Description (Deadline 12/4 at 11:59 pm)


# Introduction:


The main objective of this project is to dive deeper into a subset of the components and
functionality provided by a DBMS. Moreover, further focus and attention are to be directed
toward the assessment and analysis of the behavior and performance of these components.


Taking milestones one in perspective, the functionalities to be implemented are:


1. Create table.

2. Insert into table.

3. Select from table: 3.1. All data. 3.2. Based on a condition (as values per columns). 3.3. Using pointer (as direct record access).

4. Retrieve full (or partial) trace of operations performed on a table.


Update table.
Delete from table.


1.

2.


These requirements, theoretically speaking, are implemented as per the following historical
structure discussed in class:
1. DBMS level.
2. Table level.
3. Page level.


Record level.


4.


For the rest of this document, further elaborations regarding requirements, grading, starter code,
and simplification assumptions are provided.


# 1. Simplification Assumptions:


Towards achieving the main objective of this project, some assumptions are made to simplify
some tasks, opening more focus room for others.
These assumptions are as follows:


1. Data types normalization: For this milestone, all data are assumed to be of type STRING, such that no data types transformation is required, nor null/empty cells are to be taken into account. However, values are converted into integers before storage.

2. All selects are star selects (SELECT *): There will be no selection of specific columns to be returned, conditions will apply to the selection of the records (as the WHERE part).

3.

4. of string arrays as select output: As there is no reordering for columns, and for

![Description](MS1%20Description%20-%20converted_resources/image_001.jpeg)



uniform abstraction, the output of select functions is Arraylist of string arrays, which has no
restriction on the data structure used for storage and operations done on the data before the
output, but the output must be an Arraylist. (Hint, datatype casting from integer to string is needed.)


1. String array as insertion input: As per the data types simplification performed, a record to be inserted into a table is an array of strings.

2. Primary key of the table: No primary key of the table is required. Thereby, inserting a new record always goes to the end of the table. Moreover, an integer autoincrement is added to ea ch record a utomatically as the primary key.


Record to be updated: the recor d with a certain pri mary key or a certain condition is to be fully updated with a new inserted record.
Record to be deleted: the record with a certain primary key or a certain condition is to be deleted.


6.
7.


# 2. Grading:


Grading for this milestone will be performed using a set of unit tests for the DBMS level, each
with equal weight. In other words, the ratio of the correct (green) tests with respect to the total
number of test cases is the assigned grade.
There will a test file provided with the starter code, you can use this for the initial implementation
steps, the rest of the tests will be published one week after the publishing of the project
description.


# 3. Starter Code:


There will be three essential Java files provided:


1. DBApp.java
2. FileManager.java
3. DBAppTests.java


You can add any optional files, like:


1. Table.java
2. Page.java


Record.java


3.


The optional files, with their provided test files, are for guidance to start coding from different
difficulty levels. For detailed guidance, start from the optional ones, and for advanced coding,
start from the DBMS level. Only the DBApp code and test files will be graded.


# 4. Implementation details:


The project consists of 4 main components:


1. DBAppTests.java: This file contains the test units for the advanced level, you are not allowed to change anything in this file. This will be the same file used for grading after submission.




1. FileManager.java: This file is responsible for serializing and deserializing the table with its pages, you are not allowed to change anything in this file for it to work correctly. It starts by getting the directory of the project file to create a folder to store all the tables in it, called "Tables", this folder contains new folders for each new table created. This folder contains the serialized table file, with pages of the table. The methods that are in the file are:


a. public static boolean storeTable(String tableName, Table t)
This function is responsible for storing the table in its specific folder as a '.db' file that is
considered as the METADATA FILE for the table, the METADATA file for the table contains
all the information\attributes of the table WITHOUT the actual data of it. It takes the table
name and table object as input and returns True if the table is stored normally, and False
if there is an error storing the table.


1. public static Table loadTable(String tableName) This function is responsible for retrieving the saved table file from the 'Tables' directory. It takes the table name as input and returns the loaded table.

2. public pageNumber, Page p) This function is responsible the table folder, and acts just like the the page number, and the page object.


static boolean storeTablePage(String tableName, int


for storing the pages of the table. It stores it as a number in
storeTable function, but it takes the table name,


1.

2.


public static boolean storeTablePageRecord(String tableName, int pageNumber, Page p, Record r)
This fu nction is responsible for storing the record inside the pages of the table. It stores it as an array of numbers in the page.


public static Page loadTablePageRecord(String tableName, int pageNumber, int recordNumber)
This fu nction is responsible for loading a specific record from a page in a table by its index.


1. public static Page loadTablePage(String tableName, int pageNumber) This function is responsible for loading a specific page from a table by its index from the table folder, it acts just like the loadTable function, but takes the table name and the page number as input and returns the loaded page.

2. public static void reset() This function is responsible for emptying the 'Tables' directory by deleting all the folders and files inside of it.

3. public static String trace() This function is responsible for returning the 'Trace' file of the directory, the trace is a string that contains the table names with all their page names too.


Example for the file manager trace:
Tables{ student{ 0.db 1.db student.db } }, this means that there is only one
table created, that contains 2 pages.




1. DBApp.java: This folder contains the main project implementation, the DBApp class will contain functions that need to be implemented based on the assumptions above. You are not allowed to change any attribute name or function signature at all. The following is the details of the DBApp class:


a. The dataPageSize is the maximum number of rows/tuples allowed within a single
page, it is set only once with the value at the start of the class to be used later in the class.


static void createTable(String tableName, String[]


b. public
columnsNames)
This function is responsible
should be stored on the hard
yet.


for creating a new table with its column names, the table
disk in the 'Tables' directory, without creating new pages


1. public static void insert(String tableName, String[] record) This function is responsible for inserting a new record into the table, the record should be inserted into the pages of the specific table, and then the table and its pages should be updated on the hard disk.

2. public static ArrayList<String []> select(//Different Parameters) This function is responsible for selecting from the table, depending on the parameters the function takes, the output is determined: - For the input of only the table name, the output is equivalent to selecting everything from the table. - For the input of the table name, the column name(s), and the value(s), this is equivalent to selecting with some conditions in the WHERE. - For the input of the table name, a page number, and a record number, this returns the specific record from that page only, without passing through the whole table.

3. The 'Trace' of the table is a set of strings that contain the operations and changes done to the table, with the time of the operation execution. There are two types of trace getters: - public static String getFullTrace(String tableName): This gets the full trace string of the table, this trace string contains all the operations done on the table. - public static String getLastTrace(String tableName): This gets only one string that contains the last operation done on the table.


e. public static void update(//Different Parameters)
This fu nction is responsible for updating recor ds in the table, depending on the parameters the fu nction takes, the update to a record is per for med. F or the input of the table name, the column na me(s), the old value(s), and the new value(s) this i s equivalent to updating with some conditions in the WHERE.
f. public static ArrayList<String []> delete(//Different Parameters)
This fu nction is responsible for deleting fr om the table, depending on the parameters the function takes, the output is determined:
- For the input of only the table name, the output is equivalent to deleting everything from the table.
- For the input of the table na me, the col umn na me(s), and the value(s), this is equivalent to deleting with some conditions in the WHERE.
- For the input of the table na me, a page number, a nd a record number, this deletes the specific record from t hat page only, without passi ng through the whole ta ble.


1. public static void main(String []args) This contains the main code that will be used for testing the code implementation and outputs before trying the test files.

2. The optional classes are used for deep-level implementation and guidance, alongside the test




files for these classes.


# 5. Main method example:


This is an example of the main method:


<table>
 <tr>
  <th>public static void throws IOException</th>
 </tr>
 <tr>
  <th>{</th>
 </tr>
 <tr>
  <th>cols =</th>
 </tr>
 <tr>
  <th>createTable("student", cols);</th>
 </tr>
 <tr>
  <th>String[] r1 = {"1", "stud1", "CS", "5", "0.9"};</th>
 </tr>
 <tr>
  <th>insert("student", r1);</th>
 </tr>
 <tr>
  <th>String[] r2 = {"2", "stud2", "BI", "7", "1.2"};</th>
 </tr>
 <tr>
  <th>insert("student", r2);</th>
 </tr>
 <tr>
  <th>String[] r3 = {"3", "stud3", "CS", "2", "2.4"};</th>
 </tr>
 <tr>
  <th>insert("student", r3);</th>
 </tr>
 <tr>
  <th>String[] r4 = {"4", "stud4", "DMET", "9", "1.2"};</th>
 </tr>
 <tr>
  <th>insert("student", r4);</th>
 </tr>
 <tr>
  <th>r5 = {"5", "stud5", "BI", "4", "3.5"};</th>
 </tr>
 <tr>
  <th>insert("student", r5);</th>
 </tr>
 <tr>
  <th>System.out.println("Output of selecting the whole table content:");</th>
 </tr>
 <tr>
  <th>ArrayList&lt;String[]&gt; result1 = select("student");</th>
 </tr>
 <tr>
  <th>for :</th>
 </tr>
 <tr>
  <th>for (String str : array) {</th>
 </tr>
 <tr>
  <th>System.out.print(str + " ");</th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th>}</th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th>of the</th>
 </tr>
 <tr>
  <th>ArrayList&lt;String[]&gt; result2 = select("student", 1, 1);</th>
 </tr>
 <tr>
  <th>for :</th>
 </tr>
 <tr>
  <th>for str :</th>
 </tr>
 <tr>
  <th>System.out.print(str + " ");</th>
 </tr>
 <tr>
  <th>}</th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th>}</th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th>of the column</th>
 </tr>
 <tr>
  <th>ArrayList&lt;String[]&gt; result3 = select("student", new String[]{"gpa"}, new</th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th>for :</th>
 </tr>
 <tr>
  <th>for str : {</th>
 </tr>
</table>




<table>
 <tr>
  <th>+ "</th>
 </tr>
 <tr>
  <td>}</td>
 </tr>
 <tr>
  <td>System.out.println();</td>
 </tr>
 <tr>
  <td>}<br/>new</td>
 </tr>
 <tr>
  <td>delete("student", 1,1);<br/>delete("student", new String[]{"gpa"}, String[]{"2.2"});</td>
 </tr>
 <tr>
  <td>System.out.println("--------------------------------");</td>
 </tr>
 <tr>
  <td>Trace of the</td>
 </tr>
 <tr>
  <td></td>
 </tr>
 <tr>
  <td>System.out.println("--------------------------------");</td>
 </tr>
 <tr>
  <td>System.out.println("Last Trace of the table:");</td>
 </tr>
 <tr>
  <td></td>
 </tr>
 <tr>
  <td>System.out.println("--------------------------------");</td>
 </tr>
 <tr>
  <td>System.out.println("The trace of the Tables Folder:");</td>
 </tr>
 <tr>
  <td></td>
 </tr>
 <tr>
  <td></td>
 </tr>
 <tr>
  <td>System.out.println("--------------------------------");</td>
 </tr>
 <tr>
  <td>System.out.println("The trace of the Tables Folder after resetting:");</td>
 </tr>
 <tr>
  <td>System.out.println(FileManager.trace());</td>
 </tr>
 <tr>
  <td>}</td>
 </tr>
</table>


This is the output of this code snippet:


<table>
 <tr>
  <th>Output of selecting the whole table content:</th>
 </tr>
 <tr>
  <th>1 stud1 CS 5 0.9</th>
 </tr>
 <tr>
  <th>2 stud2 BI 7 1.2</th>
 </tr>
 <tr>
  <th>3 stud3 CS 2 2.4</th>
 </tr>
 <tr>
  <th>4 stud4 DMET 9 1.2</th>
 </tr>
 <tr>
  <th>5 stud5 BI 4 3.5</th>
 </tr>
 <tr>
  <th>--------------------------------</th>
 </tr>
 <tr>
  <th>Output of selecting the output by position:</th>
 </tr>
 <tr>
  <th>4 stud4 DMET 9 1.2</th>
 </tr>
 <tr>
  <th>--------------------------------</th>
 </tr>
 <tr>
  <th>Output of selecting the output by column condition:</th>
 </tr>
 <tr>
  <th>2 stud2 BI 7 1.2</th>
 </tr>
 <tr>
  <th>4 stud4 DMET 9 1.2</th>
 </tr>
 <tr>
  <th>--------------------------------</th>
 </tr>
 <tr>
  <th>Full Trace of the table:</th>
 </tr>
 <tr>
  <th>Table created name:student, name, semester,</th>
 </tr>
 <tr>
  <th>Inserted:[1, stud1, CS, 5, 0.9], at page number:0, execution time (mil):5</th>
 </tr>
 <tr>
  <th>Inserted:[2, stud2, BI, 7, 1.2], at page number:0, execution time (mil):6</th>
 </tr>
 <tr>
  <th>at execution time</th>
 </tr>
 <tr>
  <th>stud4, DMET, 9, at number:1, execution time</th>
 </tr>
 <tr>
  <th>Inserted:[5, stud5, BI, 4, 3.5], at page number:2, execution time (mil):6</th>
 </tr>
 <tr>
  <th>Select all pages:3, records:5, execution time (mil):8</th>
 </tr>
 <tr>
  <th>Select record:1, total count:1, execution time</th>
 </tr>
 <tr>
  <th>Select condition:[gpa]-&gt;[1.2], Records per page:[[0, 1], [1, 1]], records:2,</th>
 </tr>
 <tr>
  <th>execution time (mil):6</th>
 </tr>
 <tr>
  <th>Delete Delete pointer condition:[gpa]-&gt;[2.2], page:1, record:1, Records total per output page:[[0, count:1, 1], execution [1, 1]], time records:2, (mil):2 execution time (mil):6</th>
 </tr>
 <tr>
  <th>Pages Count: 3, Records Count: 5</th>
 </tr>
 <tr>
  <th>--------------------------------</th>
 </tr>
 <tr>
  <th>Last Trace of the table:</th>
 </tr>
</table>




<table>
 <tr>
  <th>Select Records records:2,</th>
 </tr>
 <tr>
  <td>execution time (mil):6</td>
 </tr>
 <tr>
  <td>--------------------------------</td>
 </tr>
 <tr>
  <td>The trace of the Tables Folder:</td>
 </tr>
 <tr>
  <td>0.db 1.db 2.db student.db</td>
 </tr>
 <tr>
  <td>--------------------------------</td>
 </tr>
 <tr>
  <td>The trace of the Tables Folder after</td>
 </tr>
 <tr>
  <td></td>
 </tr>
</table>


# 6. Submission rules:


Please note the following rules for the project:


1. The project is to be implemented individually.

2. The submission link will be available on the CMS one week before the deadline.

3. You are required to submit a zip file containing the following: a. A text file containing your name, ID, Tutorial, and major. b. The whole code folder, exported as a zip file. 4. You ARE NOT allowed to change any method name given from the starter code. 5. Any cross similarity with other submissions or any implementation for unrequired functionalities puts your code through a review process for potential cheating detection.


inprotected.com
