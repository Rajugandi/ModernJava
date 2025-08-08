package com.modernjava.textblocks;

public class TextBlocks {



    public static String multiLineString() {

        var multiLine = "This is a\n" +
                "    multiline string\n" +
                "with newlines inside";

        return  multiLine;
    }

    public static String multiLineStringWithTripleQuote() {

        var multiLine = """
                This is a
                    multiline string
                with newlines inside
                """;
        return  multiLine;
    }

    public static String multiLineStringnamedformat(String name) {

        var multiLine = """
                Hello, %s! 
                This is a
                    multiline string
                with newlines inside
                """.formatted(name);
        return  multiLine;
    }

    public static String sql() {

        var multiLine = """
                SELECT *
                FROM table
                WHERE name = 'Ravi'
                last_name = 'Sharma'
                """;
        return  multiLine;
    }




    public static void main(String[] args) {

        System.out.println("multiLineString = " + multiLineString());

        System.out.println("multiLineStringWithTripleQuote = " + multiLineStringWithTripleQuote());

        System.out.println("multiLineStringnamedformat = " + multiLineStringnamedformat("Ravi"));

        System.out.println("sql = " + sql());
    }
}
