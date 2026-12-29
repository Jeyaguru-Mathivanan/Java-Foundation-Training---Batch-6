public class MarksApp {
    static class InvalidMarkException extends RuntimeException{
        InvalidMarkException(String message, Throwable cause){
            super(message, cause);
        }
    }

    static class ReportSession implements AutoCloseable{
        private final String title;

        public ReportSession(String title){
            this.title = title;
            System.out.println("-- Open " + title);
        }

        public void line(String text){
            System.out.println("   " + text);
        }

        @Override
        public void close(){
            System.out.println("-- Close " + title);
        }
    }

    static int parseMark(String text){
        try{
            return Integer.parseInt(text.trim());
        } catch(NumberFormatException e){
            throw new InvalidMarkException("Mark is not a number: " + text, e);
        }
    }

    public static void main(String[] args) {
        String[] marks = {"88", " 74 ", "7o", "60"};

        try (ReportSession report = new ReportSession("Marks report")) {
            for (String mark : marks) {
                int m= parseMark(mark);
                report.line("mark = " + m);
            }
        } catch (InvalidMarkException e) {
            System.out.println("stopped: " + e.getMessage());
            System.out.println("cause: " + e.getCause());
        }
    }
}
