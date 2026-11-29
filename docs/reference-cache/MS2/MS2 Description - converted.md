German University in Cairo


Faculty of Media Engineering and Technology
Dr. Mohamed Karam
CSEN604 - Data


Bases II


# Project MS2 Description (Deadline 18/5 at 11:59 pm)


# Introduction:


The main objective of this project is to continue the implementation of other functionalities of
the DBMS. The main focus will be directed on index behaviors. Alongside the recovery of data.
dive deeper into a subset of the components and functionality provided by a DBMS. Moreover,
further focus and attention are to be directed toward the assessment and analysis of the
behavior and performance of these components.


The main functionalities to be implemented for milestone two are:


1. Create the Bitmap index.

2. Insert into the Bitmap index.

3. Select using index.

4. Data recovery (restoring).


These functionalities will be added to the implementation of milestone one. You either use your
own implementation, or use the sample solution of milestone one that is uploaded on the CMS.


For the rest of this document, further elaborations regarding requirements, grading, starter code,
and simplification assumptions are provided.


# 1. Simplification Assumptions:


Towards achieving the main objective of this project, some assumptions are made to simplify
some tasks, opening more focus room for others.
These assumptions are as follows:


1. The bitmap index implementation: The implementation of the bitmap is the same of the one taught in the course, for further information recheck the lecture and practice assignment.

2. Index creation: The index is only created when the creation function is called, not upon the table creation.

3. Index updates alongside the table: The index should be updated (after creation) with every insertion done to the table. Hint: the new values should be inserted in both the table and the index.

![Description](MS2%20Description%20-%20converted_resources/image_001.jpeg)



1. The loss data will be a whole page: The recovery should be done of a whole missing page, not few records from a page, there will be a code given to remove the pages, you are not required to implement a delete function.


# 2. Grading:


Grading for this milestone will be performed using a set of unit tests for the DBMS level, each
with equal weight. In other words, the ratio of the correct (green) tests with respect to the total
number of test cases is the assigned grade.
There will a test file provided with the starter code, you can use this for the initial implementation
steps, the rest of the tests will be published one week after the publishing of the project
description.


# 3. Starter Code:


You must continue your implementation on one of your own of milestone 1 or use the sample
solution of the milestone on the CMS. Your implementation should contain the same files from
milestone 1, with milestone 2 files, which are:


1. DBApp.java
2. FileManager.java (You will be given a new updated file to help with the index).
3. DBAppTestsMS2.java


You can add any optional files, like:


1. BitMapIndex.java


You will need to take the method signatures from section 4.3. (Implementation details ->
DBApp.java) and add them all to the DBApp file you will continue using from milestone 1. DO
NOT CHANGE any method signature when adding to the DBApp.java


# 4. Implementation details:


The project consists of 4 main components:


# 1. DBAppTestsMS2.java:


This file contains the test units for the advanced level, you are not allowed to change anything
in this file.


# 2. FileManager.java:


The file will be the same as the one used in milestone one, with two added new functions to
aid with the index implementation.
Those new methods are:




a. Public static boolean storeTableIndex(String tableName, String


columnName, BitmapIndex b)
This function is responsible for storing the index created on a specific column in the table.
The index is saved in the same folder as the table and its pages in the 'Tables' folder. The
index file is saved as the column name + '.db'. It takes the table name and the indexed
column name with the index as input and returns a boolean that shows if the index is
saved successfully (return True), or not (returns False).


b. public static BitmapIndex loadTableIndex(String tableName, String


columnName)
This function is responsible for retrieving the saved index file from the 'Tables' directory.
It takes the table name and the indexed column name as input and returns the loaded
index.


# 3. DBApp.java:


This file contains the main project implementation, you are required to finish the new
implementation of the new added functions that are responsible for the index (creation and
selection), and the data recovery. You are not allowed to change any attribute name or
function signature at all.
The following is the details of the DBApp class:


static ArrayList<String []> validateRecords(String


a. Public


tableName)
This function is
the table. The missing
table name and returns
after its page is removed).


