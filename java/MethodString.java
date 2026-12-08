public class MethodString {
    public static void main(String[]args) {

        // to check length
        String name = "Ankit Sharma";
        int length = name.length();
        System.out.println(length);

         //to check position

        char c = name.charAt(length-1);
        char c1 = name.charAt(6);
        System.out.println(c);
        System.out.println(c1);

        //to check string eqaul or not!

        String name1 = "Ankit";
        String name2 = "ANkit";
        System.out.println(name1.equals(name2));
        System.out.println(name1.equalsIgnoreCase(name2));

        //string compare and print ASCII 

        String str1 = "remote";
        String str2 = "car";
        System.out.println('r' + 0);
        System.out.println('c' + 0);

        int i = str1.compareTo(str2);
        System.out.println(i);

        // to print substring

        String names = "Ankit Sharma";
        String subString = names.substring(6);
        String subString2 = names.substring(6,length-1);
        System.out.println(subString);
        System.out.println(subString2);

        // to print text an ignore blank space of starting and after the content

        String nameA ="    Ankit Sharma  ";
        System.out.println(nameA.trim());
        String nameB ="Ankit Sharma";
        String newName = nameB.replace("Sharma","sharma");
        System.out.println(newName);
        System.out.println(nameB.toLowerCase());
        
        // to check character involve in string or not

        System.out.println(nameB.contains("p"));
        System.out.println(nameB.contains("an"));
        System.out.println(nameB.contains("Sh"));
        System.out.println(nameB.startsWith("An"));
        System.out.println(nameB.endsWith("ma"));
        System.out.println("another part");

        // empty and blank

        String nameC ="  ";
        String nameD = "AnkitSharma";
        System.out.println(nameC.isEmpty());
        System.out.println(nameC.isBlank());
        int index = nameD.indexOf("n");
        System.out.println(index);
        System.out.println(nameD.indexOf("h",5));
        System.out.println(nameD.substring(2, 8));
        System.out.println(nameD.subSequence(2, 8));




        







    }
} 
