
public class D10 {
    public static void main(String[] args) {
//without var
        String name = "Prasanth";
        int age = 26;
        double marks = 89.5;
        boolean isPassed = true;

        System.out.println(name);
        System.out.println(age);
        System.out.println(marks);
        System.out.println(isPassed);
    }
    public static void D10(String[] args) {

//with var
        var name = "Prasanth";
        var age = 26;
        var marks = 89.5;
        var isPassed = true;

        System.out.println(name);
        System.out.println(age);
        System.out.println(marks);
        System.out.println(isPassed);

// Without Text Blocks
        // String json = "{\n" +
        //               "    \"name\": \"Susmitha\",\n" +
        //               "    \"age\": 20,\n" +
        //               "    \"course\": \"Java\"\n" +
        //               "}";

        // System.out.println(json);

//with Text Blocks
    String json = """
    {
        "name": "Prasanth",
        "age": 26,
        "course": "Java"
    }
    """;

System.out.println(json);

//SQL Query – Without Text Blocks
String query = "SELECT * FROM students " +
                       "WHERE marks > 80 " +
                       "ORDER BY marks DESC";

        System.out.println(query);

//SQL Query – With Text Blocks
// String query = """
//     SELECT *
//     FROM students
//     WHERE marks > 80
//     ORDER BY marks DESC
//     """;

// System.out.println(query);

//Switch Expressions:

// without switch expressions
        int day = 2;
        String result;

        switch (day) {

            case 1:
                result = "Monday";
                break;

            case 2:
                result = "Tuesday";
                break;

            case 3:
                result = "Wednesday";
                break;

            default:
                result = "Invalid Day";
        }

        System.out.println(result);

// With Switch Expressions
// int day = 2;

// String result = switch (day) {

//     case 1 -> "Monday";
//     case 2 -> "Tuesday";
//     case 3 -> "Wednesday";
//     default -> "Invalid Day";
// };

// System.out.println(result);
  
//Student Grading – Without Switch Expressions
//         int marks = 85;
//         String grade;

//         switch (marks / 10) {

//             case 10:
//             case 9:
//                 grade = "A Grade";
//                 break;

//             case 8:
//                 grade = "B Grade";
//                 break;

//             case 7:
//                 grade = "C Grade";
//                 break;

//             case 6:
//                 grade = "D Grade";
//                 break;

//             default:
//                 grade = "Fail";
//         }

//         System.out.println(grade);

    }
}