responsible for checking if there is any missing records from the pages of
pages can be: no pages, one page, and multiple pages. It takes the
an arraylist of the missing records (the ones that were deleted


b. public static void recoverRecords(String tableName,


ArrayList<String[]> missing)
This function is responsible for recovering the missing records, which may be of a single
page or multiple pages, and pages from the table. The missing data should be recovered
in its old place, do not just insert the missing records again into the end of the table. It
takes the list of missing records and the table name, and doesn't return anything, the new
table should just be saved on the hard disk and the trace should be updated.


1. public static void createBitMapIndex(String tableName, String colName) This function is responsible for creating the bitmap index for a specific column of a given table, then save that index to the hard disk. It takes the table name and the column name that needs to be indexed, and returns nothing.




1. public static String getValueBits(String tableName, String colName, String value) This function is responsible for returning the bitstream from the index of a specific column of a specific value. The function take the table name, the column name indexed, and the value to get its bitstream (locations). It returns a string containing the bitstream (locations) of that value.

2. Public static ArrayList<String []> selectIndex(String tableName, String[] cols, String[] vals) This function is responsible for selecting rows with a specific condition using index. There are 3 cases for the selection: - Selection when all columns have indices created on them: each index on each column will be used to get the result set of its condition, then the results will be ANDed together to get the final result. - Selection when only one column has an index on it: The index must be used to get the result that satisfies the condition on that column, then linear conditioning will be done on the result set to get the final result. - Selection when multiple but not all columns have indices on: The result will be an output of the past two combined, the indices will be used to get the result of each condition on the column alone then ANDed together to get a result set, then the final conditions will be done linearly to get the final result. - Selection with no indices created: This will do all linear search to output the results.

3. The 'Trace' of the table should be updated with each new functionality that is added from the new functionalities.


4. The optional classes are used for deep-level implementation and guidance, alongside the test
files for these classes.


# 5. Main method example:


Example of the main used to test the bitmap index:


<table>
 <tr>
  <th>static void throws</th>
 </tr>
 <tr>
  <td>{</td>
 </tr>
 <tr>
  <td>FileManager.reset();</td>
 </tr>
 <tr>
  <td>cols =</td>
 </tr>
 <tr>
  <td>createTable("student", cols);</td>
 </tr>
 <tr>
  <td>r1 =</td>
 </tr>
 <tr>
  <td></td>
 </tr>
</table>




<table>
 <tr>
  <th>String[] r2 = {"2", "stud2", "BI", "7", "1.2"};</th>
 </tr>
 <tr>
  <th>insert("student", r2);</th>
 </tr>
 <tr>
  <th>r3 = "stud3", "CS", "2",</th>
 </tr>
 <tr>
  <th>insert("student", r3);</th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th>createBitMapIndex("student", "major");</th>
 </tr>
 <tr>
  <th>of the value of CS from the index:</th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th>System.out.println("Bitmap of the value of 1.2 from the gpa index:</th>
 </tr>
 <tr>
  <th>"+getValueBits("student", "gpa", "1.2"));</th>
 </tr>
 <tr>
  <th>String[] r4 = {"4", "stud4", "CS", "9", "1.2"};</th>
 </tr>
 <tr>
  <th>insert("student", r4);</th>
 </tr>
 <tr>
  <th>String[] r5 = {"5", "stud5", "BI", "4", "3.5"};</th>
 </tr>
 <tr>
  <th>insert("student", r5);</th>
 </tr>
 <tr>
  <th>System.out.println("After new insertions:");</th>
 </tr>
 <tr>
  <th>System.out.println("Bitmap of the value of CS from the major index:</th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th>of the value of 1.2 from the index:</th>
 </tr>
 <tr>
  <th>"+getValueBits("student", "gpa", "1.2"));</th>
 </tr>
 <tr>
  <th>System.out.println("Output of selection using index when all columns of</th>
 </tr>
 <tr>
  <th>the select conditions are indexed:");</th>
 </tr>
 <tr>
  <th>result1 = new</th>
 </tr>
 <tr>
  <th>{"major","gpa"}, new String[] {"CS","1.2"});</th>
 </tr>
 <tr>
  <th>for (String[] array : result1) {</th>
 </tr>
 <tr>
  <th>for str :</th>
 </tr>
 <tr>
  <th>+ "</th>
 </tr>
 <tr>
  <th>}</th>
 </tr>
 <tr>
  <th>System.out.println();</th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th>System.out.println("Last trace of the table: "+getLastTrace("student"));</th>
 </tr>
 <tr>
  <th>System.out.println("--------------------------------");</th>
 </tr>
 <tr>
  <th>of selection index when one column</th>
 </tr>
 <tr>
  <th>of the columns of the select conditions are indexed:");</th>
 </tr>
 <tr>
  <th>result2 = new</th>
 </tr>
 <tr>
  <th>new</th>
 </tr>
 <tr>
  <th>for (String[] array : result2) {</th>
 </tr>
 <tr>
  <th>for (String str : array) {</th>
 </tr>
 <tr>
  <th>+ "</th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th>System.out.println();</th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th>trace of the table:</th>
 </tr>
 <tr>
  <th>System.out.println("--------------------------------");</th>
 </tr>
</table>




<table>
 <tr>
  <th>of selection index when some of the columns</th>
 </tr>
 <tr>
  <th>of the select conditions are indexed:");</th>
 </tr>
 <tr>
  <th>ArrayList&lt;String[]&gt; result3 = selectIndex("student", new String[]</th>
 </tr>
 <tr>
  <th>new</th>
 </tr>
 <tr>
  <th>for :</th>
 </tr>
 <tr>
  <th>for (String str : array) {</th>
 </tr>
 <tr>
  <th>+ "</th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th>System.out.println();</th>
 </tr>
 <tr>
  <th>}</th>
 </tr>
 <tr>
  <th>trace of the table:</th>
 </tr>
 <tr>
  <th>System.out.println("--------------------------------");</th>
 </tr>
 <tr>
  <th>Trace of the</th>
 </tr>
 <tr>
  <th>System.out.println(getFullTrace("student"));</th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th>trace of the Tables</th>
 </tr>
 <tr>
  <th>System.out.println(FileManager.trace());</th>
 </tr>
 <tr>
  <th>}</th>
 </tr>
</table>


This is the output of this code snippet:


<table>
 <tr>
  <th>Bitmap of the value of CS from the major index: 101</th>
 </tr>
 <tr>
  <th>Bitmap of the value of 1.2 from the gpa index: 010</th>
 </tr>
 <tr>
  <th>After new insertions:</th>
 </tr>
 <tr>
  <th>of the value of CS from the index: 10110</th>
 </tr>
 <tr>
  <th>Bitmap of the value of 1.2 from the gpa index: 01010</th>
 </tr>
 <tr>
  <th>of selection index when all columns of the select conditions are</th>
 </tr>
 <tr>
  <th>indexed:</th>
 </tr>
 <tr>
  <th>4 stud4 CS 9 1.2</th>
 </tr>
 <tr>
  <th>Last trace of the table: Select index condition:[major, gpa]-&gt;[CS, 1.2], Indexed</th>
 </tr>
 <tr>
  <th>columns: Indexed selection count: 1, Final count: 1, execution time</th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th>--------------------------------</th>
 </tr>
 <tr>
  <th>of selection index when one column of the columns of the select</th>
 </tr>
 <tr>
  <th>conditions are indexed:</th>
 </tr>
 <tr>
  <th>1 stud1 CS 5 0.9</th>
 </tr>
 <tr>
  <th>Last trace of the table: Select index condition:[major, semester]-&gt;[CS, 5], Indexed</th>
 </tr>
 <tr>
  <th>columns: Indexed selection count: 3, Non Indexed: Final count:</th>
 </tr>
 <tr>
  <th>1, execution time</th>
 </tr>
 <tr>
  <th>--------------------------------</th>
 </tr>
 <tr>
  <th>of selection index when some of the columns of the select conditions are</th>
 </tr>
 <tr>
  <th>indexed:</th>
 </tr>
 <tr>
  <th>1 stud1 CS 5 0.9</th>
 </tr>
 <tr>
  <th>Last trace of the table: Select index condition:[major, semester, gpa]-&gt;[CS, 5, 0.9],</th>
 </tr>
 <tr>
  <th>Indexed columns: Indexed selection count: 1, Non Indexed:</th>
 </tr>
 <tr>
  <th>Final count: 1, execution time (mil):2</th>
 </tr>
 <tr>
  <th>--------------------------------</th>
 </tr>
 <tr>
  <th>Full Trace of the table:</th>
 </tr>
</table>




<table>
 <tr>
  <th>Table created name:student, name, semester,</th>
 </tr>
 <tr>
  <th>Inserted: [1, stud1, CS, 5, 0.9], at page number:0, execution time (mil):2</th>
 </tr>
 <tr>
  <th>Inserted: [2, stud2, BI, 7, 1.2], at page number:0, execution time (mil):9</th>
 </tr>
 <tr>
  <th>Inserted: stud3, CS, 2, at number:1, execution time</th>
 </tr>
 <tr>
  <th>Index created for column: execution time</th>
 </tr>
 <tr>
  <th>Index created for column: major, execution time (mil):2</th>
 </tr>
 <tr>
  <th>Inserted: at execution time</th>
 </tr>
 <tr>
  <th>Inserted: stud5, BI, 4, at number:2, execution time</th>
 </tr>
 <tr>
  <th>Select index condition:[major, gpa]-&gt;[CS, 1.2], Indexed columns: [major, gpa],</th>
 </tr>
 <tr>
  <th>Indexed selection count: 1, Final count: 1, execution time (mil):3</th>
 </tr>
 <tr>
  <th>Select index Indexed columns: Indexed</th>
 </tr>
 <tr>
  <th>selection count: 3, Non Indexed: Final count: 1, execution time</th>
 </tr>
 <tr>
  <th>Select index condition:[major, semester, gpa]-&gt;[CS, 5, 0.9], Indexed columns: [major,</th>
 </tr>
 <tr>
  <th>Indexed selection count: Non Indexed: Final count: execution</th>
 </tr>
 <tr>
  <th>time</th>
 </tr>
 <tr>
  <th>Pages Count: 3, Records Count: 5, Indexed Columns: [gpa, major]</th>
 </tr>
 <tr>
  <th>--------------------------------</th>
 </tr>
 <tr>
  <th>The trace of the Tables Folder:</th>
 </tr>
 <tr>
  <th>Tables{ student{ 0.db 1.db 2.db gpa.db major.db student.db } }</th>
 </tr>
</table>


Example of the main used to test the validation and recovery:


<table>
 <tr>
  <th>static void throws</th>
 </tr>
 <tr>
  <td>{</td>
 </tr>
 <tr>
  <td>FileManager.reset();</td>
 </tr>
 <tr>
  <td>cols =</td>
 </tr>
 <tr>
  <td></td>
 </tr>
 <tr>
  <td>String[] r1 = {"1", "stud1", "CS", "5", "0.9"};</td>
 </tr>
 <tr>
  <td>insert("student", r1);</td>
 </tr>
 <tr>
  <td>String[] r2 = {"2", "stud2", "BI", "7", "1.2"};</td>
 </tr>
 <tr>
  <td>insert("student", r2);</td>
 </tr>
 <tr>
  <td>r3 = {"3", "stud3", "CS", "2", "2.4"};</td>
 </tr>
 <tr>
  <td>insert("student", r3);</td>
 </tr>
 <tr>
  <td>r4 = "stud4", "CS", "9",</td>
 </tr>
 <tr>
  <td>insert("student", r4);</td>
 </tr>
 <tr>
  <td>r5 = "stud5", "BI", "4",</td>
 </tr>
 <tr>
  <td>insert("student", r5);</td>
 </tr>
 <tr>
  <td>//////// This is the code used to delete from the table</td>
 </tr>
 <tr>
  <td>trace before</td>
 </tr>
 <tr>
  <td>"+FileManager.trace());</td>
 </tr>
 <tr>
  <td>String path =</td>
 </tr>
 <tr>
  <td></td>
 </tr>
 <tr>
  <td>File directory = new File(path.substring(6,path.length()-17) +</td>
 </tr>
 <tr>
  <td>File.separator</td>
 </tr>
 <tr>
  <td>+ "Tables//student" +</td>
 </tr>
 <tr>
  <td>contents =</td>
 </tr>
 <tr>
  <td>int[] pageDel = {0,2};</td>
 </tr>
</table>




<table>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th>{</th>
 </tr>
 <tr>
  <th>contents[pageDel[i]].delete();</th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th>////////End of deleting pages code</th>
 </tr>
 <tr>
  <th>trace after</th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th>ArrayList&lt;String[]&gt; tr = validateRecords("student");</th>
 </tr>
 <tr>
  <th>System.out.println("Missing records count: "+tr.size());</th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th>System.out.println("--------------------------------");</th>
 </tr>
 <tr>
  <th>the</th>
 </tr>
 <tr>
  <th>tr =</th>
 </tr>
 <tr>
  <th>System.out.println("Missing record count: "+tr.size());</th>
 </tr>
 <tr>
  <th>System.out.println("File Manager trace after recovering missing records:</th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th>System.out.println("Full trace of the table: ");</th>
 </tr>
 <tr>
  <th></th>
 </tr>
 <tr>
  <th></th>
 </tr>
</table>


This is the output of this code snippet:


<table>
 <tr>
  <th>File trace before 0.db 1.db 2.db student.db</th>
 </tr>
 <tr>
  <th>} }</th>
 </tr>
 <tr>
  <th>File Manager trace after deleting pages: Tables{ student{ 1.db student.db } }</th>
 </tr>
 <tr>
  <th>records count: 3</th>
 </tr>
 <tr>
  <th>--------------------------------</th>
 </tr>
 <tr>
  <th>Recovering the missing records.</th>
 </tr>
 <tr>
  <th>record count: 0</th>
 </tr>
 <tr>
  <th>File trace after records: 0.db 1.db 2.db</th>
 </tr>
 <tr>
  <th>student.db } }</th>
 </tr>
 <tr>
  <th>--------------------------------</th>
 </tr>
 <tr>
  <th>Full trace of the table:</th>
 </tr>
 <tr>
  <th>Table created name:student, columnsNames:[id, name, semester,</th>
 </tr>
 <tr>
  <th>Inserted: [1, stud1, CS, 5, 0.9], at page number:0, execution time (mil):3</th>
 </tr>
 <tr>
  <th>Inserted: at execution time</th>
 </tr>
 <tr>
  <th>Inserted: stud3, CS, 2, at number:1, execution time</th>
 </tr>
 <tr>
  <th>Inserted: [4, stud4, CS, 9, 1.2], at page number:1, execution time (mil):2</th>
 </tr>
 <tr>
  <th>Inserted: [5, stud5, BI, 4, 3.5], at page number:2, execution time (mil):2</th>
 </tr>
 <tr>
  <th>records: 3 records</th>
 </tr>
 <tr>
  <th>3 records in [0, 2].</th>
 </tr>
 <tr>
  <th>Validating records: 0 records missing.</th>
 </tr>
 <tr>
  <th>Count: Records Count: Indexed Columns:</th>
 </tr>
</table>


major,
gpa]
[2, stud2, BI, 7, 1.2],
page number:0,
(mil):2
[3,
2.4],
page
(mil):2
Validating
missing.
Recovering
pages:
Pages
3,
5,
[]




## 6. Submission rules:


Please note the following rules for the project:


1. You can use your own implementation, or the sample solution for MS1 provided on the CMS. 2. The submission link will be available on the CMS before the deadline. 3. You are required to submit a zip file containing the classes you only implemented anything on (DBApp, Table, Page, etc...). Do not include the FileManager, or any test files in your submission. The zip file should be renamed with your ID. 4. You ARE NOT allowed to change any method name, test cases, of the anything in the FileManager given from the starter code.
