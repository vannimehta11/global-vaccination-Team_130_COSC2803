package app;

public class Template {
    public static String wrap(String title, String body) {
        return """
        <!DOCTYPE html>
        <html><head><meta charset='UTF-8'>
        <title>""" + title + """</title>
        <link rel='stylesheet' href='/styles.css'>
        </head><body>
        <nav class='nav'>
            <a href='/page1'>1B — Mission</a> |
            <a href='/page2'>2B — Infections</a> |
            <a href='/page3'>3B — Above Average</a>
        </nav>
        """ + body + "</body></html>";
    }
}
