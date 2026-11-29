import DBMS.DBApp;
import DBMS.FileManager;
import java.util.Arrays;

FileManager.reset();
DBApp.createTable("Courses", new String[]{"code", "department"});
DBApp.insert("Courses", new String[]{"CSEN604", "CSEN"});
DBApp.insert("Courses", new String[]{"CSEN401", "CSEN"});
DBApp.insert("Courses", new String[]{"MATH301", "MATH"});
DBApp.createBitMapIndex("Courses", "department");
System.out.println("Department bitmap: " + DBApp.getValueBits("Courses", "department", "CSEN"));
DBApp.selectIndex("Courses", new String[]{"department"}, new String[]{"CSEN"}).forEach(row -> System.out.println(Arrays.toString(row)));
System.out.println(DBApp.getLastTrace("Courses"));
/exit
